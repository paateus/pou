package com.vungle.ads.internal.presenter;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Handler;
import android.view.MotionEvent;
import com.iab.omid.library.vungle.adsession.AdSession;
import com.unity3d.ads.core.domain.HandleInvocationsFromAdViewer;
import com.vungle.ads.AdConfig;
import com.vungle.ads.IndexHtmlError;
import com.vungle.ads.InvalidCTAUrl;
import com.vungle.ads.MraidTemplateError;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.PrivacyUrlError;
import com.vungle.ads.TpatError;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewError;
import com.vungle.ads.WebViewRenderProcessUnresponsive;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.model.d1;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.q1;
import com.vungle.ads.internal.model.w2;
import com.vungle.ads.internal.model.y1;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.o0;
import com.vungle.ads.internal.p1;
import com.vungle.ads.internal.presenter.r;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.PathProvider;
import defpackage.a71;
import defpackage.as2;
import defpackage.b41;
import defpackage.bw;
import defpackage.dc1;
import defpackage.g12;
import defpackage.i81;
import defpackage.k81;
import defpackage.l32;
import defpackage.n32;
import defpackage.s92;
import defpackage.tv;
import defpackage.u92;
import defpackage.v21;
import defpackage.vj2;
import defpackage.vz0;
import defpackage.xx2;
import defpackage.y61;
import defpackage.zr2;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class r implements com.vungle.ads.internal.ui.view.n, com.vungle.ads.internal.ui.view.o {
    public final com.vungle.ads.internal.ui.view.j a;
    public final i0 b;
    public final j3 c;
    public final com.vungle.ads.internal.ui.x d;
    public Executor e;
    public final com.vungle.ads.internal.omsdk.e f;
    public final com.vungle.ads.internal.platform.f g;
    public long h;
    public a i;
    public boolean j;
    public final AtomicBoolean k;
    public final AtomicBoolean l;
    public Long m;
    public String n;
    public final g81 o;
    public final g81 p;
    public final g81 q;
    public final g81 r;
    public z s;
    public y t;
    public final g81 u;
    public final g81 v;
    public boolean w;
    public final g81 x;
    public long y;
    public static final Set z = vj2.g("open", "openNonMraid", "openAppStore", "openPrivacy");
    public static final Map A = dc1.l(xx2.a("checkpoint.0", Sdk.SDKMetric.SDKMetricType.AD_START_EVENT), xx2.a("clickUrl", Sdk.SDKMetric.SDKMetricType.AD_CLICK_EVENT));

    public r(com.vungle.ads.internal.ui.view.j jVar, i0 i0Var, j3 j3Var, com.vungle.ads.internal.ui.x xVar, com.vungle.ads.internal.executor.j jVar2, com.vungle.ads.internal.omsdk.e eVar, com.vungle.ads.internal.platform.f fVar) {
        jVar.getClass();
        i0Var.getClass();
        j3Var.getClass();
        xVar.getClass();
        jVar2.getClass();
        eVar.getClass();
        fVar.getClass();
        this.a = jVar;
        this.b = i0Var;
        this.c = j3Var;
        this.d = xVar;
        this.e = jVar2;
        this.f = eVar;
        this.g = fVar;
        this.k = new AtomicBoolean(false);
        this.l = new AtomicBoolean(false);
        Context context = jVar.getContext();
        context.getClass();
        k81 k81Var = k81.a;
        this.o = i81.b(k81Var, new n(context));
        Context context2 = jVar.getContext();
        context2.getClass();
        this.p = i81.b(k81Var, new o(context2));
        Context context3 = jVar.getContext();
        context3.getClass();
        this.q = i81.b(k81Var, new p(context3));
        Context context4 = jVar.getContext();
        context4.getClass();
        this.r = i81.b(k81Var, new q(context4));
        this.u = i81.a(m.a);
        this.v = i81.a(new j(this));
        this.x = i81.a(new d(this));
    }

    public static final void d(r rVar) {
        rVar.getClass();
        String strB = rVar.c.b();
        List list = null;
        com.vungle.ads.internal.network.m mVarA = ((VungleApiClient) rVar.o.getValue()).a(new q1(list, rVar.m, rVar.b.e(), strB, rVar.n, (d1) null, 67));
        if (mVarA != null) {
            mVarA.a(new h(rVar));
            return;
        }
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("MRAIDPresenter", "Invalid ri call.");
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error RI API for placement: ");
        sbA.append(rVar.c.b());
        new NetworkUnreachable(sbA.toString()).setLogEntry$vungle_ads_release(rVar.b()).logErrorNoReturnValue$vungle_ads_release();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:100:0x023a, code lost:
    
        r15 = r0.a();
     */
    /* JADX WARN: Code restructure failed: missing block: B:101:0x023e, code lost:
    
        r0 = com.vungle.ads.internal.util.r.a("url", r18);
     */
    /* JADX WARN: Code restructure failed: missing block: B:102:0x0246, code lost:
    
        if (com.vungle.ads.internal.util.n.a(r0) != false) goto L104;
     */
    /* JADX WARN: Code restructure failed: missing block: B:103:0x0248, code lost:
    
        new com.vungle.ads.InvalidCTAUrl("Invalid CTA Url (" + r0 + ')').setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
     */
    /* JADX WARN: Code restructure failed: missing block: B:105:0x026d, code lost:
    
        if (j() == false) goto L108;
     */
    /* JADX WARN: Code restructure failed: missing block: B:106:0x026f, code lost:
    
        r16.h = 0;
        a("open", r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:108:0x0277, code lost:
    
        r16.h = 0;
        r2 = r16.a.getContext();
        r2.getClass();
        r0 = com.vungle.ads.internal.util.l.a(r15, r0, r2, b(), new com.vungle.ads.internal.presenter.f(r15, r16));
        r2 = r16.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x0293, code lost:
    
        if (r2 == null) goto L111;
     */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x0295, code lost:
    
        r2.a("open", "adClick", r16.c.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x029e, code lost:
    
        if (r0 == false) goto L286;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x02a0, code lost:
    
        r0 = r16.i;
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x02a2, code lost:
    
        if (r0 == null) goto L287;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x02a4, code lost:
    
        r0.a("open", "adLeftApplication", r16.c.b());
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x021a, code lost:
    
        if (r17.equals("open") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:96:0x022e, code lost:
    
        if (r17.equals("openNonMraid") == false) goto L256;
     */
    /* JADX WARN: Code restructure failed: missing block: B:98:0x0232, code lost:
    
        r0 = r16.b.c();
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x0238, code lost:
    
        if (r0 == null) goto L101;
     */
    /* JADX WARN: Removed duplicated region for block: B:267:0x0678  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(String str, b41 b41Var) {
        int iIntValue;
        Integer numQ;
        Object objB;
        String upperCase;
        long j;
        List listA;
        str.getClass();
        b41Var.getClass();
        boolean z2 = true;
        String strA = null;
        Map map = null;
        switch (str.hashCode()) {
            case -1988620632:
                if (str.equals("detectBlackScreen")) {
                    String strA2 = com.vungle.ads.internal.util.r.a("samplingFactor", b41Var);
                    if (strA2 == null || (numQ = zr2.q(strA2)) == null) {
                        iIntValue = 100;
                    } else {
                        Integer num = numQ.intValue() > 0 ? numQ : null;
                        if (num != null) {
                            iIntValue = num.intValue();
                        }
                    }
                    this.d.a(iIntValue);
                    break;
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -1912374177:
                if (str.equals("successfulView")) {
                    e();
                    break;
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z32 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -1422950858:
                if (str.equals(HandleInvocationsFromAdViewer.KEY_ACTION)) {
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z322 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -735200587:
                if (str.equals("actionWithValue")) {
                    String strA3 = com.vungle.ads.internal.util.r.a("event", b41Var);
                    String strA4 = com.vungle.ads.internal.util.r.a("value", b41Var);
                    if (as2.z(HandleInvocationsFromAdViewer.KEY_VIDEO_LENGTH, strA3, true)) {
                        try {
                            l32.a aVar = l32.b;
                            objB = l32.b(strA4 != null ? Long.valueOf(Long.parseLong(strA4)) : null);
                        } catch (Throwable th) {
                            l32.a aVar2 = l32.b;
                            objB = l32.b(n32.a(th));
                        }
                        Long l = (Long) (l32.g(objB) ? null : objB);
                        this.y = l != null ? l.longValue() : 0L;
                        break;
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -660787472:
                if (str.equals("consentAction")) {
                    String strA5 = com.vungle.ads.internal.util.r.a("event", b41Var);
                    PrivacyConsent privacyConsent = PrivacyConsent.OPT_OUT;
                    String value = vz0.a(strA5, privacyConsent.getValue()) ? privacyConsent.getValue() : PrivacyConsent.OPT_IN.getValue();
                    PrivacyManager.INSTANCE.getClass();
                    PrivacyManager.a(value, "vungle_modal", null);
                    break;
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z32222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -649897046:
                if (str.equals("openAppStore")) {
                    com.vungle.ads.internal.model.i iVarC = this.b.c();
                    String strA6 = iVarC != null ? iVarC.a() : null;
                    String strA7 = com.vungle.ads.internal.util.r.a("url", b41Var);
                    if (!com.vungle.ads.internal.util.n.a(strA7)) {
                        new InvalidCTAUrl("Invalid InlineInstall Url (" + strA7 + ')').setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                    }
                    Context context = this.a.getContext();
                    context.getClass();
                    boolean zA = com.vungle.ads.internal.util.l.a(strA6, null, context, b(), new f(strA6, this));
                    if (zA) {
                        z2 = zA;
                    } else {
                        zA = false;
                        if (strA7 == null || strA7.length() == 0) {
                            a("url: " + strA7 + ", message: url is null/empty");
                        } else {
                            Uri uri = Uri.parse(strA7);
                            uri.getClass();
                            Intent intent = new Intent("android.intent.action.VIEW", uri);
                            intent.setPackage("com.android.vending");
                            if (!(this.a.getContext() instanceof Activity)) {
                                intent.addFlags(268435456);
                            }
                            if (intent.resolveActivity(this.a.getContext().getPackageManager()) == null) {
                                a("url: " + strA7 + ", message: play store not installed");
                            } else {
                                y yVar = this.t;
                                lo1 lo1VarA = yVar != null ? ((com.vungle.ads.internal.ui.k) yVar).a(intent) : new lo1(Boolean.FALSE, (Object) null);
                                boolean zBooleanValue = ((Boolean) lo1VarA.a()).booleanValue();
                                String str2 = (String) lo1VarA.b();
                                if (zBooleanValue) {
                                    String strA8 = com.iab.omid.library.vungle.d.a("url: ", strA7);
                                    i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
                                    i2Var.c = 1L;
                                    AnalyticsClient.INSTANCE.a(i2Var, b(), strA8);
                                } else {
                                    a("url: " + strA7 + ", message: " + str2);
                                }
                            }
                        }
                        z2 = zA;
                    }
                    if (z2) {
                        this.h = 0L;
                        a aVar3 = this.i;
                        if (aVar3 != null) {
                            aVar3.a("open", "adClick", this.c.b());
                        }
                        a aVar4 = this.i;
                        if (aVar4 != null) {
                            aVar4.a("open", "adLeftApplication", this.c.b());
                            break;
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z322222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -568000867:
                if (str.equals("pingUrl")) {
                    String strA9 = com.vungle.ads.internal.util.r.a("requestType", b41Var);
                    if (strA9 != null) {
                        upperCase = strA9.toUpperCase(Locale.ROOT);
                        upperCase.getClass();
                    } else {
                        upperCase = null;
                    }
                    if (!bw.P(tv.o("GET", "POST"), upperCase)) {
                        new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, "Invalid request type: " + upperCase + ". Only 'GET' and 'POST' are supported").setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                        break;
                    } else {
                        String strA10 = com.vungle.ads.internal.util.r.a("url", b41Var);
                        String strA11 = com.vungle.ads.internal.util.r.a("requestData", b41Var);
                        boolean z4 = Boolean.parseBoolean(com.vungle.ads.internal.util.r.a("retry", b41Var));
                        String strA12 = com.vungle.ads.internal.util.r.a("headers", b41Var);
                        if (strA12 != null) {
                            try {
                                v21.a aVar5 = v21.d;
                                u92 u92VarA = aVar5.a();
                                a71.a aVar6 = a71.c;
                                y61 y61VarB = s92.b(u92VarA, g12.m(Map.class, aVar6.a(g12.k(String.class)), aVar6.a(g12.k(String.class))));
                                y61VarB.getClass();
                                map = (Map) aVar5.c(y61VarB, strA12);
                            } catch (Exception unused) {
                                new TpatError(Sdk.SDKError.Reason.TPAT_ERROR, com.iab.omid.library.vungle.d.a("Failed to decode header: ", strA12)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                                return;
                            }
                        }
                        if (!com.vungle.ads.internal.util.z.a(strA10)) {
                            new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "URL is missing in params from a template for generic tpat").setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                            break;
                        } else if (strA10 != null) {
                            com.vungle.ads.internal.network.p pVarA = new com.vungle.ads.internal.network.p(strA10).a(map).a(strA11).a(z4).b("pingUrl").a(b());
                            if (vz0.a(upperCase, "GET")) {
                                pVarA.b();
                            } else {
                                pVarA.c();
                            }
                            c().a(pVarA.a(), false);
                            break;
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -511324706:
                if (str.equals("openPrivacy")) {
                    String strA13 = com.vungle.ads.internal.util.r.a("url", b41Var);
                    if (!j()) {
                        if (strA13 != null && strA13.length() != 0) {
                            if (com.vungle.ads.internal.util.n.a(strA13)) {
                                this.h = 0L;
                                AnalyticsClient.a(AnalyticsClient.INSTANCE, new i2(Sdk.SDKMetric.SDKMetricType.PRIVACY_URL_OPENED), b(), 4);
                                Context context2 = this.a.getContext();
                                context2.getClass();
                                if (!com.vungle.ads.internal.util.l.a(null, strA13, context2, b(), null)) {
                                    new PrivacyUrlError(com.iab.omid.library.vungle.d.a("Failed to launch privacy url: ", strA13)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                                    break;
                                } else {
                                    a aVar7 = this.i;
                                    if (aVar7 != null) {
                                        aVar7.a("open", "adLeftApplication", this.c.b());
                                        break;
                                    }
                                }
                            } else {
                                j = 0;
                            }
                        } else {
                            j = 0;
                        }
                        this.h = j;
                        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Invalid privacy url: ");
                        if (strA13 == null) {
                            strA13 = "nonePrivacyUrl";
                        }
                        sbA.append(strA13);
                        new PrivacyUrlError(sbA.toString()).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                        break;
                    } else {
                        this.h = 0L;
                        a("openPrivacy", strA13, true);
                        break;
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z32222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case -418575596:
                break;
            case -348095344:
                if (str.equals("useCustomPrivacy")) {
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z322222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 3417674:
                break;
            case 3566511:
                if (str.equals("tpat")) {
                    String strA14 = com.vungle.ads.internal.util.r.a("event", b41Var);
                    if (strA14 != null && strA14.length() != 0) {
                        Sdk.SDKMetric.SDKMetricType sDKMetricType = (Sdk.SDKMetric.SDKMetricType) A.get(strA14);
                        if (sDKMetricType != null) {
                            AnalyticsClient.a(AnalyticsClient.INSTANCE, new i2(sDKMetricType), b(), 4);
                        }
                        if (vz0.a(strA14, "checkpoint.0")) {
                            listA = this.b.b(strA14, ((com.vungle.ads.internal.platform.c) this.g).e(), String.valueOf(((com.vungle.ads.internal.platform.c) this.g).k()));
                        } else {
                            boolean zA2 = vz0.a(strA14, "video.length");
                            i0 i0Var = this.b;
                            listA = zA2 ? i0.a(i0Var, strA14, String.valueOf(this.y), 4) : i0.a(i0Var, strA14, (String) null, 6);
                        }
                        if (listA != null) {
                            Iterator it = listA.iterator();
                            while (it.hasNext()) {
                                c().a(new com.vungle.ads.internal.network.p((String) it.next()).b(strA14).a(b()).a(), false);
                            }
                        }
                        if (vz0.a(strA14, "checkpoint.0") && !this.j) {
                            this.j = true;
                            a aVar8 = this.i;
                            if (aVar8 != null) {
                                aVar8.a("adViewed", null, this.c.b());
                            }
                            Handler handler = com.vungle.ads.internal.util.y.a;
                            com.vungle.ads.internal.util.y.a(new i(this));
                            break;
                        }
                    } else {
                        new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, "Empty tpat key").setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                        break;
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 94756344:
                if (str.equals("close")) {
                    a();
                    break;
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z32222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 96784904:
                if (str.equals("error")) {
                    String strA15 = com.vungle.ads.internal.util.r.a("code", b41Var);
                    boolean z5 = Boolean.parseBoolean(com.vungle.ads.internal.util.r.a("fatal", b41Var));
                    String strA16 = com.vungle.ads.internal.util.r.a("errorMessage", b41Var);
                    String str3 = strA15 + " : " + strA16;
                    MraidTemplateError mraidTemplateError = new MraidTemplateError(z5 ? Sdk.SDKError.Reason.AD_CLOSED_TEMPLATE_ERROR : Sdk.SDKError.Reason.MRAID_ERROR, str3);
                    Handler handler2 = com.vungle.ads.internal.util.y.a;
                    com.vungle.ads.internal.util.y.a(new g(this, mraidTemplateError, z5, str3));
                    break;
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z322222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 133423073:
                if (str.equals("setOrientationProperties")) {
                    String strA17 = com.vungle.ads.internal.util.r.a("forceOrientation", b41Var);
                    if (strA17 != null && strA17.length() != 0) {
                        Locale locale = Locale.ENGLISH;
                        locale.getClass();
                        String lowerCase = strA17.toLowerCase(locale);
                        lowerCase.getClass();
                        if (!vz0.a(lowerCase, "landscape")) {
                            if (vz0.a(lowerCase, "portrait")) {
                                this.a.setOrientation(7);
                                break;
                            }
                        } else {
                            this.a.setOrientation(6);
                            break;
                        }
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3222222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 592314818:
                if (str.equals("updateSignals")) {
                    String strA18 = com.vungle.ads.internal.util.r.a("signals", b41Var);
                    if (strA18 != null && strA18.length() != 0) {
                        ((com.vungle.ads.internal.signals.j) this.q.getValue()).b(strA18);
                        break;
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z32222222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 1496446614:
                if (str.equals("getAvailableDiskSpace")) {
                    try {
                        Context context3 = this.a.getContext();
                        File noBackupFilesDir = context3.getNoBackupFilesDir();
                        PathProvider pathProvider = (PathProvider) this.p.getValue();
                        String path = noBackupFilesDir.getPath();
                        path.getClass();
                        pathProvider.getClass();
                        this.d.a(PathProvider.a(path), com.vungle.ads.internal.util.z.a(context3));
                        break;
                    } catch (Exception e) {
                        boolean z6 = com.vungle.ads.internal.util.u.a;
                        StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Failed to get available disk space: ");
                        sbA2.append(e.getMessage());
                        com.vungle.ads.internal.util.t.b("MRAIDPresenter", sbA2.toString());
                        return;
                    }
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z322222222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            case 1614272768:
                if (str.equals("useCustomClose")) {
                }
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z3222222222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
            default:
                new MraidTemplateError(Sdk.SDKError.Reason.MRAID_JS_CALL_EMPTY, com.iab.omid.library.vungle.d.a("Unknown MRAID Command: ", str)).setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                boolean z32222222222222222 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("MRAIDPresenter", "processCommand# Unknown MRAID Command: ".concat(str));
                break;
        }
    }

    public final com.vungle.ads.internal.util.s b() {
        return (com.vungle.ads.internal.util.s) this.v.getValue();
    }

    public final com.vungle.ads.internal.network.r c() {
        return (com.vungle.ads.internal.network.r) this.r.getValue();
    }

    public final void e() {
        Boolean bool;
        a aVar = this.i;
        if (aVar != null) {
            aVar.a("successfulView", null, this.c.a);
        }
        if (this.c.j()) {
            ConfigManager.INSTANCE.getClass();
            w2 w2Var = ConfigManager.a;
            if (!((w2Var == null || (bool = w2Var.i) == null) ? false : bool.booleanValue()) || this.l.getAndSet(true)) {
                return;
            }
            this.e.execute(new Runnable() { // from class: j54
                @Override // java.lang.Runnable
                public final void run() {
                    r.d(this.a);
                }
            });
        }
    }

    public final void f() {
        a((VungleError) new WebViewRenderProcessUnresponsive("fatal=true"), true, (String) null);
    }

    public final void g() {
        this.d.a();
    }

    /* JADX WARN: Removed duplicated region for block: B:77:0x014d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void h() {
        String strO;
        String strL;
        String strN;
        String strM;
        boolean z2;
        IndexHtmlError indexHtmlError;
        int settings;
        this.k.set(false);
        AdConfig adConfigJ = this.b.j();
        if (adConfigJ != null && (settings = adConfigJ.getSettings()) > 0) {
            this.w = (settings & 2) == 2;
        }
        AdConfig adConfigJ2 = this.b.j();
        Integer numValueOf = adConfigJ2 != null ? Integer.valueOf(adConfigJ2.getAdOrientation()) : null;
        this.a.setOrientation((numValueOf != null && numValueOf.intValue() == 0) ? 7 : (numValueOf != null && numValueOf.intValue() == 1) ? 6 : 4);
        this.f.a();
        this.d.a((com.vungle.ads.internal.ui.view.n) this);
        this.d.a((com.vungle.ads.internal.ui.view.o) this);
        this.d.b(false);
        if (!this.b.E()) {
            String str = this.b.i;
            File file = str != null ? new File(str) : null;
            if (file == null || !file.exists()) {
                Sdk.SDKError.Reason reason = Sdk.SDKError.Reason.AD_HTML_FAILED_TO_LOAD;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Fail to load html ");
                sbA.append(file != null ? file.getPath() : null);
                indexHtmlError = new IndexHtmlError(reason, sbA.toString());
            } else {
                this.a.a(this.d, this.b.u());
                com.vungle.ads.internal.ui.view.j jVar = this.a;
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("file://");
                sbA2.append(file.getPath());
                jVar.a(sbA2.toString());
                indexHtmlError = null;
            }
            if (indexHtmlError != null) {
                indexHtmlError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
                a aVar = this.i;
                if (aVar != null) {
                    aVar.a(indexHtmlError, this.c.a);
                }
                a();
                return;
            }
        }
        this.m = Long.valueOf(System.currentTimeMillis());
        z zVar = this.s;
        this.n = zVar != null ? ((p1) zVar).p() : null;
        z zVar2 = this.s;
        if (zVar2 == null || (strO = ((p1) zVar2).o()) == null) {
            strO = "";
        }
        z zVar3 = this.s;
        if (zVar3 == null || (strL = ((p1) zVar3).l()) == null) {
            strL = "";
        }
        z zVar4 = this.s;
        if (zVar4 == null || (strN = ((p1) zVar4).n()) == null) {
            strN = "";
        }
        z zVar5 = this.s;
        if (zVar5 == null || (strM = ((p1) zVar5).m()) == null) {
            strM = "";
        }
        this.b.a(strO, strL, strN, strM);
        ConfigManager.INSTANCE.getClass();
        if (ConfigManager.m()) {
            PrivacyManager.INSTANCE.getClass();
            z2 = vz0.a("unknown", PrivacyManager.b());
        }
        this.d.a(z2, ConfigManager.l(), ConfigManager.k(), ConfigManager.i(), ConfigManager.j());
        if (z2) {
            PrivacyManager.INSTANCE.getClass();
            PrivacyManager.a("opted_out_by_timeout", "vungle_modal", "");
        }
        int iA = this.b.a(Boolean.valueOf(this.c.j()));
        if (iA > 0) {
            ((com.vungle.ads.internal.util.o) this.u.getValue()).a(new Runnable() { // from class: i54
                @Override // java.lang.Runnable
                public final void run() {
                    r.e(this.a);
                }
            }, iA);
        } else {
            this.w = true;
        }
        a aVar2 = this.i;
        if (aVar2 != null) {
            aVar2.a("start", null, this.c.b());
        }
    }

    public final void i() {
        Long l = this.m;
        if (l != null) {
            List listB = this.b.b("ad.close", String.valueOf(System.currentTimeMillis() - l.longValue()), String.valueOf(((com.vungle.ads.internal.platform.c) this.g).k()));
            if (listB != null) {
                Iterator it = listB.iterator();
                while (it.hasNext()) {
                    com.vungle.ads.internal.network.p pVar = new com.vungle.ads.internal.network.p((String) it.next());
                    pVar.i = "ad.close";
                    pVar.j = b();
                    c().a(pVar.a(), false);
                }
            }
        }
    }

    public final boolean j() {
        y1 y1Var;
        Long l;
        y1 y1Var2;
        Boolean bool;
        ConfigManager.INSTANCE.getClass();
        w2 w2Var = ConfigManager.a;
        if ((w2Var == null || (y1Var2 = w2Var.q) == null || (bool = y1Var2.a) == null) ? false : bool.booleanValue()) {
            return false;
        }
        if (this.h == 0) {
            return true;
        }
        long jCurrentTimeMillis = System.currentTimeMillis() - this.h;
        w2 w2Var2 = ConfigManager.a;
        return jCurrentTimeMillis > ((w2Var2 == null || (y1Var = w2Var2.q) == null || (l = y1Var.b) == null) ? Long.MAX_VALUE : l.longValue());
    }

    public static final void c(r rVar) {
        rVar.getClass();
        rVar.i();
    }

    public static final void e(r rVar) {
        rVar.getClass();
        rVar.w = true;
    }

    public final void d() {
        if (this.w) {
            this.a.a("javascript:window.vungle.mraidBridgeExt.requestMRAIDClose()");
        }
    }

    public final void a(a aVar) {
        this.i = aVar;
    }

    public final void a(z zVar) {
        this.s = zVar;
    }

    public final void a(com.vungle.ads.internal.ui.k kVar) {
        this.t = kVar;
    }

    public final void a(int i) {
        long j;
        AdSession adSession;
        a aVar;
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", "detach()");
        boolean z3 = (i & 1) != 0;
        boolean z4 = (i & 2) != 0;
        com.vungle.ads.internal.ui.x xVar = this.d;
        xVar.q = null;
        xVar.o = null;
        if (!z3 && z4 && !this.k.getAndSet(true) && (aVar = this.i) != null) {
            aVar.a("end", null, this.c.a);
        }
        com.vungle.ads.internal.omsdk.e eVar = this.f;
        if (!eVar.b || (adSession = eVar.c) == null) {
            j = 0;
        } else {
            adSession.finish();
            j = com.vungle.ads.internal.omsdk.e.d;
        }
        eVar.b = false;
        eVar.c = null;
        this.a.a(j);
    }

    public final void a(MotionEvent motionEvent) {
        if (motionEvent != null) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("MRAIDPresenter", "user interaction");
            this.h = System.currentTimeMillis();
            ((o0) this.x.getValue()).a(motionEvent);
        }
    }

    public final void a() {
        if (com.vungle.ads.internal.util.y.a()) {
            this.e.execute(new Runnable() { // from class: g54
                @Override // java.lang.Runnable
                public final void run() {
                    r.c(this.a);
                }
            });
        } else {
            i();
        }
        com.vungle.ads.internal.util.y.a(new e(this));
    }

    public final void a(String str) throws Throwable {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new k(this));
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.INLINE_INSTALL_STATUS);
        i2Var.c = 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        analyticsClient.a(i2Var, b(), str);
        analyticsClient.c(Sdk.SDKError.Reason.INLINE_INSTALL_ERROR, String.valueOf(str), b());
    }

    public final void a(String str, String str2) throws Throwable {
        str.getClass();
        str2.getClass();
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("MRAIDPresenter", new l(str, str2));
        if (z.contains(str)) {
            a(str, str2, false);
        }
    }

    public final void a(String str, String str2, boolean z2) throws Throwable {
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.BANNER_AUTO_REDIRECT);
        StringBuilder sb = new StringBuilder("command: ");
        sb.append(str);
        sb.append(", mainFrame: ");
        sb.append(z2);
        if (str2 != null) {
            sb.append(", url: ");
            sb.append(str2);
        }
        i2Var.a(sb.toString());
        AnalyticsClient.a(AnalyticsClient.INSTANCE, i2Var, b(), 4);
    }

    public final void a(boolean z2, String str) {
        str.getClass();
        if (z2) {
            WebViewError webViewError = new WebViewError(str);
            webViewError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(webViewError, this.c.a);
            }
            a();
        }
    }

    public final void a(VungleError vungleError, boolean z2, String str) {
        boolean z3 = com.vungle.ads.internal.util.u.a;
        StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("handleWebViewException: ");
        sbA.append(vungleError.getLocalizedMessage());
        sbA.append(", fatal: ");
        sbA.append(z2);
        sbA.append(", errorMsg: ");
        sbA.append(str);
        com.vungle.ads.internal.util.t.b("MRAIDPresenter", sbA.toString());
        vungleError.setLogEntry$vungle_ads_release(b()).logErrorNoReturnValue$vungle_ads_release();
        if (z2) {
            a aVar = this.i;
            if (aVar != null) {
                aVar.a(vungleError, this.c.a);
            }
            a();
        }
    }
}
