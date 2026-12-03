package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import android.util.Log;
import android.util.Pair;
import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import defpackage.z24;
import defpackage.zr3;
import java.io.EOFException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedList;
import java.util.Stack;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m implements com.fyber.inneractive.sdk.player.exoplayer2.extractor.i {
    public static final int A = z.a("seig");
    public static final byte[] B = {-94, 57, 79, 82, 90, -101, 79, 20, -94, 68, 108, 66, 124, 100, -115, -12};
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.v f;
    public int l;
    public long m;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.n o;
    public long p;
    public int q;
    public l t;
    public int u;
    public int v;
    public int w;
    public boolean x;
    public com.fyber.inneractive.sdk.player.exoplayer2.extractor.j y;
    public boolean z;
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n g = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(16);
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n b = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(com.fyber.inneractive.sdk.player.exoplayer2.util.l.a);
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n c = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(5);
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n d = new com.fyber.inneractive.sdk.player.exoplayer2.util.n();
    public final com.fyber.inneractive.sdk.player.exoplayer2.util.n e = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(1);
    public final byte[] h = new byte[16];
    public final Stack i = new Stack();
    public final LinkedList j = new LinkedList();
    public final SparseArray a = new SparseArray();
    public long r = -9223372036854775807L;
    public long s = -9223372036854775807L;
    public int k = 0;
    public int n = 0;

    public m(com.fyber.inneractive.sdk.player.exoplayer2.util.v vVar) {
        this.f = vVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:214:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x05af  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0202  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(long j) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        s sVarA;
        int i;
        SparseArray sparseArray;
        int i2;
        int i3;
        int i4;
        int i5;
        int size;
        int i6;
        int i7;
        int i8;
        ArrayList arrayList;
        long j2;
        int i9;
        boolean z;
        long j3;
        int i10;
        long j4;
        int i11;
        int iB;
        int i12;
        j jVar;
        int i13;
        while (!this.i.isEmpty() && ((a) this.i.peek()).R0 == j) {
            a aVar = (a) this.i.pop();
            int i14 = aVar.a;
            int i15 = 12;
            int i16 = 8;
            int i17 = 1;
            if (i14 == c.C) {
                com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVarA = a(aVar.S0);
                a aVarB = aVar.b(c.N);
                SparseArray sparseArray2 = new SparseArray();
                int size2 = aVarB.S0.size();
                long jK = -9223372036854775807L;
                int i18 = 0;
                while (i18 < size2) {
                    b bVar = (b) aVarB.S0.get(i18);
                    int i19 = bVar.a;
                    if (i19 == c.z) {
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = bVar.R0;
                        nVar.e(i15);
                        i = i17;
                        Pair pairCreate = Pair.create(Integer.valueOf(nVar.b()), new j(nVar.m() - i17, nVar.m(), nVar.m(), nVar.b()));
                        sparseArray2.put(((Integer) pairCreate.first).intValue(), (j) pairCreate.second);
                    } else {
                        i = i17;
                        if (i19 == c.O) {
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = bVar.R0;
                            nVar2.e(8);
                            jK = ((nVar2.b() >> 24) & 255) == 0 ? nVar2.k() : nVar2.n();
                        }
                    }
                    i18++;
                    i17 = i;
                    i15 = 12;
                }
                SparseArray sparseArray3 = new SparseArray();
                int size3 = aVar.T0.size();
                for (int i20 = 0; i20 < size3; i20++) {
                    a aVar2 = (a) aVar.T0.get(i20);
                    if (aVar2.a == c.E && (sVarA = i.a(aVar2, aVar.c(c.D), jK, dVarA, false)) != null) {
                        sparseArray3.put(sVarA.a, sVarA);
                    }
                }
                int size4 = sparseArray3.size();
                if (this.a.size() == 0) {
                    for (int i21 = 0; i21 < size4; i21++) {
                        s sVar = (s) sparseArray3.valueAt(i21);
                        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = this.y.a(i21, sVar.b);
                        l lVar = new l(gVarA);
                        j jVar2 = (j) sparseArray2.get(sVar.a);
                        lVar.c = sVar;
                        jVar2.getClass();
                        lVar.d = jVar2;
                        gVarA.a(sVar.f);
                        lVar.a();
                        this.a.put(sVar.a, lVar);
                        this.r = Math.max(this.r, sVar.e);
                    }
                    this.y.b();
                } else {
                    if (this.a.size() != size4) {
                        zr3.a();
                        return;
                    }
                    for (int i22 = 0; i22 < size4; i22++) {
                        s sVar2 = (s) sparseArray3.valueAt(i22);
                        l lVar2 = (l) this.a.get(sVar2.a);
                        j jVar3 = (j) sparseArray2.get(sVar2.a);
                        lVar2.getClass();
                        lVar2.c = sVar2;
                        jVar3.getClass();
                        lVar2.d = jVar3;
                        lVar2.b.a(sVar2.f);
                        lVar2.a();
                    }
                }
            } else {
                int i23 = 1;
                if (i14 == c.L) {
                    SparseArray sparseArray4 = this.a;
                    byte[] bArr = this.h;
                    int size5 = aVar.T0.size();
                    int i24 = 0;
                    while (i24 < size5) {
                        a aVar3 = (a) aVar.T0.get(i24);
                        if (aVar3.a == c.M) {
                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = aVar3.c(c.y).R0;
                            nVar3.e(i16);
                            int iB2 = nVar3.b();
                            l lVar3 = (l) sparseArray4.get(nVar3.b());
                            if (lVar3 == null) {
                                lVar3 = null;
                            } else {
                                if ((iB2 & 1) != 0) {
                                    long jN = nVar3.n();
                                    u uVar = lVar3.a;
                                    uVar.b = jN;
                                    uVar.c = jN;
                                }
                                j jVar4 = lVar3.d;
                                lVar3.a.a = new j((iB2 & 2) != 0 ? nVar3.m() - 1 : jVar4.a, (iB2 & 8) != 0 ? nVar3.m() : jVar4.b, (iB2 & 16) != 0 ? nVar3.m() : jVar4.c, (iB2 & 32) != 0 ? nVar3.m() : jVar4.d);
                            }
                            if (lVar3 == null) {
                                sparseArray = sparseArray4;
                                i2 = size5;
                                i3 = i24;
                                i4 = i16;
                                i5 = i23;
                            } else {
                                u uVar2 = lVar3.a;
                                long jN2 = uVar2.r;
                                lVar3.a();
                                int i25 = c.x;
                                if (aVar3.c(i25) != null) {
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = aVar3.c(i25).R0;
                                    nVar4.e(i16);
                                    jN2 = ((nVar4.b() >> 24) & 255) == i23 ? nVar4.n() : nVar4.k();
                                }
                                ArrayList arrayList2 = aVar3.S0;
                                int size6 = arrayList2.size();
                                int i26 = 0;
                                int i27 = 0;
                                int i28 = 0;
                                while (i27 < size6) {
                                    SparseArray sparseArray5 = sparseArray4;
                                    b bVar2 = (b) arrayList2.get(i27);
                                    int i29 = size5;
                                    int i30 = i24;
                                    if (bVar2.a == c.A) {
                                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar5 = bVar2.R0;
                                        nVar5.e(12);
                                        int iM = nVar5.m();
                                        if (iM > 0) {
                                            i26 += iM;
                                            i28++;
                                        }
                                    }
                                    i27++;
                                    size5 = i29;
                                    sparseArray4 = sparseArray5;
                                    i24 = i30;
                                }
                                sparseArray = sparseArray4;
                                i2 = size5;
                                i3 = i24;
                                lVar3.g = 0;
                                lVar3.f = 0;
                                lVar3.e = 0;
                                u uVar3 = lVar3.a;
                                uVar3.d = i28;
                                uVar3.e = i26;
                                int[] iArr = uVar3.g;
                                if (iArr == null || iArr.length < i28) {
                                    uVar3.f = new long[i28];
                                    uVar3.g = new int[i28];
                                }
                                int[] iArr2 = uVar3.h;
                                if (iArr2 == null || iArr2.length < i26) {
                                    int i31 = (i26 * 125) / 100;
                                    uVar3.h = new int[i31];
                                    uVar3.i = new int[i31];
                                    uVar3.j = new long[i31];
                                    uVar3.k = new boolean[i31];
                                    uVar3.m = new boolean[i31];
                                }
                                int i32 = 0;
                                int i33 = 0;
                                int i34 = 0;
                                while (i32 < size6) {
                                    long jA = 0;
                                    b bVar3 = (b) arrayList2.get(i32);
                                    if (bVar3.a == c.A) {
                                        int i35 = i33 + 1;
                                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar6 = bVar3.R0;
                                        nVar6.e(8);
                                        int iB3 = nVar6.b();
                                        i8 = i32;
                                        s sVar3 = lVar3.c;
                                        u uVar4 = lVar3.a;
                                        int i36 = i33;
                                        j jVar5 = uVar4.a;
                                        int i37 = i34;
                                        uVar4.g[i36] = nVar6.m();
                                        long[] jArr = uVar4.f;
                                        j2 = jN2;
                                        long j5 = uVar4.b;
                                        jArr[i36] = j5;
                                        if ((iB3 & 1) != 0) {
                                            jArr[i36] = j5 + nVar6.b();
                                        }
                                        boolean z2 = (iB3 & 4) != 0;
                                        int iM2 = jVar5.d;
                                        if (z2) {
                                            iM2 = nVar6.m();
                                        }
                                        boolean z3 = (iB3 & 256) != 0;
                                        boolean z4 = z2;
                                        boolean z5 = (iB3 & 512) != 0;
                                        boolean z6 = (iB3 & 1024) != 0;
                                        boolean z7 = (iB3 & 2048) != 0;
                                        boolean z8 = z6;
                                        long[] jArr2 = sVar3.i;
                                        arrayList = arrayList2;
                                        if (jArr2 != null && jArr2.length == 1 && jArr2[0] == 0) {
                                            i9 = iM2;
                                            z = z3;
                                            jA = z.a(sVar3.j[0], 1000L, sVar3.c);
                                        } else {
                                            i9 = iM2;
                                            z = z3;
                                        }
                                        int[] iArr3 = uVar4.h;
                                        int[] iArr4 = uVar4.i;
                                        int i38 = i9;
                                        long[] jArr3 = uVar4.j;
                                        boolean[] zArr = uVar4.k;
                                        int i39 = i37 + uVar4.g[i36];
                                        long j6 = sVar3.c;
                                        if (i36 > 0) {
                                            j3 = j6;
                                            j4 = uVar4.r;
                                            i10 = i37;
                                        } else {
                                            j3 = j6;
                                            i10 = i37;
                                            j4 = j2;
                                        }
                                        while (i10 < i39) {
                                            int iM3 = z ? nVar6.m() : jVar5.b;
                                            int iM4 = z5 ? nVar6.m() : jVar5.c;
                                            if (i10 == 0 && z4) {
                                                i11 = i10;
                                                iB = i38;
                                            } else if (z8) {
                                                i11 = i10;
                                                iB = nVar6.b();
                                            } else {
                                                i11 = i10;
                                                iB = jVar5.d;
                                            }
                                            if (z7) {
                                                i12 = iB;
                                                jVar = jVar5;
                                                i13 = i39;
                                                iArr4[i11] = (int) ((nVar6.b() * 1000) / j3);
                                            } else {
                                                i12 = iB;
                                                jVar = jVar5;
                                                i13 = i39;
                                                iArr4[i11] = 0;
                                            }
                                            long j7 = j4;
                                            jArr3[i11] = z.a(j4, 1000L, j3) - jA;
                                            iArr3[i11] = iM4;
                                            zArr[i11] = ((i12 >> 16) & 1) == 0;
                                            j4 = j7 + iM3;
                                            i10 = i11 + 1;
                                            jVar5 = jVar;
                                            i39 = i13;
                                        }
                                        uVar4.r = j4;
                                        i33 = i35;
                                        i34 = i39;
                                    } else {
                                        i8 = i32;
                                        arrayList = arrayList2;
                                        j2 = jN2;
                                    }
                                    i32 = i8 + 1;
                                    jN2 = j2;
                                    arrayList2 = arrayList;
                                }
                                b bVarC = aVar3.c(c.d0);
                                if (bVarC != null) {
                                    t tVar = lVar3.c.h[uVar2.a.a];
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar7 = bVarC.R0;
                                    int i40 = tVar.a;
                                    nVar7.e(8);
                                    if ((nVar7.b() & 1) == 1) {
                                        nVar7.e(nVar7.b + 8);
                                    }
                                    int iJ = nVar7.j();
                                    int iM5 = nVar7.m();
                                    if (iM5 != uVar2.e) {
                                        StringBuilder sbA = com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.l.a("Length mismatch: ", iM5, ", ");
                                        sbA.append(uVar2.e);
                                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r(sbA.toString());
                                    }
                                    if (iJ == 0) {
                                        boolean[] zArr2 = uVar2.m;
                                        i7 = 0;
                                        for (int i41 = 0; i41 < iM5; i41++) {
                                            int iJ2 = nVar7.j();
                                            i7 += iJ2;
                                            zArr2[i41] = iJ2 > i40;
                                        }
                                    } else {
                                        i7 = iJ * iM5;
                                        Arrays.fill(uVar2.m, 0, iM5, iJ > i40);
                                    }
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar8 = uVar2.p;
                                    if (nVar8 == null || nVar8.c < i7) {
                                        uVar2.p = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(i7);
                                    }
                                    uVar2.o = i7;
                                    uVar2.l = true;
                                    uVar2.q = true;
                                }
                                b bVarC2 = aVar3.c(c.e0);
                                if (bVarC2 != null) {
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar9 = bVarC2.R0;
                                    nVar9.e(8);
                                    int iB4 = nVar9.b();
                                    if ((iB4 & 1) == 1) {
                                        nVar9.e(nVar9.b + 8);
                                    }
                                    int iM6 = nVar9.m();
                                    if (iM6 != 1) {
                                        z24.a(com.fyber.inneractive.sdk.player.exoplayer2.m.a("Unexpected saio entry count: ", iM6));
                                        return;
                                    }
                                    uVar2.c += ((iB4 >> 24) & 255) == 0 ? nVar9.k() : nVar9.n();
                                }
                                b bVarC3 = aVar3.c(c.i0);
                                if (bVarC3 != null) {
                                    a(bVarC3.R0, 0, uVar2);
                                }
                                b bVarC4 = aVar3.c(c.f0);
                                b bVarC5 = aVar3.c(c.g0);
                                if (bVarC4 == null || bVarC5 == null) {
                                    i5 = 1;
                                    size = aVar3.S0.size();
                                    for (i6 = 0; i6 < size; i6++) {
                                        b bVar4 = (b) aVar3.S0.get(i6);
                                        if (bVar4.a == c.h0) {
                                            com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar10 = bVar4.R0;
                                            nVar10.e(8);
                                            nVar10.a(bArr, 0, 16);
                                            if (Arrays.equals(bArr, B)) {
                                                a(nVar10, 16, uVar2);
                                            }
                                        }
                                    }
                                    i4 = 8;
                                } else {
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar11 = bVarC4.R0;
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar12 = bVarC5.R0;
                                    nVar11.e(8);
                                    int iB5 = nVar11.b();
                                    int iB6 = nVar11.b();
                                    int i42 = A;
                                    if (iB6 == i42) {
                                        i5 = 1;
                                        if (((iB5 >> 24) & 255) == 1) {
                                            nVar11.e(nVar11.b + 4);
                                        }
                                        if (nVar11.b() != 1) {
                                            z24.a("Entry count in sbgp != 1 (unsupported).");
                                            return;
                                        }
                                        nVar12.e(8);
                                        int iB7 = nVar12.b();
                                        if (nVar12.b() == i42) {
                                            int i43 = (iB7 >> 24) & 255;
                                            if (i43 == 1) {
                                                if (nVar12.k() == 0) {
                                                    z24.a("Variable length decription in sgpd found (unsupported)");
                                                    return;
                                                }
                                            } else if (i43 >= 2) {
                                                nVar12.e(nVar12.b + 4);
                                            }
                                            if (nVar12.k() != 1) {
                                                z24.a("Entry count in sgpd != 1 (unsupported).");
                                                return;
                                            }
                                            nVar12.e(nVar12.b + 2);
                                            i5 = 1;
                                            if (nVar12.j() == 1) {
                                                int iJ3 = nVar12.j();
                                                byte[] bArr2 = new byte[16];
                                                nVar12.a(bArr2, 0, 16);
                                                uVar2.l = true;
                                                uVar2.n = new t(iJ3, bArr2);
                                            }
                                        }
                                    }
                                    size = aVar3.S0.size();
                                    while (i6 < size) {
                                    }
                                    i4 = 8;
                                }
                            }
                        }
                        i24 = i3 + 1;
                        i23 = i5;
                        i16 = i4;
                        size5 = i2;
                        sparseArray4 = sparseArray;
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVarA2 = a(aVar.S0);
                    if (dVarA2 != null) {
                        int i44 = 0;
                        for (int size7 = this.a.size(); i44 < size7; size7 = size7) {
                            l lVar4 = (l) this.a.valueAt(i44);
                            com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = lVar4.b;
                            com.fyber.inneractive.sdk.player.exoplayer2.o oVar = lVar4.c.f;
                            rVar.a(new com.fyber.inneractive.sdk.player.exoplayer2.o(oVar.a, oVar.e, oVar.f, oVar.c, oVar.b, oVar.g, oVar.j, oVar.k, oVar.l, oVar.m, oVar.n, oVar.p, oVar.o, oVar.q, oVar.r, oVar.s, oVar.t, oVar.u, oVar.v, oVar.x, oVar.y, oVar.z, oVar.w, oVar.h, dVarA2, oVar.d));
                            i44++;
                        }
                    }
                } else if (!this.i.isEmpty()) {
                    ((a) this.i.peek()).T0.add(aVar);
                }
            }
        }
        this.k = 0;
        this.n = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.j jVar) {
        this.y = jVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j, long j2) {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            ((l) this.a.valueAt(i)).a();
        }
        this.j.clear();
        this.q = 0;
        this.i.clear();
        this.k = 0;
        this.n = 0;
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0081, code lost:
    
        r2 = r28.t;
        r3 = r2.a;
        r4 = r3.h;
        r9 = r2.e;
        r28.u = r4[r9];
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x008f, code lost:
    
        if (r3.l == false) goto L48;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x0091, code lost:
    
        r4 = r3.p;
        r10 = r3.a.a;
        r11 = r3.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x0099, code lost:
    
        if (r11 == null) goto L38;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x009c, code lost:
    
        r11 = r2.c.h[r10];
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00a2, code lost:
    
        r10 = r11.a;
        r3 = r3.m[r9];
        r9 = r28.e;
        r11 = r9.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:40:0x00ac, code lost:
    
        if (r3 == false) goto L42;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x00ae, code lost:
    
        r12 = 128;
     */
    /* JADX WARN: Code restructure failed: missing block: B:42:0x00b1, code lost:
    
        r12 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00b2, code lost:
    
        r11[0] = (byte) (r12 | r10);
        r9.e(0);
        r2 = r2.b;
        r2.a(1, r28.e);
        r2.a(r10, r4);
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x00c3, code lost:
    
        if (r3 != false) goto L46;
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x00c5, code lost:
    
        r10 = r10 + 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x00c7, code lost:
    
        r3 = r4.o();
        r4.e(r4.b - 2);
        r3 = (r3 * 6) + 2;
        r2.a(r3, r4);
        r10 = (r10 + 1) + r3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:47:0x00db, code lost:
    
        r28.v = r10;
        r28.u += r10;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x00e3, code lost:
    
        r28.v = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x00eb, code lost:
    
        if (r28.t.c.g != 1) goto L52;
     */
    /* JADX WARN: Code restructure failed: missing block: B:51:0x00ed, code lost:
    
        r28.u -= 8;
        r29.a(8);
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x00f5, code lost:
    
        r28.k = 4;
        r28.w = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00fc, code lost:
    
        r2 = r28.t;
        r3 = r2.a;
        r4 = r2.c;
        r9 = r2.b;
        r2 = r2.e;
        r5 = r4.k;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x0108, code lost:
    
        if (r5 == 0) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x010a, code lost:
    
        r12 = r28.c.a;
        r12[0] = 0;
        r12[1] = 0;
        r12[r30] = 0;
        r13 = r5 + 1;
        r5 = 4 - r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x011c, code lost:
    
        if (r28.v >= r28.u) goto L312;
     */
    /* JADX WARN: Code restructure failed: missing block: B:59:0x011e, code lost:
    
        r14 = r28.w;
     */
    /* JADX WARN: Code restructure failed: missing block: B:60:0x0120, code lost:
    
        if (r14 != 0) goto L313;
     */
    /* JADX WARN: Code restructure failed: missing block: B:61:0x0122, code lost:
    
        r29.b(r12, r5, r13, r7);
        r28.c.e(r7 ? 1 : 0);
        r28.w = r28.c.m() - r6;
        r28.b.e(r7 ? 1 : 0);
        r9.a(r8, r28.b);
        r9.a(r6, r28.c);
        r28.x = r7;
        r28.v += 5;
        r28.u += r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:63:0x0152, code lost:
    
        if (r28.x == false) goto L65;
     */
    /* JADX WARN: Code restructure failed: missing block: B:64:0x0154, code lost:
    
        r28.d.c(r14);
        r29.b(r28.d.a, r7 ? 1 : 0, r28.w, r7);
        r9.a(r28.w, r28.d);
        r14 = r28.w;
        r15 = r28.d;
        r18 = r8;
        r8 = com.fyber.inneractive.sdk.player.exoplayer2.util.l.a(r15.c, r15.a);
        r28.d.e(com.unity3d.services.core.device.MimeTypes.VIDEO_H265.equals(r4.f.f) ? 1 : 0);
        r28.d.d(r8);
        r22 = r6;
        com.fyber.inneractive.sdk.player.exoplayer2.text.cea.a.a((r3.j[r2] + r3.i[r2]) * 1000, r28.d, null);
     */
    /* JADX WARN: Code restructure failed: missing block: B:65:0x01a2, code lost:
    
        r22 = r6;
        r18 = r8;
        r14 = r9.a(r29, r14, r7 ? 1 : 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:66:0x01ad, code lost:
    
        r28.v += r14;
        r28.w -= r14;
        r8 = r18;
        r6 = r22;
        r7 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x01be, code lost:
    
        r19 = 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:68:0x01c3, code lost:
    
        r19 = 1000;
     */
    /* JADX WARN: Code restructure failed: missing block: B:69:0x01c7, code lost:
    
        r5 = r28.v;
        r6 = r28.u;
     */
    /* JADX WARN: Code restructure failed: missing block: B:70:0x01cb, code lost:
    
        if (r5 >= r6) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x01cd, code lost:
    
        r28.v += r9.a(r29, r6 - r5, false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:72:0x01d9, code lost:
    
        r5 = (r3.j[r2] + r3.i[r2]) * r19;
        r1 = r3.l;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x01e7, code lost:
    
        if (r1 == false) goto L75;
     */
    /* JADX WARN: Code restructure failed: missing block: B:74:0x01e9, code lost:
    
        r7 = 1073741824;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x01ec, code lost:
    
        r7 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x01ed, code lost:
    
        r12 = r7 | (r3.k[r2] ? 1 : 0);
        r2 = r3.a.a;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x01f7, code lost:
    
        if (r1 == false) goto L83;
     */
    /* JADX WARN: Code restructure failed: missing block: B:78:0x01f9, code lost:
    
        r1 = r3.n;
     */
    /* JADX WARN: Code restructure failed: missing block: B:79:0x01fb, code lost:
    
        if (r1 == null) goto L82;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x01fd, code lost:
    
        r1 = r1.b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:81:0x01ff, code lost:
    
        r15 = r1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:82:0x0201, code lost:
    
        r1 = r4.h[r2].b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:83:0x0208, code lost:
    
        r15 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:84:0x0209, code lost:
    
        r1 = r28.f;
     */
    /* JADX WARN: Code restructure failed: missing block: B:85:0x020b, code lost:
    
        if (r1 == null) goto L87;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x020d, code lost:
    
        r5 = r1.a(r5);
     */
    /* JADX WARN: Code restructure failed: missing block: B:87:0x0211, code lost:
    
        r9.a(r5, r12, r28.u, 0, r15);
     */
    /* JADX WARN: Code restructure failed: missing block: B:88:0x021e, code lost:
    
        if (r28.j.isEmpty() == false) goto L96;
     */
    /* JADX WARN: Code restructure failed: missing block: B:89:0x0220, code lost:
    
        r1 = r28.t;
        r1.e++;
        r2 = r1.f + 1;
        r1.f = r2;
        r3 = r3.g;
        r4 = r1.g;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x0234, code lost:
    
        if (r2 != r3[r4]) goto L93;
     */
    /* JADX WARN: Code restructure failed: missing block: B:91:0x0236, code lost:
    
        r1.g = r4 + 1;
        r5 = 0;
        r1.f = 0;
        r28.t = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:93:0x0242, code lost:
    
        r5 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:94:0x0244, code lost:
    
        r28.k = 3;
     */
    /* JADX WARN: Code restructure failed: missing block: B:95:0x0246, code lost:
    
        return r5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x0247, code lost:
    
        r28.q -= ((com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4.k) r28.j.removeFirst()).b;
     */
    /* JADX WARN: Code restructure failed: missing block: B:97:0x0258, code lost:
    
        throw null;
     */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, com.fyber.inneractive.sdk.player.exoplayer2.extractor.o oVar) throws InterruptedException, com.fyber.inneractive.sdk.player.exoplayer2.r, EOFException {
        char c;
        long jN;
        long jN2;
        while (true) {
            int i = this.k;
            char c2 = 2;
            int i2 = 1;
            boolean z = false;
            if (i != 0) {
                int i3 = 4;
                if (i != 1) {
                    long j = Long.MAX_VALUE;
                    if (i != 2) {
                        if (i != 3) {
                            c = 2;
                            break;
                        }
                        if (this.t != null) {
                            c = 2;
                            break;
                        }
                        SparseArray sparseArray = this.a;
                        int size = sparseArray.size();
                        int i4 = 0;
                        l lVar = null;
                        while (i4 < size) {
                            l lVar2 = (l) sparseArray.valueAt(i4);
                            char c3 = c2;
                            int i5 = lVar2.g;
                            u uVar = lVar2.a;
                            if (i5 != uVar.d) {
                                long j2 = uVar.f[i5];
                                if (j2 < j) {
                                    j = j2;
                                    lVar = lVar2;
                                }
                            }
                            i4++;
                            c2 = c3;
                        }
                        c = c2;
                        if (lVar == null) {
                            int i6 = (int) (this.p - bVar.c);
                            if (i6 >= 0) {
                                bVar.a(i6);
                                this.k = 0;
                                this.n = 0;
                            } else {
                                z24.a("Offset to end of mdat was negative.");
                                return 0;
                            }
                        } else {
                            int i7 = (int) (lVar.a.f[lVar.g] - bVar.c);
                            if (i7 < 0) {
                                Log.w("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                                i7 = 0;
                            }
                            bVar.a(i7);
                            this.t = lVar;
                        }
                    } else {
                        int size2 = this.a.size();
                        l lVar3 = null;
                        for (int i8 = 0; i8 < size2; i8++) {
                            u uVar2 = ((l) this.a.valueAt(i8)).a;
                            if (uVar2.q) {
                                long j3 = uVar2.c;
                                if (j3 < j) {
                                    lVar3 = (l) this.a.valueAt(i8);
                                    j = j3;
                                }
                            }
                        }
                        if (lVar3 == null) {
                            this.k = 3;
                        } else {
                            int i9 = (int) (j - bVar.c);
                            if (i9 >= 0) {
                                bVar.a(i9);
                                u uVar3 = lVar3.a;
                                bVar.b(uVar3.p.a, 0, uVar3.o, false);
                                uVar3.p.e(0);
                                uVar3.q = false;
                            } else {
                                z24.a("Offset to encryption data was negative.");
                                return 0;
                            }
                        }
                    }
                } else {
                    int i10 = ((int) this.m) - this.n;
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = this.o;
                    if (nVar != null) {
                        bVar.b(nVar.a, 8, i10, false);
                        int i11 = this.l;
                        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = this.o;
                        b bVar2 = new b(i11, nVar2);
                        long j4 = bVar.c;
                        if (!this.i.isEmpty()) {
                            ((a) this.i.peek()).S0.add(bVar2);
                        } else if (i11 == c.B) {
                            nVar2.e(8);
                            int iB = (nVar2.b() >> 24) & 255;
                            nVar2.e(nVar2.b + 4);
                            long jK = nVar2.k();
                            if (iB == 0) {
                                jN = nVar2.k();
                                jN2 = nVar2.k();
                            } else {
                                jN = nVar2.n();
                                jN2 = nVar2.n();
                            }
                            long j5 = jN2 + j4;
                            long j6 = jN;
                            long j7 = j5;
                            long jA = z.a(j6, 1000000L, jK);
                            nVar2.e(nVar2.b + 2);
                            int iO = nVar2.o();
                            int[] iArr = new int[iO];
                            long[] jArr = new long[iO];
                            long[] jArr2 = new long[iO];
                            long j8 = jA;
                            long[] jArr3 = new long[iO];
                            int i12 = 0;
                            while (i12 < iO) {
                                int iB2 = nVar2.b();
                                if ((iB2 & Integer.MIN_VALUE) == 0) {
                                    long jK2 = nVar2.k();
                                    iArr[i12] = iB2 & Integer.MAX_VALUE;
                                    jArr[i12] = j7;
                                    jArr2[i12] = j8;
                                    j6 += jK2;
                                    int i13 = i12;
                                    long[] jArr4 = jArr2;
                                    long j9 = j7;
                                    long[] jArr5 = jArr3;
                                    long jA2 = z.a(j6, 1000000L, jK);
                                    jArr5[i13] = jA2 - jArr4[i13];
                                    long j10 = jA;
                                    nVar2.e(nVar2.b + 4);
                                    long j11 = j9 + iArr[i13];
                                    i12 = i13 + 1;
                                    j8 = jA2;
                                    jArr2 = jArr4;
                                    jArr3 = jArr5;
                                    j7 = j11;
                                    jA = j10;
                                } else {
                                    z24.a("Unhandled indirect reference");
                                    return 0;
                                }
                            }
                            Pair pairCreate = Pair.create(Long.valueOf(jA), new com.fyber.inneractive.sdk.player.exoplayer2.extractor.a(iArr, jArr, jArr3, jArr2));
                            this.s = ((Long) pairCreate.first).longValue();
                            this.y.a((com.fyber.inneractive.sdk.player.exoplayer2.extractor.q) pairCreate.second);
                            this.z = true;
                        }
                    } else {
                        bVar.a(i10);
                    }
                    a(bVar.c);
                }
            } else {
                if (this.n == 0) {
                    if (!bVar.b(this.g.a, 0, 8, true)) {
                        return -1;
                    }
                    this.n = 8;
                    this.g.e(0);
                    this.m = this.g.k();
                    this.l = this.g.b();
                }
                if (this.m == 1) {
                    bVar.b(this.g.a, 8, 8, false);
                    this.n += 8;
                    this.m = this.g.n();
                }
                long j12 = this.m;
                long j13 = this.n;
                if (j12 >= j13) {
                    long j14 = bVar.c - j13;
                    if (this.l == c.L) {
                        int size3 = this.a.size();
                        for (int i14 = 0; i14 < size3; i14++) {
                            u uVar4 = ((l) this.a.valueAt(i14)).a;
                            uVar4.getClass();
                            uVar4.c = j14;
                            uVar4.b = j14;
                        }
                    }
                    int i15 = this.l;
                    if (i15 == c.i) {
                        this.t = null;
                        this.p = j14 + this.m;
                        if (!this.z) {
                            this.y.a(new com.fyber.inneractive.sdk.player.exoplayer2.extractor.p(this.r));
                            this.z = true;
                        }
                        this.k = 2;
                    } else if (i15 != c.C && i15 != c.E && i15 != c.F && i15 != c.G && i15 != c.H && i15 != c.L && i15 != c.M && i15 != c.N && i15 != c.Q) {
                        if (i15 == c.T || i15 == c.S || i15 == c.D || i15 == c.B || i15 == c.U || i15 == c.x || i15 == c.y || i15 == c.P || i15 == c.z || i15 == c.A || i15 == c.V || i15 == c.d0 || i15 == c.e0 || i15 == c.i0 || i15 == c.h0 || i15 == c.f0 || i15 == c.g0 || i15 == c.R || i15 == c.O || i15 == c.G0) {
                            if (this.n == 8) {
                                long j15 = this.m;
                                if (j15 <= 2147483647L) {
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = new com.fyber.inneractive.sdk.player.exoplayer2.util.n((int) j15);
                                    this.o = nVar3;
                                    System.arraycopy(this.g.a, 0, nVar3.a, 0, 8);
                                    this.k = 1;
                                } else {
                                    z24.a("Leaf atom with length > 2147483647 (unsupported).");
                                    return 0;
                                }
                            } else {
                                z24.a("Leaf atom defines extended atom size (unsupported).");
                                return 0;
                            }
                        } else if (this.m <= 2147483647L) {
                            this.o = null;
                            this.k = 1;
                        } else {
                            z24.a("Skipping atom with length > 2147483647 (unsupported).");
                            return 0;
                        }
                    } else {
                        long j16 = (bVar.c + this.m) - 8;
                        this.i.add(new a(this.l, j16));
                        if (this.m == this.n) {
                            a(j16);
                        } else {
                            this.k = 0;
                            this.n = 0;
                        }
                    }
                } else {
                    z24.a("Atom size less than header length (unsupported).");
                    return 0;
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) {
        return r.a(bVar, true);
    }

    public static void a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, int i, u uVar) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        nVar.e(i + 8);
        int iB = nVar.b();
        int i2 = c.b;
        if ((iB & 1) == 0) {
            boolean z = (iB & 2) != 0;
            int iM = nVar.m();
            if (iM == uVar.e) {
                Arrays.fill(uVar.m, 0, iM, z);
                int i3 = nVar.c - nVar.b;
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = uVar.p;
                if (nVar2 == null || nVar2.c < i3) {
                    uVar.p = new com.fyber.inneractive.sdk.player.exoplayer2.util.n(i3);
                }
                uVar.o = i3;
                uVar.l = true;
                uVar.q = true;
                nVar.a(uVar.p.a, 0, i3);
                uVar.p.e(0);
                uVar.q = false;
                return;
            }
            StringBuilder sbA = com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.l.a("Length mismatch: ", iM, ", ");
            sbA.append(uVar.e);
            throw new com.fyber.inneractive.sdk.player.exoplayer2.r(sbA.toString());
        }
        z24.a("Overriding TrackEncryptionBox parameters is unsupported.");
    }

    public static com.fyber.inneractive.sdk.player.exoplayer2.drm.d a(ArrayList arrayList) {
        int size = arrayList.size();
        ArrayList arrayList2 = null;
        for (int i = 0; i < size; i++) {
            b bVar = (b) arrayList.get(i);
            if (bVar.a == c.V) {
                if (arrayList2 == null) {
                    arrayList2 = new ArrayList();
                }
                byte[] bArr = bVar.R0.a;
                UUID uuidA = q.a(bArr);
                if (uuidA == null) {
                    Log.w("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList2.add(new com.fyber.inneractive.sdk.player.exoplayer2.drm.c(uuidA, "video/mp4", bArr));
                }
            }
        }
        if (arrayList2 == null) {
            return null;
        }
        return new com.fyber.inneractive.sdk.player.exoplayer2.drm.d(false, (com.fyber.inneractive.sdk.player.exoplayer2.drm.c[]) arrayList2.toArray(new com.fyber.inneractive.sdk.player.exoplayer2.drm.c[arrayList2.size()]));
    }
}
