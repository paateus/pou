package com.google.android.gms.internal.common;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzj {
    public static Object a(Class cls, String str, zzi... zziVarArr) {
        return c(cls, "isIsolated", null, false, zziVarArr);
    }

    public static Object b(String str, String str2, ClassLoader classLoader, zzi... zziVarArr) {
        return c(classLoader.loadClass("com.google.android.gms.common.security.ProviderInstallerImpl"), "reportRequestStats2", null, false, zziVarArr);
    }

    public static Object c(Class cls, String str, Object obj, boolean z, zzi... zziVarArr) {
        int length = zziVarArr.length;
        Class<?>[] clsArr = new Class[length];
        Object[] objArr = new Object[length];
        for (int i = 0; i < zziVarArr.length; i++) {
            zzi zziVar = zziVarArr[i];
            zziVar.getClass();
            clsArr[i] = zziVar.b();
            objArr[i] = zziVarArr[i].c();
        }
        return cls.getDeclaredMethod(str, clsArr).invoke(null, objArr);
    }
}
