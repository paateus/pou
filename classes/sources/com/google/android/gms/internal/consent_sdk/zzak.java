package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzak implements zzaz {
    public final zzah a;
    public final zztk b;
    public final zztk c;
    public final zztk d;
    public final zztk e;
    public final zztk f;

    public zzak(zzah zzahVar, zzbs zzbsVar) {
        this.a = zzahVar;
        zztk zztkVarA = zztg.a(zzca.a(zzahVar.c));
        this.b = zztkVarA;
        zzth zzthVarA = zzti.a(zzbsVar);
        this.c = zzthVarA;
        zztf zztfVar = new zztf();
        this.d = zztfVar;
        zztk zztkVar = zzahVar.c;
        zzav zzavVar = zzau.a;
        zzax zzaxVar = zzaw.a;
        zztk zztkVar2 = zzahVar.i;
        zztk zztkVar3 = zzahVar.l;
        zztk zztkVar4 = zzahVar.d;
        zzce zzceVarB = zzce.b(zztkVar, zztkVarA, zzavVar, zzaxVar, zztkVar2, zztkVar3, zztfVar, zztkVar4);
        this.e = zzceVarB;
        zzby zzbyVarB = zzby.b(zztkVarA, zzavVar, zzceVarB);
        this.f = zzbyVarB;
        zztf.a(zztfVar, zztg.a(zzbf.a(zztkVar, zzahVar.e, zztkVarA, zztkVar4, zzthVarA, zzbyVarB, zzahVar.n)));
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzaz
    public final zzbe zza() {
        return (zzbe) this.d.l();
    }
}
