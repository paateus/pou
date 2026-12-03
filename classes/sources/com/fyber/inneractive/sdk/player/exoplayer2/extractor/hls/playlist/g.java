package com.fyber.inneractive.sdk.player.exoplayer2.extractor.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.player.exoplayer2.o;
import com.fyber.inneractive.sdk.player.exoplayer2.r;
import com.fyber.inneractive.sdk.player.exoplayer2.source.a0;
import com.fyber.inneractive.sdk.player.exoplayer2.upstream.c0;
import com.fyber.inneractive.sdk.player.exoplayer2.util.z;
import defpackage.z24;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.GregorianCalendar;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g implements c0 {
    public static final Pattern a = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
    public static final Pattern b = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
    public static final Pattern c = Pattern.compile("CODECS=\"(.+?)\"");
    public static final Pattern d = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
    public static final Pattern e = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
    public static final Pattern f = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
    public static final Pattern g = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
    public static final Pattern h = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
    public static final Pattern i = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
    public static final Pattern j = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
    public static final Pattern k = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
    public static final Pattern l = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
    public static final Pattern m = Pattern.compile("METHOD=(NONE|AES-128)");
    public static final Pattern n = Pattern.compile("URI=\"(.+?)\"");
    public static final Pattern o = Pattern.compile("IV=([^,.*]+)");
    public static final Pattern p = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
    public static final Pattern q = Pattern.compile("LANGUAGE=\"(.+?)\"");
    public static final Pattern r = Pattern.compile("NAME=\"(.+?)\"");
    public static final Pattern s = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
    public static final Pattern t = Pattern.compile("AUTOSELECT".concat("=(NO|YES)"));
    public static final Pattern u = Pattern.compile("DEFAULT".concat("=(NO|YES)"));
    public static final Pattern v = Pattern.compile("FORCED".concat("=(NO|YES)"));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:73:0x021d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(f fVar, String str) throws r, NumberFormatException {
        String str2;
        int i2;
        String strA;
        String strB;
        String strA2;
        int i3;
        String str3;
        int i4;
        int i5;
        String str4;
        HashSet hashSet = new HashSet();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        o oVar = null;
        List arrayList4 = null;
        boolean zContains = false;
        while (fVar.a()) {
            if (fVar.a()) {
                str2 = fVar.c;
                fVar.c = null;
            } else {
                str2 = null;
            }
            if (str2.startsWith("#EXT-X-MEDIA")) {
                Matcher matcher = u.matcher(str2);
                boolean zEquals = matcher.find() ? matcher.group(1).equals("YES") : 0;
                Matcher matcher2 = v.matcher(str2);
                int i6 = zEquals | (matcher2.find() ? matcher2.group(1).equals("YES") : false ? 2 : 0);
                Matcher matcher3 = t.matcher(str2);
                i2 = i6 | (matcher3.find() ? matcher3.group(1).equals("YES") : false ? 4 : 0);
                strA = a(str2, n);
                strB = b(str2, r);
                strA2 = a(str2, q);
                String strB2 = b(str2, p);
                strB2.getClass();
                switch (strB2) {
                    case "SUBTITLES":
                        arrayList3.add(new a(strA, new o(strB, "application/x-mpegURL", "text/vtt", null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, strA2, -1, Long.MAX_VALUE, null, null, null)));
                        break;
                    case "CLOSED-CAPTIONS":
                        String strB3 = b(str2, s);
                        if (strB3.startsWith("CC")) {
                            i3 = Integer.parseInt(strB3.substring(2));
                            str3 = "application/cea-608";
                        } else {
                            i3 = Integer.parseInt(strB3.substring(7));
                            str3 = "application/cea-708";
                        }
                        int i7 = i3;
                        String str5 = str3;
                        if (arrayList4 == null) {
                            arrayList4 = new ArrayList();
                        }
                        arrayList4.add(new o(strB, null, str5, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, strA2, i7, Long.MAX_VALUE, null, null, null));
                        break;
                    case "AUDIO":
                        o oVar2 = new o(strB, "application/x-mpegURL", null, null, -1, -1, -1, -1, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, i2, strA2, -1, Long.MAX_VALUE, null, null, null);
                        if (strA != null) {
                            arrayList2.add(new a(strA, oVar2));
                            break;
                        } else {
                            oVar = oVar2;
                            break;
                        }
                }
            } else if (str2.startsWith("#EXT-X-STREAM-INF")) {
                int i8 = Integer.parseInt(b(str2, b));
                String strA3 = a(str2, a);
                if (strA3 != null) {
                    i8 = Integer.parseInt(strA3);
                }
                int i9 = i8;
                String strA4 = a(str2, c);
                String strA5 = a(str2, d);
                zContains |= str2.contains("CLOSED-CAPTIONS=NONE");
                if (strA5 != null) {
                    String[] strArrSplit = strA5.split("x");
                    int i10 = Integer.parseInt(strArrSplit[0]);
                    int i11 = Integer.parseInt(strArrSplit[1]);
                    if (i10 <= 0 || i11 <= 0) {
                        i4 = -1;
                        i5 = -1;
                    } else {
                        i5 = i11;
                        i4 = i10;
                    }
                    if (fVar.a()) {
                        str4 = fVar.c;
                        fVar.c = null;
                    } else {
                        str4 = null;
                    }
                    if (hashSet.add(str4)) {
                        arrayList.add(new a(str4, new o(Integer.toString(arrayList.size()), "application/x-mpegURL", null, strA4, i9, -1, i4, i5, -1.0f, -1, -1.0f, null, -1, null, -1, -1, -1, -1, -1, 0, null, -1, Long.MAX_VALUE, null, null, null)));
                    }
                }
            }
        }
        if (zContains) {
            arrayList4 = Collections.EMPTY_LIST;
        }
        return new b(str, arrayList, arrayList2, arrayList3, oVar, arrayList4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static d b(f fVar, String str) throws r, NumberFormatException {
        String str2;
        d dVar;
        long j2;
        int i2;
        f fVar2 = fVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String str3 = null;
        int i3 = 0;
        int i4 = 0;
        int i5 = 0;
        boolean zEquals = false;
        long j3 = -9223372036854775807L;
        c cVar = null;
        String strB = null;
        String strA = null;
        long j4 = 0;
        long j5 = 0;
        long j6 = 0;
        long j7 = 0;
        long j8 = -1;
        int i6 = 1;
        boolean z = false;
        int i7 = 0;
        int i8 = 0;
        boolean z2 = false;
        long j9 = -9223372036854775807L;
        while (fVar2.a()) {
            if (fVar2.a()) {
                str2 = fVar2.c;
                fVar2.c = str3;
                dVar = str3;
            } else {
                str2 = str3;
                dVar = str2;
            }
            if (str2.startsWith("#EXT-X-PLAYLIST-TYPE")) {
                String strB2 = b(str2, g);
                if ("VOD".equals(strB2)) {
                    fVar2 = fVar;
                    str3 = dVar;
                    i3 = 1;
                } else if ("EVENT".equals(strB2)) {
                    fVar2 = fVar;
                    str3 = dVar;
                    i3 = 2;
                } else {
                    j2 = j9;
                }
            } else {
                if (str2.startsWith("#EXT-X-START")) {
                    j9 = (long) (Double.parseDouble(b(str2, j)) * 1000000.0d);
                } else if (str2.startsWith("#EXT-X-MAP")) {
                    String strB3 = b(str2, n);
                    String strA2 = a(str2, l);
                    if (strA2 != null) {
                        String[] strArrSplit = strA2.split("@");
                        j8 = Long.parseLong(strArrSplit[0]);
                        if (strArrSplit.length > 1) {
                            j5 = Long.parseLong(strArrSplit[1]);
                        }
                    }
                    c cVar2 = new c(strB3, 0L, -1, -9223372036854775807L, false, null, null, j5, j8);
                    fVar2 = fVar;
                    j5 = 0;
                    j8 = -1;
                    str3 = dVar;
                    cVar = cVar2;
                } else if (str2.startsWith("#EXT-X-TARGETDURATION")) {
                    j3 = 1000000 * Integer.parseInt(b(str2, e));
                } else {
                    if (str2.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                        i4 = Integer.parseInt(b(str2, h));
                        fVar2 = fVar;
                        i8 = i4;
                    } else if (str2.startsWith("#EXT-X-VERSION")) {
                        i6 = Integer.parseInt(b(str2, f));
                    } else if (str2.startsWith("#EXTINF")) {
                        fVar2 = fVar;
                        j6 = (long) (Double.parseDouble(b(str2, i)) * 1000000.0d);
                    } else if (str2.startsWith("#EXT-X-KEY")) {
                        zEquals = "AES-128".equals(b(str2, m));
                        if (zEquals) {
                            strB = b(str2, n);
                            strA = a(str2, o);
                        } else {
                            fVar2 = fVar;
                            str3 = dVar;
                            strB = str3;
                            strA = strB;
                        }
                    } else if (str2.startsWith("#EXT-X-BYTERANGE")) {
                        String[] strArrSplit2 = b(str2, k).split("@");
                        j8 = Long.parseLong(strArrSplit2[0]);
                        if (strArrSplit2.length > 1) {
                            j5 = Long.parseLong(strArrSplit2[1]);
                        }
                    } else if (str2.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                        i7 = Integer.parseInt(str2.substring(str2.indexOf(58) + 1));
                        fVar2 = fVar;
                        str3 = dVar;
                        z = true;
                    } else if (str2.equals("#EXT-X-DISCONTINUITY")) {
                        i5++;
                    } else if (!str2.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                        j2 = j9;
                        if (str2.startsWith("#EXT-X-DATERANGE")) {
                            arrayList2.add(str2);
                        } else if (str2.startsWith("#")) {
                            if (str2.equals("#EXT-X-ENDLIST")) {
                                fVar2 = fVar;
                                z2 = true;
                            }
                            str3 = dVar;
                            j9 = j2;
                        } else {
                            String hexString = !zEquals ? dVar : strA != null ? strA : Integer.toHexString(i4);
                            int i9 = i4 + 1;
                            long j10 = j8 == -1 ? 0L : j5;
                            arrayList.add(new c(str2, j6, i5, j7, zEquals, strB, hexString, j10, j8));
                            j7 += j6;
                            if (j8 != -1) {
                                j10 += j8;
                            }
                            j5 = j10;
                            i4 = i9;
                            j6 = 0;
                            j8 = -1;
                            str3 = dVar;
                            j9 = j2;
                            fVar2 = fVar;
                        }
                    } else if (j4 == 0) {
                        String strSubstring = str2.substring(str2.indexOf(58) + 1);
                        Matcher matcher = z.f.matcher(strSubstring);
                        if (!matcher.matches()) {
                            z24.a("Invalid date/time format: ".concat(strSubstring));
                            return dVar;
                        }
                        if (matcher.group(9) == null || matcher.group(9).equalsIgnoreCase("Z")) {
                            i2 = 0;
                        } else {
                            i2 = Integer.parseInt(matcher.group(13)) + (Integer.parseInt(matcher.group(12)) * 60);
                            if (matcher.group(11).equals("-")) {
                                i2 *= -1;
                            }
                        }
                        GregorianCalendar gregorianCalendar = new GregorianCalendar(TimeZone.getTimeZone("GMT"));
                        gregorianCalendar.clear();
                        gregorianCalendar.set(Integer.parseInt(matcher.group(1)), Integer.parseInt(matcher.group(2)) - 1, Integer.parseInt(matcher.group(3)), Integer.parseInt(matcher.group(4)), Integer.parseInt(matcher.group(5)), Integer.parseInt(matcher.group(6)));
                        if (TextUtils.isEmpty(matcher.group(8))) {
                            j2 = j9;
                        } else {
                            j2 = j9;
                            gregorianCalendar.set(14, new BigDecimal("0." + matcher.group(8)).movePointRight(3).intValue());
                        }
                        long timeInMillis = gregorianCalendar.getTimeInMillis();
                        if (i2 != 0) {
                            timeInMillis -= i2 * 60000;
                        }
                        int i10 = com.fyber.inneractive.sdk.player.exoplayer2.b.a;
                        j4 = (timeInMillis == -9223372036854775807L ? -9223372036854775807L : timeInMillis * 1000) - j7;
                    } else {
                        j2 = j9;
                    }
                    str3 = dVar;
                }
                fVar2 = fVar;
                str3 = dVar;
            }
            fVar2 = fVar;
            str3 = dVar;
            j9 = j2;
        }
        return new d(i3, str, j9, j4, z, i7, i8, i6, j3, z2, j4 != 0, cVar, arrayList, arrayList2);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0041 A[Catch: all -> 0x002c, TryCatch #0 {all -> 0x002c, blocks: (B:3:0x000f, B:5:0x0017, B:7:0x001f, B:9:0x0027, B:36:0x006f, B:37:0x0076, B:14:0x0032, B:16:0x0038, B:20:0x0041, B:22:0x0049, B:25:0x0056, B:27:0x005c, B:31:0x0063, B:32:0x0068, B:38:0x0077, B:40:0x007d, B:43:0x0088, B:45:0x0090, B:46:0x00a1, B:48:0x00a9, B:50:0x00b1, B:52:0x00b9, B:54:0x00c1, B:56:0x00c9, B:58:0x00d1, B:60:0x00d9, B:63:0x00e2, B:64:0x00e6), top: B:71:0x000f }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0050 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final e a(Uri uri, com.fyber.inneractive.sdk.player.exoplayer2.upstream.j jVar) throws IOException {
        int i2;
        String strTrim;
        e eVarA;
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(jVar));
        LinkedList linkedList = new LinkedList();
        try {
            int i3 = bufferedReader.read();
            if (i3 == 239) {
                if (bufferedReader.read() == 187 && bufferedReader.read() == 191) {
                    i3 = bufferedReader.read();
                    while (i3 != -1) {
                        i3 = bufferedReader.read();
                    }
                    i2 = 0;
                    while (true) {
                        if (i2 >= 7) {
                        }
                        i3 = bufferedReader.read();
                        i2++;
                    }
                }
            } else {
                while (i3 != -1 && Character.isWhitespace(i3)) {
                    i3 = bufferedReader.read();
                }
                i2 = 0;
                while (true) {
                    if (i2 >= 7) {
                        if (i3 != "#EXTM3U".charAt(i2)) {
                            break;
                        }
                        i3 = bufferedReader.read();
                        i2++;
                    } else {
                        while (i3 != -1 && Character.isWhitespace(i3)) {
                            int i4 = z.a;
                            if (i3 == 10 || i3 == 13) {
                                break;
                            }
                            i3 = bufferedReader.read();
                        }
                        int i5 = z.a;
                        if (i3 != 10) {
                            if (i3 == 13) {
                            }
                        }
                        while (true) {
                            String line = bufferedReader.readLine();
                            if (line != null) {
                                strTrim = line.trim();
                                if (!strTrim.isEmpty()) {
                                    if (strTrim.startsWith("#EXT-X-STREAM-INF")) {
                                        linkedList.add(strTrim);
                                        eVarA = a(new f(linkedList, bufferedReader), uri.toString());
                                        break;
                                    }
                                    if (strTrim.startsWith("#EXT-X-TARGETDURATION") || strTrim.startsWith("#EXT-X-MEDIA-SEQUENCE") || strTrim.startsWith("#EXTINF") || strTrim.startsWith("#EXT-X-KEY") || strTrim.startsWith("#EXT-X-BYTERANGE") || strTrim.equals("#EXT-X-DISCONTINUITY") || strTrim.equals("#EXT-X-DISCONTINUITY-SEQUENCE") || strTrim.equals("#EXT-X-ENDLIST")) {
                                        break;
                                    }
                                    linkedList.add(strTrim);
                                }
                            } else {
                                z.a(bufferedReader);
                                z24.a("Failed to parse the playlist, could not identify any tags.");
                                return null;
                            }
                        }
                        linkedList.add(strTrim);
                        eVarA = b(new f(linkedList, bufferedReader), uri.toString());
                        z.a(bufferedReader);
                        return eVarA;
                    }
                }
            }
            throw new a0("Input does not start with the #EXTM3U header.");
        } catch (Throwable th) {
            z.a(bufferedReader);
            throw th;
        }
    }

    public static String a(String str, Pattern pattern) {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        return null;
    }

    public static String b(String str, Pattern pattern) throws r {
        Matcher matcher = pattern.matcher(str);
        if (matcher.find() && matcher.groupCount() == 1) {
            return matcher.group(1);
        }
        throw new r("Couldn't match " + pattern.pattern() + " in " + str);
    }
}
