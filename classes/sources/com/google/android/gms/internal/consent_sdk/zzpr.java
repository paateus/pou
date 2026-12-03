package com.google.android.gms.internal.consent_sdk;

import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzpr extends zzpv {
    public final byte[] d;
    public final int e;
    public int f;

    public zzpr(byte[] bArr, int i, int i2) {
        super(null);
        int length = bArr.length;
        if (((length - i2) | i2) < 0) {
            kn.a(String.format(Locale.US, "Array range is invalid. Buffer.length=%d, offset=%d, length=%d", Integer.valueOf(length), 0, Integer.valueOf(i2)));
            throw null;
        }
        this.d = bArr;
        this.f = 0;
        this.e = i2;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void A(int i, int i2) throws zzps {
        B(i << 3);
        B(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void B(int i) throws zzps {
        int i2;
        int i3 = this.f;
        while (true) {
            int i4 = i & (-128);
            byte[] bArr = this.d;
            if (i4 == 0) {
                i2 = i3 + 1;
                bArr[i3] = (byte) i;
                this.f = i2;
                return;
            } else {
                i2 = i3 + 1;
                try {
                    bArr[i3] = (byte) (i | 128);
                    i >>>= 7;
                    i3 = i2;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzps(i2, this.e, 1, e);
                }
            }
            throw new zzps(i2, this.e, 1, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void C(int i, long j) throws zzps {
        B(i << 3);
        D(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void D(long j) throws zzps {
        byte[] bArr;
        int i;
        byte[] bArr2;
        int i2 = this.f;
        if (!zzpv.c || this.e - i2 < 10) {
            while (true) {
                long j2 = j & (-128);
                bArr = this.d;
                if (j2 == 0) {
                    break;
                }
                i = i2 + 1;
                try {
                    bArr[i2] = (byte) (((int) j) | 128);
                    j >>>= 7;
                    i2 = i;
                } catch (IndexOutOfBoundsException e) {
                    throw new zzps(i, this.e, 1, e);
                }
                throw new zzps(i, this.e, 1, e);
            }
            i = i2 + 1;
            bArr[i2] = (byte) j;
        } else {
            while (true) {
                long j3 = j & (-128);
                bArr2 = this.d;
                if (j3 == 0) {
                    break;
                }
                zzsw.s(bArr2, i2, (byte) (((int) j) | 128));
                j >>>= 7;
                i2++;
            }
            i = i2 + 1;
            zzsw.s(bArr2, i2, (byte) j);
        }
        this.f = i;
    }

    public final void E(byte[] bArr, int i, int i2) throws zzps {
        try {
            System.arraycopy(bArr, 0, this.d, this.f, i2);
            this.f += i2;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(this.f, this.e, i2, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    public final void a(byte[] bArr, int i, int i2) throws zzps {
        E(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void i(byte b) throws zzps {
        int i = this.f;
        try {
            int i2 = i + 1;
            try {
                this.d[i] = b;
                this.f = i2;
            } catch (IndexOutOfBoundsException e) {
                e = e;
                i = i2;
                throw new zzps(i, this.e, 1, e);
            }
        } catch (IndexOutOfBoundsException e2) {
            e = e2;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void j(int i, boolean z) throws zzps {
        B(i << 3);
        i(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void k(byte[] bArr, int i, int i2) throws zzps {
        B(i2);
        E(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final int l() {
        return this.e - this.f;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void m(int i, zzpm zzpmVar) throws zzps {
        B((i << 3) | 2);
        n(zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void n(zzpm zzpmVar) throws zzps {
        B(zzpmVar.f());
        zzpmVar.i(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void o(int i, int i2) throws zzps {
        B((i << 3) | 5);
        p(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void p(int i) throws zzps {
        int i2 = this.f;
        try {
            byte[] bArr = this.d;
            bArr[i2] = (byte) i;
            bArr[i2 + 1] = (byte) (i >> 8);
            bArr[i2 + 2] = (byte) (i >> 16);
            bArr[i2 + 3] = (byte) (i >> 24);
            this.f = i2 + 4;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(i2, this.e, 4, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void q(int i, long j) throws zzps {
        B((i << 3) | 1);
        r(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void r(long j) throws zzps {
        int i = this.f;
        try {
            byte[] bArr = this.d;
            bArr[i] = (byte) j;
            bArr[i + 1] = (byte) (j >> 8);
            bArr[i + 2] = (byte) (j >> 16);
            bArr[i + 3] = (byte) (j >> 24);
            bArr[i + 4] = (byte) (j >> 32);
            bArr[i + 5] = (byte) (j >> 40);
            bArr[i + 6] = (byte) (j >> 48);
            bArr[i + 7] = (byte) (j >> 56);
            this.f = i + 8;
        } catch (IndexOutOfBoundsException e) {
            throw new zzps(i, this.e, 8, e);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void s(int i, int i2) throws zzps {
        B(i << 3);
        t(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void t(int i) throws zzps {
        if (i >= 0) {
            B(i);
        } else {
            D(i);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void u(zzrq zzrqVar) throws zzps {
        B(zzrqVar.p());
        zzrqVar.a(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void v(int i, zzrq zzrqVar) throws zzps {
        B(11);
        A(2, i);
        B(26);
        u(zzrqVar);
        B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void w(int i, zzpm zzpmVar) throws zzps {
        B(11);
        A(2, i);
        m(3, zzpmVar);
        B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void x(int i, String str) throws zzps {
        B((i << 3) | 2);
        y(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void y(String str) throws zzps {
        int i = this.f;
        try {
            int iD = zzpv.d(str.length() * 3);
            int iD2 = zzpv.d(str.length());
            if (iD2 != iD) {
                B(zzsy.b(str));
                byte[] bArr = this.d;
                int i2 = this.f;
                this.f = zzsy.a(str, bArr, i2, this.e - i2);
                return;
            }
            int i3 = i + iD2;
            this.f = i3;
            int iA = zzsy.a(str, this.d, i3, this.e - i3);
            this.f = i;
            B((iA - i) - iD2);
            this.f = iA;
        } catch (zzsx e) {
            this.f = i;
            f(str, e);
        } catch (IndexOutOfBoundsException e2) {
            throw new zzps(e2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void z(int i, int i2) throws zzps {
        B((i << 3) | i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void h() {
    }
}
