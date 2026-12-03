package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv;

import android.util.SparseArray;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.i;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.j;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.o;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.p;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.q;
import com.fyber.inneractive.sdk.player.exoplayer2.m;
import com.fyber.inneractive.sdk.player.exoplayer2.r;
import com.fyber.inneractive.sdk.player.exoplayer2.util.l;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.google.ads.mediation.common.ErrorCodes;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.RequestConfiguration;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.am3;
import defpackage.lt3;
import defpackage.z24;
import defpackage.zr3;
import java.io.EOFException;
import java.nio.ByteBuffer;
import java.util.Arrays;
import java.util.Locale;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e implements i {
    public static final byte[] Z = {49, 10, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 32, 45, 45, 62, 32, 48, 48, 58, 48, 48, 58, 48, 48, 44, 48, 48, 48, 10};
    public static final byte[] a0 = {32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32, 32};
    public static final UUID b0 = new UUID(72057594037932032L, -9223371306706625679L);
    public long A;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.g B;
    public com.fyber.inneractive.sdk.player.exoplayer2.util.g C;
    public boolean D;
    public int E;
    public long F;
    public long G;
    public int H;
    public int I;
    public int[] J;
    public int K;
    public int L;
    public int M;
    public int N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public byte S;
    public int T;
    public int U;
    public int V;
    public boolean W;
    public boolean X;
    public j Y;
    public final b a;
    public final g b;
    public final SparseArray c;
    public final boolean d;
    public final n e;
    public final n f;
    public final n g;
    public final n h;
    public final n i;
    public final n j;
    public final n k;
    public final n l;
    public final n m;
    public ByteBuffer n;
    public long o;
    public long p;
    public long q;
    public long r;
    public long s;
    public d t;
    public boolean u;
    public int v;
    public long w;
    public boolean x;
    public long y;
    public long z;

    public e() {
        b bVar = new b();
        this.p = -1L;
        this.q = -9223372036854775807L;
        this.r = -9223372036854775807L;
        this.s = -9223372036854775807L;
        this.y = -1L;
        this.z = -1L;
        this.A = -9223372036854775807L;
        this.a = bVar;
        bVar.d = new c(this);
        this.d = true;
        this.b = new g();
        this.c = new SparseArray();
        this.g = new n(4);
        this.h = new n(ByteBuffer.allocate(4).putInt(-1).array());
        this.i = new n(4);
        this.e = new n(l.a);
        this.f = new n(4);
        this.j = new n();
        this.k = new n();
        this.l = new n(8);
        this.m = new n();
    }

    /* JADX WARN: Code restructure failed: missing block: B:164:0x02df, code lost:
    
        r13 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:574:0x0a2e, code lost:
    
        if (r5 == false) goto L628;
     */
    /* JADX WARN: Code restructure failed: missing block: B:575:0x0a30, code lost:
    
        r3 = r34.c;
     */
    /* JADX WARN: Code restructure failed: missing block: B:576:0x0a34, code lost:
    
        if (r33.x == false) goto L579;
     */
    /* JADX WARN: Code restructure failed: missing block: B:577:0x0a36, code lost:
    
        r33.z = r3;
        r35.a = r33.y;
        r33.x = r13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:578:0x0a3e, code lost:
    
        return 1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:580:0x0a43, code lost:
    
        if (r33.u == false) goto L629;
     */
    /* JADX WARN: Code restructure failed: missing block: B:581:0x0a45, code lost:
    
        r3 = r33.z;
     */
    /* JADX WARN: Code restructure failed: missing block: B:582:0x0a4b, code lost:
    
        if (r3 == (-1)) goto L630;
     */
    /* JADX WARN: Code restructure failed: missing block: B:583:0x0a4d, code lost:
    
        r35.a = r3;
        r33.z = -1;
     */
    /* JADX WARN: Code restructure failed: missing block: B:585:0x0a53, code lost:
    
        r3 = 0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:629:0x0a53, code lost:
    
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:653:?, code lost:
    
        return 1;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0580  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0591  */
    /* JADX WARN: Removed duplicated region for block: B:352:0x06a4  */
    /* JADX WARN: Removed duplicated region for block: B:353:0x06a6  */
    /* JADX WARN: Removed duplicated region for block: B:356:0x06ab  */
    /* JADX WARN: Removed duplicated region for block: B:362:0x06b8  */
    /* JADX WARN: Removed duplicated region for block: B:364:0x06bb  */
    /* JADX WARN: Removed duplicated region for block: B:365:0x06be  */
    /* JADX WARN: Removed duplicated region for block: B:443:0x0821  */
    /* JADX WARN: Type inference failed for: r13v63 */
    /* JADX WARN: Type inference failed for: r13v64, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v67 */
    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final int a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, o oVar) throws InterruptedException, r, EOFException {
        boolean z;
        long j;
        int i;
        boolean z2;
        String str;
        b bVar2;
        int i2;
        int i3;
        int i4;
        char c;
        int i5;
        int i6;
        long j2;
        int i7;
        int i8;
        boolean z3;
        long j3;
        int i9;
        int iA;
        q pVar;
        com.fyber.inneractive.sdk.player.exoplayer2.util.g gVar;
        int i10;
        com.fyber.inneractive.sdk.player.exoplayer2.util.g gVar2;
        int i11 = 0;
        this.W = false;
        boolean z4 = true;
        while (z4 && !this.W) {
            b bVar3 = this.a;
            if (bVar3.d == null) {
                int i12 = i11;
                zr3.a();
                return i12;
            }
            while (true) {
                if (bVar3.b.isEmpty() || bVar.c < ((a) bVar3.b.peek()).b) {
                    int i13 = 8;
                    int i14 = 4;
                    if (bVar3.e == 0) {
                        ?? r13 = 0;
                        j = 0;
                        long jA = bVar3.c.a(bVar, true, false, 4);
                        if (jA == -2) {
                            bVar.e = 0;
                            while (true) {
                                bVar.a(bVar3.a, r13, 4, r13);
                                byte b = bVar3.a[r13];
                                int i15 = 0;
                                while (true) {
                                    long[] jArr = g.d;
                                    if (i15 >= 8) {
                                        i9 = -1;
                                    } else if ((jArr[i15] & b) != 0) {
                                        i9 = i15 + 1;
                                    } else {
                                        i15++;
                                    }
                                }
                                if (i9 != -1 && i9 <= 4) {
                                    iA = (int) g.a(bVar3.a, i9, false);
                                    bVar3.d.a.getClass();
                                    if (iA == 357149030 || iA == 524531317 || iA == 475249515 || iA == 374648427) {
                                    }
                                }
                                bVar.a(1);
                                r13 = 0;
                            }
                            bVar.a(i9);
                            j3 = iA;
                        } else {
                            j3 = jA;
                        }
                        z = true;
                        if (j3 == -1) {
                            z4 = false;
                        } else {
                            bVar3.f = (int) j3;
                            bVar3.e = 1;
                        }
                    } else {
                        z = true;
                        j = 0;
                    }
                    if (bVar3.e == z) {
                        bVar3.g = bVar3.c.a(bVar, false, z, 8);
                        bVar3.e = 2;
                    }
                    c cVar = bVar3.d;
                    int i16 = bVar3.f;
                    cVar.a.getClass();
                    switch (i16) {
                        case ErrorCodes.ERROR_CODE_INVALID_APP_KEY /* 131 */:
                        case 136:
                        case 155:
                        case 159:
                        case 176:
                        case 179:
                        case 186:
                        case 215:
                        case 231:
                        case 241:
                        case 251:
                        case 16980:
                        case 17029:
                        case 17143:
                        case 18401:
                        case 18408:
                        case 20529:
                        case 20530:
                        case 21420:
                        case 21432:
                        case 21680:
                        case 21682:
                        case 21690:
                        case 21930:
                        case 21945:
                        case 21946:
                        case 21947:
                        case 21948:
                        case 21949:
                        case 22186:
                        case 22203:
                        case 25188:
                        case 2352003:
                        case 2807729:
                            i = 2;
                            break;
                        case 134:
                        case 17026:
                        case 2274716:
                            i = 3;
                            break;
                        case AdSize.WIDE_SKYSCRAPER_WIDTH /* 160 */:
                        case 174:
                        case 183:
                        case 187:
                        case 224:
                        case 225:
                        case 18407:
                        case 19899:
                        case 20532:
                        case 20533:
                        case 21936:
                        case 21968:
                        case 25152:
                        case 28032:
                        case 30320:
                        case 290298740:
                        case 357149030:
                        case 374648427:
                        case 408125543:
                        case 440786851:
                        case 475249515:
                        case 524531317:
                            i = 1;
                            break;
                        case 161:
                        case 163:
                        case 16981:
                        case 18402:
                        case 21419:
                        case 25506:
                        case 30322:
                            i = 4;
                            break;
                        case 181:
                        case 17545:
                        case 21969:
                        case 21970:
                        case 21971:
                        case 21972:
                        case 21973:
                        case 21974:
                        case 21975:
                        case 21976:
                        case 21977:
                        case 21978:
                            i = 5;
                            break;
                        default:
                            i = 0;
                            break;
                    }
                    if (i != 0) {
                        if (i != 1) {
                            byte b2 = 255;
                            if (i == 2) {
                                long j4 = bVar3.g;
                                if (j4 > 8) {
                                    throw new r("Invalid integer size: " + bVar3.g);
                                }
                                c cVar2 = bVar3.d;
                                int i17 = bVar3.f;
                                int i18 = (int) j4;
                                bVar.b(bVar3.a, 0, i18, false);
                                long j5 = j;
                                for (int i19 = 0; i19 < i18; i19++) {
                                    j5 = (j5 << 8) | (bVar3.a[i19] & 255);
                                }
                                e eVar = cVar2.a;
                                eVar.getClass();
                                if (i17 != 20529) {
                                    if (i17 != 20530) {
                                        switch (i17) {
                                            case ErrorCodes.ERROR_CODE_INVALID_APP_KEY /* 131 */:
                                                eVar.t.c = (int) j5;
                                                break;
                                            case 136:
                                                eVar.t.L = j5 == 1;
                                                break;
                                            case 155:
                                                eVar.G = eVar.a(j5);
                                                break;
                                            case 159:
                                                eVar.t.G = (int) j5;
                                                break;
                                            case 176:
                                                eVar.t.j = (int) j5;
                                                break;
                                            case 179:
                                                eVar.B.a(eVar.a(j5));
                                                break;
                                            case 186:
                                                eVar.t.k = (int) j5;
                                                break;
                                            case 215:
                                                eVar.t.b = (int) j5;
                                                break;
                                            case 231:
                                                eVar.A = eVar.a(j5);
                                                break;
                                            case 241:
                                                if (!eVar.D) {
                                                    eVar.C.a(j5);
                                                    eVar.D = true;
                                                    break;
                                                }
                                                break;
                                            case 251:
                                                eVar.X = true;
                                                break;
                                            case 16980:
                                                z2 = false;
                                                if (j5 != 3) {
                                                    am3.a("ContentCompAlgo ", j5);
                                                    return 0;
                                                }
                                                break;
                                            case 17029:
                                                z2 = false;
                                                if (j5 < 1 || j5 > 2) {
                                                    am3.a("DocTypeReadVersion ", j5);
                                                    return 0;
                                                }
                                                break;
                                            case 17143:
                                                z2 = false;
                                                if (j5 != 1) {
                                                    am3.a("EBMLReadVersion ", j5);
                                                    return 0;
                                                }
                                                break;
                                            case 18401:
                                                z2 = false;
                                                if (j5 != 5) {
                                                    am3.a("ContentEncAlgo ", j5);
                                                    return 0;
                                                }
                                                break;
                                            case 18408:
                                                z2 = false;
                                                if (j5 != 1) {
                                                    am3.a("AESSettingsCipherMode ", j5);
                                                    return 0;
                                                }
                                                break;
                                            case 21420:
                                                z2 = false;
                                                eVar.w = j5 + eVar.p;
                                                break;
                                            case 21432:
                                                int i20 = (int) j5;
                                                if (i20 != 0) {
                                                    if (i20 != 1) {
                                                        if (i20 != 3) {
                                                            if (i20 == 15) {
                                                                eVar.t.p = 3;
                                                                break;
                                                            }
                                                        } else {
                                                            eVar.t.p = 1;
                                                            break;
                                                        }
                                                    } else {
                                                        eVar.t.p = 2;
                                                        break;
                                                    }
                                                } else {
                                                    z2 = false;
                                                    eVar.t.p = 0;
                                                    break;
                                                }
                                                break;
                                            case 21680:
                                                eVar.t.l = (int) j5;
                                                break;
                                            case 21682:
                                                eVar.t.n = (int) j5;
                                                break;
                                            case 21690:
                                                eVar.t.m = (int) j5;
                                                break;
                                            case 21930:
                                                eVar.t.M = j5 == 1;
                                                break;
                                            case 22186:
                                                eVar.t.J = j5;
                                                break;
                                            case 22203:
                                                eVar.t.K = j5;
                                                break;
                                            case 25188:
                                                eVar.t.H = (int) j5;
                                                break;
                                            case 2352003:
                                                eVar.t.d = (int) j5;
                                                break;
                                            case 2807729:
                                                eVar.q = j5;
                                                break;
                                            default:
                                                switch (i17) {
                                                    case 21945:
                                                        int i21 = (int) j5;
                                                        if (i21 != 1) {
                                                            if (i21 == 2) {
                                                                eVar.t.t = 1;
                                                                break;
                                                            }
                                                        } else {
                                                            eVar.t.t = 2;
                                                            break;
                                                        }
                                                        break;
                                                    case 21946:
                                                        int i22 = (int) j5;
                                                        if (i22 == 1) {
                                                            eVar.t.s = 3;
                                                            break;
                                                        } else if (i22 == 16) {
                                                            eVar.t.s = 6;
                                                            break;
                                                        } else if (i22 == 18) {
                                                            eVar.t.s = 7;
                                                            break;
                                                        } else if (i22 == 6 || i22 == 7) {
                                                        }
                                                    case 21947:
                                                        d dVar = eVar.t;
                                                        dVar.q = true;
                                                        int i23 = (int) j5;
                                                        if (i23 != 1) {
                                                            if (i23 != 9) {
                                                                if (i23 == 4 || i23 == 5 || i23 == 6 || i23 == 7) {
                                                                    dVar.r = 2;
                                                                    break;
                                                                }
                                                            } else {
                                                                dVar.r = 6;
                                                                break;
                                                            }
                                                        } else {
                                                            dVar.r = 1;
                                                            break;
                                                        }
                                                    case 21948:
                                                        eVar.t.u = (int) j5;
                                                        break;
                                                    case 21949:
                                                        eVar.t.v = (int) j5;
                                                        break;
                                                }
                                                break;
                                        }
                                    } else if (j5 != 1) {
                                        am3.a("ContentEncodingScope ", j5);
                                        return 0;
                                    }
                                    z2 = false;
                                } else {
                                    z2 = false;
                                    if (j5 != j) {
                                        am3.a("ContentEncodingOrder ", j5);
                                        return 0;
                                    }
                                }
                                bVar3.e = z2 ? 1 : 0;
                            } else if (i == 3) {
                                long j6 = bVar3.g;
                                if (j6 > 2147483647L) {
                                    throw new r("String element size: " + bVar3.g);
                                }
                                c cVar3 = bVar3.d;
                                int i24 = bVar3.f;
                                int i25 = (int) j6;
                                if (i25 == 0) {
                                    str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                                } else {
                                    byte[] bArr = new byte[i25];
                                    bVar.b(bArr, 0, i25, false);
                                    str = new String(bArr);
                                }
                                e eVar2 = cVar3.a;
                                eVar2.getClass();
                                if (i24 == 134) {
                                    eVar2.t.a = str;
                                } else if (i24 != 17026) {
                                    if (i24 == 2274716) {
                                        eVar2.t.N = str;
                                    }
                                } else if (!"webm".equals(str) && !"matroska".equals(str)) {
                                    throw new r("DocType " + str + " not supported");
                                }
                                z2 = false;
                                bVar3.e = 0;
                            } else if (i == 4) {
                                c cVar4 = bVar3.d;
                                int i26 = bVar3.f;
                                int i27 = (int) bVar3.g;
                                e eVar3 = cVar4.a;
                                if (i26 == 161 || i26 == 163) {
                                    if (eVar3.E == 0) {
                                        bVar2 = bVar3;
                                        eVar3.K = (int) eVar3.b.a(bVar, false, true, 8);
                                        eVar3.L = eVar3.b.c;
                                        eVar3.G = -9223372036854775807L;
                                        eVar3.E = 1;
                                        n nVar = eVar3.g;
                                        nVar.b = 0;
                                        nVar.c = 0;
                                    } else {
                                        bVar2 = bVar3;
                                    }
                                    d dVar2 = (d) eVar3.c.get(eVar3.K);
                                    if (dVar2 == null) {
                                        bVar.a(i27 - eVar3.L);
                                        eVar3.E = 0;
                                        z2 = false;
                                    } else {
                                        if (eVar3.E == 1) {
                                            eVar3.a(bVar, 3);
                                            int i28 = (eVar3.g.a[2] & 6) >> 1;
                                            if (i28 == 0) {
                                                eVar3.I = 1;
                                                int[] iArr = eVar3.J;
                                                if (iArr == null) {
                                                    iArr = new int[1];
                                                } else if (iArr.length < 1) {
                                                    iArr = new int[Math.max(iArr.length * 2, 1)];
                                                }
                                                eVar3.J = iArr;
                                                iArr[0] = (i27 - eVar3.L) - 3;
                                            } else {
                                                if (i26 != 163) {
                                                    z24.a("Lacing only supported in SimpleBlocks.");
                                                    return 0;
                                                }
                                                eVar3.a(bVar, 4);
                                                int i29 = (eVar3.g.a[3] & 255) + 1;
                                                eVar3.I = i29;
                                                int[] iArr2 = eVar3.J;
                                                if (iArr2 == null) {
                                                    iArr2 = new int[i29];
                                                } else {
                                                    if (iArr2.length < i29) {
                                                        i3 = 2;
                                                        iArr2 = new int[Math.max(iArr2.length * 2, i29)];
                                                    }
                                                    eVar3.J = iArr2;
                                                    if (i28 != i3) {
                                                        int i30 = (i27 - eVar3.L) - 4;
                                                        int i31 = eVar3.I;
                                                        Arrays.fill(iArr2, 0, i31, i30 / i31);
                                                        i4 = 8;
                                                        c = 0;
                                                    } else {
                                                        int i32 = 1;
                                                        int i33 = 0;
                                                        if (i28 != 1) {
                                                            if (i28 != 3) {
                                                                z24.a(m.a("Unexpected lacing value: ", i28));
                                                                return 0;
                                                            }
                                                            int i34 = 0;
                                                            int i35 = 0;
                                                            while (true) {
                                                                int i36 = eVar3.I - 1;
                                                                int[] iArr3 = eVar3.J;
                                                                if (i34 < i36) {
                                                                    iArr3[i34] = 0;
                                                                    int i37 = i14 + 1;
                                                                    eVar3.a(bVar, i37);
                                                                    if (eVar3.g.a[i14] == 0) {
                                                                        z24.a("No valid varint length mask found");
                                                                        return 0;
                                                                    }
                                                                    int i38 = 0;
                                                                    while (true) {
                                                                        if (i38 < i13) {
                                                                            int i39 = 1 << (7 - i38);
                                                                            if ((eVar3.g.a[i14] & i39) != 0) {
                                                                                int i40 = i37 + i38;
                                                                                eVar3.a(bVar, i40);
                                                                                i5 = i13;
                                                                                j2 = eVar3.g.a[i14] & b2 & (~i39);
                                                                                while (i37 < i40) {
                                                                                    j2 = (j2 << i5) | (eVar3.g.a[i37] & b2);
                                                                                    i37++;
                                                                                    i40 = i40;
                                                                                    b2 = 255;
                                                                                }
                                                                                i6 = i40;
                                                                                if (i34 > 0) {
                                                                                    j2 -= (1 << ((i38 * 7) + 6)) - 1;
                                                                                }
                                                                            } else {
                                                                                i38++;
                                                                                b2 = 255;
                                                                            }
                                                                        } else {
                                                                            i5 = i13;
                                                                            i6 = i37;
                                                                            j2 = j;
                                                                        }
                                                                    }
                                                                    if (j2 >= -2147483648L && j2 <= 2147483647L) {
                                                                        int i41 = (int) j2;
                                                                        int[] iArr4 = eVar3.J;
                                                                        if (i34 != 0) {
                                                                            i41 += iArr4[i34 - 1];
                                                                        }
                                                                        iArr4[i34] = i41;
                                                                        i35 += i41;
                                                                        i34++;
                                                                        i13 = i5;
                                                                        i14 = i6;
                                                                        b2 = 255;
                                                                    }
                                                                } else {
                                                                    i4 = i13;
                                                                    c = 0;
                                                                    iArr3[i36] = ((i27 - eVar3.L) - i14) - i35;
                                                                }
                                                            }
                                                            z24.a("EBML lacing sample size out of range.");
                                                            return 0;
                                                        }
                                                        int i42 = 0;
                                                        int i43 = 0;
                                                        while (true) {
                                                            int i44 = eVar3.I - i32;
                                                            int[] iArr5 = eVar3.J;
                                                            if (i42 < i44) {
                                                                iArr5[i42] = i33;
                                                                while (true) {
                                                                    i7 = i14 + 1;
                                                                    eVar3.a(bVar, i7);
                                                                    int i45 = eVar3.g.a[i14] & 255;
                                                                    int[] iArr6 = eVar3.J;
                                                                    i8 = iArr6[i42] + i45;
                                                                    iArr6[i42] = i8;
                                                                    if (i45 != 255) {
                                                                        break;
                                                                    }
                                                                    i14 = i7;
                                                                }
                                                                i43 += i8;
                                                                i42++;
                                                                i14 = i7;
                                                                i32 = 1;
                                                                i33 = 0;
                                                            } else {
                                                                iArr5[i44] = ((i27 - eVar3.L) - i14) - i43;
                                                            }
                                                        }
                                                    }
                                                    byte[] bArr2 = eVar3.g.a;
                                                    eVar3.F = eVar3.a((bArr2[1] & 255) | (bArr2[c] << 8)) + eVar3.A;
                                                    byte b3 = eVar3.g.a[2];
                                                    eVar3.M = ((dVar2.c == 2 || (i26 == 163 && (b3 & 128) == 128)) ? 1 : 0) | (!((b3 & 8) == i4) ? Integer.MIN_VALUE : 0);
                                                    eVar3.E = 2;
                                                    eVar3.H = 0;
                                                    i2 = 163;
                                                }
                                                i3 = 2;
                                                eVar3.J = iArr2;
                                                if (i28 != i3) {
                                                }
                                                byte[] bArr22 = eVar3.g.a;
                                                eVar3.F = eVar3.a((bArr22[1] & 255) | (bArr22[c] << 8)) + eVar3.A;
                                                byte b32 = eVar3.g.a[2];
                                                if ((b32 & 8) == i4) {
                                                }
                                                if (dVar2.c == 2) {
                                                    eVar3.M = ((dVar2.c == 2 || (i26 == 163 && (b32 & 128) == 128)) ? 1 : 0) | (!((b32 & 8) == i4) ? Integer.MIN_VALUE : 0);
                                                    eVar3.E = 2;
                                                    eVar3.H = 0;
                                                    i2 = 163;
                                                }
                                            }
                                            i4 = 8;
                                            c = 0;
                                            byte[] bArr222 = eVar3.g.a;
                                            eVar3.F = eVar3.a((bArr222[1] & 255) | (bArr222[c] << 8)) + eVar3.A;
                                            byte b322 = eVar3.g.a[2];
                                            if ((b322 & 8) == i4) {
                                            }
                                        } else {
                                            i2 = 163;
                                        }
                                        if (i26 == i2) {
                                            while (true) {
                                                int i46 = eVar3.H;
                                                if (i46 < eVar3.I) {
                                                    eVar3.a(bVar, dVar2, eVar3.J[i46]);
                                                    eVar3.a(dVar2, eVar3.F + ((eVar3.H * dVar2.d) / 1000));
                                                    eVar3.H++;
                                                } else {
                                                    z2 = false;
                                                    eVar3.E = 0;
                                                }
                                            }
                                        } else {
                                            z2 = false;
                                            eVar3.a(bVar, dVar2, eVar3.J[0]);
                                        }
                                    }
                                    bVar3 = bVar2;
                                } else {
                                    if (i26 == 16981) {
                                        z3 = false;
                                        byte[] bArr3 = new byte[i27];
                                        eVar3.t.f = bArr3;
                                        bVar.b(bArr3, 0, i27, false);
                                    } else if (i26 == 18402) {
                                        z3 = false;
                                        byte[] bArr4 = new byte[i27];
                                        eVar3.t.g = bArr4;
                                        bVar.b(bArr4, 0, i27, false);
                                    } else if (i26 == 21419) {
                                        z3 = false;
                                        Arrays.fill(eVar3.i.a, (byte) 0);
                                        bVar.b(eVar3.i.a, 4 - i27, i27, false);
                                        eVar3.i.e(0);
                                        eVar3.v = (int) eVar3.i.k();
                                    } else if (i26 == 25506) {
                                        z3 = false;
                                        byte[] bArr5 = new byte[i27];
                                        eVar3.t.h = bArr5;
                                        bVar.b(bArr5, 0, i27, false);
                                    } else {
                                        if (i26 != 30322) {
                                            eVar3.getClass();
                                            z24.a(m.a("Unexpected id: ", i26));
                                            return 0;
                                        }
                                        byte[] bArr6 = new byte[i27];
                                        eVar3.t.o = bArr6;
                                        z3 = false;
                                        bVar.b(bArr6, 0, i27, false);
                                    }
                                    z2 = z3;
                                }
                                bVar3.e = z2 ? 1 : 0;
                            } else {
                                if (i != 5) {
                                    z24.a(m.a("Invalid element type ", i));
                                    return 0;
                                }
                                long j7 = bVar3.g;
                                if (j7 != 4 && j7 != 8) {
                                    throw new r("Invalid float size: " + bVar3.g);
                                }
                                c cVar5 = bVar3.d;
                                int i47 = bVar3.f;
                                int i48 = (int) j7;
                                bVar.b(bVar3.a, 0, i48, false);
                                long j8 = j;
                                for (int i49 = 0; i49 < i48; i49++) {
                                    j8 = (j8 << 8) | (bVar3.a[i49] & 255);
                                }
                                double dIntBitsToFloat = i48 == 4 ? Float.intBitsToFloat((int) j8) : Double.longBitsToDouble(j8);
                                e eVar4 = cVar5.a;
                                if (i47 == 181) {
                                    eVar4.t.I = (int) dIntBitsToFloat;
                                } else if (i47 != 17545) {
                                    switch (i47) {
                                        case 21969:
                                            eVar4.t.w = (float) dIntBitsToFloat;
                                            break;
                                        case 21970:
                                            eVar4.t.x = (float) dIntBitsToFloat;
                                            break;
                                        case 21971:
                                            eVar4.t.y = (float) dIntBitsToFloat;
                                            break;
                                        case 21972:
                                            eVar4.t.z = (float) dIntBitsToFloat;
                                            break;
                                        case 21973:
                                            eVar4.t.A = (float) dIntBitsToFloat;
                                            break;
                                        case 21974:
                                            eVar4.t.B = (float) dIntBitsToFloat;
                                            break;
                                        case 21975:
                                            eVar4.t.C = (float) dIntBitsToFloat;
                                            break;
                                        case 21976:
                                            eVar4.t.D = (float) dIntBitsToFloat;
                                            break;
                                        case 21977:
                                            eVar4.t.E = (float) dIntBitsToFloat;
                                            break;
                                        case 21978:
                                            eVar4.t.F = (float) dIntBitsToFloat;
                                            break;
                                        default:
                                            eVar4.getClass();
                                            break;
                                    }
                                } else {
                                    eVar4.r = (long) dIntBitsToFloat;
                                }
                                z2 = false;
                                bVar3.e = 0;
                            }
                        } else {
                            long j9 = bVar.c;
                            bVar3.b.add(new a(bVar3.f, bVar3.g + j9));
                            c cVar6 = bVar3.d;
                            int i50 = bVar3.f;
                            long j10 = bVar3.g;
                            e eVar5 = cVar6.a;
                            eVar5.getClass();
                            if (i50 == 160) {
                                z2 = false;
                                eVar5.X = false;
                            } else if (i50 == 174) {
                                z2 = false;
                                eVar5.t = new d();
                            } else if (i50 != 187) {
                                if (i50 == 19899) {
                                    eVar5.v = -1;
                                    eVar5.w = -1L;
                                } else if (i50 == 20533) {
                                    eVar5.t.e = true;
                                } else if (i50 == 21968) {
                                    eVar5.t.q = true;
                                } else if (i50 == 408125543) {
                                    long j11 = eVar5.p;
                                    if (j11 != -1 && j11 != j9) {
                                        z24.a("Multiple Segment elements not supported");
                                        return 0;
                                    }
                                    eVar5.p = j9;
                                    eVar5.o = j10;
                                } else if (i50 == 475249515) {
                                    eVar5.B = new com.fyber.inneractive.sdk.player.exoplayer2.util.g();
                                    eVar5.C = new com.fyber.inneractive.sdk.player.exoplayer2.util.g();
                                } else if (i50 == 524531317 && !eVar5.u) {
                                    if (!eVar5.d || eVar5.y == -1) {
                                        eVar5.Y.a(new p(eVar5.s));
                                        eVar5.u = true;
                                    } else {
                                        eVar5.x = true;
                                    }
                                }
                                z2 = false;
                            } else {
                                z2 = false;
                                eVar5.D = false;
                            }
                            bVar3.e = z2 ? 1 : 0;
                        }
                        z4 = true;
                    } else {
                        bVar.a((int) bVar3.g);
                        bVar3.e = 0;
                        i11 = 0;
                    }
                } else {
                    c cVar7 = bVar3.d;
                    int i51 = ((a) bVar3.b.pop()).a;
                    e eVar6 = cVar7.a;
                    if (i51 == 160) {
                        int i52 = i11;
                        if (eVar6.E == 2) {
                            if (!eVar6.X) {
                                eVar6.M |= 1;
                            }
                            eVar6.a((d) eVar6.c.get(eVar6.K), eVar6.F);
                            eVar6.E = i52;
                        }
                    } else if (i51 == 174) {
                        String str2 = eVar6.t.a;
                        if ("V_VP8".equals(str2) || "V_VP9".equals(str2) || "V_MPEG2".equals(str2) || "V_MPEG4/ISO/SP".equals(str2) || "V_MPEG4/ISO/ASP".equals(str2) || "V_MPEG4/ISO/AP".equals(str2) || "V_MPEG4/ISO/AVC".equals(str2) || "V_MPEGH/ISO/HEVC".equals(str2) || "V_MS/VFW/FOURCC".equals(str2) || "V_THEORA".equals(str2) || "A_OPUS".equals(str2) || "A_VORBIS".equals(str2) || "A_AAC".equals(str2) || "A_MPEG/L2".equals(str2) || "A_MPEG/L3".equals(str2) || "A_AC3".equals(str2) || "A_EAC3".equals(str2) || "A_TRUEHD".equals(str2) || "A_DTS".equals(str2) || "A_DTS/EXPRESS".equals(str2) || "A_DTS/LOSSLESS".equals(str2) || "A_FLAC".equals(str2) || "A_MS/ACM".equals(str2) || "A_PCM/INT/LIT".equals(str2) || "S_TEXT/UTF8".equals(str2) || "S_VOBSUB".equals(str2) || "S_HDMV/PGS".equals(str2) || "S_DVBSUB".equals(str2)) {
                            d dVar3 = eVar6.t;
                            dVar3.a(eVar6.Y, dVar3.b);
                            SparseArray sparseArray = eVar6.c;
                            d dVar4 = eVar6.t;
                            sparseArray.put(dVar4.b, dVar4);
                        }
                        eVar6.t = null;
                    } else {
                        if (i51 == 19899) {
                            int i53 = i11;
                            int i54 = eVar6.v;
                            if (i54 != -1) {
                                long j12 = eVar6.w;
                                if (j12 != -1) {
                                    if (i54 == 475249515) {
                                        eVar6.y = j12;
                                    }
                                }
                            }
                            z24.a("Mandatory element SeekID or SeekPosition not found");
                            return i53;
                        }
                        if (i51 == 25152) {
                            int i55 = i11;
                            d dVar5 = eVar6.t;
                            if (dVar5.e) {
                                byte[] bArr7 = dVar5.g;
                                if (bArr7 == null) {
                                    z24.a("Encrypted Track found but ContentEncKeyID was not found");
                                    return i55;
                                }
                                dVar5.i = new com.fyber.inneractive.sdk.player.exoplayer2.drm.d(true, new com.fyber.inneractive.sdk.player.exoplayer2.drm.c(com.fyber.inneractive.sdk.player.exoplayer2.b.b, MimeTypes.VIDEO_WEBM, bArr7));
                            }
                        } else if (i51 == 28032) {
                            int i56 = i11;
                            d dVar6 = eVar6.t;
                            if (dVar6.e && dVar6.f != null) {
                                z24.a("Combining encryption and compression is not supported");
                                return i56;
                            }
                        } else if (i51 == 357149030) {
                            if (eVar6.q == -9223372036854775807L) {
                                eVar6.q = 1000000L;
                            }
                            long j13 = eVar6.r;
                            if (j13 != -9223372036854775807L) {
                                eVar6.s = eVar6.a(j13);
                            }
                        } else if (i51 == 374648427) {
                            int i57 = i11;
                            if (eVar6.c.size() == 0) {
                                z24.a("No valid tracks were found");
                                return i57;
                            }
                            eVar6.Y.b();
                        } else if (i51 != 475249515) {
                            eVar6.getClass();
                        } else if (!eVar6.u) {
                            j jVar = eVar6.Y;
                            if (eVar6.p == -1 || eVar6.s == -9223372036854775807L || (gVar = eVar6.B) == null || (i10 = gVar.a) == 0 || (gVar2 = eVar6.C) == null || gVar2.a != i10) {
                                eVar6.B = null;
                                eVar6.C = null;
                                pVar = new p(eVar6.s);
                            } else {
                                int[] iArr7 = new int[i10];
                                long[] jArr2 = new long[i10];
                                long[] jArr3 = new long[i10];
                                long[] jArr4 = new long[i10];
                                int i58 = i11;
                                while (i58 < i10) {
                                    com.fyber.inneractive.sdk.player.exoplayer2.util.g gVar3 = eVar6.B;
                                    int i59 = i11;
                                    if (i58 < 0) {
                                        gVar3.getClass();
                                    } else if (i58 < gVar3.a) {
                                        jArr4[i58] = gVar3.b[i58];
                                        int i60 = i10;
                                        long j14 = eVar6.p;
                                        com.fyber.inneractive.sdk.player.exoplayer2.util.g gVar4 = eVar6.C;
                                        if (i58 < 0) {
                                            gVar4.getClass();
                                        } else if (i58 < gVar4.a) {
                                            jArr2[i58] = gVar4.b[i58] + j14;
                                            i58++;
                                            i10 = i60;
                                            i11 = i59;
                                        }
                                        lt3.a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.l.a("Invalid index ", i58, ", size is "), gVar4.a);
                                        return i59;
                                    }
                                    lt3.a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.l.a("Invalid index ", i58, ", size is "), gVar3.a);
                                    return i59;
                                }
                                int i61 = i10;
                                while (true) {
                                    int i62 = i61 - 1;
                                    if (i11 < i62) {
                                        int i63 = i11 + 1;
                                        iArr7[i11] = (int) (jArr2[i63] - jArr2[i11]);
                                        jArr3[i11] = jArr4[i63] - jArr4[i11];
                                        i11 = i63;
                                    } else {
                                        iArr7[i62] = (int) ((eVar6.p + eVar6.o) - jArr2[i62]);
                                        jArr3[i62] = eVar6.s - jArr4[i62];
                                        eVar6.B = null;
                                        eVar6.C = null;
                                        pVar = new com.fyber.inneractive.sdk.player.exoplayer2.extractor.a(iArr7, jArr2, jArr3, jArr4);
                                    }
                                }
                            }
                            jVar.a(pVar);
                            eVar6.u = true;
                        }
                    }
                    z4 = true;
                }
            }
        }
        int i64 = i11;
        if (z4) {
            return i64;
        }
        return -1;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(j jVar) {
        this.Y = jVar;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final void a(long j, long j2) {
        this.A = -9223372036854775807L;
        this.E = 0;
        b bVar = this.a;
        bVar.e = 0;
        bVar.b.clear();
        g gVar = bVar.c;
        gVar.b = 0;
        gVar.c = 0;
        g gVar2 = this.b;
        gVar2.b = 0;
        gVar2.c = 0;
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        n nVar = this.j;
        nVar.b = 0;
        nVar.c = 0;
    }

    @Override // com.fyber.inneractive.sdk.player.exoplayer2.extractor.i
    public final boolean a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar) throws InterruptedException, EOFException {
        f fVar = new f();
        long j = bVar.b;
        long j2 = 1024;
        if (j != -1 && j <= 1024) {
            j2 = j;
        }
        int i = (int) j2;
        bVar.a(fVar.a.a, 0, 4, false);
        long jK = fVar.a.k();
        fVar.b = 4;
        while (true) {
            if (jK != 440786851) {
                int i2 = fVar.b + 1;
                fVar.b = i2;
                if (i2 == i) {
                    break;
                }
                bVar.a(fVar.a.a, 0, 1, false);
                jK = ((jK << 8) & (-256)) | (fVar.a.a[0] & 255);
            } else {
                long jA = fVar.a(bVar);
                long j3 = fVar.b;
                if (jA != Long.MIN_VALUE && (j == -1 || j3 + jA < j)) {
                    while (true) {
                        long j4 = fVar.b;
                        long j5 = j3 + jA;
                        if (j4 < j5) {
                            if (fVar.a(bVar) == Long.MIN_VALUE) {
                                break;
                            }
                            long jA2 = fVar.a(bVar);
                            if (jA2 < 0 || jA2 > 2147483647L) {
                                break;
                            }
                            if (jA2 != 0) {
                                bVar.a((int) jA2, false);
                                fVar.b = (int) (fVar.b + jA2);
                            }
                        } else if (j4 == j5) {
                            return true;
                        }
                    }
                }
            }
        }
        return false;
    }

    public final void a(d dVar, long j) {
        byte[] bArrB;
        if ("S_TEXT/UTF8".equals(dVar.a)) {
            byte[] bArr = this.k.a;
            long j2 = this.G;
            if (j2 == -9223372036854775807L) {
                bArrB = a0;
            } else {
                int i = (int) (j2 / 3600000000L);
                long j3 = j2 - (i * 3600000000L);
                int i2 = (int) (j3 / 60000000);
                long j4 = j3 - (60000000 * i2);
                bArrB = z.b(String.format(Locale.US, "%02d:%02d:%02d,%03d", Integer.valueOf(i), Integer.valueOf(i2), Integer.valueOf((int) (j4 / 1000000)), Integer.valueOf((int) ((j4 - (1000000 * r5)) / 1000))));
            }
            System.arraycopy(bArrB, 0, bArr, 19, 12);
            com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = dVar.O;
            n nVar = this.k;
            rVar.a(nVar.c, nVar);
            this.V += this.k.c;
        }
        dVar.O.a(j, this.M, this.V, 0, dVar.g);
        this.W = true;
        this.N = 0;
        this.V = 0;
        this.U = 0;
        this.O = false;
        this.P = false;
        this.R = false;
        this.T = 0;
        this.S = (byte) 0;
        this.Q = false;
        n nVar2 = this.j;
        nVar2.b = 0;
        nVar2.c = 0;
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, int i) throws InterruptedException, EOFException {
        n nVar = this.g;
        if (nVar.c >= i) {
            return;
        }
        if (nVar.a() < i) {
            n nVar2 = this.g;
            byte[] bArr = nVar2.a;
            byte[] bArrCopyOf = Arrays.copyOf(bArr, Math.max(bArr.length * 2, i));
            int i2 = this.g.c;
            nVar2.a = bArrCopyOf;
            nVar2.c = i2;
            nVar2.b = 0;
        }
        n nVar3 = this.g;
        byte[] bArr2 = nVar3.a;
        int i3 = nVar3.c;
        bVar.b(bArr2, i3, i - i3, false);
        this.g.d(i);
    }

    public final void a(com.fyber.inneractive.sdk.player.exoplayer2.extractor.b bVar, d dVar, int i) throws InterruptedException, r, EOFException {
        int iA;
        int iA2;
        int i2;
        if ("S_TEXT/UTF8".equals(dVar.a)) {
            byte[] bArr = Z;
            int i3 = i + 32;
            if (this.k.a() < i3) {
                this.k.a = Arrays.copyOf(bArr, i3 + i);
            }
            bVar.b(this.k.a, 32, i, false);
            this.k.e(0);
            this.k.d(i3);
            return;
        }
        com.fyber.inneractive.sdk.player.exoplayer2.extractor.r rVar = dVar.O;
        if (!this.O) {
            if (dVar.e) {
                this.M &= -1073741825;
                if (!this.P) {
                    bVar.b(this.g.a, 0, 1, false);
                    this.N++;
                    byte b = this.g.a[0];
                    if ((b & 128) != 128) {
                        this.S = b;
                        this.P = true;
                    } else {
                        z24.a("Extension bit is set in signal byte");
                        return;
                    }
                }
                byte b2 = this.S;
                if ((b2 & 1) == 1) {
                    boolean z = (b2 & 2) == 2;
                    this.M |= 1073741824;
                    if (!this.Q) {
                        bVar.b(this.l.a, 0, 8, false);
                        this.N += 8;
                        this.Q = true;
                        n nVar = this.g;
                        nVar.a[0] = (byte) ((z ? 128 : 0) | 8);
                        nVar.e(0);
                        rVar.a(1, this.g);
                        this.V++;
                        this.l.e(0);
                        rVar.a(8, this.l);
                        this.V += 8;
                    }
                    if (z) {
                        if (!this.R) {
                            bVar.b(this.g.a, 0, 1, false);
                            this.N++;
                            this.g.e(0);
                            this.T = this.g.j();
                            this.R = true;
                        }
                        int i4 = this.T * 4;
                        this.g.c(i4);
                        bVar.b(this.g.a, 0, i4, false);
                        this.N += i4;
                        short s = (short) ((this.T / 2) + 1);
                        int i5 = (s * 6) + 2;
                        ByteBuffer byteBuffer = this.n;
                        if (byteBuffer == null || byteBuffer.capacity() < i5) {
                            this.n = ByteBuffer.allocate(i5);
                        }
                        this.n.position(0);
                        this.n.putShort(s);
                        int i6 = 0;
                        int i7 = 0;
                        while (true) {
                            i2 = this.T;
                            if (i6 >= i2) {
                                break;
                            }
                            int iM = this.g.m();
                            int i8 = i6 % 2;
                            ByteBuffer byteBuffer2 = this.n;
                            if (i8 == 0) {
                                byteBuffer2.putShort((short) (iM - i7));
                            } else {
                                byteBuffer2.putInt(iM - i7);
                            }
                            i6++;
                            i7 = iM;
                        }
                        int i9 = (i - this.N) - i7;
                        int i10 = i2 % 2;
                        ByteBuffer byteBuffer3 = this.n;
                        if (i10 == 1) {
                            byteBuffer3.putInt(i9);
                        } else {
                            byteBuffer3.putShort((short) i9);
                            this.n.putInt(0);
                        }
                        n nVar2 = this.m;
                        nVar2.a = this.n.array();
                        nVar2.c = i5;
                        nVar2.b = 0;
                        rVar.a(i5, this.m);
                        this.V += i5;
                    }
                }
            } else {
                byte[] bArr2 = dVar.f;
                if (bArr2 != null) {
                    n nVar3 = this.j;
                    int length = bArr2.length;
                    nVar3.a = bArr2;
                    nVar3.c = length;
                    nVar3.b = 0;
                }
            }
            this.O = true;
        }
        int i11 = i + this.j.c;
        if (!"V_MPEG4/ISO/AVC".equals(dVar.a) && !"V_MPEGH/ISO/HEVC".equals(dVar.a)) {
            while (true) {
                int i12 = this.N;
                if (i12 >= i11) {
                    break;
                }
                int i13 = i11 - i12;
                n nVar4 = this.j;
                int i14 = nVar4.c - nVar4.b;
                if (i14 > 0) {
                    iA2 = Math.min(i13, i14);
                    rVar.a(iA2, this.j);
                } else {
                    iA2 = rVar.a(bVar, i13, false);
                }
                this.N += iA2;
                this.V += iA2;
            }
        } else {
            byte[] bArr3 = this.f.a;
            bArr3[0] = 0;
            bArr3[1] = 0;
            bArr3[2] = 0;
            int i15 = dVar.P;
            int i16 = 4 - i15;
            while (this.N < i11) {
                int i17 = this.U;
                n nVar5 = this.j;
                if (i17 == 0) {
                    int iMin = Math.min(i15, nVar5.c - nVar5.b);
                    bVar.b(bArr3, i16 + iMin, i15 - iMin, false);
                    if (iMin > 0) {
                        this.j.a(bArr3, i16, iMin);
                    }
                    this.N += i15;
                    this.f.e(0);
                    this.U = this.f.m();
                    this.e.e(0);
                    rVar.a(4, this.e);
                    this.V += 4;
                } else {
                    int i18 = nVar5.c - nVar5.b;
                    if (i18 > 0) {
                        iA = Math.min(i17, i18);
                        rVar.a(iA, this.j);
                    } else {
                        iA = rVar.a(bVar, i17, false);
                    }
                    this.N += iA;
                    this.V += iA;
                    this.U = i17 - iA;
                }
            }
        }
        if ("A_VORBIS".equals(dVar.a)) {
            this.h.e(0);
            rVar.a(4, this.h);
            this.V += 4;
        }
    }

    public final long a(long j) throws r {
        long j2 = this.q;
        if (j2 != -9223372036854775807L) {
            return z.a(j, j2, 1000L);
        }
        z24.a("Can't scale timecode prior to timecodeScale being set.");
        return 0L;
    }
}
