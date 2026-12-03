package com.google.android.gms.internal.consent_sdk;

import java.io.IOException;
import java.io.OutputStream;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class zzpt extends zzpq {
    public final OutputStream h;

    public zzpt(OutputStream outputStream, int i) {
        super(i);
        if (outputStream != null) {
            this.h = outputStream;
        } else {
            vo.a("out");
            throw null;
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void A(int i, int i2) throws IOException {
        K(20);
        H(i << 3);
        H(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void B(int i) throws IOException {
        K(5);
        H(i);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void C(int i, long j) throws IOException {
        K(20);
        H(i << 3);
        I(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void D(long j) throws IOException {
        K(10);
        I(j);
    }

    public final void J() throws IOException {
        this.h.write(this.d, 0, this.f);
        this.f = 0;
    }

    public final void K(int i) throws IOException {
        if (this.e - this.f < i) {
            J();
        }
    }

    public final void L(byte[] bArr, int i, int i2) throws IOException {
        int i3 = this.e;
        int i4 = this.f;
        int i5 = i3 - i4;
        byte[] bArr2 = this.d;
        if (i5 >= i2) {
            System.arraycopy(bArr, 0, bArr2, i4, i2);
            this.f += i2;
            this.g += i2;
            return;
        }
        System.arraycopy(bArr, 0, bArr2, i4, i5);
        this.f = i3;
        this.g += i5;
        J();
        int i6 = i2 - i5;
        if (i6 <= i3) {
            System.arraycopy(bArr, i5, bArr2, 0, i6);
            this.f = i6;
        } else {
            this.h.write(bArr, i5, i6);
        }
        this.g += i6;
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv, com.google.android.gms.internal.consent_sdk.zzpe
    public final void a(byte[] bArr, int i, int i2) throws IOException {
        L(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void h() throws IOException {
        if (this.f > 0) {
            J();
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void i(byte b) throws IOException {
        if (this.f == this.e) {
            J();
        }
        E(b);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void j(int i, boolean z) throws IOException {
        K(11);
        H(i << 3);
        E(z ? (byte) 1 : (byte) 0);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void k(byte[] bArr, int i, int i2) throws IOException {
        B(i2);
        L(bArr, 0, i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void m(int i, zzpm zzpmVar) throws IOException {
        B((i << 3) | 2);
        n(zzpmVar);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void n(zzpm zzpmVar) throws IOException {
        B(zzpmVar.f());
        zzpmVar.i(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void o(int i, int i2) throws IOException {
        K(14);
        H((i << 3) | 5);
        F(i2);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void p(int i) throws IOException {
        K(4);
        F(i);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void q(int i, long j) throws IOException {
        K(18);
        H((i << 3) | 1);
        G(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void r(long j) throws IOException {
        K(8);
        G(j);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void s(int i, int i2) throws IOException {
        K(20);
        H(i << 3);
        if (i2 >= 0) {
            H(i2);
        } else {
            I(i2);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void t(int i) throws IOException {
        if (i >= 0) {
            B(i);
        } else {
            D(i);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void u(zzrq zzrqVar) throws IOException {
        B(zzrqVar.p());
        zzrqVar.a(this);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void v(int i, zzrq zzrqVar) throws IOException {
        B(11);
        A(2, i);
        B(26);
        u(zzrqVar);
        B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void w(int i, zzpm zzpmVar) throws IOException {
        B(11);
        A(2, i);
        m(3, zzpmVar);
        B(12);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void x(int i, String str) throws IOException {
        B((i << 3) | 2);
        y(str);
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void y(String str) throws IOException {
        int iB;
        try {
            int length = str.length() * 3;
            int iD = zzpv.d(length);
            int i = iD + length;
            int i2 = this.e;
            if (i > i2) {
                byte[] bArr = new byte[length];
                int iA = zzsy.a(str, bArr, 0, length);
                B(iA);
                L(bArr, 0, iA);
                return;
            }
            if (i > i2 - this.f) {
                J();
            }
            int iD2 = zzpv.d(str.length());
            int i3 = this.f;
            try {
                if (iD2 == iD) {
                    int i4 = i3 + iD2;
                    this.f = i4;
                    int iA2 = zzsy.a(str, this.d, i4, i2 - i4);
                    this.f = i3;
                    iB = (iA2 - i3) - iD2;
                    H(iB);
                    this.f = iA2;
                } else {
                    iB = zzsy.b(str);
                    H(iB);
                    this.f = zzsy.a(str, this.d, this.f, iB);
                }
                this.g += iB;
            } catch (zzsx e) {
                this.g -= this.f - i3;
                this.f = i3;
                throw e;
            } catch (ArrayIndexOutOfBoundsException e2) {
                throw new zzps(e2);
            }
        } catch (zzsx e3) {
            f(str, e3);
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final void z(int i, int i2) throws IOException {
        B((i << 3) | i2);
    }
}
