package com.google.android.gms.internal.play_billing;

import defpackage.ml3;
import java.util.Arrays;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzfn extends zzfm {
    public final byte[] c;

    public zzfn(byte[] bArr) {
        super(null);
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final byte d(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final int e(int i, int i2, int i3) {
        return zzgv.b(i, this.c, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final int f() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final zzfp g(int i, int i2) {
        byte[] bArr = this.c;
        int iO = zzfp.o(0, i2, bArr.length);
        return iO == 0 ? zzfp.b : new zzfj(bArr, 0, iO);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final void h(byte[] bArr, int i, int i2, int i3) {
        System.arraycopy(this.c, 0, bArr, 0, i3);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final void i(zzfg zzfgVar) throws zzfv {
        byte[] bArr = this.c;
        ((zzfu) zzfgVar).A(bArr, 0, bArr.length);
    }

    @Override // com.google.android.gms.internal.play_billing.zzfp
    public final boolean k(zzfp zzfpVar) {
        boolean z = zzfpVar instanceof zzfn;
        if (z) {
            return Arrays.equals(this.c, ((zzfn) zzfpVar).c);
        }
        boolean z2 = zzfpVar instanceof zzfj;
        if (!z2) {
            return zzfpVar.k(this);
        }
        byte[] bArr = this.c;
        int iF = zzfpVar.f();
        int length = bArr.length;
        if (length > iF) {
            throw new IllegalArgumentException("Length too large: " + length + length);
        }
        if (length > zzfpVar.f()) {
            ml3.a("Ran off end of other: 0, ", length, ", ", zzfpVar.f());
            return false;
        }
        if (z) {
            return zzfp.r(bArr, 0, ((zzfn) zzfpVar).c, 0, length);
        }
        if (!z2) {
            return zzfpVar.g(0, length).equals(g(0, length));
        }
        zzfj zzfjVar = (zzfj) zzfpVar;
        return zzfp.r(bArr, 0, zzfjVar.c, zzfjVar.d, length);
    }
}
