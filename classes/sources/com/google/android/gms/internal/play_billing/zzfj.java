package com.google.android.gms.internal.play_billing;

import defpackage.ml3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzfj extends zzfm {
    public final byte[] c;
    public final int d;
    public final int e;

    public zzfj(byte[] bArr, int i, int i2) {
        super(null);
        zzfp.o(i, i + i2, bArr.length);
        this.c = bArr;
        this.d = i;
        this.e = i2;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final byte d(int i) {
        return this.c[this.d + i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final int e(int i, int i2, int i3) {
        return zzgv.b(i, this.c, this.d, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final int f() {
        return this.e;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final zzfp g(int i, int i2) {
        int iO = zzfp.o(i, i2, this.e);
        return iO == 0 ? zzfp.b : new zzfj(this.c, this.d + i, iO);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final void h(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.c, this.d, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final void i(zzfg zzfgVar) throws zzfv {
        ((zzfu) zzfgVar).A(this.c, this.d, this.e);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final boolean k(zzfp zzfpVar) {
        boolean z = zzfpVar instanceof zzfn;
        if (!z && !(zzfpVar instanceof zzfj)) {
            return zzfpVar.k(this);
        }
        int i = this.e;
        if (i > zzfpVar.f()) {
            throw new IllegalArgumentException("Length too large: " + i + i);
        }
        if (i > zzfpVar.f()) {
            ml3.a("Ran off end of other: 0, ", i, ", ", zzfpVar.f());
            return false;
        }
        if (z) {
            return zzfp.r(this.c, this.d, ((zzfn) zzfpVar).c, 0, i);
        }
        if (zzfpVar instanceof zzfj) {
            zzfj zzfjVar = (zzfj) zzfpVar;
            return zzfp.r(this.c, this.d, zzfjVar.c, zzfjVar.d, i);
        }
        zzfp zzfpVarG = zzfpVar.g(0, i);
        int i2 = this.d;
        return zzfpVarG.equals(g(i2, i + i2));
    }
}
