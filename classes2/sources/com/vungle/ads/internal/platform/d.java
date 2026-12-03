package com.vungle.ads.internal.platform;

import defpackage.nm0;
import defpackage.t71;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class d extends t71 implements nm0 {
    public static final d a = new d();

    public d() {
        super(1);
    }

    @Override // defpackage.nm0
    public final Object invoke(Object obj) {
        Throwable th = (Throwable) obj;
        th.getClass();
        return th.getCause();
    }
}
