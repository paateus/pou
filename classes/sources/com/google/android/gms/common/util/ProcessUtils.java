package com.google.android.gms.common.util;

import android.os.Process;
import com.google.android.gms.internal.common.zzi;
import com.google.android.gms.internal.common.zzj;
import com.google.android.gms.internal.common.zzx;
import com.google.android.gms.internal.common.zzy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ProcessUtils {
    public static Boolean a;

    private ProcessUtils() {
    }

    public static boolean a() {
        Boolean boolValueOf = a;
        if (boolValueOf == null) {
            if (PlatformVersion.d()) {
                boolValueOf = Boolean.valueOf(Process.isIsolated());
            } else {
                try {
                    Object objA = zzj.a(Process.class, "isIsolated", new zzi[0]);
                    Object[] objArr = new Object[0];
                    if (objA == null) {
                        throw new zzy(zzx.a("expected a non-null reference", objArr));
                    }
                    boolValueOf = (Boolean) objA;
                } catch (ReflectiveOperationException unused) {
                    boolValueOf = Boolean.FALSE;
                }
            }
            a = boolValueOf;
        }
        return boolValueOf.booleanValue();
    }
}
