package ads_mobile_sdk;

import android.content.Intent;
import android.net.Uri;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import com.google.common.base.Splitter;
import defpackage.ab4;
import defpackage.d34;
import defpackage.f74;
import defpackage.u04;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g41 extends WebViewClient {
    public final u04 a;
    public final r31 b;
    public final o20 c;
    public final o21 d;
    public final rb e;
    public final ex0 f;
    public final ab4 g;
    public final defpackage.dm3 h;
    public final tn3 i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final AtomicInteger l;
    public final tn3 m;
    public final tn3 n;
    public final tn3 o;
    public final tn3 p;
    public defpackage.w24 q;
    public d34 r;
    public final tn3 s;
    public final AtomicBoolean t;
    public volatile s93 u;
    public static final /* synthetic */ v61[] w = {sv3.a(g41.class, "loadedDeferred", "getLoadedDeferred()Lkotlinx/coroutines/CompletableDeferred;", 0), sv3.a(g41.class, "encounteredError", "getEncounteredError()Lcom/google/android/libraries/ads/mobile/sdk/internal/util/GmaResult$WebError;", 0), sv3.a(g41.class, "followUrls", "getFollowUrls()Z", 0), sv3.a(g41.class, "isCrossProcessAdEnabled", "isCrossProcessAdEnabled()Z", 0), sv3.a(g41.class, "adEventEmitter", "getAdEventEmitter()Lcom/google/android/libraries/ads/mobile/sdk/internal/event/InternalAdEventListener;", 0), sv3.a(g41.class, "onJavascriptReadyListener", "getOnJavascriptReadyListener()Lcom/google/android/libraries/ads/mobile/sdk/internal/webview/JavascriptReadyListener;", 0)};
    public static final f74 v = new f74();

    public g41(u04 u04Var, r31 r31Var, o20 o20Var, o21 o21Var, rb rbVar, ex0 ex0Var, ab4 ab4Var, defpackage.dm3 dm3Var) {
        u04Var.getClass();
        r31Var.getClass();
        o20Var.getClass();
        o21Var.getClass();
        rbVar.getClass();
        ex0Var.getClass();
        dm3Var.getClass();
        this.a = u04Var;
        this.b = r31Var;
        this.c = o20Var;
        this.d = o21Var;
        this.e = rbVar;
        this.f = ex0Var;
        this.g = ab4Var;
        this.h = dm3Var;
        this.i = new tn3(null);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = new AtomicInteger(0);
        this.m = new tn3(null);
        Boolean bool = Boolean.FALSE;
        this.n = new tn3(bool);
        this.o = new tn3(bool);
        this.p = new tn3(null);
        this.s = new tn3(null);
        this.t = new AtomicBoolean(false);
    }

    public final void a(Uri uri) {
        uri.getClass();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(this.e.a(uri, this.b));
        s93 s93Var = this.u;
        if (s93Var != null && !s93Var.f()) {
            zn.d(this.c, (a20) null, (s20) null, new t31(this, uri, null), 3, (Object) null);
            return;
        }
        if (this.d.a(intent)) {
            if (!this.t.getAndSet(true)) {
                o20 o20Var = this.c;
                u31 u31Var = new u31(this, uri, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(u31Var, null), 2, (Object) null);
            }
            if (((Boolean) this.o.getValue(this, w[3])).booleanValue()) {
                o20 o20Var2 = this.c;
                v31 v31Var = new v31(this, null);
                sb0 sb0Var2 = sb0.a;
                o20Var2.getClass();
                sb0Var2.getClass();
                zn.d(o20Var2, sb0Var2, (s20) null, new ws3(v31Var, null), 2, (Object) null);
            }
        }
    }

    public final ex0 b() {
        return this.f;
    }

    public final d34 c() {
        return this.r;
    }

    public final void d() {
        tn3 tn3Var = this.m;
        v61[] v61VarArr = w;
        s01 s01Var = (s01) tn3Var.getValue(this, v61VarArr[1]);
        if (s01Var != null) {
            ax axVar = (ax) this.i.getValue(this, v61VarArr[0]);
            if (axVar != null) {
                axVar.L(s01Var);
            }
            this.i.setValue(this, v61VarArr[0], null);
            return;
        }
        if (this.b.k.get()) {
            u01 u01Var = u01.c;
            ax axVar2 = (ax) this.i.getValue(this, v61VarArr[0]);
            if (axVar2 != null) {
                axVar2.L(u01Var);
            }
            this.i.setValue(this, v61VarArr[0], null);
            return;
        }
        if (this.k.get()) {
            u01 u01Var2 = u01.c;
            ax axVar3 = (ax) this.i.getValue(this, v61VarArr[0]);
            if (axVar3 != null) {
                axVar3.L(u01Var2);
            }
            this.i.setValue(this, v61VarArr[0], null);
            return;
        }
        if (!this.j.get() || this.l.get() > 0) {
            return;
        }
        q01 q01Var = new q01(j03.a);
        ax axVar4 = (ax) this.i.getValue(this, v61VarArr[0]);
        if (axVar4 != null) {
            axVar4.L(q01Var);
        }
        this.i.setValue(this, v61VarArr[0], null);
    }

    @Override // android.webkit.WebViewClient
    public final void onLoadResource(WebView webView, String str) {
        webView.getClass();
        str.getClass();
        Uri uri = Uri.parse(str);
        v.getClass();
        if (f74.b(uri)) {
            uri.getClass();
            zn.f((a20) null, new w31(this, uri, null), 1, (Object) null);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onPageFinished(WebView webView, String str) {
        webView.getClass();
        str.getClass();
        this.j.set(true);
        defpackage.lz3 lz3Var = (defpackage.lz3) this.s.getValue(this, w[5]);
        if (lz3Var != null) {
            f62 f62Var = (f62) lz3Var;
            zn.f((a20) null, new e62(f62Var.a, f62Var.b, null), 1, (Object) null);
        }
        d();
        if (this.b.k.get()) {
            o20 o20Var = this.c;
            z31 z31Var = new z31(this, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(z31Var, null), 2, (Object) null);
        }
    }

    @Override // android.webkit.WebViewClient
    public final void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        this.m.setValue(this, w[1], new s01(i, str, str2));
    }

    @Override // android.webkit.WebViewClient
    public final boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        webView.getClass();
        renderProcessGoneDetail.getClass();
        this.b.a(renderProcessGoneDetail.rendererPriorityAtExit(), renderProcessGoneDetail.didCrash());
        return true;
    }

    @Override // android.webkit.WebViewClient
    public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        Uri url = webResourceRequest != null ? webResourceRequest.getUrl() : null;
        if (url == null) {
            return null;
        }
        if (vz0.a(url.toString(), "https://googlemobileads.com/warmup")) {
            List listL = (List) this.b.A.poll();
            if (listL == null) {
                listL = tv.l();
            }
            v.getClass();
            return f74.a(listL);
        }
        zn.d(this.c, (a20) null, (s20) null, new a41(url, webResourceRequest, this, null), 3, (Object) null);
        defpackage.w24 w24Var = this.q;
        WebResourceResponse webResourceResponse = w24Var != null ? (WebResourceResponse) zn.f((a20) null, new d41(w24Var, this, webResourceRequest, null), 1, (Object) null) : null;
        if (webResourceResponse != null) {
            return webResourceResponse;
        }
        ex0 ex0Var = this.f;
        ex0Var.getClass();
        return ((Boolean) ex0Var.a("gads_analytics_events_via_webview_requests", Boolean.FALSE, yr.b)).booleanValue() ? (WebResourceResponse) zn.f((a20) null, new b41(url, webResourceRequest, this, null), 1, (Object) null) : (WebResourceResponse) zn.f((a20) null, new c41(url, webResourceRequest, this, null), 1, (Object) null);
    }

    @Override // android.webkit.WebViewClient
    public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        webView.getClass();
        webResourceRequest.getClass();
        f74 f74Var = v;
        Uri url = webResourceRequest.getUrl();
        url.getClass();
        f74Var.getClass();
        if (f74.b(url)) {
            Uri url2 = webResourceRequest.getUrl();
            url2.getClass();
            url2.getClass();
            zn.f((a20) null, new w31(this, url2, null), 1, (Object) null);
            return true;
        }
        if (((Boolean) this.n.getValue(this, w[2])).booleanValue()) {
            Uri url3 = webResourceRequest.getUrl();
            url3.getClass();
            if (f74.c(url3)) {
                s93 s93Var = this.u;
                if (s93Var != null && !s93Var.f()) {
                    zn.d(this.c, (a20) null, (s20) null, new e41(this, webResourceRequest, null), 3, (Object) null);
                    return true;
                }
                if (!this.t.getAndSet(true)) {
                    xs3.a(this.c, new f41(this, webResourceRequest, null));
                }
                return super.shouldOverrideUrlLoading(webView, webResourceRequest);
            }
        }
        if (!this.b.willNotDraw()) {
            Uri url4 = webResourceRequest.getUrl();
            url4.getClass();
            a(url4);
            return true;
        }
        Splitter splitter = f01.a;
        f01.b("Non-creative WebView unable to handle URL: " + webResourceRequest.getUrl(), null);
        return true;
    }

    public final ab4 a() {
        return this.g;
    }
}
