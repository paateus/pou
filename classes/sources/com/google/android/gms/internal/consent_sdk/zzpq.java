package com.google.android.gms.internal.consent_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
abstract class zzpq extends zzpv {
    public final byte[] d;
    public final int e;
    public int f;
    public int g;

    public zzpq(int i) {
        super(null);
        if (i < 0) {
            kn.a("bufferSize must be >= 0");
            throw null;
        }
        byte[] bArr = new byte[Math.max(i, 20)];
        this.d = bArr;
        this.e = bArr.length;
    }

    public final void E(byte b) {
        byte[] bArr = this.d;
        int i = this.f;
        bArr[i] = b;
        this.f = i + 1;
        this.g++;
    }

    public final void F(int i) {
        int i2 = this.f;
        byte[] bArr = this.d;
        bArr[i2] = (byte) i;
        bArr[i2 + 1] = (byte) (i >> 8);
        bArr[i2 + 2] = (byte) (i >> 16);
        bArr[i2 + 3] = (byte) (i >> 24);
        this.f = i2 + 4;
        this.g += 4;
    }

    public final void G(long j) {
        int i = this.f;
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
        this.g += 8;
    }

    public final void H(int i) {
        if (zzpv.c) {
            long j = this.f;
            while (true) {
                int i2 = i & (-128);
                byte[] bArr = this.d;
                if (i2 == 0) {
                    int i3 = this.f;
                    this.f = i3 + 1;
                    zzsw.s(bArr, i3, (byte) i);
                    this.g += (int) (this.f - j);
                    return;
                }
                int i4 = this.f;
                this.f = i4 + 1;
                zzsw.s(bArr, i4, (byte) (i | 128));
                i >>>= 7;
            }
        } else {
            while (true) {
                int i5 = i & (-128);
                byte[] bArr2 = this.d;
                if (i5 == 0) {
                    int i6 = this.f;
                    this.f = i6 + 1;
                    bArr2[i6] = (byte) i;
                    this.g++;
                    return;
                }
                int i7 = this.f;
                this.f = i7 + 1;
                bArr2[i7] = (byte) (i | 128);
                this.g++;
                i >>>= 7;
            }
        }
    }

    public final void I(long j) {
        if (zzpv.c) {
            long j2 = this.f;
            while (true) {
                long j3 = j & (-128);
                int i = (int) j;
                byte[] bArr = this.d;
                if (j3 == 0) {
                    int i2 = this.f;
                    this.f = i2 + 1;
                    zzsw.s(bArr, i2, (byte) i);
                    this.g += (int) (this.f - j2);
                    return;
                }
                int i3 = this.f;
                this.f = i3 + 1;
                zzsw.s(bArr, i3, (byte) (i | 128));
                j >>>= 7;
            }
        } else {
            while (true) {
                long j4 = j & (-128);
                int i4 = (int) j;
                byte[] bArr2 = this.d;
                if (j4 == 0) {
                    int i5 = this.f;
                    this.f = i5 + 1;
                    bArr2[i5] = (byte) i4;
                    this.g++;
                    return;
                }
                int i6 = this.f;
                this.f = i6 + 1;
                bArr2[i6] = (byte) (i4 | 128);
                this.g++;
                j >>>= 7;
            }
        }
    }

    @Override // com.google.android.gms.internal.consent_sdk.zzpv
    public final int l() {
        throw null;
    }
}
