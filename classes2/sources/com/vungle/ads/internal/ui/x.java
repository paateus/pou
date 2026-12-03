package com.vungle.ads.internal.ui;

import android.net.Uri;
import android.os.Build;
import android.os.Handler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.services.core.network.model.HttpRequest;
import com.vungle.ads.BuildConfig;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.VungleError;
import com.vungle.ads.WebViewRenderingProcessGone;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.x;
import com.vungle.ads.internal.util.y;
import defpackage.as2;
import defpackage.c41;
import defpackage.i81;
import defpackage.j31;
import defpackage.vz0;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class x extends WebViewClient implements com.vungle.ads.internal.util.v {
    public final i0 a;
    public final j3 b;
    public final ExecutorService c;
    public final com.vungle.ads.internal.platform.f d;
    public final com.vungle.ads.internal.load.f e;
    public final Long f;
    public final g81 g;
    public boolean h;
    public String i;
    public String j;
    public String k;
    public String l;
    public WebView m;
    public boolean n;
    public com.vungle.ads.internal.ui.view.n o;
    public com.vungle.ads.internal.ui.view.o p;
    public com.vungle.ads.internal.omsdk.f q;
    public Boolean r;

    public x(i0 i0Var, j3 j3Var, ExecutorService executorService, com.vungle.ads.internal.platform.f fVar, com.vungle.ads.internal.load.f fVar2, Long l) {
        i0Var.getClass();
        j3Var.getClass();
        executorService.getClass();
        this.a = i0Var;
        this.b = j3Var;
        this.c = executorService;
        this.d = fVar;
        this.e = fVar2;
        this.f = l;
        this.g = i81.a(p.a);
    }

    public static final void a(boolean z, x xVar) {
        xVar.getClass();
        c41 c41Var = new c41();
        j31.c(c41Var, "placementType", xVar.a.D());
        Boolean bool = xVar.r;
        if (bool != null) {
            j31.a(c41Var, "isViewable", bool);
        }
        j31.c(c41Var, "os", AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID);
        j31.c(c41Var, "osVersion", String.valueOf(Build.VERSION.SDK_INT));
        j31.a(c41Var, "incentivized", Boolean.valueOf(xVar.b.j()));
        com.vungle.ads.internal.platform.f fVar = xVar.d;
        if (fVar != null) {
            j31.a(c41Var, "isSilent", Boolean.valueOf(((com.vungle.ads.internal.platform.c) fVar).n()));
        }
        Long l = xVar.f;
        if (l != null) {
            j31.b(c41Var, "timeLoaded", l);
        }
        if (xVar.h) {
            j31.a(c41Var, "consentRequired", Boolean.TRUE);
            j31.c(c41Var, "consentTitleText", xVar.i);
            j31.c(c41Var, "consentBodyText", xVar.j);
            j31.c(c41Var, "consentAcceptButtonText", xVar.k);
            j31.c(c41Var, "consentDenyButtonText", xVar.l);
        } else {
            j31.a(c41Var, "consentRequired", Boolean.FALSE);
        }
        j31.c(c41Var, "sdkVersion", BuildConfig.VERSION_NAME);
        String str = "window.vungle.mraidBridge.notifyPropertiesChange(" + c41Var.a() + ',' + z + ')';
        WebView webView = xVar.m;
        if (webView != null) {
            xVar.a(webView, str);
        }
    }

    public static final void c(x xVar, WebView webView) throws Throwable {
        xVar.getClass();
        com.vungle.ads.internal.load.f fVar = xVar.e;
        if (fVar != null) {
            fVar.a();
        }
        xVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    public final void b(boolean z) {
        this.r = Boolean.valueOf(z);
        WebView webView = this.m;
        if (webView != null) {
            c41 c41Var = new c41();
            j31.a(c41Var, "isViewable", Boolean.valueOf(z));
            a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + c41Var.a() + ')');
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", s.a);
        if (webView == null) {
            return;
        }
        this.m = webView;
        webView.setVisibility(0);
        a();
        if (Build.VERSION.SDK_INT >= 29) {
            ae.a(webView, new o(this.p));
        }
        com.vungle.ads.internal.omsdk.f fVar = this.q;
        if (fVar != null) {
            ((com.vungle.ads.internal.omsdk.e) fVar).a(webView);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        String strValueOf = String.valueOf(webResourceError != null ? webResourceError.getDescription() : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleWebClient", "Error desc " + strValueOf + ' ' + z2 + " for URL " + strValueOf2);
        if ((strValueOf2.length() > 0 ? this.a.a(strValueOf2) : false) && z2) {
            z = true;
        }
        String str = strValueOf2 + ' ' + strValueOf;
        com.vungle.ads.internal.ui.view.o oVar = this.p;
        if (oVar != null) {
            ((com.vungle.ads.internal.presenter.r) oVar).a(z, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        String strValueOf = String.valueOf(webResourceResponse != null ? Integer.valueOf(webResourceResponse.getStatusCode()) : null);
        String strValueOf2 = String.valueOf(webResourceRequest != null ? webResourceRequest.getUrl() : null);
        boolean z = false;
        boolean z2 = webResourceRequest != null && webResourceRequest.isForMainFrame();
        boolean z3 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.b("VungleWebClient", "Http Error desc " + strValueOf + ' ' + z2 + " for URL " + strValueOf2);
        if ((strValueOf2.length() > 0 ? this.a.a(strValueOf2) : false) && z2) {
            z = true;
        }
        String str = strValueOf2 + ' ' + strValueOf;
        com.vungle.ads.internal.ui.view.o oVar = this.p;
        if (oVar != null) {
            ((com.vungle.ads.internal.presenter.r) oVar).a(z, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        this.m = null;
        if (Build.VERSION.SDK_INT < 26) {
            boolean z = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleWebClient", new t(webView));
            com.vungle.ads.internal.ui.view.o oVar = this.p;
            if (oVar != null) {
                ((com.vungle.ads.internal.presenter.r) oVar).a((VungleError) new WebViewRenderingProcessGone("didCrash=true"), true, (String) null);
            }
            return true;
        }
        boolean z2 = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", new u(webView, renderProcessGoneDetail));
        com.vungle.ads.internal.ui.view.o oVar2 = this.p;
        if (oVar2 != null) {
            Boolean boolValueOf = renderProcessGoneDetail != null ? Boolean.valueOf(ap3.a(renderProcessGoneDetail)) : null;
            com.vungle.ads.internal.presenter.r rVar = (com.vungle.ads.internal.presenter.r) oVar2;
            boolean zBooleanValue = boolValueOf != null ? boolValueOf.booleanValue() : true;
            rVar.a(new WebViewRenderingProcessGone("didCrash=" + zBooleanValue), zBooleanValue, (String) null);
        }
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url;
        return a(webView, (webResourceRequest == null || (url = webResourceRequest.getUrl()) == null) ? null : url.toString(), webResourceRequest != null ? webResourceRequest.isForMainFrame() : true);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
        return a(webView, str, true);
    }

    public /* synthetic */ x(i0 i0Var, j3 j3Var, ExecutorService executorService, com.vungle.ads.internal.platform.f fVar) {
        this(i0Var, j3Var, executorService, fVar, null, null);
    }

    public static final void b(x xVar, WebView webView) throws Throwable {
        xVar.getClass();
        com.vungle.ads.internal.load.f fVar = xVar.e;
        if (fVar != null) {
            fVar.b();
        }
        xVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        str.getClass();
        str2.getClass();
        super.onReceivedError(webView, i, str, str2);
    }

    public final void a(int i) {
        ((com.vungle.ads.internal.util.j) this.g.getValue()).a(this.m, i, new q(this));
    }

    public final void a(boolean z, String str, String str2, String str3, String str4) {
        this.h = z;
        this.i = str;
        this.j = str2;
        this.k = str3;
        this.l = str4;
    }

    public final void a(com.vungle.ads.internal.ui.view.n nVar) {
        this.o = nVar;
    }

    public final boolean a(WebView webView, String str, boolean z) {
        boolean zA;
        String host;
        try {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.a("VungleWebClient", "MRAID Command " + str + " mainFrame=" + z);
            if (str != null && str.length() != 0) {
                Uri uri = Uri.parse(str);
                uri.getClass();
                String scheme = uri.getScheme();
                if (scheme != null && scheme.length() != 0) {
                    if (!z) {
                        if (vz0.a(scheme, "mraid")) {
                            host = uri.getHost();
                        } else if (!as2.z(scheme, "http", true) && !as2.z(scheme, HttpRequest.DEFAULT_SCHEME, true)) {
                            host = "unknownScheme";
                        } else {
                            host = "openNonMraid";
                        }
                        if (host != null) {
                            com.vungle.ads.internal.ui.view.n nVar = this.o;
                            if (nVar != null) {
                                ((com.vungle.ads.internal.presenter.r) nVar).a(host, str);
                            }
                            return true;
                        }
                    }
                    if (vz0.a(scheme, "mraid")) {
                        zA = a(webView, uri);
                    } else {
                        zA = (as2.z(scheme, "http", true) || as2.z(scheme, HttpRequest.DEFAULT_SCHEME, true)) ? a(str) : false;
                    }
                    if (zA) {
                        return true;
                    }
                    com.vungle.ads.internal.util.t.a("VungleWebClient", new r(str));
                }
                return false;
            }
            com.vungle.ads.internal.util.t.b("VungleWebClient", "Invalid URL ");
            return false;
        } catch (Throwable th) {
            if (th instanceof OutOfMemoryError) {
                new OutOfMemory(com.iab.omid.library.vungle.d.a("mraid:", str)).logErrorNoReturnValue$vungle_ads_release();
            }
            return false;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(final WebView webView, Uri uri) {
        String host = uri.getHost();
        if (host == null) {
            return false;
        }
        int iHashCode = host.hashCode();
        if (iHashCode != -1943542072) {
            if (iHashCode != 88409791) {
                if (iHashCode == 119543762 && host.equals("readyToPlay")) {
                    this.c.execute(new Runnable() { // from class: qc4
                        @Override // java.lang.Runnable
                        public final void run() throws Throwable {
                            x.b(this.a, webView);
                        }
                    });
                } else {
                    a(webView, uri, host);
                }
            } else if (host.equals("failToLoad")) {
                this.c.execute(new Runnable() { // from class: rc4
                    @Override // java.lang.Runnable
                    public final void run() throws Throwable {
                        x.c(this.a, webView);
                    }
                });
            }
        } else if (host.equals("propertiesChangeCompleted")) {
            if (!this.n) {
                this.n = true;
                this.c.execute(new Runnable() { // from class: sc4
                    @Override // java.lang.Runnable
                    public final void run() {
                        x.a(this.a, webView);
                    }
                });
            }
        }
        return true;
    }

    public static final void a(x xVar, WebView webView) {
        xVar.getClass();
        xVar.a(webView, "window.vungle.mraidBridge.notifyReadyEvent(" + xVar.a.g() + ')');
    }

    public final void a(final WebView webView, final Uri uri, final String str) {
        final com.vungle.ads.internal.ui.view.n nVar = this.o;
        if (nVar == null) {
            a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        } else {
            this.c.execute(new Runnable() { // from class: tc4
                @Override // java.lang.Runnable
                public final void run() {
                    x.a(nVar, str, this, webView, uri);
                }
            });
        }
    }

    public final boolean a(final String str) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", "Open URL" + str);
        final com.vungle.ads.internal.ui.view.n nVar = this.o;
        if (nVar == null) {
            return true;
        }
        this.c.execute(new Runnable() { // from class: vc4
            @Override // java.lang.Runnable
            public final void run() {
                x.a(nVar, str);
            }
        });
        return true;
    }

    public final void a() {
        final boolean z = true;
        this.c.execute(new Runnable() { // from class: uc4
            @Override // java.lang.Runnable
            public final void run() {
                x.a(z, this);
            }
        });
    }

    public final void a(long j, long j2) {
        WebView webView = this.m;
        if (webView != null) {
            a(webView, "window.vungle.mraidBridgeExt.notifyAvailableDiskSpace(" + j + '+' + j2 + ')');
        }
    }

    public final void a(String str, int i) {
        str.getClass();
        WebView webView = this.m;
        if (webView != null) {
            a(webView, "window.vungle.mraidBridgeExt.notifyBlackScreenResult(" + i + ')');
        }
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", "Returning black screen result: " + i + '%');
        if (i >= 0) {
            AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.BLACK_SCREEN_IS_DETECTED, i, this.a.q(), null, 8);
        } else {
            AnalyticsClient.INSTANCE.c(Sdk.SDKError.Reason.BLACK_SCREEN_DETECTION_ERROR, str, this.a.q());
        }
    }

    @Override // com.vungle.ads.internal.util.v
    public final void a(boolean z) {
        WebView webView = this.m;
        if (webView != null) {
            c41 c41Var = new c41();
            j31.a(c41Var, "isSilent", Boolean.valueOf(z));
            a(webView, "window.vungle.mraidBridge.notifyPropertiesChange(" + c41Var.a() + ')');
        }
    }

    public final void a(com.vungle.ads.internal.ui.view.o oVar) {
        oVar.getClass();
        this.p = oVar;
    }

    public final void a(com.vungle.ads.internal.omsdk.e eVar) {
        this.q = eVar;
    }

    public final void a(WebView webView, String str) {
        boolean z = com.vungle.ads.internal.util.u.a;
        com.vungle.ads.internal.util.t.a("VungleWebClient", new v(str));
        Handler handler = y.a;
        y.a(new w(this, webView, str));
    }

    public static final void a(com.vungle.ads.internal.ui.view.n nVar, String str, x xVar, WebView webView, Uri uri) {
        nVar.getClass();
        str.getClass();
        xVar.getClass();
        uri.getClass();
        try {
            try {
                c41 c41Var = new c41();
                for (String str2 : uri.getQueryParameterNames()) {
                    str2.getClass();
                    j31.c(c41Var, str2, uri.getQueryParameter(str2));
                }
                ((com.vungle.ads.internal.presenter.r) nVar).a(str, c41Var.a());
            } catch (Exception e) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("VungleWebClient", "MRAID command failed", e);
            }
            xVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
        } catch (Throwable th) {
            xVar.a(webView, "window.vungle.mraidBridge.notifyCommandComplete()");
            throw th;
        }
    }

    public static final void a(com.vungle.ads.internal.ui.view.n nVar, String str) {
        nVar.getClass();
        str.getClass();
        c41 c41Var = new c41();
        j31.c(c41Var, "url", str);
        ((com.vungle.ads.internal.presenter.r) nVar).a("openNonMraid", c41Var.a());
    }
}
