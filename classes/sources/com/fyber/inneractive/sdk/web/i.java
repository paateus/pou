package com.fyber.inneractive.sdk.web;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.graphics.Rect;
import android.os.Handler;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.l1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class i implements j, com.fyber.inneractive.sdk.util.n0, l, k0 {
    public m b;
    public i0 c;
    public j0 d;
    public g f;
    public w0 g;
    public boolean j;
    public final boolean k;
    public f l;
    public final d m;
    public final c n;
    public e o;
    public String p;
    public String q;
    public InneractiveAdRequest r;
    public com.fyber.inneractive.sdk.flow.z s;
    public com.fyber.inneractive.sdk.response.e t;
    public boolean a = false;
    public float h = 0.0f;
    public final Rect i = new Rect();
    public final boolean e = false;

    public i(boolean z, com.fyber.inneractive.sdk.config.global.r rVar) {
        this.k = z;
        this.b = a(rVar);
        v0 v0Var = (v0) this;
        this.n = new c(v0Var);
        this.m = new d(v0Var);
    }

    public final m a(com.fyber.inneractive.sdk.config.global.r rVar) {
        int i;
        int i2;
        m mVar = new m();
        if (rVar != null) {
            com.fyber.inneractive.sdk.config.global.features.f fVar = (com.fyber.inneractive.sdk.config.global.features.f) rVar.a(com.fyber.inneractive.sdk.config.global.features.f.class);
            Boolean boolC = fVar.c("agg_res");
            zBooleanValue = boolC != null ? boolC.booleanValue() : false;
            Integer numA = fVar.a("agg_res_ct");
            int iMax = Math.max(numA != null ? numA.intValue() : 500, 50);
            Integer numA2 = fVar.a("agg_res_rt");
            int iMax2 = Math.max(numA2 != null ? numA2.intValue() : 500, 50);
            Integer numA3 = fVar.a("agg_res_retries");
            iMax = Math.max(numA3 != null ? numA3.intValue() : 2, 1);
            i2 = iMax2;
            i = iMax;
        } else {
            i = 500;
            i2 = 500;
        }
        j0 j0Var = new j0(this, zBooleanValue, i, i2, iMax);
        this.d = j0Var;
        mVar.setWebViewClient(j0Var);
        return mVar;
    }

    public abstract boolean a(String str, h1 h1Var);

    public void b(boolean z) {
        IAlog.a("%s destroy is fatal: %b", IAlog.a(this), Boolean.valueOf(z));
        e eVar = this.o;
        if (eVar != null && !eVar.a.isTerminated() && !eVar.a.isShutdown()) {
            e eVar2 = this.o;
            eVar2.f = true;
            eVar2.a.shutdownNow();
            Handler handler = eVar2.b;
            if (handler != null) {
                com.fyber.inneractive.sdk.util.d dVar = eVar2.d;
                if (dVar != null) {
                    handler.removeCallbacks(dVar);
                }
                com.fyber.inneractive.sdk.util.e eVar3 = eVar2.c;
                if (eVar3 != null) {
                    eVar2.b.removeCallbacks(eVar3);
                }
                eVar2.b = null;
            }
            this.o = null;
        }
        m mVar = this.b;
        if (mVar != null) {
            com.fyber.inneractive.sdk.util.m0.a.a(mVar);
            com.fyber.inneractive.sdk.util.v.a(this.b);
            this.b.setWebChromeClient(null);
            if (f() == null) {
                this.b.destroy();
            } else {
                com.fyber.inneractive.sdk.measurement.tracker.e eVarF = f();
                k3 k3Var = eVarF.a;
                if (k3Var != null) {
                    try {
                        k3Var.c();
                    } catch (Throwable unused) {
                    }
                    com.fyber.inneractive.sdk.util.r.b.postDelayed(new com.fyber.inneractive.sdk.measurement.tracker.c(eVarF), z ? 0 : 1000);
                    eVarF.a = null;
                    eVarF.b = null;
                }
            }
        }
        j0 j0Var = this.d;
        if (j0Var != null) {
            j0Var.e = null;
        }
        c cVar = this.n;
        if (cVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(cVar);
        }
        d dVar2 = this.m;
        if (dVar2 != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar2);
        }
        this.g = null;
        if (!z) {
            this.f = null;
        }
        this.b = null;
        this.c = null;
        this.d = null;
        this.s = null;
        this.r = null;
    }

    public void e() {
        b(false);
    }

    public abstract com.fyber.inneractive.sdk.measurement.tracker.e f();

    public h1 g() {
        m mVar = this.b;
        return mVar != null ? mVar.getLastClickedLocation() : new h1();
    }

    public void h() {
        m mVar = this.b;
        if (mVar == null) {
            return;
        }
        WebSettings settings = mVar.getSettings();
        boolean z = true;
        settings.setJavaScriptEnabled(true);
        settings.setLoadsImagesAutomatically(true);
        settings.setJavaScriptCanOpenWindowsAutomatically(true);
        if (!IAConfigManager.Q.r && com.fyber.inneractive.sdk.util.s.a()) {
            settings.setMixedContentMode(2);
        }
        if (this.e) {
            settings.setMediaPlaybackRequiresUserGesture(false);
        }
        m mVar2 = this.b;
        mVar2.setHorizontalScrollBarEnabled(false);
        mVar2.setHorizontalScrollbarOverlay(false);
        mVar2.setVerticalScrollBarEnabled(false);
        mVar2.setVerticalScrollbarOverlay(false);
        mVar2.getSettings().setSupportZoom(false);
        this.b.setFocusable(true);
        this.b.setBackgroundColor(0);
        i0 i0Var = new i0();
        this.c = i0Var;
        this.b.setWebChromeClient(i0Var);
        try {
            Context context = this.b.getContext();
            ApplicationInfo applicationInfo = context != null ? context.getApplicationInfo() : null;
            if (applicationInfo == null || (applicationInfo.flags & 2) == 0) {
                z = false;
            }
            WebView.setWebContentsDebuggingEnabled(z);
        } catch (Exception unused) {
            IAlog.a("Could not set web contents debugging flag", new Object[0]);
        }
        this.b.setListener(this);
    }

    public final void i() {
        IAlog.a("IAWebViewController resetClick()", new Object[0]);
        c cVar = this.n;
        if (cVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(cVar);
        }
        d dVar = this.m;
        if (dVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar);
        }
        this.j = false;
    }

    public void setAdContent(com.fyber.inneractive.sdk.flow.z zVar) {
        this.s = zVar;
    }

    public void setAdRequest(InneractiveAdRequest inneractiveAdRequest) {
        this.r = inneractiveAdRequest;
    }

    public void setAdResponse(com.fyber.inneractive.sdk.response.e eVar) {
        this.t = eVar;
    }

    public void setListener(w0 w0Var) {
        this.g = w0Var;
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public void d() {
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public void a(WebView webView) {
    }

    public final void a(InneractiveInfrastructureError inneractiveInfrastructureError) {
        g gVar = this.f;
        if (gVar != null) {
            gVar.a(this, inneractiveInfrastructureError);
        }
        b(true);
    }

    @Override // com.fyber.inneractive.sdk.util.n0
    public final void a(float f, Rect rect) {
        if (f == this.h && rect.equals(this.i)) {
            return;
        }
        this.h = f;
        this.i.set(rect);
        m mVar = this.b;
        if (mVar != null) {
            mVar.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public boolean a(WebView webView, String str) {
        IAlog.a("%shandleUrl called with: %s", IAlog.a(this), str);
        if (this.b == null) {
            IAlog.a("handleUrl: web view already destroyed. Cannot handle url", new Object[0]);
            return false;
        }
        if (l1.a(str)) {
            this.b.loadUrl("chrome://crash");
            return true;
        }
        if (str != null && str.startsWith("data:")) {
            return false;
        }
        h1 h1VarG = g();
        if (a(str, h1VarG)) {
            return true;
        }
        a(new h(this, str, h1VarG));
        return true;
    }

    public void a(boolean z) {
        IAlog.a("%sonWebViewVisibilityChanged called with: %s", IAlog.a(this), Boolean.valueOf(z));
        w0 w0Var = this.g;
        if (w0Var != null) {
            w0Var.a(z);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.j
    public void a() {
        w0 w0Var = this.g;
        if (w0Var != null) {
            w0Var.a();
        }
        b(true);
    }

    public final void a(f fVar) {
        IAlog.e("IAWebViewController Web view click detected", new Object[0]);
        if (this.j) {
            IAlog.e("IAWebViewController Native click detected before web view request. Processing click", new Object[0]);
            fVar.d();
            i();
            return;
        }
        if (this.k) {
            IAlog.e("IAWebViewController Native click was not detected yet. Caching click request and waiting", new Object[0]);
            d dVar = this.m;
            if (dVar != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar);
            }
            this.l = fVar;
            if (this.m != null) {
                com.fyber.inneractive.sdk.util.r.b.postDelayed(this.m, IAConfigManager.Q.u.b.a("click_timeout", 1000, 1000));
                return;
            }
            return;
        }
        d dVar2 = this.m;
        if (dVar2 != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar2);
        }
        this.l = null;
        fVar.d();
    }
}
