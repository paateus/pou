package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.ClientRequestBuildingData;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import defpackage.bn3;
import defpackage.in3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ne4;
import defpackage.xm3;
import defpackage.z94;
import java.io.Closeable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bb2 implements defpackage.y04, defpackage.bx3 {
    public final defpackage.au3 a;
    public final ka2 b;
    public final com.google.android.libraries.ads.mobile.sdk.internal.signals.a c;
    public final BaseRequest d;
    public final j53 e;
    public final xm3 f;
    public final k g;
    public final j43 h;
    public final u43 i;
    public final b53 j;
    public final ex0 k;
    public final in3 l;
    public final z94 m;
    public final Gson n;
    public final n8 o;
    public final o20 p;
    public volatile boolean q;
    public volatile boolean r;

    public bb2(defpackage.au3 au3Var, ka2 ka2Var, com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar, BaseRequest baseRequest, j53 j53Var, xm3 xm3Var, k kVar, j43 j43Var, u43 u43Var, b53 b53Var, ex0 ex0Var, in3 in3Var, z94 z94Var, Gson gson, n8 n8Var, o20 o20Var) {
        au3Var.getClass();
        ka2Var.getClass();
        aVar.getClass();
        baseRequest.getClass();
        j53Var.getClass();
        xm3Var.getClass();
        kVar.getClass();
        j43Var.getClass();
        u43Var.getClass();
        b53Var.getClass();
        ex0Var.getClass();
        in3Var.getClass();
        z94Var.getClass();
        gson.getClass();
        n8Var.getClass();
        o20Var.getClass();
        this.a = au3Var;
        this.b = ka2Var;
        this.c = aVar;
        this.d = baseRequest;
        this.e = j53Var;
        this.f = xm3Var;
        this.g = kVar;
        this.h = j43Var;
        this.i = u43Var;
        this.j = b53Var;
        this.k = ex0Var;
        this.l = in3Var;
        this.m = z94Var;
        this.n = gson;
        this.o = n8Var;
        this.p = o20Var;
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x01f4 A[Catch: all -> 0x01d8, TRY_LEAVE, TryCatch #12 {all -> 0x01d8, blocks: (B:140:0x02c8, B:142:0x02cc, B:145:0x02d5, B:147:0x02e2, B:149:0x02ee, B:151:0x02f2, B:153:0x02f9, B:156:0x031e, B:157:0x031f, B:21:0x007d, B:121:0x0254, B:24:0x008d, B:101:0x01ee, B:103:0x01f4, B:106:0x01fd, B:108:0x020f, B:112:0x022e, B:118:0x023f, B:83:0x01a6, B:95:0x01e1, B:98:0x01e6), top: B:238:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01fd A[Catch: all -> 0x01d8, TRY_ENTER, TryCatch #12 {all -> 0x01d8, blocks: (B:140:0x02c8, B:142:0x02cc, B:145:0x02d5, B:147:0x02e2, B:149:0x02ee, B:151:0x02f2, B:153:0x02f9, B:156:0x031e, B:157:0x031f, B:21:0x007d, B:121:0x0254, B:24:0x008d, B:101:0x01ee, B:103:0x01f4, B:106:0x01fd, B:108:0x020f, B:112:0x022e, B:118:0x023f, B:83:0x01a6, B:95:0x01e1, B:98:0x01e6), top: B:238:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0252  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x025f  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x0270 A[Catch: all -> 0x026b, TRY_LEAVE, TryCatch #5 {all -> 0x026b, blocks: (B:123:0x0257, B:126:0x0261, B:130:0x0270), top: B:245:0x0257 }] */
    /* JADX WARN: Removed duplicated region for block: B:137:0x02be A[Catch: all -> 0x006c, TRY_LEAVE, TryCatch #7 {all -> 0x006c, blocks: (B:16:0x0067, B:135:0x02b1, B:137:0x02be), top: B:248:0x0067 }] */
    /* JADX WARN: Removed duplicated region for block: B:142:0x02cc A[Catch: all -> 0x01d8, TRY_LEAVE, TryCatch #12 {all -> 0x01d8, blocks: (B:140:0x02c8, B:142:0x02cc, B:145:0x02d5, B:147:0x02e2, B:149:0x02ee, B:151:0x02f2, B:153:0x02f9, B:156:0x031e, B:157:0x031f, B:21:0x007d, B:121:0x0254, B:24:0x008d, B:101:0x01ee, B:103:0x01f4, B:106:0x01fd, B:108:0x020f, B:112:0x022e, B:118:0x023f, B:83:0x01a6, B:95:0x01e1, B:98:0x01e6), top: B:238:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:145:0x02d5 A[Catch: all -> 0x01d8, TRY_ENTER, TryCatch #12 {all -> 0x01d8, blocks: (B:140:0x02c8, B:142:0x02cc, B:145:0x02d5, B:147:0x02e2, B:149:0x02ee, B:151:0x02f2, B:153:0x02f9, B:156:0x031e, B:157:0x031f, B:21:0x007d, B:121:0x0254, B:24:0x008d, B:101:0x01ee, B:103:0x01f4, B:106:0x01fd, B:108:0x020f, B:112:0x022e, B:118:0x023f, B:83:0x01a6, B:95:0x01e1, B:98:0x01e6), top: B:238:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:164:0x0355  */
    /* JADX WARN: Removed duplicated region for block: B:166:0x0358  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x03ba  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03cc A[Catch: all -> 0x03d8, TryCatch #11 {all -> 0x03d8, blocks: (B:179:0x03c5, B:181:0x03cc, B:183:0x03d0, B:185:0x03d4, B:188:0x03db, B:190:0x03df, B:192:0x03e3, B:194:0x03e7, B:195:0x03e8, B:196:0x03ed, B:197:0x03ee, B:198:0x03f5, B:199:0x03f6, B:200:0x03fd, B:201:0x03fe), top: B:254:0x03c5, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:201:0x03fe A[Catch: all -> 0x03d8, TRY_LEAVE, TryCatch #11 {all -> 0x03d8, blocks: (B:179:0x03c5, B:181:0x03cc, B:183:0x03d0, B:185:0x03d4, B:188:0x03db, B:190:0x03df, B:192:0x03e3, B:194:0x03e7, B:195:0x03e8, B:196:0x03ed, B:197:0x03ee, B:198:0x03f5, B:199:0x03f6, B:200:0x03fd, B:201:0x03fe), top: B:254:0x03c5, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:211:0x0413 A[Catch: all -> 0x041f, TryCatch #13 {all -> 0x041f, blocks: (B:209:0x040c, B:211:0x0413, B:213:0x0417, B:215:0x041b, B:218:0x0422, B:220:0x0426, B:222:0x042a, B:224:0x042e, B:225:0x042f, B:226:0x0434, B:227:0x0435, B:228:0x043c, B:229:0x043d, B:230:0x0444, B:231:0x0445), top: B:255:0x040c }] */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0445 A[Catch: all -> 0x041f, TRY_LEAVE, TryCatch #13 {all -> 0x041f, blocks: (B:209:0x040c, B:211:0x0413, B:213:0x0417, B:215:0x041b, B:218:0x0422, B:220:0x0426, B:222:0x042a, B:224:0x042e, B:225:0x042f, B:226:0x0434, B:227:0x0435, B:228:0x043c, B:229:0x043d, B:230:0x0444, B:231:0x0445), top: B:255:0x040c }] */
    /* JADX WARN: Removed duplicated region for block: B:246:0x015d A[EXC_TOP_SPLITTER, PHI: r0 r6 r9 r11
      0x015d: PHI (r0v15 ads_mobile_sdk.bb2) = (r0v0 ads_mobile_sdk.bb2), (r0v11 ads_mobile_sdk.bb2), (r0v17 ads_mobile_sdk.bb2), (r0v17 ads_mobile_sdk.bb2) binds: [B:65:0x015c, B:55:0x012c, B:60:0x014f, B:61:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r6v9 ??) = (r6v41 ??), (r6v42 ??), (r6v43 ??), (r6v44 ??) binds: [B:65:0x015c, B:55:0x012c, B:60:0x014f, B:61:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r9v4 long) = (r9v1 long), (r9v2 long), (r9v9 long), (r9v10 long) binds: [B:65:0x015c, B:55:0x012c, B:60:0x014f, B:61:0x0151] A[DONT_GENERATE, DONT_INLINE]
      0x015d: PHI (r11v13 ads_mobile_sdk.rr3) = (r11v6 ads_mobile_sdk.rr3), (r11v10 ads_mobile_sdk.rr3), (r11v14 ads_mobile_sdk.rr3), (r11v14 ads_mobile_sdk.rr3) binds: [B:65:0x015c, B:55:0x012c, B:60:0x014f, B:61:0x0151] A[DONT_GENERATE, DONT_INLINE], SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x012e A[Catch: all -> 0x00cd, TryCatch #8 {all -> 0x00cd, blocks: (B:37:0x00c8, B:59:0x0149, B:61:0x0151, B:69:0x0177, B:72:0x017c, B:42:0x00dd, B:54:0x0126, B:56:0x012e), top: B:238:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0151 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #8 {all -> 0x00cd, blocks: (B:37:0x00c8, B:59:0x0149, B:61:0x0151, B:69:0x0177, B:72:0x017c, B:42:0x00dd, B:54:0x0126, B:56:0x012e), top: B:238:0x002a }] */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0169 A[Catch: all -> 0x018c, TRY_LEAVE, TryCatch #6 {all -> 0x018c, blocks: (B:66:0x015d, B:68:0x0169, B:71:0x017a), top: B:246:0x015d }] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001b  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x01a2 A[Catch: all -> 0x00b6, TRY_LEAVE, TryCatch #9 {all -> 0x00b6, blocks: (B:32:0x00b1, B:76:0x0185, B:80:0x0196, B:82:0x01a2, B:85:0x01a9, B:94:0x01db, B:97:0x01e4), top: B:251:0x00b1 }] */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01db A[Catch: all -> 0x00b6, TRY_ENTER, TRY_LEAVE, TryCatch #9 {all -> 0x00b6, blocks: (B:32:0x00b1, B:76:0x0185, B:80:0x0196, B:82:0x01a2, B:85:0x01a9, B:94:0x01db, B:97:0x01e4), top: B:251:0x00b1 }] */
    /* JADX WARN: Type inference failed for: r6v0, types: [int] */
    /* JADX WARN: Type inference failed for: r6v1 */
    /* JADX WARN: Type inference failed for: r6v15 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v41 */
    /* JADX WARN: Type inference failed for: r6v42 */
    /* JADX WARN: Type inference failed for: r6v43 */
    /* JADX WARN: Type inference failed for: r6v44 */
    /* JADX WARN: Type inference failed for: r6v6, types: [ads_mobile_sdk.rr3, java.io.Closeable, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r6v9, types: [java.io.Closeable] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(bb2 bb2Var, r10 r10Var) {
        xa2 xa2Var;
        rr3 rr3Var;
        long jC;
        Closeable closeable;
        Closeable closeable2;
        rr3 rr3Var2;
        rr3 rr3Var3;
        long jW;
        Closeable closeable3;
        Closeable closeable4;
        Closeable closeable5;
        Closeable closeable6;
        bb2 bb2Var2;
        ja4 ja4Var;
        Signals signals;
        boolean z;
        ja4 m01Var;
        Closeable closeable7;
        Closeable closeable8;
        rr3 rr3Var4;
        bb2 bb2Var3;
        Signals signals2;
        rr3 rr3VarA;
        rr3 rr3Var5;
        ne4 ne4Var;
        Closeable closeable9;
        bb2 bb2Var4;
        List list;
        ja4 ja4Var2;
        ac3 ac3Var;
        ec3 ec3Var;
        xm3 xm3Var;
        ec3 ec3Var2;
        bb2 bb2Var5 = bb2Var;
        if (r10Var instanceof xa2) {
            xa2Var = (xa2) r10Var;
            int i = xa2Var.l;
            if ((i & Integer.MIN_VALUE) != 0) {
                xa2Var.l = i - Integer.MIN_VALUE;
            } else {
                xa2Var = new xa2(bb2Var5, r10Var);
            }
        }
        Object objA = xa2Var.j;
        Object objF = xz0.f();
        ?? A = xa2Var.l;
        try {
            try {
                try {
                    switch (A) {
                        case 0:
                            n32.b(objA);
                            if (bb2Var5.k.n()) {
                                bb2Var5.o.g();
                            }
                            A = hs3.a(s11.CUI_NAME_ADREQUEST_CLIENT_REQUEST, tv.l(), true);
                            try {
                                jC = s80.b.c();
                                if (bb2Var5.k.x0()) {
                                    b53 b53Var = bb2Var5.j;
                                    String strS = bb2Var5.d.s();
                                    j53 j53Var = bb2Var5.e;
                                    xa2Var.a = bb2Var5;
                                    xa2Var.b = A;
                                    xa2Var.c = A;
                                    xa2Var.h = jC;
                                    xa2Var.l = 1;
                                    objA = b53Var.a(j53Var, strS, xa2Var);
                                    if (objA != objF) {
                                        rr3Var = A;
                                        closeable = A;
                                        A = closeable;
                                        if (((Boolean) objA).booleanValue()) {
                                            u43 u43Var = bb2Var5.i;
                                            String strS2 = bb2Var5.d.s();
                                            xa2Var.a = bb2Var5;
                                            xa2Var.b = rr3Var;
                                            xa2Var.c = closeable;
                                            xa2Var.h = jC;
                                            xa2Var.l = 2;
                                            objA = u43Var.a(strS2, xa2Var);
                                            closeable3 = closeable;
                                            if (objA == objF) {
                                            }
                                            A = closeable3;
                                            if (((Boolean) objA).booleanValue()) {
                                                jC = bb2Var5.k.y0();
                                                A = closeable3;
                                            }
                                            try {
                                                if (s80.s(jC, s80.b.c())) {
                                                    long j = jC;
                                                    rr3Var3 = rr3Var;
                                                    jW = j;
                                                    closeable4 = A;
                                                    if (s80.o(jW, s80.b.c()) > 0) {
                                                    }
                                                } else {
                                                    b53 b53Var2 = bb2Var5.j;
                                                    String strS3 = bb2Var5.d.s();
                                                    j53 j53Var2 = bb2Var5.e;
                                                    xa2Var.a = bb2Var5;
                                                    xa2Var.b = rr3Var;
                                                    xa2Var.c = A;
                                                    xa2Var.l = 3;
                                                    objA = b53Var2.b(j53Var2, strS3, xa2Var);
                                                    if (objA != objF) {
                                                        rr3Var3 = rr3Var;
                                                        closeable5 = A;
                                                        jW = ((s80) objA).W();
                                                        closeable4 = closeable5;
                                                        if (s80.o(jW, s80.b.c()) > 0) {
                                                            xa2Var.a = bb2Var5;
                                                            xa2Var.b = rr3Var3;
                                                            xa2Var.c = closeable4;
                                                            xa2Var.l = 4;
                                                            if (t50.b(jW, xa2Var) != objF) {
                                                                closeable2 = closeable4;
                                                                rr3Var2 = rr3Var3;
                                                                n01 n01Var = new n01("Too many recently failed requests for ad unit ID: " + bb2Var5.d.s() + ". You must wait a few seconds before making another ad request.", true);
                                                                xs3.a(n01Var, false);
                                                                fu.a(closeable2, (Throwable) null);
                                                                return n01Var;
                                                            }
                                                        } else {
                                                            com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar = bb2Var5.c;
                                                            xa2Var.a = bb2Var5;
                                                            xa2Var.b = rr3Var3;
                                                            xa2Var.c = closeable4;
                                                            xa2Var.l = 5;
                                                            objA = aVar.a(xa2Var);
                                                            closeable6 = closeable4;
                                                            if (objA != objF) {
                                                                bb2Var2 = bb2Var5;
                                                                ja4Var = (ja4) objA;
                                                                if (!(ja4Var instanceof i01)) {
                                                                    i01 i01Var = (i01) ja4Var;
                                                                    xs3.a(i01Var, false);
                                                                    fu.a(closeable6, (Throwable) null);
                                                                    return i01Var;
                                                                }
                                                                ja4Var.getClass();
                                                                signals = (Signals) ((q01) ja4Var).a();
                                                                try {
                                                                    if (!bb2Var2.k.w) {
                                                                        bb2Var2.l.getClass();
                                                                        z = ((double) d02.a.g(1000)) < bb2Var2.k.x * 1000.0d;
                                                                        if (!bb2Var2.k.S() && !z) {
                                                                            m01Var = null;
                                                                            closeable7 = closeable6;
                                                                            closeable8 = closeable7;
                                                                            rr3Var4 = rr3Var3;
                                                                            bb2Var3 = bb2Var2;
                                                                            signals2 = signals;
                                                                            if (bb2Var3.k.S()) {
                                                                                if (m01Var == null) {
                                                                                    m01Var = new m01("Client side request building returned null while building URL.");
                                                                                }
                                                                                Closeable closeable10 = closeable8;
                                                                                if (m01Var instanceof i01) {
                                                                                    i01 i01Var2 = (i01) m01Var;
                                                                                    xs3.a(i01Var2, false);
                                                                                    fu.a(closeable10, (Throwable) null);
                                                                                    return i01Var2;
                                                                                }
                                                                                m01Var.getClass();
                                                                                zt ztVar = (zt) ((q01) m01Var).a();
                                                                                if (z) {
                                                                                    Splitter splitter = f01.a;
                                                                                    f01.a(new ya2(ztVar));
                                                                                }
                                                                                if (z && (list = ztVar.g) != null && (!list.isEmpty())) {
                                                                                    IllegalStateException illegalStateException = new IllegalStateException("CSRB A/B divergence: " + ztVar.g);
                                                                                    ((as3) bb2Var3.m).a("CSRB A/B divergence", (Throwable) illegalStateException);
                                                                                    if (bb2Var3.k.K()) {
                                                                                        throw illegalStateException;
                                                                                    }
                                                                                }
                                                                                defpackage.lo1 lo1Var = new defpackage.lo1(signals2, ztVar);
                                                                                fu.a(closeable10, (Throwable) null);
                                                                                Signals signals3 = (Signals) lo1Var.a();
                                                                                zt ztVar2 = (zt) lo1Var.b();
                                                                                ka2 ka2Var = bb2Var3.b;
                                                                                xa2Var.a = bb2Var3;
                                                                                xa2Var.b = null;
                                                                                xa2Var.c = null;
                                                                                xa2Var.d = null;
                                                                                xa2Var.e = null;
                                                                                xa2Var.f = null;
                                                                                xa2Var.g = null;
                                                                                xa2Var.l = 8;
                                                                                objA = ka2Var.a(signals3, ztVar2, xa2Var);
                                                                                if (objA != objF) {
                                                                                    bb2Var4 = bb2Var3;
                                                                                    ja4Var2 = (ja4) objA;
                                                                                    if (!(ja4Var2 instanceof i01)) {
                                                                                        return (i01) ja4Var2;
                                                                                    }
                                                                                    ja4Var2.getClass();
                                                                                    ac3Var = (ac3) ((q01) ja4Var2).a();
                                                                                    k kVar = bb2Var4.g;
                                                                                    xa2Var.a = bb2Var4;
                                                                                    xa2Var.b = ac3Var;
                                                                                    xa2Var.l = 9;
                                                                                    if (kVar.a(ac3Var, xa2Var) != objF) {
                                                                                        hs3.a().g().b.b = ac3Var.b.h;
                                                                                        boolean z2 = !ac3Var.a.isEmpty();
                                                                                        bb2Var4.r = z2;
                                                                                        zn.d(bb2Var4.p, (a20) null, (s20) null, new ab2(ac3Var, bb2Var4, z2, null), 3, (Object) null);
                                                                                        bb2Var4.q = true;
                                                                                        ec3Var = new ec3(new wb3(bb2Var4.d), ac3Var);
                                                                                        xm3Var = bb2Var4.f;
                                                                                        xa2Var.a = ec3Var;
                                                                                        xa2Var.b = null;
                                                                                        xa2Var.l = 10;
                                                                                        if (xm3Var.a(ec3Var, (r10) xa2Var) != objF) {
                                                                                            ec3Var2 = ec3Var;
                                                                                            return new q01(ec3Var2);
                                                                                        }
                                                                                    }
                                                                                }
                                                                            } else {
                                                                                rr3VarA = hs3.a(s11.CUI_NAME_ADREQUEST_BUILDURL, tv.l(), true);
                                                                                try {
                                                                                    String json = bb2Var3.n.toJson(signals2);
                                                                                    Splitter splitter2 = f01.a;
                                                                                    f01.a(new za2(json));
                                                                                    ne4Var = zt.j;
                                                                                    bn3 bn3Var = bb2Var3.a;
                                                                                    json.getClass();
                                                                                    xa2Var.a = bb2Var3;
                                                                                    xa2Var.b = rr3Var4;
                                                                                    xa2Var.c = closeable8;
                                                                                    xa2Var.d = signals2;
                                                                                    xa2Var.e = rr3VarA;
                                                                                    xa2Var.f = rr3VarA;
                                                                                    xa2Var.g = ne4Var;
                                                                                    xa2Var.i = z;
                                                                                    xa2Var.l = 7;
                                                                                    objA = ((rp0) bn3Var).a("AFMA_getAdDictionary", json, (r10) xa2Var);
                                                                                    if (objA != objF) {
                                                                                        rr3Var5 = rr3VarA;
                                                                                        ne4Var.getClass();
                                                                                        m01Var = ne4.a((ja4) objA);
                                                                                        if (m01Var instanceof i01) {
                                                                                            xs3.a((i01) m01Var, false);
                                                                                        }
                                                                                        fu.a(rr3VarA, (Throwable) null);
                                                                                        Closeable closeable102 = closeable8;
                                                                                        if (m01Var instanceof i01) {
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th) {
                                                                                    th = th;
                                                                                    rr3Var5 = rr3VarA;
                                                                                    try {
                                                                                        rr3Var5.b(th);
                                                                                        if (!(th instanceof la4)) {
                                                                                            throw th;
                                                                                        }
                                                                                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                                                                            rr3Var5.a(th);
                                                                                        }
                                                                                        if (th instanceof dw2) {
                                                                                            throw new i21((dw2) th);
                                                                                        }
                                                                                        if (th instanceof CancellationException) {
                                                                                            throw new wz0(th);
                                                                                        }
                                                                                        if (th instanceof w01) {
                                                                                            throw th;
                                                                                        }
                                                                                        throw new b01(th);
                                                                                    } catch (Throwable th2) {
                                                                                        try {
                                                                                            throw th2;
                                                                                        } catch (Throwable th3) {
                                                                                            fu.a(rr3VarA, th2);
                                                                                            throw th3;
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        xa2Var.a = bb2Var2;
                                                                        xa2Var.b = rr3Var3;
                                                                        xa2Var.c = closeable6;
                                                                        xa2Var.d = signals;
                                                                        xa2Var.i = z;
                                                                        xa2Var.l = 6;
                                                                        objA = bb2Var2.a(signals, (r10) xa2Var);
                                                                        closeable9 = closeable6;
                                                                        if (objA == objF) {
                                                                        }
                                                                        m01Var = (ja4) objA;
                                                                        closeable7 = closeable9;
                                                                        closeable8 = closeable7;
                                                                        rr3Var4 = rr3Var3;
                                                                        bb2Var3 = bb2Var2;
                                                                        signals2 = signals;
                                                                        if (bb2Var3.k.S()) {
                                                                        }
                                                                    }
                                                                    if (!bb2Var2.k.S()) {
                                                                        m01Var = null;
                                                                        closeable7 = closeable6;
                                                                        closeable8 = closeable7;
                                                                        rr3Var4 = rr3Var3;
                                                                        bb2Var3 = bb2Var2;
                                                                        signals2 = signals;
                                                                        if (bb2Var3.k.S()) {
                                                                        }
                                                                    }
                                                                    if (bb2Var3.k.S()) {
                                                                    }
                                                                } catch (Throwable th4) {
                                                                    th = th4;
                                                                    A = closeable8;
                                                                    rr3Var = rr3Var4;
                                                                    try {
                                                                        rr3Var.b(th);
                                                                        if (!(th instanceof la4)) {
                                                                        }
                                                                    } catch (Throwable th5) {
                                                                        try {
                                                                            throw th5;
                                                                        } catch (Throwable th6) {
                                                                            fu.a((Closeable) A, th5);
                                                                            throw th6;
                                                                        }
                                                                    }
                                                                }
                                                                xa2Var.a = bb2Var2;
                                                                xa2Var.b = rr3Var3;
                                                                xa2Var.c = closeable6;
                                                                xa2Var.d = signals;
                                                                xa2Var.i = z;
                                                                xa2Var.l = 6;
                                                                objA = bb2Var2.a(signals, (r10) xa2Var);
                                                                closeable9 = closeable6;
                                                                if (objA == objF) {
                                                                }
                                                                m01Var = (ja4) objA;
                                                                closeable7 = closeable9;
                                                                closeable8 = closeable7;
                                                                rr3Var4 = rr3Var3;
                                                                bb2Var3 = bb2Var2;
                                                                signals2 = signals;
                                                            }
                                                        }
                                                    }
                                                }
                                            } catch (Throwable th7) {
                                                th = th7;
                                                closeable2 = A;
                                                rr3Var2 = rr3Var;
                                                A = closeable2;
                                                rr3Var = rr3Var2;
                                                rr3Var.b(th);
                                                if (!(th instanceof la4)) {
                                                }
                                            }
                                        } else if (s80.s(jC, s80.b.c())) {
                                        }
                                    }
                                    return objF;
                                }
                                rr3Var = A;
                                A = A;
                                if (s80.s(jC, s80.b.c())) {
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                rr3Var = A;
                                rr3Var.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                            break;
                        case 1:
                            jC = xa2Var.h;
                            Closeable closeable11 = xa2Var.c;
                            rr3Var = (rr3) xa2Var.b;
                            bb2Var5 = (bb2) xa2Var.a;
                            n32.b(objA);
                            closeable = closeable11;
                            A = closeable;
                            if (((Boolean) objA).booleanValue()) {
                            }
                            return objF;
                        case 2:
                            jC = xa2Var.h;
                            Closeable closeable12 = xa2Var.c;
                            rr3Var = (rr3) xa2Var.b;
                            bb2Var5 = (bb2) xa2Var.a;
                            n32.b(objA);
                            closeable3 = closeable12;
                            A = closeable3;
                            if (((Boolean) objA).booleanValue()) {
                            }
                            if (s80.s(jC, s80.b.c())) {
                            }
                            break;
                        case 3:
                            Closeable closeable13 = xa2Var.c;
                            rr3Var3 = (rr3) xa2Var.b;
                            bb2Var5 = (bb2) xa2Var.a;
                            try {
                                n32.b(objA);
                                closeable5 = closeable13;
                                jW = ((s80) objA).W();
                                closeable4 = closeable5;
                                if (s80.o(jW, s80.b.c()) > 0) {
                                }
                                return objF;
                            } catch (Throwable th9) {
                                th = th9;
                                closeable2 = closeable13;
                                rr3Var2 = rr3Var3;
                                A = closeable2;
                                rr3Var = rr3Var2;
                                rr3Var.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                            break;
                        case 4:
                            closeable2 = xa2Var.c;
                            rr3Var2 = (rr3) xa2Var.b;
                            bb2Var5 = (bb2) xa2Var.a;
                            try {
                                n32.b(objA);
                                n01 n01Var2 = new n01("Too many recently failed requests for ad unit ID: " + bb2Var5.d.s() + ". You must wait a few seconds before making another ad request.", true);
                                xs3.a(n01Var2, false);
                                fu.a(closeable2, (Throwable) null);
                                return n01Var2;
                            } catch (Throwable th10) {
                                th = th10;
                                A = closeable2;
                                rr3Var = rr3Var2;
                                rr3Var.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                            break;
                        case 5:
                            Closeable closeable14 = xa2Var.c;
                            rr3Var3 = (rr3) xa2Var.b;
                            bb2Var5 = (bb2) xa2Var.a;
                            n32.b(objA);
                            closeable6 = closeable14;
                            bb2Var2 = bb2Var5;
                            ja4Var = (ja4) objA;
                            if (!(ja4Var instanceof i01)) {
                            }
                            break;
                        case 6:
                            z = xa2Var.i;
                            signals = xa2Var.d;
                            Closeable closeable15 = xa2Var.c;
                            rr3Var3 = (rr3) xa2Var.b;
                            bb2Var2 = (bb2) xa2Var.a;
                            n32.b(objA);
                            closeable9 = closeable15;
                            m01Var = (ja4) objA;
                            closeable7 = closeable9;
                            closeable8 = closeable7;
                            rr3Var4 = rr3Var3;
                            bb2Var3 = bb2Var2;
                            signals2 = signals;
                            if (bb2Var3.k.S()) {
                            }
                            break;
                        case 7:
                            z = xa2Var.i;
                            ne4Var = xa2Var.g;
                            rr3VarA = xa2Var.f;
                            rr3Var5 = xa2Var.e;
                            signals2 = xa2Var.d;
                            closeable8 = xa2Var.c;
                            rr3Var4 = (rr3) xa2Var.b;
                            bb2Var3 = (bb2) xa2Var.a;
                            try {
                                n32.b(objA);
                                ne4Var.getClass();
                                m01Var = ne4.a((ja4) objA);
                                if (m01Var instanceof i01) {
                                }
                                fu.a(rr3VarA, (Throwable) null);
                                Closeable closeable1022 = closeable8;
                                if (m01Var instanceof i01) {
                                }
                            } catch (Throwable th11) {
                                th = th11;
                                rr3Var5.b(th);
                                if (!(th instanceof la4)) {
                                }
                            }
                            break;
                        case 8:
                            bb2 bb2Var6 = (bb2) xa2Var.a;
                            n32.b(objA);
                            bb2Var4 = bb2Var6;
                            ja4Var2 = (ja4) objA;
                            if (!(ja4Var2 instanceof i01)) {
                            }
                            break;
                        case 9:
                            ac3Var = (ac3) xa2Var.b;
                            bb2Var4 = (bb2) xa2Var.a;
                            n32.b(objA);
                            hs3.a().g().b.b = ac3Var.b.h;
                            boolean z22 = !ac3Var.a.isEmpty();
                            bb2Var4.r = z22;
                            zn.d(bb2Var4.p, (a20) null, (s20) null, new ab2(ac3Var, bb2Var4, z22, null), 3, (Object) null);
                            bb2Var4.q = true;
                            ec3Var = new ec3(new wb3(bb2Var4.d), ac3Var);
                            xm3Var = bb2Var4.f;
                            xa2Var.a = ec3Var;
                            xa2Var.b = null;
                            xa2Var.l = 10;
                            if (xm3Var.a(ec3Var, (r10) xa2Var) != objF) {
                            }
                            return objF;
                        case 10:
                            ec3Var2 = (ec3) xa2Var.a;
                            n32.b(objA);
                            return new q01(ec3Var2);
                        default:
                            t72.a("call to 'resume' before 'invoke' with coroutine");
                            return null;
                    }
                } catch (Throwable th12) {
                    th = th12;
                    A = closeable8;
                    rr3Var = rr3Var4;
                    rr3Var.b(th);
                    if (!(th instanceof la4)) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        rr3Var.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                }
            } catch (Throwable th13) {
                th = th13;
            }
        } catch (Throwable th14) {
            th = th14;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0094 A[Catch: all -> 0x00b5, TryCatch #3 {all -> 0x00b5, blocks: (B:50:0x017f, B:52:0x0183, B:30:0x008e, B:32:0x0094, B:35:0x00b8), top: B:91:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00b8 A[Catch: all -> 0x00b5, TRY_LEAVE, TryCatch #3 {all -> 0x00b5, blocks: (B:50:0x017f, B:52:0x0183, B:30:0x008e, B:32:0x0094, B:35:0x00b8), top: B:91:0x008e }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00fa A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:39:0x00ea, B:41:0x00fa, B:43:0x0112, B:45:0x0128, B:46:0x015d, B:48:0x0161), top: B:86:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x015d A[Catch: all -> 0x0041, TryCatch #0 {all -> 0x0041, blocks: (B:14:0x003c, B:39:0x00ea, B:41:0x00fa, B:43:0x0112, B:45:0x0128, B:46:0x015d, B:48:0x0161), top: B:86:0x003c }] */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v11, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r2v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Signals signals, r10 r10Var) {
        ta2 ta2Var;
        rr3 rr3VarA;
        rr3 rr3Var;
        Signals signals2;
        rr3 rr3Var2;
        ja4 ja4Var;
        Signals signals3;
        rr3 rr3Var3;
        rr3 rr3Var4;
        ja4 ja4Var2;
        ?? r2;
        bb2 bb2Var = this;
        if (r10Var instanceof ta2) {
            ta2Var = (ta2) r10Var;
            int i = ta2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ta2Var.g = i - Integer.MIN_VALUE;
            } else {
                ta2Var = new ta2(bb2Var, r10Var);
            }
        }
        ta2 ta2Var2 = ta2Var;
        Object objA = ta2Var2.e;
        Object objF = xz0.f();
        int i2 = ta2Var2.g;
        if (i2 != 0) {
            if (i2 == 1) {
                rr3 rr3Var5 = ta2Var2.d;
                rr3 rr3Var6 = (rr3) ta2Var2.c;
                Signals signals4 = (Signals) ta2Var2.b;
                bb2 bb2Var2 = (bb2) ta2Var2.a;
                try {
                    n32.b(objA);
                    signals2 = signals4;
                    bb2Var = bb2Var2;
                    rr3Var = rr3Var5;
                    rr3Var2 = rr3Var6;
                    try {
                        ja4Var = (ja4) objA;
                        if (ja4Var instanceof i01) {
                            ja4Var.getClass();
                            ((q01) ja4Var).getClass();
                            j43 j43Var = bb2Var.h;
                            yp2 yp2VarO0 = bb2Var.k.o0();
                            hj2 hj2VarM0 = bb2Var.k.m0();
                            Map mapW = bb2Var.k.w();
                            ta2Var2.a = signals2;
                            ta2Var2.b = rr3Var2;
                            ta2Var2.c = rr3Var;
                            ta2Var2.d = null;
                            ta2Var2.g = 2;
                            Signals signals5 = signals2;
                            objA = j43Var.a(signals5, yp2VarO0, hj2VarM0, mapW, ta2Var2);
                            if (objA != objF) {
                                signals3 = signals5;
                                rr3Var3 = rr3Var;
                                rr3Var4 = rr3Var2;
                                ja4Var2 = (ja4) objA;
                                Splitter splitter = f01.a;
                                f01.a(new ua2(ja4Var2));
                                if (!(ja4Var2 instanceof q01)) {
                                }
                                rr3Var = rr3Var3;
                                rr3Var2 = rr3Var4;
                            }
                            return objF;
                        }
                        ja4Var2 = (i01) ja4Var;
                        signals2.a2 = new ClientRequestBuildingData(null, null, "CSRB error: " + ja4Var2, null, null, null, 247);
                    } catch (Throwable th) {
                        th = th;
                        rr3VarA = rr3Var2;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    r2 = rr3Var5;
                    rr3Var4 = rr3Var6;
                }
            } else {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                r2 = ta2Var2.c;
                rr3Var4 = (rr3) ta2Var2.b;
                signals3 = (Signals) ta2Var2.a;
                try {
                    n32.b(objA);
                    rr3Var3 = r2;
                    ja4Var2 = (ja4) objA;
                    Splitter splitter2 = f01.a;
                    f01.a(new ua2(ja4Var2));
                    if (!(ja4Var2 instanceof q01)) {
                        String str = ((zt) ((q01) ja4Var2).a()).e;
                        List list = ((zt) ((q01) ja4Var2).a()).a;
                        signals3.a2 = new ClientRequestBuildingData(str, ((zt) ((q01) ja4Var2).a()).c, list != null ? bw.c0(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null) : null, fn.a(((zt) ((q01) ja4Var2).a()).d), signals3.C0, ((zt) ((q01) ja4Var2).a()).f, 65);
                    } else if (ja4Var2 instanceof i01) {
                        signals3.a2 = new ClientRequestBuildingData(null, null, "CSRB error: " + ja4Var2, null, null, null, 247);
                    }
                    rr3Var = rr3Var3;
                    rr3Var2 = rr3Var4;
                } catch (Throwable th3) {
                    th = th3;
                }
            }
            rr3Var = r2;
            rr3VarA = rr3Var4;
            try {
                rr3VarA.b(th);
                if (th instanceof la4) {
                    throw th;
                }
                if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                    rr3VarA.a(th);
                }
                if (th instanceof dw2) {
                    throw new i21((dw2) th);
                }
                if (th instanceof CancellationException) {
                    throw new wz0(th);
                }
                if (th instanceof w01) {
                    throw th;
                }
                throw new b01(th);
            } finally {
            }
        } else {
            n32.b(objA);
            rr3VarA = hs3.a(s11.CUI_NAME_ADREQUEST_BUILDURL, tv.l(), true);
            try {
                defpackage.au3 au3Var = bb2Var.a;
                ta2Var2.a = bb2Var;
                signals2 = signals;
                ta2Var2.b = signals2;
                ta2Var2.c = rr3VarA;
                ta2Var2.d = rr3VarA;
                ta2Var2.g = 1;
                Object objE = ((yq1) au3Var).e(ta2Var2);
                if (objE != objF) {
                    rr3Var = rr3VarA;
                    rr3Var2 = rr3Var;
                    objA = objE;
                    ja4Var = (ja4) objA;
                    if (ja4Var instanceof i01) {
                    }
                }
                return objF;
            } catch (Throwable th4) {
                th = th4;
                rr3Var = rr3VarA;
            }
        }
        if (ja4Var2 instanceof i01) {
            xs3.a((i01) ja4Var2, false);
        }
        fu.a(rr3Var, (Throwable) null);
        return ja4Var2;
    }

    @Override // defpackage.bx3
    public final Object a(i01 i01Var, ResponseInfo responseInfo, r10 r10Var) {
        return a(this, i01Var, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x00a5, code lost:
    
        if (ads_mobile_sdk.b53.d(r12, r13, r11, r0) == r1) goto L44;
     */
    /* JADX WARN: Code restructure failed: missing block: B:43:0x00cc, code lost:
    
        if (ads_mobile_sdk.b53.d(r12, r13, r11, r0) == r1) goto L44;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(bb2 bb2Var, i01 i01Var, r10 r10Var) {
        va2 va2Var;
        boolean z;
        boolean z2;
        Object objA;
        if (r10Var instanceof va2) {
            va2Var = (va2) r10Var;
            int i = va2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                va2Var.g = i - Integer.MIN_VALUE;
            } else {
                va2Var = new va2(bb2Var, r10Var);
            }
        }
        Object obj = va2Var.e;
        Object objF = xz0.f();
        int i2 = va2Var.g;
        if (i2 == 0) {
            n32.b(obj);
            z = bb2Var.r;
            z2 = bb2Var.q;
            b53 b53Var = bb2Var.j;
            String strS = bb2Var.d.s();
            j53 j53Var = bb2Var.e;
            va2Var.a = bb2Var;
            va2Var.b = i01Var;
            va2Var.c = z;
            va2Var.d = z2;
            va2Var.g = 1;
            b53Var.getClass();
            objA = b53.a(b53Var, strS, j53Var, va2Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            if (i2 == 3) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        boolean z3 = va2Var.d;
        boolean z4 = va2Var.c;
        i01 i01Var2 = va2Var.b;
        bb2 bb2Var2 = va2Var.a;
        n32.b(obj);
        z2 = z3;
        bb2Var = bb2Var2;
        objA = obj;
        z = z4;
        i01Var = i01Var2;
        zr0 zr0Var = (zr0) objA;
        if (zr0Var == zr0.c) {
            return j03.a;
        }
        bb2Var.getClass();
        if ((i01Var instanceof n01) && ((n01) i01Var).d) {
            return j03.a;
        }
        if (!z2) {
            b53 b53Var2 = bb2Var.j;
            String strS2 = bb2Var.d.s();
            j53 j53Var2 = bb2Var.e;
            va2Var.a = null;
            va2Var.b = null;
            va2Var.g = 2;
            b53Var2.getClass();
        } else {
            if (!z || (zr0Var != zr0.e && zr0Var != zr0.f)) {
                return j03.a;
            }
            b53 b53Var3 = bb2Var.j;
            String strS3 = bb2Var.d.s();
            j53 j53Var3 = bb2Var.e;
            va2Var.a = null;
            va2Var.b = null;
            va2Var.g = 3;
            b53Var3.getClass();
        }
        return objF;
    }

    @Override // defpackage.bx3
    public final Object a(ec3 ec3Var, i2 i2Var, ResponseInfo responseInfo, r10 r10Var) {
        return a(this, r10Var);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006f, code lost:
    
        if (ads_mobile_sdk.b53.c(r8, r2, r7, r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(bb2 bb2Var, r10 r10Var) {
        wa2 wa2Var;
        if (r10Var instanceof wa2) {
            wa2Var = (wa2) r10Var;
            int i = wa2Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                wa2Var.d = i - Integer.MIN_VALUE;
            } else {
                wa2Var = new wa2(bb2Var, r10Var);
            }
        }
        Object objA = wa2Var.b;
        Object objF = xz0.f();
        int i2 = wa2Var.d;
        if (i2 == 0) {
            n32.b(objA);
            b53 b53Var = bb2Var.j;
            String strS = bb2Var.d.s();
            j53 j53Var = bb2Var.e;
            wa2Var.a = bb2Var;
            wa2Var.d = 1;
            b53Var.getClass();
            objA = b53.a(b53Var, strS, j53Var, wa2Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(objA);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        bb2Var = wa2Var.a;
        n32.b(objA);
        if (((zr0) objA) != zr0.e) {
            return j03.a;
        }
        b53 b53Var2 = bb2Var.j;
        String strS2 = bb2Var.d.s();
        j53 j53Var2 = bb2Var.e;
        wa2Var.a = null;
        wa2Var.d = 2;
        b53Var2.getClass();
    }

    @Override // defpackage.y04
    public final Object b(r10 r10Var) {
        return b(this, r10Var);
    }
}
