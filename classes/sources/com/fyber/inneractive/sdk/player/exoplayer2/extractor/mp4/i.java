package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mp4;

import ads_mobile_sdk.fh;
import android.util.Pair;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.zr3;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class i {
    public static final int a = z.a("vide");
    public static final int b = z.a("soun");
    public static final int c = z.a("text");
    public static final int d = z.a("sbtl");
    public static final int e = z.a("subt");
    public static final int f = z.a("clcp");
    public static final int g = z.a("cenc");
    public static final int h = z.a("meta");

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:272:0x04ce  */
    /* JADX WARN: Removed duplicated region for block: B:274:0x04d3  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x0503  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x0532 A[PHI: r10 r25 r36 r37 r54
      0x0532: PHI (r10v21 java.lang.Object) = (r10v14 java.lang.Object), (r10v15 java.lang.Object), (r10v27 java.lang.Object) binds: [B:286:0x0501, B:290:0x0531, B:257:0x043f] A[DONT_GENERATE, DONT_INLINE]
      0x0532: PHI (r25v10 ??) = (r25v6 ??), (r25v8 ??), (r25v6 ??) binds: [B:286:0x0501, B:290:0x0531, B:257:0x043f] A[DONT_GENERATE, DONT_INLINE]
      0x0532: PHI (r36v3 int) = (r36v2 int), (r36v2 int), (r36v8 int) binds: [B:286:0x0501, B:290:0x0531, B:257:0x043f] A[DONT_GENERATE, DONT_INLINE]
      0x0532: PHI (r37v4 int) = (r37v1 int), (r37v1 int), (r37v9 int) binds: [B:286:0x0501, B:290:0x0531, B:257:0x043f] A[DONT_GENERATE, DONT_INLINE]
      0x0532: PHI (r54v12 int) = (r54v7 int), (r54v7 int), (r54v15 int) binds: [B:286:0x0501, B:290:0x0531, B:257:0x043f] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:403:0x0739  */
    /* JADX WARN: Removed duplicated region for block: B:423:0x07ae A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:424:0x07af  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00fd  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0118  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:81:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x01c0  */
    /* JADX WARN: Type inference failed for: r10v36 */
    /* JADX WARN: Type inference failed for: r10v5 */
    /* JADX WARN: Type inference failed for: r10v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r25v10 */
    /* JADX WARN: Type inference failed for: r25v11 */
    /* JADX WARN: Type inference failed for: r25v16 */
    /* JADX WARN: Type inference failed for: r25v5 */
    /* JADX WARN: Type inference failed for: r25v6, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r25v8, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r25v9 */
    /* JADX WARN: Type inference failed for: r26v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r26v10 */
    /* JADX WARN: Type inference failed for: r26v17 */
    /* JADX WARN: Type inference failed for: r26v18 */
    /* JADX WARN: Type inference failed for: r26v27 */
    /* JADX WARN: Type inference failed for: r26v28 */
    /* JADX WARN: Type inference failed for: r26v29 */
    /* JADX WARN: Type inference failed for: r26v30 */
    /* JADX WARN: Type inference failed for: r26v31 */
    /* JADX WARN: Type inference failed for: r26v9 */
    /* JADX WARN: Type inference failed for: r27v9, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r30v0 */
    /* JADX WARN: Type inference failed for: r30v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r30v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r30v3 */
    /* JADX WARN: Type inference failed for: r30v4 */
    /* JADX WARN: Type inference failed for: r30v5 */
    /* JADX WARN: Type inference failed for: r30v6 */
    /* JADX WARN: Type inference failed for: r33v0 */
    /* JADX WARN: Type inference failed for: r33v1, types: [byte[]] */
    /* JADX WARN: Type inference failed for: r33v15 */
    /* JADX WARN: Type inference failed for: r33v16 */
    /* JADX WARN: Type inference failed for: r33v17 */
    /* JADX WARN: Type inference failed for: r33v18 */
    /* JADX WARN: Type inference failed for: r33v19 */
    /* JADX WARN: Type inference failed for: r33v2 */
    /* JADX WARN: Type inference failed for: r33v4 */
    /* JADX WARN: Type inference failed for: r33v5 */
    /* JADX WARN: Type inference failed for: r33v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r40v7, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r41v0 */
    /* JADX WARN: Type inference failed for: r41v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r41v2 */
    /* JADX WARN: Type inference failed for: r4v22 */
    /* JADX WARN: Type inference failed for: r4v23, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v44 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static s a(a aVar, b bVar, long j, com.fyber.inneractive.sdk.player.exoplayer2.drm.d dVar, boolean z) throws com.fyber.inneractive.sdk.player.exoplayer2.r {
        s sVar;
        long jK;
        int i;
        int i2;
        int iB;
        int i3;
        a aVarB;
        s sVar2;
        Pair pairCreate;
        b bVarC;
        int i4;
        long j2;
        int i5;
        int i6;
        int i7;
        int i8;
        List list;
        String str;
        String str2;
        int iO;
        int iO2;
        int iRound;
        int i9;
        int i10;
        int i11;
        int i12;
        int i13;
        String str3;
        long j3;
        Object obj;
        Object objSingletonList;
        a aVarB2 = aVar.b(c.F);
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar = aVarB2.c(c.T).R0;
        nVar.e(16);
        int iB2 = nVar.b();
        int i14 = iB2 == b ? 1 : iB2 == a ? 2 : (iB2 == c || iB2 == d || iB2 == e || iB2 == f) ? 3 : iB2 == h ? 4 : -1;
        s sVar3 = null;
        if (i14 == -1) {
            return null;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar2 = aVar.c(c.P).R0;
        int i15 = 8;
        nVar2.e(8);
        int iB3 = (nVar2.b() >> 24) & 255;
        nVar2.e(nVar2.b + (iB3 == 0 ? 8 : 16));
        int iB4 = nVar2.b();
        nVar2.e(nVar2.b + 4);
        int i16 = nVar2.b;
        int i17 = iB3 == 0 ? 4 : 8;
        int i18 = 0;
        int i19 = 0;
        while (true) {
            if (i19 >= i17) {
                sVar = sVar3;
                nVar2.e(nVar2.b + i17);
                break;
            }
            sVar = sVar3;
            if (nVar2.a[i16 + i19] != -1) {
                jK = iB3 == 0 ? nVar2.k() : nVar2.n();
                if (jK == 0) {
                    break;
                }
            } else {
                i19++;
                sVar3 = sVar;
            }
        }
        jK = -9223372036854775807L;
        nVar2.e(nVar2.b + 16);
        int iB5 = nVar2.b();
        int iB6 = nVar2.b();
        nVar2.e(nVar2.b + 4);
        int iB7 = nVar2.b();
        int iB8 = nVar2.b();
        int i20 = 3;
        if (iB5 == 0 && iB6 == 65536 && iB7 == -65536 && iB8 == 0) {
            i2 = 90;
        } else if (iB5 == 0 && iB6 == -65536 && iB7 == 65536 && iB8 == 0) {
            i2 = 270;
        } else {
            if (iB5 != -65536 || iB6 != 0 || iB7 != 0 || iB8 != -65536) {
                i = 0;
                long j4 = j != -9223372036854775807L ? jK : j;
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar3 = bVar.R0;
                nVar3.e(8);
                int iB9 = nVar3.b();
                int i21 = c.b;
                nVar3.e(nVar3.b + (((iB9 >> 24) & 255) != 0 ? 8 : 16));
                long jK2 = nVar3.k();
                long jA = j4 != -9223372036854775807L ? z.a(j4, 1000000L, jK2) : -9223372036854775807L;
                long j5 = jK2;
                a aVarB3 = aVarB2.b(c.G).b(c.H);
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar4 = aVarB2.c(c.S).R0;
                nVar4.e(8);
                int iB10 = (nVar4.b() >> 24) & 255;
                nVar4.e(nVar4.b + (iB10 != 0 ? 8 : 16));
                long jK3 = nVar4.k();
                nVar4.e(nVar4.b + (iB10 != 0 ? 4 : 8));
                int iO3 = nVar4.o();
                Pair pairCreate2 = Pair.create(Long.valueOf(jK3), RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED + ((char) (((iO3 >> 10) & 31) + 96)) + ((char) (((iO3 >> 5) & 31) + 96)) + ((char) ((iO3 & 31) + 96)));
                com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar5 = aVarB3.c(c.U).R0;
                String str4 = (String) pairCreate2.second;
                nVar5.e(12);
                iB = nVar5.b();
                f fVar = new f(iB);
                i3 = 0;
                while (i3 < iB) {
                    int i22 = nVar5.b;
                    int iB11 = nVar5.b();
                    int i23 = i15;
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB11 > 0 ? 1 : i18, "childAtomSize should be positive");
                    int iB12 = nVar5.b();
                    if (iB12 == c.c || iB12 == c.d || iB12 == c.a0 || iB12 == c.l0 || iB12 == c.e || iB12 == c.f || iB12 == c.g || iB12 == c.K0 || iB12 == c.L0 || iB12 == c.N0) {
                        i4 = i18;
                        j2 = j5;
                        i5 = iB;
                        nVar5.e(i22 + 16);
                        nVar5.e(nVar5.b + 16);
                        int iO4 = nVar5.o();
                        int iO5 = nVar5.o();
                        nVar5.e(nVar5.b + 50);
                        int i24 = nVar5.b;
                        if (iB12 == c.a0) {
                            iB12 = a(nVar5, i22, iB11, fVar, i3);
                            nVar5.e(i24);
                        }
                        int i25 = -1;
                        float fM = 1.0f;
                        s sVar4 = sVar;
                        ?? SingletonList = sVar4;
                        ?? CopyOfRange = SingletonList;
                        int i26 = i4;
                        ?? r26 = sVar4;
                        while (i24 - i22 < iB11) {
                            nVar5.e(i24);
                            int i27 = nVar5.b;
                            int iB13 = nVar5.b();
                            if (iB13 == 0 && nVar5.b - i22 == iB11) {
                                break;
                            }
                            com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB13 > 0 ? 1 : i4, "childAtomSize should be positive");
                            int iB14 = nVar5.b();
                            int i28 = i24;
                            if (iB14 == c.I) {
                                if (r26 != 0) {
                                    zr3.a();
                                    return sVar;
                                }
                                nVar5.e(i27 + 8);
                                com.fyber.inneractive.sdk.player.exoplayer2.video.a aVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.a.a(nVar5);
                                list = aVarA.a;
                                fVar.c = aVarA.b;
                                if (i26 == 0) {
                                    fM = aVarA.e;
                                }
                                str2 = MimeTypes.VIDEO_H264;
                            } else if (iB14 != c.J) {
                                if (iB14 == c.M0) {
                                    if (r26 != 0) {
                                        zr3.a();
                                        return sVar;
                                    }
                                    str = iB12 == c.K0 ? "video/x-vnd.on2.vp8" : "video/x-vnd.on2.vp9";
                                } else if (iB14 == c.O0) {
                                    if (r26 != 0) {
                                        zr3.a();
                                        return sVar;
                                    }
                                    str = MimeTypes.VIDEO_AV1;
                                } else if (iB14 == c.h) {
                                    if (r26 != 0) {
                                        zr3.a();
                                        return sVar;
                                    }
                                    str = "video/3gpp";
                                } else if (iB14 != c.K) {
                                    if (iB14 == c.j0) {
                                        nVar5.e(i27 + 8);
                                        fM = nVar5.m() / nVar5.m();
                                        i8 = i20;
                                        i7 = 1;
                                    } else {
                                        if (iB14 == c.I0) {
                                            int i29 = i27 + 8;
                                            while (true) {
                                                if (i29 - i27 >= iB13) {
                                                    i7 = i26;
                                                    CopyOfRange = sVar;
                                                    r26 = r26;
                                                    break;
                                                }
                                                nVar5.e(i29);
                                                int iB15 = nVar5.b();
                                                i7 = i26;
                                                if (nVar5.b() == c.J0) {
                                                    r26 = r26;
                                                    CopyOfRange = Arrays.copyOfRange(nVar5.a, i29, i29 + iB15);
                                                    break;
                                                }
                                                i29 += iB15;
                                                i26 = i7;
                                            }
                                        } else {
                                            i7 = i26;
                                            r26 = r26;
                                            CopyOfRange = CopyOfRange;
                                            if (iB14 == c.H0) {
                                                int iJ = nVar5.j();
                                                nVar5.e(nVar5.b + 3);
                                                r26 = r26;
                                                CopyOfRange = CopyOfRange;
                                                if (iJ == 0) {
                                                    int iJ2 = nVar5.j();
                                                    if (iJ2 == 0) {
                                                        i8 = i20;
                                                        i25 = i4;
                                                    } else if (iJ2 != 1) {
                                                        i8 = i20;
                                                        if (iJ2 == 2) {
                                                            i25 = 2;
                                                        } else if (iJ2 == i8) {
                                                            i25 = i8;
                                                        }
                                                    } else {
                                                        i8 = i20;
                                                        i25 = 1;
                                                    }
                                                }
                                            }
                                        }
                                        i8 = i20;
                                    }
                                    i24 = i28 + iB13;
                                    i20 = i8;
                                    i26 = i7;
                                    r26 = r26;
                                    CopyOfRange = CopyOfRange;
                                } else {
                                    if (r26 != 0) {
                                        zr3.a();
                                        return sVar;
                                    }
                                    Pair pairA = a(i27, nVar5);
                                    String str5 = (String) pairA.first;
                                    SingletonList = Collections.singletonList((byte[]) pairA.second);
                                    str = str5;
                                }
                                i7 = i26;
                                r26 = str;
                                CopyOfRange = CopyOfRange;
                                i8 = i20;
                                i24 = i28 + iB13;
                                i20 = i8;
                                i26 = i7;
                                r26 = r26;
                                CopyOfRange = CopyOfRange;
                            } else {
                                if (r26 != 0) {
                                    zr3.a();
                                    return sVar;
                                }
                                nVar5.e(i27 + 8);
                                com.fyber.inneractive.sdk.player.exoplayer2.video.d dVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.d.a(nVar5);
                                list = dVarA.a;
                                fVar.c = dVarA.b;
                                str2 = MimeTypes.VIDEO_H265;
                            }
                            SingletonList = list;
                            str = str2;
                            i7 = i26;
                            r26 = str;
                            CopyOfRange = CopyOfRange;
                            i8 = i20;
                            i24 = i28 + iB13;
                            i20 = i8;
                            i26 = i7;
                            r26 = r26;
                            CopyOfRange = CopyOfRange;
                        }
                        i6 = i20;
                        if (r26 != 0) {
                            fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), r26, -1, iO4, iO5, SingletonList, i, fM, CopyOfRange, i25, null, dVar);
                        }
                    } else {
                        if (iB12 == c.j || iB12 == c.b0 || iB12 == c.o || iB12 == c.q || iB12 == c.s || iB12 == c.v || iB12 == c.t || iB12 == c.u || iB12 == c.y0 || iB12 == c.z0 || iB12 == c.m || iB12 == c.n || iB12 == c.k || iB12 == c.Q0) {
                            nVar5.e(i22 + 16);
                            if (z) {
                                iO = nVar5.o();
                                nVar5.e(nVar5.b + 6);
                            } else {
                                nVar5.e(nVar5.b + 8);
                                iO = 0;
                            }
                            if (iO == 0 || iO == 1) {
                                j2 = j5;
                                iO2 = nVar5.o();
                                nVar5.e(nVar5.b + 6);
                                byte[] bArr = nVar5.a;
                                int i30 = nVar5.b;
                                int i31 = i30 + 1;
                                nVar5.b = i31;
                                int i32 = (bArr[i30] & 255) << 8;
                                nVar5.b = i30 + 2;
                                int i33 = i32 | (bArr[i31] & 255);
                                nVar5.b = i30 + 4;
                                if (iO == 1) {
                                    nVar5.e(i30 + 20);
                                }
                                iRound = i33;
                            } else if (iO == 2) {
                                nVar5.e(nVar5.b + 16);
                                j2 = j5;
                                iRound = (int) Math.round(Double.longBitsToDouble(nVar5.g()));
                                iO2 = nVar5.m();
                                nVar5.e(nVar5.b + 20);
                            } else {
                                j2 = j5;
                                i5 = iB;
                                i6 = i20;
                                i4 = 0;
                            }
                            int i34 = nVar5.b;
                            if (iB12 == c.b0) {
                                iB12 = a(nVar5, i22, iB11, fVar, i3);
                                nVar5.e(i34);
                            }
                            int i35 = iRound;
                            Object obj2 = iB12 == c.o ? "audio/ac3" : iB12 == c.q ? "audio/eac3" : iB12 == c.s ? "audio/vnd.dts" : (iB12 == c.t || iB12 == c.u) ? "audio/vnd.dts.hd" : iB12 == c.v ? "audio/vnd.dts.hd;profile=lbr" : iB12 == c.y0 ? "audio/3gpp" : iB12 == c.z0 ? "audio/amr-wb" : (iB12 == c.m || iB12 == c.n) ? "audio/raw" : iB12 == c.k ? "audio/mpeg" : iB12 == c.Q0 ? "audio/alac" : sVar;
                            ?? r25 = sVar;
                            int i36 = i34;
                            int iIntValue = iO2;
                            while (i36 - i22 < iB11) {
                                nVar5.e(i36);
                                int iB16 = nVar5.b();
                                int i37 = iIntValue;
                                com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB16 > 0, "childAtomSize should be positive");
                                int iB17 = nVar5.b();
                                int i38 = iB;
                                int i39 = c.K;
                                if (iB17 != i39) {
                                    ?? r27 = obj2;
                                    if (z && iB17 == c.l) {
                                        obj2 = r27;
                                        i9 = i35;
                                        i10 = i37;
                                        if (iB17 != i39) {
                                            i11 = iB16;
                                            i13 = i36;
                                        } else {
                                            int i40 = nVar5.b;
                                            while (i40 - i36 < iB16) {
                                                nVar5.e(i40);
                                                int iB18 = nVar5.b();
                                                i11 = iB16;
                                                com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB18 > 0, "childAtomSize should be positive");
                                                int i41 = i40;
                                                if (nVar5.b() == c.K) {
                                                    i13 = i41;
                                                } else {
                                                    i40 = i41 + iB18;
                                                    iB16 = i11;
                                                }
                                            }
                                            i11 = iB16;
                                            i12 = -1;
                                            i13 = -1;
                                            if (i13 != i12) {
                                                Pair pairA2 = a(i13, nVar5);
                                                String str6 = (String) pairA2.first;
                                                r25 = (byte[]) pairA2.second;
                                                if ("audio/mp4a-latm".equals(str6)) {
                                                    Pair pairA3 = com.fyber.inneractive.sdk.player.exoplayer2.util.d.a(r25);
                                                    int iIntValue2 = ((Integer) pairA3.first).intValue();
                                                    iIntValue = ((Integer) pairA3.second).intValue();
                                                    i9 = iIntValue2;
                                                    obj2 = str6;
                                                } else {
                                                    obj2 = str6;
                                                    iIntValue = i10;
                                                }
                                            } else {
                                                iIntValue = i10;
                                            }
                                        }
                                        i12 = -1;
                                        if (i13 != i12) {
                                        }
                                    } else {
                                        if (iB17 == c.p) {
                                            nVar5.e(i36 + 8);
                                            String string = Integer.toString(iB4);
                                            int i42 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.b[(nVar5.j() & 192) >> 6];
                                            int iJ3 = nVar5.j();
                                            int i43 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.d[(iJ3 & 56) >> 3];
                                            if ((iJ3 & 4) != 0) {
                                                i43++;
                                            }
                                            fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(string, "audio/ac3", -1, -1, i43, i42, null, dVar, str4);
                                        } else if (iB17 == c.r) {
                                            nVar5.e(i36 + 8);
                                            String string2 = Integer.toString(iB4);
                                            nVar5.e(nVar5.b + 2);
                                            int i44 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.b[(nVar5.j() & 192) >> 6];
                                            int iJ4 = nVar5.j();
                                            int i45 = com.fyber.inneractive.sdk.player.exoplayer2.audio.a.d[(iJ4 & 14) >> 1];
                                            if ((iJ4 & 1) != 0) {
                                                i45++;
                                            }
                                            fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(string2, "audio/eac3", -1, -1, i45, i44, null, dVar, str4);
                                        } else {
                                            if (iB17 == c.w) {
                                                i9 = i35;
                                                i10 = i37;
                                                obj2 = r27;
                                                fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), r27, -1, -1, i10, i9, null, dVar, str4);
                                            } else {
                                                i9 = i35;
                                                i10 = i37;
                                                obj2 = r27;
                                                if (iB17 == c.Q0) {
                                                    byte[] bArr2 = new byte[iB16];
                                                    nVar5.e(i36);
                                                    nVar5.a(bArr2, 0, iB16);
                                                    i11 = iB16;
                                                    r25 = bArr2;
                                                    iIntValue = i10;
                                                }
                                            }
                                            i11 = iB16;
                                            iIntValue = i10;
                                        }
                                        i9 = i35;
                                        i11 = iB16;
                                        i10 = i37;
                                        obj2 = r27;
                                        iIntValue = i10;
                                    }
                                } else {
                                    i9 = i35;
                                    i10 = i37;
                                    if (iB17 != i39) {
                                    }
                                    i12 = -1;
                                    if (i13 != i12) {
                                    }
                                }
                                i36 += i11;
                                i35 = i9;
                                iB = i38;
                                r25 = r25;
                            }
                            int i46 = i35;
                            int i47 = iIntValue;
                            i5 = iB;
                            i4 = 0;
                            if (fVar.b == null && obj2 != null) {
                                String str7 = str4;
                                str4 = str7;
                                fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), obj2, -1, -1, i47, i46, "audio/raw".equals(obj2) ? 2 : -1, -1, -1, r25 == 0 ? sVar : Collections.singletonList(r25), dVar, 0, str7, null);
                            }
                        } else {
                            int i48 = c.k0;
                            if (iB12 == i48 || iB12 == c.u0 || iB12 == c.v0 || iB12 == c.w0 || iB12 == c.x0) {
                                nVar5.e(i22 + 16);
                                String str8 = "application/ttml+xml";
                                if (iB12 == i48) {
                                    str3 = str8;
                                    objSingletonList = sVar;
                                    j3 = Long.MAX_VALUE;
                                    obj = objSingletonList;
                                    String str9 = str4;
                                    str4 = str9;
                                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), str3, 0, str9, -1, dVar, j3, obj);
                                } else if (iB12 == c.u0) {
                                    int i49 = iB11 - 16;
                                    byte[] bArr3 = new byte[i49];
                                    nVar5.a(bArr3, i18, i49);
                                    str3 = "application/x-quicktime-tx3g";
                                    objSingletonList = Collections.singletonList(bArr3);
                                    j3 = Long.MAX_VALUE;
                                    obj = objSingletonList;
                                    String str92 = str4;
                                    str4 = str92;
                                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), str3, 0, str92, -1, dVar, j3, obj);
                                } else {
                                    if (iB12 == c.v0) {
                                        str8 = "application/x-mp4-vtt";
                                    } else if (iB12 == c.w0) {
                                        str3 = "application/ttml+xml";
                                        j3 = 0;
                                        obj = sVar;
                                        String str922 = str4;
                                        str4 = str922;
                                        fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), str3, 0, str922, -1, dVar, j3, obj);
                                    } else {
                                        if (iB12 != c.x0) {
                                            zr3.a();
                                            return sVar;
                                        }
                                        fVar.d = 1;
                                        str8 = "application/x-mp4-cea-608";
                                    }
                                    str3 = str8;
                                    objSingletonList = sVar;
                                    j3 = Long.MAX_VALUE;
                                    obj = objSingletonList;
                                    String str9222 = str4;
                                    str4 = str9222;
                                    fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), str3, 0, str9222, -1, dVar, j3, obj);
                                }
                            } else if (iB12 == c.P0) {
                                fVar.b = com.fyber.inneractive.sdk.player.exoplayer2.o.a(Integer.toString(iB4), "application/x-camera-motion", dVar);
                            }
                            i4 = i18;
                            j2 = j5;
                            i5 = iB;
                        }
                        i6 = i20;
                    }
                    nVar5.e(i22 + iB11);
                    i3++;
                    i20 = i6;
                    i15 = i23;
                    i18 = i4;
                    iB = i5;
                    j5 = j2;
                }
                int i50 = i18;
                long j6 = j5;
                int i51 = i15;
                aVarB = aVar.b(c.Q);
                if (aVarB != null || (bVarC = aVarB.c(c.R)) == null) {
                    sVar2 = sVar;
                    pairCreate = Pair.create(sVar2, sVar2);
                } else {
                    com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar6 = bVarC.R0;
                    nVar6.e(i51);
                    int iB19 = (nVar6.b() >> 24) & 255;
                    int iM = nVar6.m();
                    long[] jArr = new long[iM];
                    long[] jArr2 = new long[iM];
                    for (int i52 = i50; i52 < iM; i52++) {
                        jArr[i52] = iB19 == 1 ? nVar6.n() : nVar6.k();
                        jArr2[i52] = iB19 == 1 ? nVar6.g() : nVar6.b();
                        byte[] bArr4 = nVar6.a;
                        int i53 = nVar6.b;
                        int i54 = i53 + 1;
                        nVar6.b = i54;
                        int i55 = (bArr4[i53] & 255) << 8;
                        nVar6.b = i53 + 2;
                        if (((short) ((bArr4[i54] & 255) | i55)) != 1) {
                            kn.a("Unsupported media rate.");
                            return sVar;
                        }
                        nVar6.e(i53 + 4);
                    }
                    pairCreate = Pair.create(jArr, jArr2);
                    sVar2 = sVar;
                }
                return fVar.b != null ? sVar2 : new s(iB4, i14, ((Long) pairCreate2.first).longValue(), j6, jA, fVar.b, fVar.d, fVar.a, fVar.c, (long[]) pairCreate.first, (long[]) pairCreate.second);
            }
            i2 = 180;
        }
        i = i2;
        if (j != -9223372036854775807L) {
        }
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar32 = bVar.R0;
        nVar32.e(8);
        int iB92 = nVar32.b();
        int i212 = c.b;
        nVar32.e(nVar32.b + (((iB92 >> 24) & 255) != 0 ? 8 : 16));
        long jK22 = nVar32.k();
        if (j4 != -9223372036854775807L) {
        }
        long j52 = jK22;
        a aVarB32 = aVarB2.b(c.G).b(c.H);
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar42 = aVarB2.c(c.S).R0;
        nVar42.e(8);
        int iB102 = (nVar42.b() >> 24) & 255;
        nVar42.e(nVar42.b + (iB102 != 0 ? 8 : 16));
        long jK32 = nVar42.k();
        nVar42.e(nVar42.b + (iB102 != 0 ? 4 : 8));
        int iO32 = nVar42.o();
        Pair pairCreate22 = Pair.create(Long.valueOf(jK32), RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED + ((char) (((iO32 >> 10) & 31) + 96)) + ((char) (((iO32 >> 5) & 31) + 96)) + ((char) ((iO32 & 31) + 96)));
        com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar52 = aVarB32.c(c.U).R0;
        String str42 = (String) pairCreate22.second;
        nVar52.e(12);
        iB = nVar52.b();
        f fVar2 = new f(iB);
        i3 = 0;
        while (i3 < iB) {
        }
        int i502 = i18;
        long j62 = j52;
        int i512 = i15;
        aVarB = aVar.b(c.Q);
        if (aVarB != null) {
            sVar2 = sVar;
            pairCreate = Pair.create(sVar2, sVar2);
        }
        if (fVar2.b != null) {
        }
    }

    public static int a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar, int i, int i2, f fVar, int i3) {
        int i4 = nVar.b;
        while (true) {
            if (i4 - i >= i2) {
                return 0;
            }
            nVar.e(i4);
            int iB = nVar.b();
            com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(iB > 0, "childAtomSize should be positive");
            if (nVar.b() == c.W) {
                int i5 = i4 + 8;
                Pair pairCreate = null;
                boolean z = false;
                Integer numValueOf = null;
                t tVar = null;
                while (i5 - i4 < iB) {
                    nVar.e(i5);
                    int iB2 = nVar.b();
                    int iB3 = nVar.b();
                    if (iB3 == c.c0) {
                        numValueOf = Integer.valueOf(nVar.b());
                    } else if (iB3 == c.X) {
                        nVar.e(nVar.b + 4);
                        z = nVar.b() == g;
                    } else if (iB3 == c.Y) {
                        int i6 = i5 + 8;
                        while (true) {
                            if (i6 - i5 >= iB2) {
                                tVar = null;
                                break;
                            }
                            nVar.e(i6);
                            int iB4 = nVar.b();
                            if (nVar.b() == c.Z) {
                                nVar.e(nVar.b + 6);
                                nVar.j();
                                int iJ = nVar.j();
                                byte[] bArr = new byte[16];
                                nVar.a(bArr, 0, 16);
                                tVar = new t(iJ, bArr);
                                break;
                            }
                            i6 += iB4;
                        }
                    }
                    i5 += iB2;
                }
                if (z) {
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(numValueOf != null, "frma atom is mandatory");
                    com.fyber.inneractive.sdk.player.exoplayer2.util.a.a(tVar != null, "schi->tenc atom is mandatory");
                    pairCreate = Pair.create(numValueOf, tVar);
                }
                if (pairCreate != null) {
                    fVar.a[i3] = (t) pairCreate.second;
                    return ((Integer) pairCreate.first).intValue();
                }
            }
            i4 += iB;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x008a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Pair a(int i, com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        String str;
        nVar.e(i + 12);
        nVar.e(nVar.b + 1);
        a(nVar);
        nVar.e(nVar.b + 2);
        int iJ = nVar.j();
        if ((iJ & 128) != 0) {
            nVar.e(nVar.b + 2);
        }
        if ((iJ & 64) != 0) {
            nVar.e(nVar.b + nVar.o());
        }
        if ((iJ & 32) != 0) {
            nVar.e(nVar.b + 2);
        }
        nVar.e(nVar.b + 1);
        a(nVar);
        int iJ2 = nVar.j();
        if (iJ2 == 32) {
            str = "video/mp4v-es";
        } else if (iJ2 == 33) {
            str = MimeTypes.VIDEO_H264;
        } else if (iJ2 == 35) {
            str = MimeTypes.VIDEO_H265;
        } else if (iJ2 != 64) {
            str = null;
            if (iJ2 == 107) {
                return Pair.create("audio/mpeg", null);
            }
            if (iJ2 == 165) {
                str = "audio/ac3";
            } else if (iJ2 == 166) {
                str = "audio/eac3";
            } else {
                switch (iJ2) {
                    case fh.U0 /* 102 */:
                    case 103:
                    case fh.V0 /* 104 */:
                        str = "audio/mp4a-latm";
                        break;
                    default:
                        switch (iJ2) {
                            case 169:
                            case 172:
                                return Pair.create("audio/vnd.dts", null);
                            case 170:
                            case 171:
                                return Pair.create("audio/vnd.dts.hd", null);
                        }
                }
            }
        }
        nVar.e(nVar.b + 12);
        nVar.e(nVar.b + 1);
        int iA = a(nVar);
        byte[] bArr = new byte[iA];
        nVar.a(bArr, 0, iA);
        return Pair.create(str, bArr);
    }

    public static int a(com.fyber.inneractive.sdk.player.exoplayer2.util.n nVar) {
        int iJ = nVar.j();
        int i = iJ & 127;
        while ((iJ & 128) == 128) {
            iJ = nVar.j();
            i = (i << 7) | (iJ & 127);
        }
        return i;
    }
}
