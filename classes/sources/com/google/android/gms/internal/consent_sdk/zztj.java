package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zztj {
    public static Object a(Object obj) {
        if (obj != null) {
            return obj;
        }
        vo.a("Cannot return null from a non-@Nullable @Provides method");
        return null;
    }

    public static void b(Object obj, Class cls) {
        if (obj != null) {
            return;
        }
        t72.a(String.valueOf(cls.getCanonicalName()).concat(" must be set"));
    }
}
