package com.google.common.collect;

import java.util.ArrayDeque;
import java.util.concurrent.ConcurrentLinkedQueue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Queues {
    private Queues() {
    }

    public static ArrayDeque a() {
        return new ArrayDeque();
    }

    public static ConcurrentLinkedQueue b() {
        return new ConcurrentLinkedQueue();
    }
}
