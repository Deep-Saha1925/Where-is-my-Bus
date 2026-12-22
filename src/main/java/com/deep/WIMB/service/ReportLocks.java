/*
 * Where Is My Bus (WIMB)
 * Copyright (c) 2025-2026 Deep Saha. All rights reserved.
 * Proprietary and confidential. See the LICENSE file in the project root.
 * Unauthorized copying, modification, distribution, hosting or use is prohibited.
 */
package com.deep.WIMB.service;

import java.util.function.Supplier;

/**
 * Makes "count the recent reports, then save a new one" atomic per sender.
 *
 * The report limits count rows in the database. Without a lock, 20 requests sent at the same
 * moment all count the same old total, all pass, and all save, so the limit can be beaten
 * by firing requests in parallel. Running the count and the save inside the same lock closes that.
 *
 * Locks are striped (a fixed set, picked by the key's hash) so memory stays constant no matter
 * how many different keys arrive; two keys sharing a stripe only wait for each other briefly.
 * In-memory and per instance, like the other rate limiters: with several instances the lock
 * would have to move to the database or Redis.
 */
public final class ReportLocks {

    private static final Object[] STRIPES = new Object[64];

    static {
        for (int i = 0; i < STRIPES.length; i++) STRIPES[i] = new Object();
    }

    private ReportLocks() {}

    public static <T> T run(String key, Supplier<T> action) {
        int h = key == null ? 0 : key.hashCode();
        synchronized (STRIPES[(h & 0x7fffffff) % STRIPES.length]) {
            return action.get();
        }
    }
}
