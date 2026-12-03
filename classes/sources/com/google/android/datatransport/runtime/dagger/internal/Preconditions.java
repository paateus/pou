package com.google.android.datatransport.runtime.dagger.internal;

import defpackage.kg3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class Preconditions {
    private Preconditions() {
    }

    public static void a(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        kg3.a(cls.getCanonicalName(), " must be set");
    }

    public static Object b(Object obj) {
        obj.getClass();
        return obj;
    }

    public static Object c(Object obj, String str) {
        if (obj != null) {
            return obj;
        }
        vo.a(str);
        return null;
    }
}
