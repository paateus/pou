package com.vungle.ads.internal.task;

import defpackage.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class i implements com.vungle.ads.internal.executor.h {
    public abstract int a();

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        obj.getClass();
        if (!(obj instanceof i)) {
            return -1;
        }
        return vz0.b(((i) obj).a(), a());
    }
}
