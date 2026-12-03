package com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts;

import android.util.Log;
import com.unity3d.services.core.device.MimeTypes;
import java.util.Collections;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o implements h {
    public final x a;
    public String b;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.r c;
    public n d;
    public boolean e;
    public long l;
    public long m;
    public final boolean[] f = new boolean[3];
    public final r g = new r(32);
    public final r h = new r(33);
    public final r i = new r(34);
    public final r j = new r(39);
    public final r k = new r(40);
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n n = new com.fyber.inneractive.sdk.player.exoplayer2.util.n();

    public o(x xVar) {
        this.a = xVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:173:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x03c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00a8 A[PHI: r12 r15 r17 r18
      0x00a8: PHI (r12v1 int) = (r12v0 int), (r12v0 int), (r12v0 int), (r12v4 int) binds: [B:37:0x00cb, B:39:0x00d1, B:41:0x00d7, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r15v2 int) = (r15v1 int), (r15v1 int), (r15v1 int), (r15v6 int) binds: [B:37:0x00cb, B:39:0x00d1, B:41:0x00d7, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r17v1 int) = (r17v0 int), (r17v0 int), (r17v0 int), (r17v3 int) binds: [B:37:0x00cb, B:39:0x00d1, B:41:0x00d7, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]
      0x00a8: PHI (r18v1 long) = (r18v0 long), (r18v0 long), (r18v0 long), (r18v3 long) binds: [B:37:0x00cb, B:39:0x00d1, B:41:0x00d7, B:34:0x0099] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        long j;
        int i;
        int i2;
        int i3;
        int i4;
        byte[] bArr;
        int i5;
        int i6;
        float f;
        byte[] bArr2;
        long j2;
        int i7;
        boolean z;
        boolean z2;
        while (true) {
            int i8 = nVar.c;
            int i9 = nVar.b;
            int i10 = i8 - i9;
            if (i10 <= 0) {
                return;
            }
            byte[] bArr3 = nVar.a;
            this.l += i10;
            this.c.a(i10, nVar);
            while (i9 < i8) {
                int iA = com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(bArr3, i9, i8, this.f);
                if (iA == i8) {
                    a(bArr3, i9, i8);
                    return;
                }
                int i11 = iA + 3;
                int i12 = (bArr3[i11] & 126) >> 1;
                int i13 = iA - i9;
                if (i13 > 0) {
                    a(bArr3, i9, iA);
                }
                int i14 = i8 - iA;
                long j3 = this.l - i14;
                int i15 = i13 < 0 ? -i13 : 0;
                long j4 = this.m;
                if (this.e) {
                    n nVar2 = this.d;
                    i2 = 5;
                    if (nVar2.j && nVar2.g) {
                        nVar2.m = nVar2.c;
                        nVar2.j = false;
                    } else if (nVar2.h || nVar2.g) {
                        j = j4;
                        if (nVar2.i) {
                            long j5 = nVar2.b;
                            i = i14;
                            i3 = i15;
                            nVar2.a.a(nVar2.l, nVar2.m ? 1 : 0, (int) (j5 - nVar2.k), i + ((int) (j3 - j5)), null);
                        } else {
                            i = i14;
                            i3 = i15;
                        }
                        nVar2.k = nVar2.b;
                        nVar2.l = nVar2.e;
                        nVar2.i = true;
                        nVar2.m = nVar2.c;
                        i4 = i8;
                        bArr = bArr3;
                        i5 = i11;
                        i6 = 16;
                    }
                    i4 = i8;
                    bArr = bArr3;
                    i5 = i11;
                    j = j4;
                    i = i14;
                    i6 = 16;
                    i3 = i15;
                } else {
                    j = j4;
                    i = i14;
                    i2 = 5;
                    i3 = i15;
                    this.g.a(i3);
                    this.h.a(i3);
                    this.i.a(i3);
                    r rVar = this.g;
                    if (rVar.c) {
                        r rVar2 = this.h;
                        if (rVar2.c) {
                            r rVar3 = this.i;
                            if (rVar3.c) {
                                com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar4 = this.c;
                                String str = this.b;
                                int i16 = rVar.e;
                                byte[] bArr4 = new byte[rVar2.e + i16 + rVar3.e];
                                i4 = i8;
                                bArr = bArr3;
                                System.arraycopy(rVar.d, 0, bArr4, 0, i16);
                                i5 = i11;
                                System.arraycopy(rVar2.d, 0, bArr4, rVar.e, rVar2.e);
                                System.arraycopy(rVar3.d, 0, bArr4, rVar.e + rVar2.e, rVar3.e);
                                com.fyber.inneractive.sdk.player.exoplayer2.util.o oVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.o(rVar2.d, 0, rVar2.e);
                                oVar.d(44);
                                int i17 = 3;
                                int iB = oVar.b(3);
                                oVar.f();
                                oVar.d(88);
                                oVar.d(8);
                                int i18 = 0;
                                for (int i19 = 0; i19 < iB; i19++) {
                                    if (oVar.c()) {
                                        i18 += 89;
                                    }
                                    if (oVar.c()) {
                                        i18 += 8;
                                    }
                                }
                                oVar.d(i18);
                                int i20 = 2;
                                if (iB > 0) {
                                    oVar.d((8 - iB) * 2);
                                }
                                oVar.d();
                                int iD = oVar.d();
                                if (iD == 3) {
                                    oVar.f();
                                }
                                int iD2 = oVar.d();
                                int iD3 = oVar.d();
                                if (oVar.c()) {
                                    int iD4 = oVar.d();
                                    int iD5 = oVar.d();
                                    int iD6 = oVar.d();
                                    int iD7 = oVar.d();
                                    iD2 -= (iD4 + iD5) * ((iD == 1 || iD == 2) ? 2 : 1);
                                    iD3 -= (iD6 + iD7) * (iD == 1 ? 2 : 1);
                                }
                                int i21 = iD2;
                                int i22 = iD3;
                                oVar.d();
                                oVar.d();
                                int iD8 = oVar.d();
                                for (int i23 = oVar.c() ? 0 : iB; i23 <= iB; i23++) {
                                    oVar.d();
                                    oVar.d();
                                    oVar.d();
                                }
                                oVar.d();
                                oVar.d();
                                oVar.d();
                                oVar.d();
                                oVar.d();
                                oVar.d();
                                if (oVar.c() && oVar.c()) {
                                    int i24 = 0;
                                    while (i24 < 4) {
                                        for (int i25 = 0; i25 < 6; i25 += i24 == i17 ? i17 : 1) {
                                            if (oVar.c()) {
                                                int iMin = Math.min(64, 1 << ((i24 << 1) + 4));
                                                if (i24 > 1) {
                                                    oVar.e();
                                                }
                                                for (int i26 = 0; i26 < iMin; i26++) {
                                                    oVar.e();
                                                }
                                                i17 = 3;
                                            } else {
                                                oVar.d();
                                            }
                                        }
                                        i24++;
                                        i20 = 2;
                                    }
                                }
                                oVar.d(i20);
                                if (oVar.c()) {
                                    oVar.d(8);
                                    oVar.d();
                                    oVar.d();
                                    oVar.f();
                                }
                                int iD9 = oVar.d();
                                boolean zC = false;
                                int i27 = 0;
                                int i28 = 0;
                                while (i28 < iD9) {
                                    if (i28 != 0) {
                                        zC = oVar.c();
                                    }
                                    if (zC) {
                                        oVar.f();
                                        oVar.d();
                                        for (int i29 = 0; i29 <= i27; i29++) {
                                            if (oVar.c()) {
                                                oVar.f();
                                            }
                                        }
                                        bArr2 = bArr4;
                                    } else {
                                        int iD10 = oVar.d();
                                        int iD11 = oVar.d();
                                        int i30 = iD10 + iD11;
                                        bArr2 = bArr4;
                                        for (int i31 = 0; i31 < iD10; i31++) {
                                            oVar.d();
                                            oVar.f();
                                        }
                                        for (int i32 = 0; i32 < iD11; i32++) {
                                            oVar.d();
                                            oVar.f();
                                        }
                                        i27 = i30;
                                    }
                                    i28++;
                                    bArr4 = bArr2;
                                }
                                byte[] bArr5 = bArr4;
                                if (oVar.c()) {
                                    for (int i33 = 0; i33 < oVar.d(); i33++) {
                                        oVar.d(iD8 + 5);
                                    }
                                }
                                oVar.d(2);
                                if (oVar.c() && oVar.c()) {
                                    int iB2 = oVar.b(8);
                                    if (iB2 == 255) {
                                        i6 = 16;
                                        int iB3 = oVar.b(16);
                                        int iB4 = oVar.b(16);
                                        if (iB3 != 0 && iB4 != 0) {
                                            f = iB3 / iB4;
                                        }
                                        rVar4.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, MimeTypes.VIDEO_H265, -1, i21, i22, Collections.singletonList(bArr5), -1, f, null, -1, null, null));
                                        this.e = true;
                                    } else {
                                        i6 = 16;
                                        float[] fArr = com.fyber.inneractive.sdk.player.exoplayer2.util.l.b;
                                        if (iB2 < 17) {
                                            f = fArr[iB2];
                                            rVar4.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, MimeTypes.VIDEO_H265, -1, i21, i22, Collections.singletonList(bArr5), -1, f, null, -1, null, null));
                                            this.e = true;
                                        } else {
                                            Log.w("H265Reader", "Unexpected aspect_ratio_idc value: " + iB2);
                                        }
                                    }
                                } else {
                                    i6 = 16;
                                }
                                f = 1.0f;
                                rVar4.a(com.fyber.inneractive.sdk.player.exoplayer2.o.a(str, MimeTypes.VIDEO_H265, -1, i21, i22, Collections.singletonList(bArr5), -1, f, null, -1, null, null));
                                this.e = true;
                            } else {
                                i4 = i8;
                                bArr = bArr3;
                                i5 = i11;
                                i6 = 16;
                            }
                        }
                    }
                }
                if (this.j.a(i3)) {
                    r rVar5 = this.j;
                    int iA2 = com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(rVar5.e, rVar5.d);
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.n;
                    nVar3.a = this.j.d;
                    nVar3.c = iA2;
                    nVar3.b = 0;
                    nVar3.e(i2);
                    j2 = j;
                    com.fyber.inneractive.sdk.player.exoplayer2.text.cea.a.a(j2, this.n, this.a.b);
                } else {
                    j2 = j;
                }
                if (this.k.a(i3)) {
                    r rVar6 = this.k;
                    int iA3 = com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(rVar6.e, rVar6.d);
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = this.n;
                    nVar4.a = this.k.d;
                    nVar4.c = iA3;
                    nVar4.b = 0;
                    nVar4.e(5);
                    com.fyber.inneractive.sdk.player.exoplayer2.text.cea.a.a(j2, this.n, this.a.b);
                }
                long j6 = this.m;
                if (this.e) {
                    n nVar5 = this.d;
                    nVar5.g = false;
                    nVar5.h = false;
                    nVar5.e = j6;
                    nVar5.d = 0;
                    nVar5.b = j3;
                    if (i12 >= 32) {
                        if (nVar5.j || !nVar5.i) {
                            i7 = i6;
                            z = false;
                        } else {
                            i7 = i6;
                            z = false;
                            nVar5.a.a(nVar5.l, nVar5.m ? 1 : 0, (int) (j3 - nVar5.k), i, null);
                            nVar5.i = false;
                        }
                        if (i12 <= 34) {
                            z2 = true;
                            nVar5.h = !nVar5.j;
                            nVar5.j = true;
                        }
                        boolean z3 = (i12 >= i7 || i12 > 21) ? z : z2;
                        nVar5.c = z3;
                        nVar5.f = (!z3 || i12 <= 9) ? z2 : z;
                    } else {
                        i7 = i6;
                        z = false;
                    }
                    z2 = true;
                    if (i12 >= i7) {
                        nVar5.c = z3;
                        if (z3) {
                            nVar5.f = (!z3 || i12 <= 9) ? z2 : z;
                        }
                    }
                } else {
                    this.g.b(i12);
                    this.h.b(i12);
                    this.i.b(i12);
                }
                this.j.b(i12);
                this.k.b(i12);
                i9 = i5;
                i8 = i4;
                bArr3 = bArr;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar, e0 e0Var) {
        e0Var.a();
        e0Var.b();
        this.b = e0Var.e;
        e0Var.b();
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = jVar.a(e0Var.d, 2);
        this.c = gVarA;
        this.d = new n(gVarA);
        this.a.a(jVar, e0Var);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a() {
        com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(this.f);
        r rVar = this.g;
        rVar.b = false;
        rVar.c = false;
        r rVar2 = this.h;
        rVar2.b = false;
        rVar2.c = false;
        r rVar3 = this.i;
        rVar3.b = false;
        rVar3.c = false;
        r rVar4 = this.j;
        rVar4.b = false;
        rVar4.c = false;
        r rVar5 = this.k;
        rVar5.b = false;
        rVar5.c = false;
        n nVar = this.d;
        nVar.f = false;
        nVar.g = false;
        nVar.h = false;
        nVar.i = false;
        nVar.j = false;
        this.l = 0L;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.ts.h
    public final void a(boolean z, long j) {
        this.m = j;
    }

    public final void a(byte[] bArr, int i, int i2) {
        if (this.e) {
            n nVar = this.d;
            if (nVar.f) {
                int i3 = nVar.d;
                int i4 = (i + 2) - i3;
                if (i4 < i2) {
                    nVar.g = (bArr[i4] & 128) != 0;
                    nVar.f = false;
                } else {
                    nVar.d = (i2 - i) + i3;
                }
            }
        } else {
            this.g.a(bArr, i, i2);
            this.h.a(bArr, i, i2);
            this.i.a(bArr, i, i2);
        }
        this.j.a(bArr, i, i2);
        this.k.a(bArr, i, i2);
    }
}
