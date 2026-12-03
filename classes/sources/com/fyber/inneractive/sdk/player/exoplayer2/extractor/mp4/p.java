package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import defpackage.s72;
import defpackage.z24;
import defpackage.zr3;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Stack;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.i, com.fyber.inneractive.sdk.player.exoplayer2.extractor.q {
    public static final int p = z.a("qt  ");
    public int e;
    public int f;
    public long g;
    public int h;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.n i;
    public int j;
    public int k;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j l;
    public o[] m;
    public long n;
    public boolean o;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n c = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(16);
    public final Stack d = new Stack();
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n a = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(com.fyber.inneractive.sdk.player.exoplayer2.util.l.a);
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(4);

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o oVar) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, NumberFormatException, EOFException {
        o[] oVarArr;
        boolean z;
        while (true) {
            int i = this.e;
            boolean z2 = false;
            if (i == 0) {
                if (this.h == 0) {
                    if (!bVar.b(this.c.a, 0, 8, true)) {
                        return -1;
                    }
                    this.h = 8;
                    this.c.e(0);
                    this.g = this.c.k();
                    this.f = this.c.b();
                }
                if (this.g == 1) {
                    bVar.b(this.c.a, 8, 8, false);
                    this.h += 8;
                    this.g = this.c.n();
                }
                int i2 = this.f;
                if (i2 == c.C || i2 == c.E || i2 == c.F || i2 == c.G || i2 == c.H || i2 == c.Q) {
                    long j = (bVar.c + this.g) - this.h;
                    this.d.add(new a(this.f, j));
                    if (this.g == this.h) {
                        c(j);
                    } else {
                        this.e = 0;
                        this.h = 0;
                    }
                } else if (i2 != c.S && i2 != c.D && i2 != c.T && i2 != c.U && i2 != c.m0 && i2 != c.n0 && i2 != c.o0 && i2 != c.R && i2 != c.p0 && i2 != c.q0 && i2 != c.r0 && i2 != c.s0 && i2 != c.t0 && i2 != c.P && i2 != c.b && i2 != c.A0) {
                    this.i = null;
                    this.e = 1;
                } else {
                    if (this.h != 8) {
                        zr3.a();
                        return 0;
                    }
                    long j2 = this.g;
                    if (j2 > 2147483647L) {
                        zr3.a();
                        return 0;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = new com.fyber.inneractive.sdk.player.exoplayer2.util.n((int) j2);
                    this.i = nVar;
                    System.arraycopy(this.c.a, 0, nVar.a, 0, 8);
                    this.e = 1;
                }
            } else {
                if (i != 1) {
                    if (i != 2) {
                        zr3.a();
                        return 0;
                    }
                    long j3 = Long.MAX_VALUE;
                    int i3 = -1;
                    int i4 = 0;
                    while (true) {
                        oVarArr = this.m;
                        if (i4 >= oVarArr.length) {
                            break;
                        }
                        o oVar2 = oVarArr[i4];
                        int i5 = oVar2.d;
                        v vVar = oVar2.b;
                        if (i5 != vVar.a) {
                            long j4 = vVar.b[i5];
                            if (j4 < j3) {
                                i3 = i4;
                                j3 = j4;
                            }
                        }
                        i4++;
                    }
                    if (i3 == -1) {
                        return -1;
                    }
                    o oVar3 = oVarArr[i3];
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = oVar3.c;
                    int i6 = oVar3.d;
                    v vVar2 = oVar3.b;
                    long j5 = vVar2.b[i6];
                    int i7 = vVar2.c[i6];
                    if (oVar3.a.g == 1) {
                        j5 += 8;
                        i7 -= 8;
                    }
                    long j6 = (j5 - bVar.c) + this.j;
                    if (j6 < 0 || j6 >= 262144) {
                        oVar.a = j5;
                        return 1;
                    }
                    bVar.a((int) j6);
                    int i8 = oVar3.a.k;
                    if (i8 == 0) {
                        while (true) {
                            int i9 = this.j;
                            if (i9 >= i7) {
                                break;
                            }
                            int iA = rVar.a(bVar, i7 - i9, false);
                            this.j += iA;
                            this.k -= iA;
                        }
                    } else {
                        byte[] bArr = this.b.a;
                        bArr[0] = 0;
                        bArr[1] = 0;
                        bArr[2] = 0;
                        int i10 = 4 - i8;
                        while (this.j < i7) {
                            int i11 = this.k;
                            if (i11 == 0) {
                                bVar.b(this.b.a, i10, i8, false);
                                this.b.e(0);
                                this.k = this.b.m();
                                this.a.e(0);
                                rVar.a(4, this.a);
                                this.j += 4;
                                i7 += i10;
                            } else {
                                int iA2 = rVar.a(bVar, i11, false);
                                this.j += iA2;
                                this.k -= iA2;
                            }
                        }
                    }
                    int i12 = i7;
                    v vVar3 = oVar3.b;
                    rVar.a(vVar3.e[i6], vVar3.f[i6], i12, 0, null);
                    oVar3.d++;
                    this.j = 0;
                    this.k = 0;
                    return 0;
                }
                long j7 = this.g;
                int i13 = this.h;
                long j8 = j7 - i13;
                long j9 = bVar.c + j8;
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.i;
                if (nVar2 != null) {
                    bVar.b(nVar2.a, i13, (int) j8, false);
                    if (this.f == c.b) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = this.i;
                        nVar3.e(8);
                        if (nVar3.b() == p) {
                            z = true;
                            this.o = z;
                        } else {
                            nVar3.e(nVar3.b + 4);
                            while (nVar3.c - nVar3.b > 0) {
                                if (nVar3.b() == p) {
                                    z = true;
                                    break;
                                }
                            }
                            z = false;
                            this.o = z;
                        }
                    } else if (!this.d.isEmpty()) {
                        ((a) this.d.peek()).S0.add(new b(this.f, this.i));
                    }
                } else if (j8 < 262144) {
                    bVar.a((int) j8);
                } else {
                    oVar.a = j9;
                    z2 = true;
                }
                c(j9);
                if (z2 && this.e != 2) {
                    return 1;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:150:0x027f  */
    /* JADX WARN: Removed duplicated region for block: B:197:0x03b5  */
    /* JADX WARN: Removed duplicated region for block: B:203:0x03cc  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x03d3  */
    /* JADX WARN: Removed duplicated region for block: B:256:0x04e5  */
    /* JADX WARN: Removed duplicated region for block: B:272:0x0582  */
    /* JADX WARN: Removed duplicated region for block: B:276:0x058b  */
    /* JADX WARN: Removed duplicated region for block: B:296:0x0600  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00e2  */
    /* JADX WARN: Type inference failed for: r2v112, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.j] */
    /* JADX WARN: Type inference failed for: r2v118, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o] */
    /* JADX WARN: Type inference failed for: r2v120, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o] */
    /* JADX WARN: Type inference failed for: r2v134, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o] */
    /* JADX WARN: Type inference failed for: r2v136, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.o] */
    /* JADX WARN: Type inference failed for: r2v91, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.j] */
    /* JADX WARN: Type inference failed for: r3v60, types: [com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.b] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void c(long j) throws com.fyber.inneractive.sdk.player.exoplayer2.r, NumberFormatException {
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVar;
        s sVarA;
        e hVar;
        boolean z;
        long j2;
        int iM;
        int iM2;
        int iM3;
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar;
        boolean z2;
        a aVar;
        long j3;
        ArrayList arrayList;
        long[] jArr;
        int[] iArr;
        int[] iArr2;
        long[] jArr2;
        int i;
        long j4;
        long[] jArr3;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar;
        int i2;
        v vVar;
        v vVar2;
        int i3;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar2;
        long j5;
        int[] iArr3;
        int i4;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar3;
        int i5;
        int i6;
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar4;
        ArrayList arrayList2;
        int i7;
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.b bVar2;
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.s sVar;
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.s sVarB;
        com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.s sVarA2;
        int iJ;
        while (!this.d.isEmpty() && ((a) this.d.peek()).R0 == j) {
            a aVar2 = (a) this.d.pop();
            if (aVar2.a == c.C) {
                ArrayList arrayList3 = new ArrayList();
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar5 = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.m();
                b bVarC = aVar2.c(c.A0);
                int i8 = 12;
                boolean z3 = true;
                if (bVarC != null) {
                    boolean z4 = this.o;
                    int i9 = i.a;
                    if (z4) {
                        bVar2 = null;
                        if (bVar2 != null) {
                            mVar5.a(bVar2);
                        }
                        bVar = bVar2;
                    } else {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = bVarC.R0;
                        char c = '\b';
                        nVar2.e(8);
                        while (true) {
                            int i10 = nVar2.c;
                            int i11 = nVar2.b;
                            if (i10 - i11 < 8) {
                                break;
                            }
                            int iB = nVar2.b();
                            if (nVar2.b() == c.B0) {
                                nVar2.e(i11);
                                int i12 = i11 + iB;
                                nVar2.e(nVar2.b + i8);
                                while (true) {
                                    int i13 = nVar2.b;
                                    if (i13 >= i12) {
                                        break;
                                    }
                                    int iB2 = nVar2.b();
                                    char c2 = c;
                                    if (nVar2.b() == c.C0) {
                                        nVar2.e(i13);
                                        int i14 = i13 + iB2;
                                        nVar2.e(nVar2.b + 8);
                                        ArrayList arrayList4 = new ArrayList();
                                        while (true) {
                                            int i15 = nVar2.b;
                                            if (i15 >= i14) {
                                                break;
                                            }
                                            int i16 = n.a;
                                            int iB3 = nVar2.b() + i15;
                                            int iB4 = nVar2.b();
                                            int i17 = (iB4 >> 24) & 255;
                                            if (i17 == 169 || i17 == 65533) {
                                                int i18 = 16777215 & iB4;
                                                if (i18 == n.c) {
                                                    sVarB = n.a(iB4, nVar2);
                                                } else if (i18 == n.a || i18 == n.b) {
                                                    sVarB = n.b(iB4, nVar2, "TIT2");
                                                } else if (i18 == n.h || i18 == n.i) {
                                                    sVarB = n.b(iB4, nVar2, "TCOM");
                                                } else if (i18 == n.d) {
                                                    sVarB = n.b(iB4, nVar2, "TDRC");
                                                } else if (i18 == n.e) {
                                                    sVarB = n.b(iB4, nVar2, "TPE1");
                                                } else if (i18 == n.f) {
                                                    sVarB = n.b(iB4, nVar2, "TSSE");
                                                } else if (i18 == n.g) {
                                                    sVarB = n.b(iB4, nVar2, "TALB");
                                                } else if (i18 == n.j) {
                                                    sVarB = n.b(iB4, nVar2, "USLT");
                                                } else if (i18 == n.k) {
                                                    sVarB = n.b(iB4, nVar2, "TCON");
                                                } else {
                                                    if (i18 == n.n) {
                                                        sVarB = n.b(iB4, nVar2, "TIT1");
                                                    }
                                                    Log.d("MetadataUtil", "Skipped unknown metadata entry: " + c.a(iB4));
                                                    nVar2.e(iB3);
                                                    sVar = null;
                                                }
                                                sVarA2 = sVarB;
                                            } else {
                                                try {
                                                    if (iB4 == n.m) {
                                                        nVar2.e(nVar2.b + 4);
                                                        if (nVar2.b() == c.F0) {
                                                            nVar2.e(nVar2.b + 8);
                                                            iJ = nVar2.j();
                                                        } else {
                                                            Log.w("MetadataUtil", "Failed to parse uint8 attribute value");
                                                            iJ = -1;
                                                        }
                                                        if (iJ > 0) {
                                                            String[] strArr = n.D;
                                                            String str = iJ <= strArr.length ? strArr[iJ - 1] : null;
                                                            if (str != null) {
                                                                sVarA2 = new com.fyber.inneractive.sdk.player.exoplayer2.metadata.id3.s("TCON", null, str);
                                                            } else {
                                                                Log.w("MetadataUtil", "Failed to parse standard genre code");
                                                                sVarA2 = null;
                                                            }
                                                        }
                                                    } else {
                                                        if (iB4 == n.o) {
                                                            sVarB = n.a(iB4, nVar2, "TPOS");
                                                        } else if (iB4 == n.p) {
                                                            sVarB = n.a(iB4, nVar2, "TRCK");
                                                        } else if (iB4 == n.q) {
                                                            sVarB = n.a(iB4, "TBPM", nVar2, true, false);
                                                        } else if (iB4 == n.r) {
                                                            sVarB = n.a(iB4, "TCMP", nVar2, true, true);
                                                        } else if (iB4 == n.l) {
                                                            sVarA2 = n.a(nVar2);
                                                        } else if (iB4 == n.s) {
                                                            sVarB = n.b(iB4, nVar2, "TPE2");
                                                        } else if (iB4 == n.t) {
                                                            sVarB = n.b(iB4, nVar2, "TSOT");
                                                        } else if (iB4 == n.u) {
                                                            sVarB = n.b(iB4, nVar2, "TSO2");
                                                        } else if (iB4 == n.v) {
                                                            sVarB = n.b(iB4, nVar2, "TSOA");
                                                        } else if (iB4 == n.w) {
                                                            sVarB = n.b(iB4, nVar2, "TSOP");
                                                        } else if (iB4 == n.x) {
                                                            sVarB = n.b(iB4, nVar2, "TSOC");
                                                        } else if (iB4 == n.y) {
                                                            sVarB = n.a(iB4, "ITUNESADVISORY", nVar2, false, false);
                                                        } else if (iB4 == n.z) {
                                                            sVarB = n.a(iB4, "ITUNESGAPLESS", nVar2, false, true);
                                                        } else if (iB4 == n.A) {
                                                            sVarB = n.b(iB4, nVar2, "TVSHOWSORT");
                                                        } else if (iB4 == n.B) {
                                                            sVarB = n.b(iB4, nVar2, "TVSHOW");
                                                        } else {
                                                            if (iB4 == n.C) {
                                                                sVarB = n.b(iB3, nVar2);
                                                            }
                                                            Log.d("MetadataUtil", "Skipped unknown metadata entry: " + c.a(iB4));
                                                            nVar2.e(iB3);
                                                            sVar = null;
                                                        }
                                                        sVarA2 = sVarB;
                                                    }
                                                } finally {
                                                    nVar2.e(iB3);
                                                }
                                            }
                                            if (sVar != null) {
                                                arrayList4.add(sVar);
                                            }
                                        }
                                        if (arrayList4.isEmpty()) {
                                            break;
                                        } else {
                                            bVar2 = new com.fyber.inneractive.sdk.player.exoplayer2.metadata.b(arrayList4);
                                        }
                                    } else {
                                        nVar2.e(nVar2.b + (iB2 - 8));
                                        c = c2;
                                    }
                                }
                            } else {
                                nVar2.e(nVar2.b + (iB - 8));
                                i8 = 12;
                            }
                        }
                        bVar2 = null;
                        if (bVar2 != null) {
                        }
                        bVar = bVar2;
                    }
                } else {
                    bVar = null;
                }
                long j6 = -9223372036854775807L;
                long j7 = Long.MAX_VALUE;
                int i19 = 0;
                while (i19 < aVar2.T0.size()) {
                    a aVar3 = (a) aVar2.T0.get(i19);
                    if (aVar3.a == c.E && (sVarA = i.a(aVar3, aVar2.c(c.D), -9223372036854775807L, (com.fyber.inneractive.sdk.player.exoplayer2.drm.d) null, this.o)) != null) {
                        a aVarB = aVar3.b(c.F).b(c.G).b(c.H);
                        b bVarC2 = aVarB.c(c.q0);
                        if (bVarC2 != null) {
                            hVar = new g(bVarC2);
                        } else {
                            b bVarC3 = aVarB.c(c.r0);
                            if (bVarC3 == null) {
                                z24.a("Track has no sample table size information");
                                return;
                            }
                            hVar = new h(bVarC3);
                        }
                        int iA = hVar.a();
                        if (iA == 0) {
                            aVar = aVar2;
                            j3 = j6;
                            arrayList = arrayList3;
                            mVar = mVar5;
                            i2 = i19;
                            j2 = j7;
                            vVar2 = new v(new long[0], new int[0], 0, new long[0], new int[0]);
                        } else {
                            b bVarC4 = aVarB.c(c.s0);
                            if (bVarC4 == null) {
                                bVarC4 = aVarB.c(c.t0);
                                z = z3;
                            } else {
                                z = false;
                            }
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = bVarC4.R0;
                            boolean z5 = z3;
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = aVarB.c(c.p0).R0;
                            j2 = j7;
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar5 = aVarB.c(c.m0).R0;
                            b bVarC5 = aVarB.c(c.n0);
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar6 = bVarC5 != null ? bVarC5.R0 : null;
                            e eVar = hVar;
                            b bVarC6 = aVarB.c(c.o0);
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar7 = bVarC6 != null ? bVarC6.R0 : null;
                            d dVar = new d(nVar4, nVar3, z);
                            nVar5.e(12);
                            int iM4 = nVar5.m() - 1;
                            int iM5 = nVar5.m();
                            int iM6 = nVar5.m();
                            if (nVar7 != null) {
                                nVar7.e(12);
                                iM = nVar7.m();
                            } else {
                                iM = 0;
                            }
                            if (nVar6 != null) {
                                nVar6.e(12);
                                iM2 = nVar6.m();
                                if (iM2 > 0) {
                                    iM3 = nVar6.m() - 1;
                                    if (eVar.c()) {
                                        nVar = nVar7;
                                    } else {
                                        nVar = nVar7;
                                        if ("audio/raw".equals(sVarA.f.f) && iM4 == 0 && iM == 0 && iM2 == 0) {
                                            z2 = z5 ? 1 : 0;
                                        }
                                        if (z2) {
                                            aVar = aVar2;
                                            j3 = j6;
                                            arrayList = arrayList3;
                                            int i20 = dVar.a;
                                            long[] jArr4 = new long[i20];
                                            int[] iArr4 = new int[i20];
                                            while (dVar.a()) {
                                                int i21 = dVar.b;
                                                jArr4[i21] = dVar.d;
                                                iArr4[i21] = dVar.c;
                                            }
                                            int iB5 = eVar.b();
                                            long j8 = iM6;
                                            int i22 = 8192 / iB5;
                                            int i23 = 0;
                                            for (int i24 = 0; i24 < i20; i24++) {
                                                int i25 = iArr4[i24];
                                                int i26 = z.a;
                                                i23 += ((i25 + i22) - 1) / i22;
                                            }
                                            long[] jArr5 = new long[i23];
                                            int[] iArr5 = new int[i23];
                                            long[] jArr6 = new long[i23];
                                            int[] iArr6 = new int[i23];
                                            int i27 = 0;
                                            int i28 = 0;
                                            int i29 = 0;
                                            int i30 = 0;
                                            while (i27 < i20) {
                                                int i31 = iArr4[i27];
                                                long j9 = jArr4[i27];
                                                int[] iArr7 = iArr4;
                                                int i32 = i31;
                                                int i33 = i20;
                                                int i34 = i28;
                                                int i35 = i27;
                                                int i36 = i30;
                                                while (i32 > 0) {
                                                    int iMin = Math.min(i22, i32);
                                                    jArr5[i29] = j9;
                                                    int i37 = i32;
                                                    int i38 = iB5 * iMin;
                                                    iArr5[i29] = i38;
                                                    int iMax = Math.max(i36, i38);
                                                    jArr6[i29] = i34 * j8;
                                                    iArr6[i29] = z5 ? 1 : 0;
                                                    j9 += iArr5[i29];
                                                    i34 += iMin;
                                                    i32 = i37 - iMin;
                                                    i29++;
                                                    i36 = iMax;
                                                }
                                                int i39 = i35 + 1;
                                                i28 = i34;
                                                i30 = i36;
                                                i27 = i39;
                                                iArr4 = iArr7;
                                                i20 = i33;
                                            }
                                            jArr = jArr5;
                                            iArr = iArr6;
                                            iArr2 = iArr5;
                                            jArr2 = jArr6;
                                            i = i30;
                                            j4 = 0;
                                        } else {
                                            long[] jArr7 = new long[iA];
                                            int[] iArr8 = new int[iA];
                                            long[] jArr8 = new long[iA];
                                            int[] iArr9 = new int[iA];
                                            int iM7 = iM5;
                                            int iM8 = iM6;
                                            int i40 = iM4;
                                            aVar = aVar2;
                                            arrayList = arrayList3;
                                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar8 = nVar6;
                                            int i41 = iM;
                                            int i42 = iM2;
                                            int iM9 = iM3;
                                            long j10 = 0;
                                            j4 = 0;
                                            int i43 = 0;
                                            int iM10 = 0;
                                            int iB6 = 0;
                                            int i44 = 0;
                                            int i45 = 0;
                                            while (i44 < iA) {
                                                while (i45 == 0) {
                                                    if (!dVar.a()) {
                                                        zr3.a();
                                                        return;
                                                    }
                                                    long j11 = j6;
                                                    long j12 = dVar.d;
                                                    i45 = dVar.c;
                                                    j10 = j12;
                                                    j6 = j11;
                                                }
                                                long j13 = j6;
                                                if (nVar != null) {
                                                    while (iM10 == 0 && i41 > 0) {
                                                        iM10 = nVar.m();
                                                        iB6 = nVar.b();
                                                        i41--;
                                                    }
                                                    iM10--;
                                                }
                                                int i46 = iB6;
                                                jArr7[i44] = j10;
                                                int iB7 = eVar.b();
                                                iArr8[i44] = iB7;
                                                int i47 = iB7 > i43 ? iB7 : i43;
                                                int i48 = i45;
                                                jArr8[i44] = j4 + i46;
                                                iArr9[i44] = nVar8 == null ? z5 ? 1 : 0 : (char) 0;
                                                if (i44 == iM9) {
                                                    iArr9[i44] = z5 ? 1 : 0;
                                                    i42--;
                                                    if (i42 > 0) {
                                                        iM9 = nVar8.m() - 1;
                                                    }
                                                }
                                                j4 += iM8;
                                                iM7--;
                                                if (iM7 == 0 && i40 > 0) {
                                                    iM7 = nVar5.m();
                                                    i40--;
                                                    iM8 = nVar5.m();
                                                }
                                                j10 += iArr8[i44];
                                                i45 = i48 - 1;
                                                i44++;
                                                i43 = i47;
                                                iB6 = i46;
                                                j6 = j13;
                                            }
                                            j3 = j6;
                                            if (iM10 != 0) {
                                                s72.a();
                                                return;
                                            }
                                            while (i41 > 0) {
                                                if (nVar.m() != 0) {
                                                    s72.a();
                                                    return;
                                                } else {
                                                    nVar.b();
                                                    i41--;
                                                }
                                            }
                                            if (i42 != 0 || iM7 != 0 || i45 != 0 || i40 != 0) {
                                                Log.w("AtomParsers", "Inconsistent stbl box for track " + sVarA.a + ": remainingSynchronizationSamples " + i42 + ", remainingSamplesAtTimestampDelta " + iM7 + ", remainingSamplesInChunk " + i45 + ", remainingTimestampDeltaChanges " + i40);
                                            }
                                            i = i43;
                                            iArr = iArr9;
                                            iArr2 = iArr8;
                                            jArr2 = jArr8;
                                            jArr = jArr7;
                                        }
                                        jArr3 = sVarA.i;
                                        if (jArr3 == null || !(mVar5.a == -1 || mVar5.b == -1)) {
                                            mVar = mVar5;
                                            i2 = i19;
                                            long[] jArr9 = jArr2;
                                            long[] jArr10 = jArr;
                                            int[] iArr10 = iArr2;
                                            int[] iArr11 = iArr;
                                            z.a(jArr9, sVarA.c);
                                            vVar = new v(jArr10, iArr10, i, jArr9, iArr11);
                                        } else {
                                            if (jArr3.length == z5 && sVarA.b == z5 && jArr2.length >= 2) {
                                                long j14 = sVarA.j[0];
                                                long jA = z.a(jArr3[0], sVarA.c, sVarA.d) + j14;
                                                long j15 = jArr2[0];
                                                if (j15 <= j14 && j14 < jArr2[1] && jArr2[jArr2.length - 1] < jA && jA <= j4) {
                                                    long j16 = j4 - jA;
                                                    long jA2 = z.a(j14 - j15, sVarA.f.s, sVarA.c);
                                                    long jA3 = z.a(j16, sVarA.f.s, sVarA.c);
                                                    if ((jA2 != 0 || jA3 != 0) && jA2 <= 2147483647L && jA3 <= 2147483647L) {
                                                        mVar5.a = (int) jA2;
                                                        mVar5.b = (int) jA3;
                                                        z.a(jArr2, sVarA.c);
                                                        vVar = new v(jArr, iArr2, i, jArr2, iArr);
                                                    }
                                                    mVar = mVar5;
                                                    i2 = i19;
                                                }
                                            } else {
                                                long[] jArr11 = jArr2;
                                                long[] jArr12 = sVarA.i;
                                                if (jArr12.length == 1) {
                                                    char c3 = 0;
                                                    if (jArr12[0] == 0) {
                                                        int i49 = 0;
                                                        while (i49 < jArr11.length) {
                                                            jArr11[i49] = z.a(jArr11[i49] - sVarA.j[c3], 1000000L, sVarA.c);
                                                            i49++;
                                                            c3 = 0;
                                                        }
                                                        vVar = new v(jArr, iArr2, i, jArr11, iArr);
                                                        mVar = mVar5;
                                                        i2 = i19;
                                                    }
                                                }
                                                long[] jArr13 = jArr;
                                                int[] iArr12 = iArr2;
                                                int[] iArr13 = iArr;
                                                boolean z6 = sVarA.b == 1;
                                                int i50 = 0;
                                                int i51 = 0;
                                                int i52 = 0;
                                                boolean z7 = false;
                                                while (true) {
                                                    long[] jArr14 = sVarA.i;
                                                    if (i50 >= jArr14.length) {
                                                        break;
                                                    }
                                                    boolean z8 = z7;
                                                    long j17 = sVarA.j[i50];
                                                    if (j17 != -1) {
                                                        mVar3 = mVar5;
                                                        i5 = i19;
                                                        long jA4 = z.a(jArr14[i50], sVarA.c, sVarA.d);
                                                        i4 = i50;
                                                        int iA2 = z.a(jArr11, j17, true, true);
                                                        int iA3 = z.a(jArr11, j17 + jA4, z6, false);
                                                        int i53 = (iA3 - iA2) + i51;
                                                        z7 = z8 | (i52 != iA2);
                                                        i52 = iA3;
                                                        i51 = i53;
                                                    } else {
                                                        i4 = i50;
                                                        mVar3 = mVar5;
                                                        i5 = i19;
                                                        z7 = z8;
                                                    }
                                                    i50 = i4 + 1;
                                                    mVar5 = mVar3;
                                                    i19 = i5;
                                                }
                                                com.fyber.inneractive.sdk.player.exoplayer2.extractor.m mVar6 = mVar5;
                                                i2 = i19;
                                                boolean z9 = z7 | (i51 != iA);
                                                long[] jArr15 = z9 ? new long[i51] : jArr13;
                                                int[] iArr14 = z9 ? new int[i51] : iArr12;
                                                if (z9) {
                                                    i = 0;
                                                }
                                                int[] iArr15 = z9 ? new int[i51] : iArr13;
                                                long[] jArr16 = new long[i51];
                                                long j18 = 0;
                                                int i54 = i;
                                                int i55 = 0;
                                                int i56 = 0;
                                                while (true) {
                                                    long[] jArr17 = sVarA.i;
                                                    boolean z10 = z9;
                                                    if (i55 >= jArr17.length) {
                                                        break;
                                                    }
                                                    int[] iArr16 = iArr13;
                                                    long j19 = sVarA.j[i55];
                                                    long j20 = jArr17[i55];
                                                    long[] jArr18 = jArr16;
                                                    if (j19 != -1) {
                                                        j5 = j20;
                                                        long jA5 = z.a(j20, sVarA.c, sVarA.d) + j19;
                                                        i3 = i55;
                                                        mVar2 = mVar6;
                                                        int iA4 = z.a(jArr11, j19, true, true);
                                                        int iA5 = z.a(jArr11, jA5, z6, false);
                                                        if (z10) {
                                                            int i57 = iA5 - iA4;
                                                            System.arraycopy(jArr13, iA4, jArr15, i56, i57);
                                                            System.arraycopy(iArr12, iA4, iArr14, i56, i57);
                                                            iArr3 = iArr16;
                                                            System.arraycopy(iArr3, iA4, iArr15, i56, i57);
                                                        } else {
                                                            iArr3 = iArr16;
                                                        }
                                                        int i58 = i54;
                                                        while (iA4 < iA5) {
                                                            boolean z11 = z6;
                                                            int i59 = iA5;
                                                            jArr18[i56] = z.a(j18, 1000000L, sVarA.d) + z.a(jArr11[iA4] - j19, 1000000L, sVarA.c);
                                                            if (z10 && iArr14[i56] > i58) {
                                                                i58 = iArr12[iA4];
                                                            }
                                                            i56++;
                                                            iA4++;
                                                            z6 = z11;
                                                            iA5 = i59;
                                                        }
                                                        i54 = i58;
                                                    } else {
                                                        i3 = i55;
                                                        mVar2 = mVar6;
                                                        j5 = j20;
                                                        iArr3 = iArr16;
                                                    }
                                                    j18 += j5;
                                                    iArr13 = iArr3;
                                                    z9 = z10;
                                                    jArr16 = jArr18;
                                                    mVar6 = mVar2;
                                                    i55 = i3 + 1;
                                                    z6 = z6;
                                                }
                                                long[] jArr19 = jArr16;
                                                mVar = mVar6;
                                                boolean z12 = false;
                                                for (int i60 = 0; i60 < iArr15.length && !z12; i60++) {
                                                    z12 |= (iArr15[i60] & 1) != 0;
                                                }
                                                if (!z12) {
                                                    z24.a("The edited sample sequence does not contain a sync sample.");
                                                    return;
                                                }
                                                vVar2 = new v(jArr15, iArr14, i54, jArr19, iArr15);
                                            }
                                            i19 = i6 + 1;
                                            arrayList3 = arrayList2;
                                            mVar5 = mVar4;
                                            aVar2 = aVar;
                                            z3 = true;
                                        }
                                        vVar2 = vVar;
                                    }
                                    z2 = false;
                                    if (z2) {
                                    }
                                    jArr3 = sVarA.i;
                                    if (jArr3 == null) {
                                        mVar = mVar5;
                                        i2 = i19;
                                        long[] jArr92 = jArr2;
                                        long[] jArr102 = jArr;
                                        int[] iArr102 = iArr2;
                                        int[] iArr112 = iArr;
                                        z.a(jArr92, sVarA.c);
                                        vVar = new v(jArr102, iArr102, i, jArr92, iArr112);
                                        vVar2 = vVar;
                                    }
                                    i19 = i6 + 1;
                                    arrayList3 = arrayList2;
                                    mVar5 = mVar4;
                                    aVar2 = aVar;
                                    z3 = true;
                                } else {
                                    nVar6 = null;
                                }
                            } else {
                                iM2 = 0;
                            }
                            iM3 = -1;
                            if (eVar.c()) {
                            }
                            z2 = false;
                            if (z2) {
                            }
                            jArr3 = sVarA.i;
                            if (jArr3 == null) {
                            }
                            i19 = i6 + 1;
                            arrayList3 = arrayList2;
                            mVar5 = mVar4;
                            aVar2 = aVar;
                            z3 = true;
                        }
                        if (vVar2.a != 0) {
                            int i61 = i2;
                            com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = this.l.a(i61, sVarA.b);
                            o oVar = new o(sVarA, vVar2, gVarA);
                            int i62 = vVar2.d + 30;
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVar2 = sVarA.f;
                            String str2 = oVar2.a;
                            String str3 = oVar2.e;
                            String str4 = oVar2.f;
                            String str5 = oVar2.c;
                            int i63 = oVar2.b;
                            int i64 = oVar2.j;
                            int i65 = oVar2.k;
                            float f = oVar2.l;
                            int i66 = oVar2.m;
                            i6 = i61;
                            float f2 = oVar2.n;
                            byte[] bArr = oVar2.p;
                            int i67 = oVar2.o;
                            com.fyber.inneractive.sdk.player.exoplayer2.video.c cVar = oVar2.q;
                            int i68 = oVar2.r;
                            int i69 = oVar2.s;
                            int i70 = oVar2.t;
                            int i71 = oVar2.u;
                            int i72 = oVar2.v;
                            int i73 = oVar2.x;
                            String str6 = oVar2.y;
                            int i74 = oVar2.z;
                            long j21 = oVar2.w;
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.o(str2, str3, str4, str5, i63, i62, i64, i65, f, i66, f2, bArr, i67, cVar, i68, i69, i70, i71, i72, i73, str6, i74, j21, oVar2.h, oVar2.i, oVar2.d);
                            mVar4 = mVar;
                            if (sVarA.b == 1) {
                                int i75 = mVar4.a;
                                if (i75 != -1 && (i7 = mVar4.b) != -1) {
                                    oVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.o(str2, str3, str4, str5, i63, i62, i64, i65, f, i66, f2, bArr, i67, cVar, i68, i69, i70, i75, i7, i73, str6, i74, j21, oVar3.h, oVar3.i, oVar3.d);
                                }
                                if (bVar != null) {
                                    oVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.o(oVar3.a, oVar3.e, oVar3.f, oVar3.c, oVar3.b, oVar3.g, oVar3.j, oVar3.k, oVar3.l, oVar3.m, oVar3.n, oVar3.p, oVar3.o, oVar3.q, oVar3.r, oVar3.s, oVar3.t, oVar3.u, oVar3.v, oVar3.x, oVar3.y, oVar3.z, oVar3.w, oVar3.h, oVar3.i, bVar);
                                }
                            }
                            gVarA.a(oVar3);
                            long jMax = Math.max(j3, sVarA.e);
                            arrayList2 = arrayList;
                            arrayList2.add(oVar);
                            long j22 = vVar2.b[0];
                            j6 = jMax;
                            j7 = j22 < j2 ? j22 : j2;
                        }
                        i19 = i6 + 1;
                        arrayList3 = arrayList2;
                        mVar5 = mVar4;
                        aVar2 = aVar;
                        z3 = true;
                    } else {
                        aVar = aVar2;
                        j3 = j6;
                        arrayList = arrayList3;
                        mVar = mVar5;
                        i2 = i19;
                        j2 = j7;
                    }
                    mVar4 = mVar;
                    j7 = j2;
                    arrayList2 = arrayList;
                    j6 = j3;
                    i6 = i2;
                    i19 = i6 + 1;
                    arrayList3 = arrayList2;
                    mVar5 = mVar4;
                    aVar2 = aVar;
                    z3 = true;
                }
                ArrayList arrayList5 = arrayList3;
                this.n = j6;
                this.m = (o[]) arrayList5.toArray(new o[arrayList5.size()]);
                this.l.b();
                this.l.a(this);
                this.d.clear();
                this.e = 2;
            } else if (!this.d.isEmpty()) {
                ((a) this.d.peek()).T0.add(aVar2);
            }
        }
        if (this.e != 2) {
            this.e = 0;
            this.h = 0;
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        return r.a(bVar, false);
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar) {
        this.l = jVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j, long j2) {
        int i;
        this.d.clear();
        this.h = 0;
        this.j = 0;
        this.k = 0;
        if (j == 0) {
            this.e = 0;
            this.h = 0;
            return;
        }
        o[] oVarArr = this.m;
        if (oVarArr != null) {
            for (o oVar : oVarArr) {
                v vVar = oVar.b;
                int iA = z.a(vVar.e, j2, false);
                while (true) {
                    i = -1;
                    if (iA < 0) {
                        iA = -1;
                        break;
                    } else if ((vVar.f[iA] & 1) != 0) {
                        break;
                    } else {
                        iA--;
                    }
                }
                if (iA != -1) {
                    i = iA;
                    break;
                    break;
                }
                iA = z.a(vVar.e, j2, true, false);
                while (iA < vVar.e.length) {
                    if ((vVar.f[iA] & 1) != 0) {
                        i = iA;
                        break;
                    }
                    iA++;
                }
                oVar.d = i;
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final boolean a() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long a(long j) {
        int i;
        long j2 = Long.MAX_VALUE;
        for (o oVar : this.m) {
            v vVar = oVar.b;
            int iA = z.a(vVar.e, j, false);
            while (true) {
                i = -1;
                if (iA < 0) {
                    iA = -1;
                    break;
                }
                if ((vVar.f[iA] & 1) != 0) {
                    break;
                }
                iA--;
            }
            if (iA != -1) {
                i = iA;
                break;
            }
            iA = z.a(vVar.e, j, true, false);
            while (iA < vVar.e.length) {
                if ((vVar.f[iA] & 1) != 0) {
                    i = iA;
                    break;
                }
                iA++;
            }
            long j3 = vVar.b[i];
            if (j3 < j2) {
                j2 = j3;
            }
        }
        return j2;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.q
    public final long c() {
        return this.n;
    }
}
