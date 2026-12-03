package com.fyber.inneractive.sdk.player.exoplayer2.trackselection;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.source.y;
import com.fyber.inneractive.sdk.player.exoplayer2.source.z;
import com.fyber.inneractive.sdk.player.exoplayer2.t;
import defpackage.t54;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class g extends i {
    public final SparseArray a = new SparseArray();
    public final SparseBooleanArray b = new SparseBooleanArray();

    /* JADX WARN: Removed duplicated region for block: B:103:0x01de A[PHI: r30
      0x01de: PHI (r30v7 int) = (r30v5 int), (r30v9 int) binds: [B:102:0x01dc, B:95:0x01cc] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e2 A[PHI: r30
      0x01e2: PHI (r30v6 int) = (r30v5 int), (r30v9 int) binds: [B:104:0x01e0, B:97:0x01cf] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:114:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x01f7  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a6  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b4  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x01bd  */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.trackselection.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final j a(com.fyber.inneractive.sdk.player.exoplayer2.a[] aVarArr, z zVar) throws com.fyber.inneractive.sdk.player.exoplayer2.d {
        boolean z;
        int i;
        boolean z2;
        int i2;
        int[][] iArr;
        int i3;
        boolean z3;
        c cVar;
        int[][][] iArr2;
        int i4;
        int i5;
        y yVar;
        ArrayList arrayList;
        int i6;
        boolean zA;
        boolean z4;
        int i7;
        int i8;
        int i9;
        boolean z5;
        int[] iArr3;
        boolean z6 = true;
        int[] iArr4 = new int[aVarArr.length + 1];
        int length = aVarArr.length + 1;
        y[][] yVarArr = new y[length][];
        int[][][] iArr5 = new int[aVarArr.length + 1][][];
        for (int i10 = 0; i10 < length; i10++) {
            int i11 = zVar.a;
            yVarArr[i10] = new y[i11];
            iArr5[i10] = new int[i11][];
        }
        int length2 = aVarArr.length;
        int[] iArr6 = new int[length2];
        for (int i12 = 0; i12 < length2; i12++) {
            aVarArr[i12].getClass();
            iArr6[i12] = 4;
        }
        int i13 = 0;
        while (i13 < zVar.a) {
            y yVar2 = zVar.b[i13];
            int length3 = aVarArr.length;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (i14 >= aVarArr.length) {
                    z5 = z6;
                    break;
                }
                com.fyber.inneractive.sdk.player.exoplayer2.a aVar = aVarArr[i14];
                int i16 = 0;
                while (i16 < yVar2.a) {
                    o oVar = yVar2.b[i16];
                    z5 = z6;
                    com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c cVar2 = (com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c) aVar;
                    cVar2.getClass();
                    try {
                        int iB = cVar2.b(cVar2.h, oVar) & 3;
                        if (iB > i15) {
                            if (iB == 3) {
                                length3 = i14;
                                break;
                            }
                            i15 = iB;
                            length3 = i14;
                        }
                        i16++;
                        z6 = z5;
                    } catch (com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.f e) {
                        throw new com.fyber.inneractive.sdk.player.exoplayer2.d(e);
                    }
                }
                i14++;
            }
            if (length3 == aVarArr.length) {
                iArr3 = new int[yVar2.a];
            } else {
                com.fyber.inneractive.sdk.player.exoplayer2.a aVar2 = aVarArr[length3];
                int[] iArr7 = new int[yVar2.a];
                for (int i17 = 0; i17 < yVar2.a; i17++) {
                    o oVar2 = yVar2.b[i17];
                    com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c cVar3 = (com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.c) aVar2;
                    cVar3.getClass();
                    try {
                        iArr7[i17] = cVar3.b(cVar3.h, oVar2);
                    } catch (com.fyber.inneractive.sdk.player.exoplayer2.mediacodec.f e2) {
                        throw new com.fyber.inneractive.sdk.player.exoplayer2.d(e2);
                    }
                }
                iArr3 = iArr7;
            }
            int i18 = iArr4[length3];
            yVarArr[length3][i18] = yVar2;
            iArr5[length3][i18] = iArr3;
            iArr4[length3] = i18 + 1;
            i13++;
            z6 = z5;
        }
        boolean z7 = z6;
        z[] zVarArr = new z[aVarArr.length];
        int[] iArr8 = new int[aVarArr.length];
        for (int i19 = 0; i19 < aVarArr.length; i19++) {
            int i20 = iArr4[i19];
            zVarArr[i19] = new z((y[]) Arrays.copyOf(yVarArr[i19], i20));
            iArr5[i19] = (int[][]) Arrays.copyOf(iArr5[i19], i20);
            iArr8[i19] = aVarArr[i19].a;
        }
        new z((y[]) Arrays.copyOf(yVarArr[aVarArr.length], iArr4[aVarArr.length]));
        int length4 = aVarArr.length;
        b[] bVarArr = new b[length4];
        c cVar4 = (c) ((d) this).c.get();
        int i21 = 0;
        boolean z8 = false;
        while (i21 < length4) {
            if (2 == aVarArr[i21].a) {
                if (z8) {
                    cVar = cVar4;
                    iArr2 = iArr5;
                    i4 = i21;
                } else {
                    z zVar2 = zVarArr[i21];
                    int[][] iArr9 = iArr5[i21];
                    cVar4.getClass();
                    y yVar3 = null;
                    int i22 = 0;
                    int i23 = 0;
                    int i24 = 0;
                    int i25 = -1;
                    int i26 = -1;
                    while (i22 < zVar2.a) {
                        y yVar4 = zVar2.b[i22];
                        c cVar5 = cVar4;
                        ArrayList arrayList2 = new ArrayList(yVar4.a);
                        int[][][] iArr10 = iArr5;
                        for (int i27 = 0; i27 < yVar4.a; i27++) {
                            arrayList2.add(Integer.valueOf(i27));
                        }
                        int[] iArr11 = iArr9[i22];
                        int i28 = i24;
                        int i29 = i25;
                        int i30 = i21;
                        int iB2 = i29;
                        int i31 = i26;
                        z zVar3 = zVar2;
                        int i32 = i31;
                        y yVar5 = yVar3;
                        int i33 = 0;
                        while (i33 < yVar4.a) {
                            int i34 = i33;
                            if (d.a(iArr11[i33], z7)) {
                                o oVar3 = yVar4.b[i34];
                                if (arrayList2.contains(Integer.valueOf(i34))) {
                                    int i35 = oVar3.j;
                                    yVar = yVar4;
                                    arrayList = arrayList2;
                                    boolean z9 = (i35 == -1 || i35 <= Integer.MAX_VALUE) && ((i8 = oVar3.k) == -1 || i8 <= Integer.MAX_VALUE) && ((i9 = oVar3.b) == -1 || i9 <= Integer.MAX_VALUE);
                                    i6 = !z9 ? 2 : 1;
                                    boolean z10 = z9;
                                    zA = d.a(iArr11[i34], false);
                                    if (zA) {
                                        i6 += 1000;
                                    }
                                    z4 = i6 <= i28;
                                    if (i6 != i28) {
                                        if (oVar3.b() != iB2) {
                                            int iB3 = oVar3.b();
                                            i5 = i28;
                                            i7 = -1;
                                            if (iB3 != -1) {
                                                i7 = iB2 == -1 ? 1 : iB3 - iB2;
                                            } else if (iB2 == -1) {
                                                i7 = 0;
                                            }
                                            z4 = zA || !z10 ? i7 < 0 : i7 > 0;
                                        } else {
                                            i5 = i28;
                                            i7 = -1;
                                            int i36 = oVar3.b;
                                            if (i36 == -1) {
                                                if (i32 == -1) {
                                                }
                                            } else if (i32 != -1) {
                                                i7 = i36 - i32;
                                            }
                                            if (zA) {
                                            }
                                        }
                                        i33 = i34 + 1;
                                        yVar4 = yVar;
                                        arrayList2 = arrayList;
                                        z7 = true;
                                    } else {
                                        i5 = i28;
                                    }
                                    if (!z4) {
                                        i32 = oVar3.b;
                                        iB2 = oVar3.b();
                                        i28 = i6;
                                        i23 = i34;
                                        yVar5 = yVar;
                                    }
                                    i33 = i34 + 1;
                                    yVar4 = yVar;
                                    arrayList2 = arrayList;
                                    z7 = true;
                                } else {
                                    yVar = yVar4;
                                    arrayList = arrayList2;
                                }
                                if (!z9) {
                                }
                                boolean z102 = z9;
                                zA = d.a(iArr11[i34], false);
                                if (zA) {
                                }
                                if (i6 <= i28) {
                                }
                                if (i6 != i28) {
                                }
                                if (!z4) {
                                }
                                i33 = i34 + 1;
                                yVar4 = yVar;
                                arrayList2 = arrayList;
                                z7 = true;
                            } else {
                                i5 = i28;
                                yVar = yVar4;
                                arrayList = arrayList2;
                            }
                            i28 = i5;
                            i33 = i34 + 1;
                            yVar4 = yVar;
                            arrayList2 = arrayList;
                            z7 = true;
                        }
                        int i37 = i28;
                        i22++;
                        i25 = iB2;
                        i21 = i30;
                        i26 = i32;
                        zVar2 = zVar3;
                        cVar4 = cVar5;
                        iArr5 = iArr10;
                        yVar3 = yVar5;
                        i24 = i37;
                        z7 = true;
                    }
                    cVar = cVar4;
                    iArr2 = iArr5;
                    i4 = i21;
                    e eVar = yVar3 == null ? null : new e(yVar3, i23);
                    bVarArr[i4] = eVar;
                    z8 = eVar != null;
                }
                int i38 = zVarArr[i4].a;
            } else {
                cVar = cVar4;
                iArr2 = iArr5;
                i4 = i21;
            }
            i21 = i4 + 1;
            cVar4 = cVar;
            iArr5 = iArr2;
            z7 = true;
        }
        c cVar6 = cVar4;
        int[][][] iArr12 = iArr5;
        boolean z11 = false;
        boolean z12 = false;
        int i39 = 0;
        while (i39 < length4) {
            int i40 = aVarArr[i39].a;
            if (i40 == 1) {
                z = z11;
                i = length4;
                z2 = z12;
                if (!z2) {
                    z zVar4 = zVarArr[i39];
                    int[][] iArr13 = iArr12[i39];
                    cVar6.getClass();
                    int i41 = 0;
                    int i42 = 0;
                    int i43 = -1;
                    int i44 = -1;
                    while (i41 < zVar4.a) {
                        y yVar6 = zVar4.b[i41];
                        int[] iArr14 = iArr13[i41];
                        int i45 = i44;
                        int i46 = 0;
                        while (i46 < yVar6.a) {
                            int[][] iArr15 = iArr13;
                            if (d.a(iArr14[i46], true)) {
                                o oVar4 = yVar6.b[i46];
                                int i47 = iArr14[i46];
                                int i48 = (oVar4.x & 1) != 0 ? 2 : 1;
                                i2 = i41;
                                if (d.a(i47, false)) {
                                    i48 += 1000;
                                }
                                if (i48 > i42) {
                                    i43 = i46;
                                    i42 = i48;
                                    i45 = i2;
                                }
                            } else {
                                i2 = i41;
                            }
                            i46++;
                            i41 = i2;
                            iArr13 = iArr15;
                        }
                        i41++;
                        i44 = i45;
                        iArr13 = iArr13;
                    }
                    e eVar2 = i44 == -1 ? null : new e(zVar4.b[i44], i43);
                    bVarArr[i39] = eVar2;
                    z2 = eVar2 != null;
                }
                z11 = z;
                i39++;
                length4 = i;
                z12 = z2;
            } else if (i40 == 2) {
                z = z11;
                i = length4;
                z2 = z12;
            } else if (i40 != 3) {
                z zVar5 = zVarArr[i39];
                int[][] iArr16 = iArr12[i39];
                cVar6.getClass();
                y yVar7 = null;
                int i49 = 0;
                int i50 = 0;
                int i51 = 0;
                while (i49 < zVar5.a) {
                    y yVar8 = zVar5.b[i49];
                    int[] iArr17 = iArr16[i49];
                    boolean z13 = z11;
                    int i52 = length4;
                    int i53 = 0;
                    while (i53 < yVar8.a) {
                        int i54 = i53;
                        if (d.a(iArr17[i53], true)) {
                            int i55 = (yVar8.b[i54].x & 1) != 0 ? 2 : 1;
                            z3 = z12;
                            if (d.a(iArr17[i54], false)) {
                                i55 += 1000;
                            }
                            if (i55 > i51) {
                                i51 = i55;
                                yVar7 = yVar8;
                                i50 = i54;
                            }
                        } else {
                            z3 = z12;
                        }
                        i53 = i54 + 1;
                        z12 = z3;
                    }
                    i49++;
                    z11 = z13;
                    length4 = i52;
                }
                z = z11;
                i = length4;
                z2 = z12;
                bVarArr[i39] = yVar7 == null ? null : new e(yVar7, i50);
            } else {
                z = z11;
                i = length4;
                z2 = z12;
                if (!z) {
                    z zVar6 = zVarArr[i39];
                    int[][] iArr18 = iArr12[i39];
                    cVar6.getClass();
                    y yVar9 = null;
                    int i56 = 0;
                    int i57 = 0;
                    int i58 = 0;
                    while (i56 < zVar6.a) {
                        y yVar10 = zVar6.b[i56];
                        int[] iArr19 = iArr18[i56];
                        y yVar11 = yVar9;
                        int i59 = 0;
                        while (i59 < yVar10.a) {
                            z zVar7 = zVar6;
                            if (d.a(iArr19[i59], true)) {
                                int i60 = yVar10.b[i59].x;
                                boolean z14 = (i60 & 1) != 0;
                                boolean z15 = (i60 & 2) != 0;
                                if (!z14) {
                                    i3 = z15 ? 1 : 3;
                                    iArr = iArr18;
                                }
                                iArr = iArr18;
                                if (d.a(iArr19[i59], false)) {
                                    i3 += 1000;
                                }
                                if (i3 > i58) {
                                    i58 = i3;
                                    i57 = i59;
                                    yVar11 = yVar10;
                                }
                            } else {
                                iArr = iArr18;
                            }
                            i59++;
                            zVar6 = zVar7;
                            iArr18 = iArr;
                        }
                        i56++;
                        yVar9 = yVar11;
                    }
                    e eVar3 = yVar9 == null ? null : new e(yVar9, i57);
                    bVarArr[i39] = eVar3;
                    z11 = eVar3 != null;
                    i39++;
                    length4 = i;
                    z12 = z2;
                }
            }
            z11 = z;
            i39++;
            length4 = i;
            z12 = z2;
        }
        for (int i61 = 0; i61 < aVarArr.length; i61++) {
            if (this.b.get(i61)) {
                bVarArr[i61] = null;
            } else {
                z zVar8 = zVarArr[i61];
                Map map = (Map) this.a.get(i61);
                if (map != null && map.containsKey(zVar8)) {
                    if (((Map) this.a.get(i61)).get(zVar8) != null) {
                        t54.a();
                        return null;
                    }
                    bVarArr[i61] = null;
                }
            }
        }
        f fVar = new f(zVarArr);
        t[] tVarArr = new t[aVarArr.length];
        for (int i62 = 0; i62 < aVarArr.length; i62++) {
            tVarArr[i62] = bVarArr[i62] != null ? t.b : null;
        }
        return new j(zVar, new h(bVarArr), fVar, tVarArr);
    }
}
