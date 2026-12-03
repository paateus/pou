package com.google.android.gms.internal.consent_sdk;

import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzrh implements zzsb {
    public static final zzro b = new zzrf();
    public final zzro a;

    public zzrh() {
        zzqi zzqiVarC = zzqi.c();
        int i = zzpc.a;
        zzrg zzrgVar = new zzrg(zzqiVarC, b);
        Charset charset = zzqs.a;
        this.a = zzrgVar;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzsb
    public final zzsa a(Class cls) {
        zzsp zzspVar = zzsc.a;
        if (!zzqm.class.isAssignableFrom(cls)) {
            int i = zzpc.a;
        }
        zzrn zzrnVarA = this.a.a(cls);
        if (zzrnVarA.l()) {
            int i2 = zzpc.a;
            return zzru.h(zzsc.s(), zzqd.a(), zzrnVarA.zza());
        }
        int i3 = zzpc.a;
        return zzrt.n(cls, zzrnVarA, zzrw.a(), zzrd.a(), zzsc.s(), zzrnVarA.m() + (-1) != 1 ? zzqd.a() : null, zzrm.a());
    }
}
