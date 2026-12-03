package com.fyber.inneractive.sdk.player.exoplayer2.extractor.mkv;

import android.util.Log;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.j;
import com.fyber.inneractive.sdk.player.exoplayer2.extractor.r;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.util.i;
import com.fyber.inneractive.sdk.player.exoplayer2.util.n;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import com.unity3d.services.core.device.MimeTypes;
import defpackage.z24;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public boolean L;
    public r O;
    public int P;
    public String a;
    public int b;
    public int c;
    public int d;
    public boolean e;
    public byte[] f;
    public byte[] g;
    public byte[] h;
    public com.fyber.inneractive.sdk.player.exoplayer2.drm.d i;
    public int j = -1;
    public int k = -1;
    public int l = -1;
    public int m = -1;
    public int n = 0;
    public byte[] o = null;
    public int p = -1;
    public boolean q = false;
    public int r = -1;
    public int s = -1;
    public int t = -1;
    public int u = 1000;
    public int v = 200;
    public float w = -1.0f;
    public float x = -1.0f;
    public float y = -1.0f;
    public float z = -1.0f;
    public float A = -1.0f;
    public float B = -1.0f;
    public float C = -1.0f;
    public float D = -1.0f;
    public float E = -1.0f;
    public float F = -1.0f;
    public int G = 1;
    public int H = -1;
    public int I = 8000;
    public long J = 0;
    public long K = 0;
    public boolean M = true;
    public String N = "eng";

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:237:0x0427  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x0429  */
    /* JADX WARN: Removed duplicated region for block: B:241:0x0438  */
    /* JADX WARN: Removed duplicated region for block: B:242:0x0461  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x001e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(j jVar, int i) {
        char c;
        List listSingletonList;
        String str;
        int iA;
        List list;
        int i2;
        String str2;
        List list2;
        String str3;
        int i3;
        List listSingletonList2;
        List list3;
        String str4;
        int i4;
        int i5;
        o oVar;
        int i6;
        com.fyber.inneractive.sdk.player.exoplayer2.video.c cVar;
        byte[] bArr;
        int i7;
        String str5 = this.a;
        str5.getClass();
        int i8 = 2;
        switch (str5.hashCode()) {
            case -2095576542:
                if (str5.equals("V_MPEG4/ISO/AP")) {
                    c = 0;
                    break;
                } else {
                    c = '\uffff';
                    break;
                }
            case -2095575984:
                if (str5.equals("V_MPEG4/ISO/SP")) {
                    c = 1;
                    break;
                }
                break;
            case -1985379776:
                if (str5.equals("A_MS/ACM")) {
                    c = 2;
                    break;
                }
                break;
            case -1784763192:
                if (str5.equals("A_TRUEHD")) {
                    c = 3;
                    break;
                }
                break;
            case -1730367663:
                if (str5.equals("A_VORBIS")) {
                    c = 4;
                    break;
                }
                break;
            case -1482641358:
                if (str5.equals("A_MPEG/L2")) {
                    c = 5;
                    break;
                }
                break;
            case -1482641357:
                if (str5.equals("A_MPEG/L3")) {
                    c = 6;
                    break;
                }
                break;
            case -1373388978:
                if (str5.equals("V_MS/VFW/FOURCC")) {
                    c = 7;
                    break;
                }
                break;
            case -933872740:
                if (str5.equals("S_DVBSUB")) {
                    c = '\b';
                    break;
                }
                break;
            case -538363189:
                if (str5.equals("V_MPEG4/ISO/ASP")) {
                    c = '\t';
                    break;
                }
                break;
            case -538363109:
                if (str5.equals("V_MPEG4/ISO/AVC")) {
                    c = '\n';
                    break;
                }
                break;
            case -425012669:
                if (str5.equals("S_VOBSUB")) {
                    c = 11;
                    break;
                }
                break;
            case -356037306:
                if (str5.equals("A_DTS/LOSSLESS")) {
                    c = '\f';
                    break;
                }
                break;
            case 62923557:
                if (str5.equals("A_AAC")) {
                    c = '\r';
                    break;
                }
                break;
            case 62923603:
                if (str5.equals("A_AC3")) {
                    c = 14;
                    break;
                }
                break;
            case 62927045:
                if (str5.equals("A_DTS")) {
                    c = 15;
                    break;
                }
                break;
            case 82338133:
                if (str5.equals("V_VP8")) {
                    c = 16;
                    break;
                }
                break;
            case 82338134:
                if (str5.equals("V_VP9")) {
                    c = 17;
                    break;
                }
                break;
            case 99146302:
                if (str5.equals("S_HDMV/PGS")) {
                    c = 18;
                    break;
                }
                break;
            case 444813526:
                if (str5.equals("V_THEORA")) {
                    c = 19;
                    break;
                }
                break;
            case 542569478:
                if (str5.equals("A_DTS/EXPRESS")) {
                    c = 20;
                    break;
                }
                break;
            case 725957860:
                if (str5.equals("A_PCM/INT/LIT")) {
                    c = 21;
                    break;
                }
                break;
            case 855502857:
                if (str5.equals("V_MPEGH/ISO/HEVC")) {
                    c = 22;
                    break;
                }
                break;
            case 1422270023:
                if (str5.equals("S_TEXT/UTF8")) {
                    c = 23;
                    break;
                }
                break;
            case 1809237540:
                if (str5.equals("V_MPEG2")) {
                    c = 24;
                    break;
                }
                break;
            case 1950749482:
                if (str5.equals("A_EAC3")) {
                    c = 25;
                    break;
                }
                break;
            case 1950789798:
                if (str5.equals("A_FLAC")) {
                    c = 26;
                    break;
                }
                break;
            case 1951062397:
                if (str5.equals("A_OPUS")) {
                    c = 27;
                    break;
                }
                break;
        }
        String str6 = "video/x-unknown";
        String str7 = "audio/raw";
        switch (c) {
            case 0:
            case 1:
            case '\t':
                byte[] bArr2 = this.h;
                listSingletonList = bArr2 == null ? null : Collections.singletonList(bArr2);
                str = "video/mp4v-es";
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i9 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                    oVar = o.a(Integer.toString(i), str2, -1, i3, this.G, this.I, i5, -1, -1, list2, this.i, i9, this.N, null);
                    i8 = 1;
                } else {
                    int i10 = i3;
                    if (MimeTypes.BASE_TYPE_VIDEO.equals(i.b(str2))) {
                        if (this.n == 0) {
                            int i11 = this.l;
                            i6 = -1;
                            if (i11 == -1) {
                                i11 = this.j;
                            }
                            this.l = i11;
                            int i12 = this.m;
                            if (i12 == -1) {
                                i12 = this.k;
                            }
                            this.m = i12;
                        } else {
                            i6 = -1;
                        }
                        float f = (this.l == i6 || (i7 = this.m) == i6) ? -1.0f : (this.k * r1) / (this.j * i7);
                        if (this.q) {
                            if (this.w == -1.0f || this.x == -1.0f || this.y == -1.0f || this.z == -1.0f || this.A == -1.0f || this.B == -1.0f || this.C == -1.0f || this.D == -1.0f || this.E == -1.0f || this.F == -1.0f) {
                                bArr = null;
                            } else {
                                bArr = new byte[25];
                                ByteBuffer byteBufferWrap = ByteBuffer.wrap(bArr);
                                byteBufferWrap.put((byte) 0);
                                byteBufferWrap.putShort((short) ((this.w * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.x * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.y * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.z * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.A * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.B * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.C * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) ((this.D * 50000.0f) + 0.5f));
                                byteBufferWrap.putShort((short) (this.E + 0.5f));
                                byteBufferWrap.putShort((short) (this.F + 0.5f));
                                byteBufferWrap.putShort((short) this.u);
                                byteBufferWrap.putShort((short) this.v);
                            }
                            cVar = new com.fyber.inneractive.sdk.player.exoplayer2.video.c(this.r, this.t, this.s, bArr);
                        } else {
                            cVar = null;
                        }
                        oVar = o.a(Integer.toString(i), str2, i10, this.j, this.k, list2, -1, f, this.o, this.p, cVar, this.i);
                    } else {
                        String str8 = str2;
                        if ("application/x-subrip".equals(str8)) {
                            oVar = o.a(Integer.toString(i), str8, i9, this.N, -1, this.i, Long.MAX_VALUE, Collections.EMPTY_LIST);
                            i8 = 3;
                        } else if (!"application/vobsub".equals(str8) && !"application/pgs".equals(str8) && !"application/dvbsubs".equals(str8)) {
                            z24.a("Unexpected MIME type.");
                            return;
                        } else {
                            i8 = 3;
                            oVar = new o(Integer.toString(i), null, str8, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, this.N, -1, Long.MAX_VALUE, list2, this.i, null);
                        }
                    }
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA = jVar.a(this.b, i8);
                this.O = gVarA;
                gVarA.a(oVar);
                return;
            case 2:
                n nVar = new n(this.h);
                try {
                    int iF = nVar.f();
                    if (iF != 1) {
                        if (iF == 65534) {
                            nVar.e(24);
                            long jG = nVar.g();
                            UUID uuid = e.b0;
                            if (jG == uuid.getMostSignificantBits()) {
                                if (nVar.g() == uuid.getLeastSignificantBits()) {
                                }
                                str6 = "audio/x-unknown";
                                list = null;
                                iA = -1;
                                str7 = str6;
                                i4 = iA;
                                listSingletonList = list;
                                str = str7;
                                list2 = listSingletonList;
                                str2 = str;
                                i5 = i4;
                                i3 = -1;
                                int i92 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                                }
                                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2 = jVar.a(this.b, i8);
                                this.O = gVarA2;
                                gVarA2.a(oVar);
                                return;
                            }
                        }
                        Log.w("MatroskaExtractor", "Non-PCM MS/ACM is unsupported. Setting mimeType to audio/x-unknown");
                        str6 = "audio/x-unknown";
                        list = null;
                        iA = -1;
                        str7 = str6;
                        i4 = iA;
                        listSingletonList = list;
                        str = str7;
                        list2 = listSingletonList;
                        str2 = str;
                        i5 = i4;
                        i3 = -1;
                        int i922 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                        if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                        }
                        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22 = jVar.a(this.b, i8);
                        this.O = gVarA22;
                        gVarA22.a(oVar);
                        return;
                    }
                    iA = z.a(this.H);
                    if (iA != 0) {
                        str6 = "audio/raw";
                        list = null;
                        str7 = str6;
                        i4 = iA;
                        listSingletonList = list;
                        str = str7;
                        list2 = listSingletonList;
                        str2 = str;
                        i5 = i4;
                        i3 = -1;
                        int i9222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                        if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                        }
                        com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222 = jVar.a(this.b, i8);
                        this.O = gVarA222;
                        gVarA222.a(oVar);
                        return;
                    }
                    Log.w("MatroskaExtractor", "Unsupported PCM bit depth: " + this.H + ". Setting mimeType to audio/x-unknown");
                    str6 = "audio/x-unknown";
                    list = null;
                    iA = -1;
                    str7 = str6;
                    i4 = iA;
                    listSingletonList = list;
                    str = str7;
                    list2 = listSingletonList;
                    str2 = str;
                    i5 = i4;
                    i3 = -1;
                    int i92222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                    if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222 = jVar.a(this.b, i8);
                    this.O = gVarA2222;
                    gVarA2222.a(oVar);
                    return;
                } catch (ArrayIndexOutOfBoundsException unused) {
                    z24.a("Error parsing MS/ACM codec private");
                    return;
                }
            case 3:
                str6 = "audio/true-hd";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222 = jVar.a(this.b, i8);
                this.O = gVarA22222;
                gVarA22222.a(oVar);
                return;
            case 4:
                byte[] bArr3 = this.h;
                try {
                    if (bArr3[0] != 2) {
                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Error parsing vorbis codec private");
                    }
                    int i13 = 1;
                    int i14 = 0;
                    while (true) {
                        int i15 = bArr3[i13];
                        int i16 = -1;
                        if (i15 == -1) {
                            i14 += 255;
                            i13++;
                        } else {
                            int i17 = i13 + 1;
                            int i18 = i14 + i15;
                            int i19 = 0;
                            while (true) {
                                int i20 = bArr3[i17];
                                if (i20 != i16) {
                                    int i21 = i17 + 1;
                                    int i22 = i19 + i20;
                                    if (bArr3[i21] != 1) {
                                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Error parsing vorbis codec private");
                                    }
                                    byte[] bArr4 = new byte[i18];
                                    System.arraycopy(bArr3, i21, bArr4, 0, i18);
                                    int i23 = i21 + i18;
                                    if (bArr3[i23] != 3) {
                                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Error parsing vorbis codec private");
                                    }
                                    int i24 = i23 + i22;
                                    if (bArr3[i24] != 5) {
                                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Error parsing vorbis codec private");
                                    }
                                    byte[] bArr5 = new byte[bArr3.length - i24];
                                    System.arraycopy(bArr3, i24, bArr5, 0, bArr3.length - i24);
                                    ArrayList arrayList = new ArrayList(2);
                                    arrayList.add(bArr4);
                                    arrayList.add(bArr5);
                                    i2 = 8192;
                                    str2 = "audio/vorbis";
                                    list2 = arrayList;
                                    i3 = i2;
                                    i5 = -1;
                                    int i9222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                                    if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                                    }
                                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222 = jVar.a(this.b, i8);
                                    this.O = gVarA222222;
                                    gVarA222222.a(oVar);
                                    return;
                                }
                                i19 += 255;
                                i17++;
                                i16 = -1;
                            }
                        }
                    }
                } catch (ArrayIndexOutOfBoundsException unused2) {
                    z24.a("Error parsing vorbis codec private");
                    return;
                }
                break;
            case 5:
                str3 = "audio/mpeg-L2";
                str2 = str3;
                list2 = null;
                i3 = 4096;
                i5 = -1;
                int i92222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222;
                gVarA2222222.a(oVar);
                return;
            case 6:
                str3 = "audio/mpeg";
                str2 = str3;
                list2 = null;
                i3 = 4096;
                i5 = -1;
                int i922222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222;
                gVarA22222222.a(oVar);
                return;
            case 7:
                byte[] bArr6 = this.h;
                try {
                    if (16 > bArr6.length) {
                        throw new IllegalArgumentException();
                    }
                    if (((bArr6[16] & 255) | ((bArr6[17] & 255) << 8) | ((bArr6[18] & 255) << 16) | ((bArr6[19] & 255) << 24)) == 826496599) {
                        for (int i25 = 40; i25 < bArr6.length - 4; i25++) {
                            if (bArr6[i25] == 0 && bArr6[i25 + 1] == 0 && bArr6[i25 + 2] == 1 && bArr6[i25 + 3] == 15) {
                                listSingletonList2 = Collections.singletonList(Arrays.copyOfRange(bArr6, i25, bArr6.length));
                            }
                        }
                        throw new com.fyber.inneractive.sdk.player.exoplayer2.r("Failed to find FourCC VC1 initialization data");
                    }
                    listSingletonList2 = null;
                    if (listSingletonList2 != null) {
                        str6 = "video/wvc1";
                    } else {
                        Log.w("MatroskaExtractor", "Unsupported FourCC. Setting mimeType to video/x-unknown");
                    }
                    list = listSingletonList2;
                    iA = -1;
                    str7 = str6;
                    i4 = iA;
                    listSingletonList = list;
                    str = str7;
                    list2 = listSingletonList;
                    str2 = str;
                    i5 = i4;
                    i3 = -1;
                    int i9222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                    if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222 = jVar.a(this.b, i8);
                    this.O = gVarA222222222;
                    gVarA222222222.a(oVar);
                    return;
                } catch (ArrayIndexOutOfBoundsException unused3) {
                    z24.a("Error parsing FourCC VC1 codec private");
                    return;
                }
            case '\b':
                byte[] bArr7 = this.h;
                listSingletonList = Collections.singletonList(new byte[]{bArr7[0], bArr7[1], bArr7[2], bArr7[3]});
                str = "application/dvbsubs";
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i92222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222;
                gVarA2222222222.a(oVar);
                return;
            case '\n':
                com.fyber.inneractive.sdk.player.exoplayer2.video.a aVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.a.a(new n(this.h));
                list3 = aVarA.a;
                this.P = aVarA.b;
                str4 = MimeTypes.VIDEO_H264;
                List list4 = list3;
                str = str4;
                listSingletonList = list4;
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222222;
                gVarA22222222222.a(oVar);
                return;
            case 11:
                listSingletonList = Collections.singletonList(this.h);
                str = "application/vobsub";
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i9222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222222 = jVar.a(this.b, i8);
                this.O = gVarA222222222222;
                gVarA222222222222.a(oVar);
                return;
            case '\f':
                str6 = "audio/vnd.dts.hd";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i92222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222222;
                gVarA2222222222222.a(oVar);
                return;
            case '\r':
                listSingletonList = Collections.singletonList(this.h);
                str = "audio/mp4a-latm";
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222222222;
                gVarA22222222222222.a(oVar);
                return;
            case 14:
                str6 = "audio/ac3";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i9222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA222222222222222;
                gVarA222222222222222.a(oVar);
                return;
            case 15:
            case 20:
                str6 = "audio/vnd.dts";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i92222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222222222;
                gVarA2222222222222222.a(oVar);
                return;
            case 16:
                str6 = "video/x-vnd.on2.vp8";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222222222222;
                gVarA22222222222222222.a(oVar);
                return;
            case 17:
                str6 = "video/x-vnd.on2.vp9";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i9222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA222222222222222222;
                gVarA222222222222222222.a(oVar);
                return;
            case 18:
                str6 = "application/pgs";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i92222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222222222222;
                gVarA2222222222222222222.a(oVar);
                return;
            case 19:
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222222222222222;
                gVarA22222222222222222222.a(oVar);
                return;
            case 21:
                iA = z.a(this.H);
                if (iA != 0) {
                    list = null;
                    i4 = iA;
                    listSingletonList = list;
                    str = str7;
                    list2 = listSingletonList;
                    str2 = str;
                    i5 = i4;
                    i3 = -1;
                    int i9222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                    if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                    }
                    com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222222222222222 = jVar.a(this.b, i8);
                    this.O = gVarA222222222222222222222;
                    gVarA222222222222222222222.a(oVar);
                    return;
                }
                Log.w("MatroskaExtractor", "Unsupported PCM bit depth: " + this.H + ". Setting mimeType to audio/x-unknown");
                str6 = "audio/x-unknown";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i92222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222222222222222;
                gVarA2222222222222222222222.a(oVar);
                return;
            case 22:
                com.fyber.inneractive.sdk.player.exoplayer2.video.d dVarA = com.fyber.inneractive.sdk.player.exoplayer2.video.d.a(new n(this.h));
                list3 = dVarA.a;
                this.P = dVarA.b;
                str4 = MimeTypes.VIDEO_H265;
                List list42 = list3;
                str = str4;
                listSingletonList = list42;
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222222222222222222;
                gVarA22222222222222222222222.a(oVar);
                return;
            case 23:
                str6 = "application/x-subrip";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i9222222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA222222222222222222222222;
                gVarA222222222222222222222222.a(oVar);
                return;
            case 24:
                str6 = "video/mpeg2";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i92222222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222222222222222222;
                gVarA2222222222222222222222222.a(oVar);
                return;
            case 25:
                str6 = "audio/eac3";
                list = null;
                iA = -1;
                str7 = str6;
                i4 = iA;
                listSingletonList = list;
                str = str7;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i922222222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA22222222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA22222222222222222222222222;
                gVarA22222222222222222222222222.a(oVar);
                return;
            case 26:
                listSingletonList = Collections.singletonList(this.h);
                str = "audio/flac";
                i4 = -1;
                list2 = listSingletonList;
                str2 = str;
                i5 = i4;
                i3 = -1;
                int i9222222222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA222222222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA222222222222222222222222222;
                gVarA222222222222222222222222222.a(oVar);
                return;
            case 27:
                ArrayList arrayList2 = new ArrayList(3);
                arrayList2.add(this.h);
                arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.J).array());
                arrayList2.add(ByteBuffer.allocate(8).order(ByteOrder.nativeOrder()).putLong(this.K).array());
                i2 = 5760;
                list2 = arrayList2;
                str2 = "audio/opus";
                i3 = i2;
                i5 = -1;
                int i92222222222222222222222222222 = (this.M ? 1 : 0) | (this.L ? 2 : 0);
                if (MimeTypes.BASE_TYPE_AUDIO.equals(i.b(str2))) {
                }
                com.fyber.inneractive.sdk.player.exoplayer2.extractor.g gVarA2222222222222222222222222222 = jVar.a(this.b, i8);
                this.O = gVarA2222222222222222222222222222;
                gVarA2222222222222222222222222222.a(oVar);
                return;
            default:
                z24.a("Unrecognized codec identifier.");
                return;
        }
    }
}
