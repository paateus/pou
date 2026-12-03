package com.google.android.gms.internal.play_billing;

import defpackage.en3;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzhy {
    public static final zzhy b = new zzhy();
    public final ConcurrentMap a = new ConcurrentHashMap();

    private zzhy() {
        zzgk.a();
    }

    public static zzhy a() {
        return b;
    }

    public final zzib b(Class cls) {
        Object obj = this.a.get(cls);
        return obj == null ? c(cls) : (zzib) obj;
    }

    public final zzib c(Class cls) {
        Class cls2;
        zzib zzibVarB;
        zziq zziqVar = zzic.a;
        if (!zzgp.class.isAssignableFrom(cls)) {
            int i = zzfc.a;
        }
        int i2 = zzfc.a;
        if (!zzgp.class.isAssignableFrom(cls)) {
            kn.a("Unsupported message type: ".concat(cls.getName()));
            return null;
        }
        try {
            zzhp zzhpVar = (zzhp) zzgp.v(cls.asSubclass(zzgp.class)).n(3, null, null);
            if (zzhpVar.l()) {
                zzibVarB = zzhv.j(zzic.r(), zzgf.a(), zzhpVar.zza());
                cls2 = cls;
            } else {
                cls2 = cls;
                zzibVarB = zzhu.B(cls2, zzhpVar, zzhx.a(), zzhf.a(), zzic.r(), zzhpVar.m() + (-1) != 1 ? zzgf.a() : null, zzho.a());
            }
            zzib zzibVar = (zzib) this.a.putIfAbsent(cls2, zzibVarB);
            return zzibVar != null ? zzibVar : zzibVarB;
        } catch (Exception e) {
            en3.a("Unable to get message info for ".concat(cls.getName()), e);
            return null;
        }
    }
}
