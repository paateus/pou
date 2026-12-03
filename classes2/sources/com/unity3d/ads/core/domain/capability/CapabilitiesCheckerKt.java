package com.unity3d.ads.core.domain.capability;

import defpackage.l32;
import defpackage.n32;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CapabilitiesCheckerKt {
    public static final boolean isClassResolvable(String str) {
        Object objB;
        str.getClass();
        try {
            l32.a aVar = l32.b;
            objB = l32.b(Class.forName(str, false, CapabilitiesChecker.class.getClassLoader()));
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        return l32.h(objB);
    }
}
