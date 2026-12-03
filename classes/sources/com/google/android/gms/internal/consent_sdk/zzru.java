package com.google.android.gms.internal.consent_sdk;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzru implements zzsa {
    public final zzrq a;
    public final zzsp b;
    public final boolean c;
    public final zzqb d;

    public zzru(zzsp zzspVar, zzqb zzqbVar, zzrq zzrqVar) {
        this.b = zzspVar;
        this.c = zzrqVar instanceof zzqk;
        this.d = zzqbVar;
        this.a = zzrqVar;
    }

    public static zzru h(zzsp zzspVar, zzqb zzqbVar, zzrq zzrqVar) {
        return new zzru(zzspVar, zzqbVar, zzrqVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int a(Object obj) {
        int iHashCode = ((zzqm) obj).zzc.hashCode();
        return this.c ? (iHashCode * 53) + ((zzqk) obj).zzb.a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final int b(Object obj) {
        int iB = ((zzqm) obj).zzc.b();
        return this.c ? iB + ((zzqk) obj).zzb.d() : iB;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean c(Object obj, Object obj2) {
        if (!((zzqm) obj).zzc.equals(((zzqm) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((zzqk) obj).zzb.equals(((zzqk) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void d(Object obj) {
        this.b.a(obj);
        this.d.a(obj);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void e(Object obj, Object obj2) {
        zzsc.u(this.b, obj, obj2);
        if (this.c) {
            zzsc.t(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final void f(Object obj, zztb zztbVar) {
        Iterator itF = ((zzqk) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            zzqe zzqeVar = (zzqe) entry.getKey();
            if (zzqeVar.m() != zzta.MESSAGE || zzqeVar.g() || zzqeVar.h()) {
                t72.a("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof zzqw) {
                zztbVar.z(zzqeVar.zza(), ((zzqw) entry).a().b());
            } else {
                zztbVar.z(zzqeVar.zza(), entry.getValue());
            }
        }
        ((zzqm) obj).zzc.h(zztbVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final boolean g(Object obj) {
        return ((zzqk) obj).zzb.j();
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsa
    public final Object m() {
        zzrq zzrqVar = this.a;
        return zzrqVar instanceof zzqm ? ((zzqm) zzrqVar).n() : zzrqVar.c().o();
    }
}
