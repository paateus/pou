package com.google.android.gms.internal.consent_sdk;

import defpackage.ml3;
import defpackage.ql3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
class zzpk extends zzpj {
    public final byte[] c;

    public zzpk(byte[] bArr) {
        super(null);
        bArr.getClass();
        this.c = bArr;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public byte d(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public byte e(int i) {
        return this.c[i];
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public int f() {
        return this.c.length;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public final int g(int i, int i2, int i3) {
        return zzqs.b(i, this.c, 0, i3);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public final zzpm h(int i, int i2) {
        zzpm.o(0, 47, f());
        return new zzph(this.c, 0, 47);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public final void i(zzpe zzpeVar) {
        zzpeVar.a(this.c, 0, f());
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpm
    public final boolean k(zzpm zzpmVar) {
        if (!(zzpmVar instanceof zzpk)) {
            return zzpmVar.k(this);
        }
        int iF = f();
        if (iF > zzpmVar.f()) {
            ql3.a(iF, f());
            return false;
        }
        if (iF > zzpmVar.f()) {
            ml3.a("Ran off end of other: 0, ", iF, ", ", zzpmVar.f());
            return false;
        }
        zzpk zzpkVar = (zzpk) zzpmVar;
        byte[] bArr = this.c;
        byte[] bArr2 = zzpkVar.c;
        zzpkVar.q();
        int i = 0;
        int i2 = 0;
        while (i < iF) {
            if (bArr[i] != bArr2[i2]) {
                return false;
            }
            i++;
            i2++;
        }
        return true;
    }

    public int q() {
        return 0;
    }
}
