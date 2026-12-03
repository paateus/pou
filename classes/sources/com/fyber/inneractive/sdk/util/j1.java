package com.fyber.inneractive.sdk.util;

import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j1 {
    public static final j1 a = new j1();
    private static final String b = IAlog.a(j1.class);
    private static final AtomicBoolean c = new AtomicBoolean(false);

    private j1() {
    }

    public static final void a() {
        if (c.compareAndSet(false, true)) {
            IAlog.c(b + "SDK integration health check \u2014 Kotlin runtime %s", n71.f.toString());
        }
    }

    private static /* synthetic */ void b() {
    }
}
