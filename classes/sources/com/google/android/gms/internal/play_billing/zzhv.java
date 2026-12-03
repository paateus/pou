package com.google.android.gms.internal.play_billing;

import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzhv implements zzib {
    public final zzhr a;
    public final zziq b;
    public final boolean c;
    public final zzgd d;

    public zzhv(zziq zziqVar, zzgd zzgdVar, zzhr zzhrVar) {
        this.b = zziqVar;
        this.c = zzhrVar instanceof zzgm;
        this.d = zzgdVar;
        this.a = zzhrVar;
    }

    public static zzhv j(zziq zziqVar, zzgd zzgdVar, zzhr zzhrVar) {
        return new zzhv(zziqVar, zzgdVar, zzhrVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int a(Object obj) {
        int iHashCode = ((zzgp) obj).zzc.hashCode();
        return this.c ? (iHashCode * 53) + ((zzgm) obj).zzb.a.hashCode() : iHashCode;
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final int b(Object obj) {
        int iB = ((zzgp) obj).zzc.b();
        return this.c ? iB + ((zzgm) obj).zzb.d() : iB;
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void c(Object obj, Object obj2) {
        zzic.u(this.b, obj, obj2);
        if (this.c) {
            zzic.t(this.d, obj, obj2);
        }
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void d(Object obj) {
        ((zzgp) obj).zzc.h();
        ((zzgm) obj).zzb.g();
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void e(Object obj, zzji zzjiVar) {
        Iterator itF = ((zzgm) obj).zzb.f();
        while (itF.hasNext()) {
            Map.Entry entry = (Map.Entry) itF.next();
            zzgg zzggVar = (zzgg) entry.getKey();
            if (zzggVar.m() != zzjh.MESSAGE || zzggVar.g() || zzggVar.h()) {
                t72.a("Found invalid MessageSet item.");
                return;
            } else if (entry instanceof zzgw) {
                zzjiVar.w(zzggVar.zza(), ((zzgw) entry).a().b());
            } else {
                zzjiVar.w(zzggVar.zza(), entry.getValue());
            }
        }
        ((zzgp) obj).zzc.k(zzjiVar);
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final boolean f(Object obj) {
        return ((zzgm) obj).zzb.j();
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final Object g() {
        zzhr zzhrVar = this.a;
        return zzhrVar instanceof zzgp ? ((zzgp) zzhrVar).x() : zzhrVar.c().o();
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final boolean h(Object obj, Object obj2) {
        if (!((zzgp) obj).zzc.equals(((zzgp) obj2).zzc)) {
            return false;
        }
        if (this.c) {
            return ((zzgm) obj).zzb.equals(((zzgm) obj2).zzb);
        }
        return true;
    }

    @Override // com.google.android.gms.internal.play_billing.zzib
    public final void i(Object obj, byte[] bArr, int i, int i2, zzfd zzfdVar) {
        zzgp zzgpVar = (zzgp) obj;
        if (zzgpVar.zzc == zzir.c()) {
            zzgpVar.zzc = zzir.f();
        }
        throw null;
    }
}
