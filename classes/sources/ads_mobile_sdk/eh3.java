package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.ClientRequestBuildingData;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.Signal;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialSignalRequest;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import defpackage.bn3;
import defpackage.in3;
import defpackage.ja4;
import defpackage.la4;
import defpackage.z94;
import java.io.Closeable;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eh3 {
    public final o20 a;
    public final a20 b;
    public final String c;
    public final int d;
    public final SignalRequest e;
    public final g83 f;
    public final ks3 g;
    public final yf3 h;
    public final com.google.android.libraries.ads.mobile.sdk.internal.signals.a i;
    public final defpackage.au3 j;
    public final in3 k;
    public final ex0 l;
    public final j43 m;
    public final z94 n;
    public final Gson o;

    public eh3(o20 o20Var, a20 a20Var, String str, int i, SignalRequest signalRequest, g83 g83Var, ks3 ks3Var, yf3 yf3Var, com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar, defpackage.au3 au3Var, in3 in3Var, ex0 ex0Var, j43 j43Var, z94 z94Var, Gson gson) {
        o20Var.getClass();
        a20Var.getClass();
        str.getClass();
        signalRequest.getClass();
        g83Var.getClass();
        ks3Var.getClass();
        yf3Var.getClass();
        aVar.getClass();
        au3Var.getClass();
        in3Var.getClass();
        ex0Var.getClass();
        j43Var.getClass();
        z94Var.getClass();
        gson.getClass();
        this.a = o20Var;
        this.b = a20Var;
        this.c = str;
        this.d = i;
        this.e = signalRequest;
        this.f = g83Var;
        this.g = ks3Var;
        this.h = yf3Var;
        this.i = aVar;
        this.j = au3Var;
        this.k = in3Var;
        this.l = ex0Var;
        this.m = j43Var;
        this.n = z94Var;
        this.o = gson;
    }

    /* JADX WARN: Code restructure failed: missing block: B:130:0x02b6, code lost:
    
        if (r3.a(r0, r5, r6, r9, r8) == r2) goto L131;
     */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01d1  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) throws ok1 {
        ah3 ah3Var;
        String str;
        boolean z;
        Object objA;
        eh3 eh3Var;
        boolean z2;
        Signals signals;
        ja4 m01Var;
        Signals signals2;
        eh3 eh3Var2;
        pg3 pg3Var;
        List list;
        ja4 ja4Var;
        eh3 eh3Var3 = this;
        if (r10Var instanceof ah3) {
            ah3Var = (ah3) r10Var;
            int i = ah3Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                ah3Var.g = i - Integer.MIN_VALUE;
            } else {
                ah3Var = new ah3(eh3Var3, r10Var);
            }
        }
        ah3 ah3Var2 = ah3Var;
        Object objA2 = ah3Var2.e;
        Object objF = xz0.f();
        int i2 = ah3Var2.g;
        if (i2 == 0) {
            n32.b(objA2);
            ks3 ks3Var = eh3Var3.g;
            tn1 tn1Var = ks3Var.b;
            tn1Var.a = eh3Var3.c;
            tn1Var.c = eh3Var3.d;
            tn1Var.d = eh3Var3.e.D();
            n03 n03Var = ks3Var.a;
            String strB = eh3Var3.e.B();
            String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            if (strB == null) {
                strB = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            n03Var.g = strB;
            n03 n03Var2 = ks3Var.a;
            String strS = eh3Var3.e.s();
            if (strS != null) {
                str2 = strS;
            }
            n03Var2.b = str2;
            n03 n03Var3 = ks3Var.a;
            SignalRequest signalRequest = eh3Var3.e;
            n03Var3.c = signalRequest instanceof AppOpenSignalRequest ? j53.e : signalRequest instanceof BannerSignalRequest ? j53.f : signalRequest instanceof IconSignalRequest ? j53.g : signalRequest instanceof InterstitialSignalRequest ? j53.h : signalRequest instanceof NativeSignalRequest ? j53.i : signalRequest instanceof RewardedSignalRequest ? j53.j : signalRequest instanceof RewardedInterstitialSignalRequest ? j53.k : signalRequest instanceof SwipeableInterstitialSignalRequest ? j53.l : j53.d;
            if (signalRequest instanceof SwipeableInterstitialSignalRequest) {
                if (eh3Var3.l.L0().contains(fn.c(eh3Var3.e.D().getNumber()))) {
                    return new m01(ir0.f.d() + eh3Var3.e.E() + ".", kk1.b);
                }
                if (((SwipeableInterstitialSignalRequest) eh3Var3.e).m() && ((SwipeableInterstitialSignalRequest) eh3Var3.e).j() != null) {
                    return new m01(ir0.g.d(), kk1.b);
                }
            }
            com.google.android.libraries.ads.mobile.sdk.internal.signals.a aVar = eh3Var3.i;
            ah3Var2.a = eh3Var3;
            ah3Var2.g = 1;
            objA2 = aVar.a(ah3Var2);
            if (objA2 != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            eh3Var3 = (eh3) ah3Var2.a;
            n32.b(objA2);
        } else {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 != 4) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    pg3Var = (pg3) ah3Var2.a;
                    n32.b(objA2);
                    return new q01(new Signal(pg3Var.a));
                }
                z2 = ah3Var2.d;
                str = ah3Var2.c;
                signals2 = ah3Var2.b;
                eh3Var2 = (eh3) ah3Var2.a;
                n32.b(objA2);
                ja4Var = (ja4) objA2;
                if (!(ja4Var instanceof i01)) {
                    return (i01) ja4Var;
                }
                ja4Var.getClass();
                m01Var = defpackage.x14.a((JsonObject) ((q01) ja4Var).a());
                Splitter splitter = f01.a;
                f01.a(new ch3(m01Var));
                eh3Var = eh3Var2;
                signals = signals2;
                if (!(m01Var instanceof i01)) {
                    return (i01) m01Var;
                }
                m01Var.getClass();
                pg3 pg3Var2 = (pg3) ((q01) m01Var).a();
                if (z2 && (list = pg3Var2.b) != null && (!list.isEmpty())) {
                    IllegalStateException illegalStateException = new IllegalStateException("CSRB A/B divergence: " + pg3Var2.b);
                    ((as3) eh3Var.n).a("CSRB A/B divergence", (Throwable) illegalStateException);
                    if (eh3Var.l.K()) {
                        throw illegalStateException;
                    }
                }
                if (eh3Var.e.D() != x11.SCAR_REQUEST_TYPE_PAW) {
                    String str3 = str;
                    yf3 yf3Var = eh3Var.h;
                    SignalRequest signalRequest2 = eh3Var.e;
                    String str4 = pg3Var2.a;
                    ah3Var2.a = pg3Var2;
                    ah3Var2.b = null;
                    ah3Var2.c = null;
                    ah3Var2.g = 4;
                }
                pg3Var = pg3Var2;
                return new q01(new Signal(pg3Var.a));
            }
            z2 = ah3Var2.d;
            str = ah3Var2.c;
            signals = ah3Var2.b;
            eh3Var = (eh3) ah3Var2.a;
            n32.b(objA2);
            m01Var = (ja4) objA2;
            if (!eh3Var.l.S()) {
                String json = eh3Var.o.toJson(signals);
                Splitter splitter2 = f01.a;
                f01.a(new bh3(json));
                bn3 bn3Var = eh3Var.j;
                json.getClass();
                ah3Var2.a = eh3Var;
                ah3Var2.b = signals;
                ah3Var2.c = str;
                ah3Var2.d = z2;
                ah3Var2.g = 3;
                objA2 = ((rp0) bn3Var).a("google.afma.request.getSignals", json, (r10) ah3Var2);
                if (objA2 != objF) {
                    signals2 = signals;
                    eh3Var2 = eh3Var;
                    ja4Var = (ja4) objA2;
                    if (!(ja4Var instanceof i01)) {
                    }
                }
                return objF;
            }
            if (m01Var == null) {
                m01Var = new m01("Client side request building returned null while building URL.");
            } else if (!(m01Var instanceof i01)) {
                if (!(m01Var instanceof q01)) {
                    defpackage.iq3.a();
                    return null;
                }
                m01Var = new q01(new pg3(((zt) ((q01) m01Var).a()).e, null));
            }
            if (!(m01Var instanceof i01)) {
            }
        }
        ja4 ja4Var2 = (ja4) objA2;
        if (ja4Var2 instanceof i01) {
            return (i01) ja4Var2;
        }
        ja4Var2.getClass();
        Signals signals3 = (Signals) ((q01) ja4Var2).a();
        str = signals3.C0;
        if (str == null) {
            return new m01("There was no request ID generated when generating SCAR signals.");
        }
        if (!eh3Var3.l.w) {
            eh3Var3.k.getClass();
            z = ((double) d02.a.g(1000)) < eh3Var3.l.x * 1000.0d;
            if (!eh3Var3.l.S() || z) {
                ah3Var2.a = eh3Var3;
                ah3Var2.b = signals3;
                ah3Var2.c = str;
                ah3Var2.d = z;
                ah3Var2.g = 2;
                objA = eh3Var3.a(signals3, (r10) ah3Var2);
                if (objA != objF) {
                    boolean z3 = z;
                    eh3Var = eh3Var3;
                    z2 = z3;
                    signals = signals3;
                    objA2 = objA;
                    m01Var = (ja4) objA2;
                    if (!eh3Var.l.S()) {
                    }
                }
                return objF;
            }
            boolean z4 = z;
            eh3Var = eh3Var3;
            z2 = z4;
            signals = signals3;
            m01Var = null;
            if (!eh3Var.l.S()) {
            }
        }
        if (eh3Var3.l.S()) {
        }
        ah3Var2.a = eh3Var3;
        ah3Var2.b = signals3;
        ah3Var2.c = str;
        ah3Var2.d = z;
        ah3Var2.g = 2;
        objA = eh3Var3.a(signals3, (r10) ah3Var2);
        if (objA != objF) {
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0018  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Signals signals, r10 r10Var) {
        qg3 qg3Var;
        Signals signals2;
        Signals signals3;
        ja4 ja4Var;
        eh3 eh3Var = this;
        if (r10Var instanceof qg3) {
            qg3Var = (qg3) r10Var;
            int i = qg3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                qg3Var.e = i - Integer.MIN_VALUE;
            } else {
                qg3Var = new qg3(eh3Var, r10Var);
            }
        }
        qg3 qg3Var2 = qg3Var;
        Object objE = qg3Var2.c;
        Object objF = xz0.f();
        int i2 = qg3Var2.e;
        if (i2 == 0) {
            n32.b(objE);
            defpackage.au3 au3Var = eh3Var.j;
            qg3Var2.a = eh3Var;
            signals2 = signals;
            qg3Var2.b = signals2;
            qg3Var2.e = 1;
            objE = ((yq1) au3Var).e(qg3Var2);
            if (objE != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            signals3 = (Signals) qg3Var2.a;
            n32.b(objE);
            ja4Var = (ja4) objE;
            Splitter splitter = f01.a;
            f01.a(new rg3(ja4Var));
            if (!(ja4Var instanceof q01)) {
                q01 q01Var = (q01) ja4Var;
                String str = ((zt) q01Var.a()).f;
                List list = ((zt) q01Var.a()).a;
                signals3.a2 = new ClientRequestBuildingData(null, null, list != null ? bw.c0(list, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null) : null, null, signals3.C0, str, 87);
                String str2 = ((zt) q01Var.a()).e;
                String str3 = ((zt) q01Var.a()).f;
                f01.a(new sg3(str2));
                f01.a(new tg3(str3));
                return ja4Var;
            }
            if (ja4Var instanceof i01) {
                signals3.a2 = new ClientRequestBuildingData(null, null, "CSRB error: " + ja4Var, null, null, null, 247);
            }
            return ja4Var;
        }
        Signals signals4 = qg3Var2.b;
        eh3 eh3Var2 = (eh3) qg3Var2.a;
        n32.b(objE);
        signals2 = signals4;
        eh3Var = eh3Var2;
        ja4 ja4Var2 = (ja4) objE;
        if (ja4Var2 instanceof i01) {
            i01 i01Var = (i01) ja4Var2;
            signals2.a2 = new ClientRequestBuildingData(null, null, "CSRB error: " + i01Var, null, null, null, 247);
            return i01Var;
        }
        ja4Var2.getClass();
        ((q01) ja4Var2).getClass();
        j43 j43Var = eh3Var.m;
        yp2 yp2VarO0 = eh3Var.l.o0();
        hj2 hj2VarM0 = eh3Var.l.m0();
        Map mapW = eh3Var.l.w();
        qg3Var2.a = signals2;
        qg3Var2.b = null;
        qg3Var2.e = 2;
        Signals signals5 = signals2;
        objE = j43Var.a(signals5, yp2VarO0, hj2VarM0, mapW, qg3Var2);
        if (objE != objF) {
            signals3 = signals5;
            ja4Var = (ja4) objE;
            Splitter splitter2 = f01.a;
            f01.a(new rg3(ja4Var));
            if (!(ja4Var instanceof q01)) {
            }
        }
        return objF;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x015d A[Catch: all -> 0x0035, TRY_LEAVE, TryCatch #10 {all -> 0x0035, blocks: (B:13:0x0030, B:89:0x0120, B:102:0x0159, B:104:0x015d, B:100:0x0133, B:101:0x0147), top: B:139:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00ba A[Catch: all -> 0x004c, TRY_LEAVE, TryCatch #8 {all -> 0x004c, blocks: (B:24:0x0048, B:39:0x007d, B:52:0x00b6, B:54:0x00ba, B:50:0x0090, B:51:0x00a4), top: B:139:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    /* JADX WARN: Type inference failed for: r0v14 */
    /* JADX WARN: Type inference failed for: r0v15 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r0v18 */
    /* JADX WARN: Type inference failed for: r0v19 */
    /* JADX WARN: Type inference failed for: r0v20 */
    /* JADX WARN: Type inference failed for: r0v22 */
    /* JADX WARN: Type inference failed for: r0v23 */
    /* JADX WARN: Type inference failed for: r0v24 */
    /* JADX WARN: Type inference failed for: r0v25 */
    /* JADX WARN: Type inference failed for: r0v26 */
    /* JADX WARN: Type inference failed for: r0v28 */
    /* JADX WARN: Type inference failed for: r0v29, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r0v30, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r0v35 */
    /* JADX WARN: Type inference failed for: r0v36 */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r13v0, types: [ads_mobile_sdk.eh3] */
    /* JADX WARN: Type inference failed for: r13v1 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v31, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v37, types: [java.io.Closeable] */
    /* JADX WARN: Type inference failed for: r13v43 */
    /* JADX WARN: Type inference failed for: r13v44 */
    /* JADX WARN: Type inference failed for: r13v45 */
    /* JADX WARN: Type inference failed for: r13v47 */
    /* JADX WARN: Type inference failed for: r13v48 */
    /* JADX WARN: Type inference failed for: r13v49 */
    /* JADX WARN: Type inference failed for: r14v14, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r14v24, types: [ads_mobile_sdk.rr3] */
    /* JADX WARN: Type inference failed for: r14v28, types: [ads_mobile_sdk.rr3, ads_mobile_sdk.tu2] */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v5 */
    /* JADX WARN: Type inference failed for: r14v6, types: [ads_mobile_sdk.rr3] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(eh3 eh3Var, r10 r10Var) {
        dh3 dh3Var;
        Closeable closeable;
        CancellationException th;
        ?? A;
        Closeable closeable2;
        CancellationException th2;
        ?? A2;
        ?? r0;
        dw2 e;
        rr3 rr3Var;
        Exception e2;
        Object objA;
        ?? r02;
        dw2 e3;
        rr3 rr3Var2;
        Exception e4;
        Object objA2;
        Object r01Var;
        if (r10Var instanceof dh3) {
            dh3 dh3Var2 = (dh3) r10Var;
            int i = dh3Var2.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                dh3Var2.e = i - Integer.MIN_VALUE;
                dh3Var = dh3Var2;
            } else {
                dh3Var = new dh3(eh3Var, r10Var);
            }
        }
        Object obj = dh3Var.c;
        Object objF = xz0.f();
        int i2 = dh3Var.e;
        try {
            try {
                if (i2 == 0) {
                    n32.b(obj);
                    g83 g83Var = eh3Var.f;
                    s11 s11Var = s11.CUI_NAME_SCAR_SIGNALS;
                    ks3 ks3Var = eh3Var.g;
                    List listL = tv.l();
                    if (hs3.b().a == null) {
                        A2 = g83.a(g83Var, s11Var, listL, ks3Var);
                        try {
                            dh3Var.a = A2;
                            dh3Var.b = A2;
                            dh3Var.e = 1;
                            objA2 = eh3Var.a(dh3Var);
                        } catch (Exception e5) {
                            r02 = A2;
                            e4 = e5;
                            rr3Var2 = r02;
                            rr3 rr3VarA = hs3.a();
                            rr3VarA.e().m = false;
                            rr3VarA.a(e4);
                            r01Var = new j01(e4, null, null, 6);
                            dh3Var = r02;
                            eh3Var = rr3Var2;
                            if (r01Var instanceof i01) {
                            }
                            fu.a((Closeable) eh3Var, (Throwable) null);
                            return r01Var;
                        } catch (dw2 e6) {
                            r02 = A2;
                            e3 = e6;
                            rr3Var2 = r02;
                            rr3 rr3VarA2 = hs3.a();
                            rr3VarA2.e().m = false;
                            rr3VarA2.a((Throwable) e3);
                            r01Var = new r01((dw2) null, 3);
                            dh3Var = r02;
                            eh3Var = rr3Var2;
                            if (r01Var instanceof i01) {
                            }
                            fu.a((Closeable) eh3Var, (Throwable) null);
                            return r01Var;
                        } catch (Throwable th3) {
                            th2 = th3;
                            closeable2 = A2;
                            try {
                                A2.b(th2);
                                if (!(th2 instanceof la4)) {
                                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                                        A2.a(th2);
                                    }
                                    if (!(th2 instanceof dw2)) {
                                        if (!(th2 instanceof CancellationException)) {
                                            if (th2 instanceof w01) {
                                                throw th2;
                                            }
                                            throw new b01(th2);
                                        }
                                        throw new wz0(th2);
                                    }
                                    throw new i21((dw2) th2);
                                }
                                throw th2;
                            } finally {
                            }
                        }
                        if (objA2 != objF) {
                            rr3 rr3Var3 = A2;
                            obj = objA2;
                            rr3Var2 = rr3Var3;
                            r02 = rr3Var3;
                            r01Var = (ja4) obj;
                            dh3Var = r02;
                            eh3Var = rr3Var2;
                            if (r01Var instanceof i01) {
                            }
                            fu.a((Closeable) eh3Var, (Throwable) null);
                        }
                    } else {
                        A = hs3.a(s11Var, tv.l(), true);
                        try {
                            dh3Var.a = A;
                            dh3Var.b = A;
                            dh3Var.e = 2;
                            objA = eh3Var.a(dh3Var);
                        } catch (Exception e7) {
                            r0 = A;
                            e2 = e7;
                            rr3Var = r0;
                            rr3 rr3VarA3 = hs3.a();
                            rr3VarA3.e().m = false;
                            rr3VarA3.a(e2);
                            r01Var = new j01(e2, null, null, 6);
                            dh3Var = r0;
                            eh3Var = rr3Var;
                            if (r01Var instanceof i01) {
                            }
                            fu.a((Closeable) eh3Var, (Throwable) null);
                            return r01Var;
                        } catch (dw2 e8) {
                            r0 = A;
                            e = e8;
                            rr3Var = r0;
                            rr3 rr3VarA4 = hs3.a();
                            rr3VarA4.e().m = false;
                            rr3VarA4.a((Throwable) e);
                            r01Var = new r01((dw2) null, 3);
                            dh3Var = r0;
                            eh3Var = rr3Var;
                            if (r01Var instanceof i01) {
                            }
                            fu.a((Closeable) eh3Var, (Throwable) null);
                            return r01Var;
                        } catch (Throwable th4) {
                            th = th4;
                            closeable = A;
                            try {
                                A.b(th);
                                if (!(th instanceof la4)) {
                                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                                        A.a(th);
                                    }
                                    if (!(th instanceof dw2)) {
                                        if (!(th instanceof CancellationException)) {
                                            if (th instanceof w01) {
                                                throw th;
                                            }
                                            throw new b01(th);
                                        }
                                        throw new wz0(th);
                                    }
                                    throw new i21((dw2) th);
                                }
                                throw th;
                            } finally {
                                try {
                                    throw th;
                                } finally {
                                }
                            }
                        }
                        if (objA != objF) {
                            rr3 rr3Var4 = A;
                            obj = objA;
                            rr3Var = rr3Var4;
                            r0 = rr3Var4;
                            r01Var = (ja4) obj;
                            dh3Var = r0;
                            eh3Var = rr3Var;
                            if (r01Var instanceof i01) {
                            }
                            fu.a((Closeable) eh3Var, (Throwable) null);
                        }
                    }
                    return objF;
                }
                if (i2 == 1) {
                    rr3Var2 = dh3Var.b;
                    r02 = dh3Var.a;
                    try {
                        n32.b(obj);
                        r02 = r02;
                        rr3Var2 = rr3Var2;
                        r01Var = (ja4) obj;
                        dh3Var = r02;
                        eh3Var = rr3Var2;
                    } catch (Exception e9) {
                        e4 = e9;
                        rr3 rr3VarA5 = hs3.a();
                        rr3VarA5.e().m = false;
                        rr3VarA5.a(e4);
                        r01Var = new j01(e4, null, null, 6);
                        dh3Var = r02;
                        eh3Var = rr3Var2;
                        if (r01Var instanceof i01) {
                        }
                        fu.a((Closeable) eh3Var, (Throwable) null);
                        return r01Var;
                    } catch (dw2 e10) {
                        e3 = e10;
                        rr3 rr3VarA22 = hs3.a();
                        rr3VarA22.e().m = false;
                        rr3VarA22.a((Throwable) e3);
                        r01Var = new r01((dw2) null, 3);
                        dh3Var = r02;
                        eh3Var = rr3Var2;
                        if (r01Var instanceof i01) {
                        }
                        fu.a((Closeable) eh3Var, (Throwable) null);
                        return r01Var;
                    }
                    if (r01Var instanceof i01) {
                        xs3.a((i01) r01Var, false);
                    }
                    fu.a((Closeable) eh3Var, (Throwable) null);
                } else {
                    if (i2 != 2) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    rr3Var = dh3Var.b;
                    r0 = dh3Var.a;
                    try {
                        n32.b(obj);
                        r0 = r0;
                        rr3Var = rr3Var;
                        r01Var = (ja4) obj;
                        dh3Var = r0;
                        eh3Var = rr3Var;
                    } catch (Exception e11) {
                        e2 = e11;
                        rr3 rr3VarA32 = hs3.a();
                        rr3VarA32.e().m = false;
                        rr3VarA32.a(e2);
                        r01Var = new j01(e2, null, null, 6);
                        dh3Var = r0;
                        eh3Var = rr3Var;
                        if (r01Var instanceof i01) {
                        }
                        fu.a((Closeable) eh3Var, (Throwable) null);
                        return r01Var;
                    } catch (dw2 e12) {
                        e = e12;
                        rr3 rr3VarA42 = hs3.a();
                        rr3VarA42.e().m = false;
                        rr3VarA42.a((Throwable) e);
                        r01Var = new r01((dw2) null, 3);
                        dh3Var = r0;
                        eh3Var = rr3Var;
                        if (r01Var instanceof i01) {
                        }
                        fu.a((Closeable) eh3Var, (Throwable) null);
                        return r01Var;
                    }
                    if (r01Var instanceof i01) {
                        xs3.a((i01) r01Var, false);
                    }
                    fu.a((Closeable) eh3Var, (Throwable) null);
                }
                return r01Var;
            } catch (Throwable th5) {
                dh3 dh3Var3 = dh3Var;
                closeable2 = eh3Var;
                th2 = th5;
                A2 = dh3Var3;
            }
        } catch (Throwable th6) {
            dh3 dh3Var4 = dh3Var;
            closeable = eh3Var;
            th = th6;
            A = dh3Var4;
        }
    }
}
