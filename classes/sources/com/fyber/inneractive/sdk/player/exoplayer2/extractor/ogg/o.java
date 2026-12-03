package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg;

import android.util.Log;
import defpackage.z24;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o extends l {
    public n n;
    public int o;
    public boolean p;
    public r q;
    public p r;

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.l
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, long j, j jVar) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        int i;
        int i2;
        long jFloor;
        int i3;
        boolean z = false;
        if (this.n != null) {
            return false;
        }
        n nVar2 = null;
        int i4 = 1;
        if (this.q == null) {
            this.q = s.a(nVar);
        } else if (this.r == null) {
            s.a(3, nVar, false);
            nVar.b((int) nVar.e());
            long jE = nVar.e();
            String[] strArr = new String[(int) jE];
            for (int i5 = 0; i5 < jE; i5++) {
                strArr[i5] = nVar.b((int) nVar.e());
            }
            if ((nVar.j() & 1) == 0) {
                z24.a("framing bit expected to be set");
                return false;
            }
            this.r = new p();
        } else {
            int i6 = nVar.c;
            byte[] bArr = new byte[i6];
            System.arraycopy(nVar.a, 0, bArr, 0, i6);
            int i7 = this.q.a;
            int i8 = 5;
            s.a(5, nVar, false);
            int iJ = nVar.j() + 1;
            m mVar = new m(nVar.a);
            int i9 = 8;
            mVar.b(nVar.b * 8);
            int i10 = 0;
            while (true) {
                int i11 = 4;
                int i12 = 16;
                if (i10 < iJ) {
                    boolean z2 = z;
                    if (mVar.a(24) != 5653314) {
                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("expected code book to start with [0x56, 0x43, 0x42] at " + ((mVar.c * 8) + mVar.d));
                    }
                    int iA = mVar.a(16);
                    int iA2 = mVar.a(24);
                    long[] jArr = new long[iA2];
                    long j2 = 0;
                    if (mVar.a()) {
                        i = i4;
                        i2 = i9;
                        int iA3 = mVar.a(i8) + 1;
                        int i13 = z2 ? 1 : 0;
                        while (i13 < iA2) {
                            int i14 = z2 ? 1 : 0;
                            for (int i15 = iA2 - i13; i15 > 0; i15 >>>= 1) {
                                i14++;
                            }
                            int iA4 = mVar.a(i14);
                            int i16 = z2 ? 1 : 0;
                            while (i16 < iA4 && i13 < iA2) {
                                jArr[i13] = iA3;
                                i13++;
                                i16++;
                                iJ = iJ;
                            }
                            iA3++;
                            iJ = iJ;
                        }
                    } else {
                        boolean zA = mVar.a();
                        i2 = i9;
                        int i17 = z2 ? 1 : 0;
                        while (i17 < iA2) {
                            if (!zA) {
                                i3 = i4;
                                jArr[i17] = mVar.a(i8) + 1;
                            } else if (mVar.a()) {
                                i3 = i4;
                                jArr[i17] = mVar.a(i8) + 1;
                            } else {
                                i3 = i4;
                                jArr[i17] = 0;
                            }
                            i17++;
                            i4 = i3;
                        }
                        i = i4;
                    }
                    int i18 = iJ;
                    int iA5 = mVar.a(4);
                    if (iA5 > 2) {
                        z24.a(com.fyber.inneractive.sdk.player.exoplayer2.m.a("lookup type greater than 2 not decodable: ", iA5));
                        return z2;
                    }
                    int i19 = i;
                    if (iA5 == i19 || iA5 == 2) {
                        mVar.b(32);
                        mVar.b(32);
                        int iA6 = mVar.a(4) + i19;
                        mVar.b(i19);
                        if (iA5 == i19) {
                            if (iA != 0) {
                                jFloor = (long) Math.floor(Math.pow(iA2, 1.0d / iA));
                            }
                            mVar.b((int) (iA6 * j2));
                        } else {
                            jFloor = iA2 * iA;
                        }
                        j2 = jFloor;
                        mVar.b((int) (iA6 * j2));
                    }
                    i10++;
                    i9 = i2;
                    z = z2 ? 1 : 0;
                    iJ = i18;
                    i4 = 1;
                    i8 = 5;
                } else {
                    boolean z3 = z;
                    int i20 = i9;
                    int i21 = 6;
                    int iA7 = mVar.a(6) + 1;
                    for (int i22 = z3 ? 1 : 0; i22 < iA7; i22++) {
                        if (mVar.a(16) != 0) {
                            z24.a("placeholder of time domain transforms not zeroed out");
                            return z3;
                        }
                    }
                    int i23 = 1;
                    int iA8 = mVar.a(6) + 1;
                    int i24 = z3 ? 1 : 0;
                    while (i24 < iA8) {
                        int iA9 = mVar.a(i12);
                        if (iA9 == 0) {
                            int i25 = i20;
                            mVar.b(i25);
                            mVar.b(16);
                            mVar.b(16);
                            mVar.b(6);
                            mVar.b(i25);
                            int iA10 = mVar.a(4) + 1;
                            int i26 = z3 ? 1 : 0;
                            while (i26 < iA10) {
                                mVar.b(i25);
                                i26++;
                                i25 = 8;
                            }
                        } else {
                            if (iA9 != i23) {
                                z24.a(com.fyber.inneractive.sdk.player.exoplayer2.m.a("floor type greater than 1 not decodable: ", iA9));
                                return z3;
                            }
                            int iA11 = mVar.a(5);
                            int[] iArr = new int[iA11];
                            int i27 = -1;
                            for (int i28 = z3 ? 1 : 0; i28 < iA11; i28++) {
                                int iA12 = mVar.a(i11);
                                iArr[i28] = iA12;
                                if (iA12 > i27) {
                                    i27 = iA12;
                                }
                            }
                            int i29 = i27 + 1;
                            int[] iArr2 = new int[i29];
                            int i30 = z3 ? 1 : 0;
                            while (i30 < i29) {
                                iArr2[i30] = mVar.a(3) + 1;
                                int iA13 = mVar.a(2);
                                int i31 = i20;
                                if (iA13 > 0) {
                                    mVar.b(i31);
                                }
                                int i32 = z3 ? 1 : 0;
                                for (int i33 = 1; i32 < (i33 << iA13); i33 = 1) {
                                    mVar.b(i31);
                                    i32++;
                                    i31 = 8;
                                }
                                i30++;
                                i20 = 8;
                            }
                            mVar.b(2);
                            int iA14 = mVar.a(4);
                            int i34 = z3 ? 1 : 0;
                            int i35 = i34;
                            int i36 = i35;
                            while (i34 < iA11) {
                                i35 += iArr2[iArr[i34]];
                                while (i36 < i35) {
                                    mVar.b(iA14);
                                    i36++;
                                }
                                i34++;
                            }
                        }
                        i24++;
                        i20 = 8;
                        i21 = 6;
                        i23 = 1;
                        i11 = 4;
                        i12 = 16;
                    }
                    int i37 = i21;
                    int iA15 = mVar.a(i37) + 1;
                    int i38 = z3 ? 1 : 0;
                    while (i38 < iA15) {
                        if (mVar.a(16) > 2) {
                            z24.a("residueType greater than 2 is not decodable");
                            return z3;
                        }
                        mVar.b(24);
                        mVar.b(24);
                        mVar.b(24);
                        int iA16 = mVar.a(i37) + 1;
                        int i39 = 8;
                        mVar.b(8);
                        int[] iArr3 = new int[iA16];
                        for (int i40 = z3 ? 1 : 0; i40 < iA16; i40++) {
                            iArr3[i40] = ((mVar.a() ? mVar.a(5) : z3 ? 1 : 0) * 8) + mVar.a(3);
                        }
                        int i41 = z3 ? 1 : 0;
                        while (i41 < iA16) {
                            int i42 = z3 ? 1 : 0;
                            while (i42 < i39) {
                                if ((iArr3[i41] & (1 << i42)) != 0) {
                                    mVar.b(i39);
                                }
                                i42++;
                                i39 = 8;
                            }
                            i41++;
                            i39 = 8;
                        }
                        i38++;
                        i37 = 6;
                    }
                    int iA17 = mVar.a(i37) + 1;
                    for (int i43 = z3 ? 1 : 0; i43 < iA17; i43++) {
                        int iA18 = mVar.a(16);
                        if (iA18 != 0) {
                            Log.e("VorbisUtil", "mapping type other than 0 not supported: " + iA18);
                        } else {
                            int iA19 = mVar.a() ? mVar.a(4) + 1 : 1;
                            if (mVar.a()) {
                                int iA20 = mVar.a(8) + 1;
                                for (int i44 = z3 ? 1 : 0; i44 < iA20; i44++) {
                                    int i45 = i7 - 1;
                                    int i46 = z3 ? 1 : 0;
                                    for (int i47 = i45; i47 > 0; i47 >>>= 1) {
                                        i46++;
                                    }
                                    mVar.b(i46);
                                    int i48 = z3 ? 1 : 0;
                                    while (i45 > 0) {
                                        i48++;
                                        i45 >>>= 1;
                                    }
                                    mVar.b(i48);
                                }
                            }
                            if (mVar.a(2) != 0) {
                                z24.a("to reserved bits must be zero after mapping coupling steps");
                                return z3;
                            }
                            if (iA19 > 1) {
                                for (int i49 = z3 ? 1 : 0; i49 < i7; i49++) {
                                    mVar.b(4);
                                }
                            }
                            for (int i50 = z3 ? 1 : 0; i50 < iA19; i50++) {
                                mVar.b(8);
                                mVar.b(8);
                                mVar.b(8);
                            }
                        }
                    }
                    int iA21 = mVar.a(6);
                    int i51 = iA21 + 1;
                    q[] qVarArr = new q[i51];
                    for (int i52 = z3 ? 1 : 0; i52 < i51; i52++) {
                        boolean zA2 = mVar.a();
                        mVar.a(16);
                        mVar.a(16);
                        mVar.a(8);
                        qVarArr[i52] = new q(zA2);
                    }
                    if (!mVar.a()) {
                        z24.a("framing bit after modes not set as expected");
                        return z3;
                    }
                    int i53 = z3 ? 1 : 0;
                    while (iA21 > 0) {
                        i53++;
                        iA21 >>>= 1;
                    }
                    nVar2 = new n(this.q, bArr, qVarArr, i53);
                }
            }
        }
        this.n = nVar2;
        if (nVar2 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.n.a.f);
        arrayList.add(this.n.b);
        r rVar = this.n.a;
        jVar.a = com.fyber.inneractive.sdk.player.exoplayer2.o.a(null, "audio/vorbis", rVar.c, -1, rVar.a, (int) rVar.b, arrayList, null, null);
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.l
    public final long a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        int i;
        byte b = nVar.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        n nVar2 = this.n;
        boolean z = nVar2.c[(b >> 1) & (255 >>> (8 - nVar2.d))].a;
        r rVar = nVar2.a;
        if (!z) {
            i = rVar.d;
        } else {
            i = rVar.e;
        }
        long j = this.p ? (this.o + i) / 4 : 0;
        nVar.d(nVar.c + 4);
        byte[] bArr = nVar.a;
        int i2 = nVar.c;
        bArr[i2 - 4] = (byte) (j & 255);
        bArr[i2 - 3] = (byte) ((j >>> 8) & 255);
        bArr[i2 - 2] = (byte) ((j >>> 16) & 255);
        bArr[i2 - 1] = (byte) ((j >>> 24) & 255);
        this.p = true;
        this.o = i;
        return j;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.l
    public final void a(boolean z) {
        super.a(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.o = 0;
        this.p = false;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ogg.l
    public final void a(long j) {
        this.g = j;
        this.p = j != 0;
        r rVar = this.q;
        this.o = rVar != null ? rVar.d : 0;
    }
}
