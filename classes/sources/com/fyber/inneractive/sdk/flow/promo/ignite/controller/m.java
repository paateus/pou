package com.fyber.inneractive.sdk.flow.promo.ignite.controller;

import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.digitalturbine.ignite.cl.aidl.IIgniteServiceAPI;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.flow.y;
import com.fyber.inneractive.sdk.ignite.o;
import com.fyber.inneractive.sdk.ignite.r;
import com.fyber.inneractive.sdk.ignite.x;
import com.fyber.inneractive.sdk.network.t;
import com.fyber.inneractive.sdk.network.u;
import com.fyber.inneractive.sdk.network.z;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.i0;
import com.fyber.inneractive.sdk.util.q0;
import com.fyber.inneractive.sdk.util.r0;
import com.fyber.inneractive.sdk.util.v;
import defpackage.rd3;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m extends com.fyber.inneractive.sdk.flow.promo.controller.b implements x {
    public static final String I = IAlog.a(m.class);
    public f B;
    public g C;
    public rd3 D;
    public e E;
    public final l F;
    public com.fyber.inneractive.sdk.flow.promo.ignite.c H;
    public final com.fyber.inneractive.sdk.flow.promo.ignite.model.a e;
    public final com.fyber.inneractive.sdk.ignite.j f;
    public k g;
    public a h;
    public final y j;
    public String k;
    public final long n;
    public long o;
    public j p;
    public final com.fyber.inneractive.sdk.flow.promo.ignite.ui.b z;
    public boolean i = false;
    public final AtomicBoolean l = new AtomicBoolean(false);
    public volatile String m = "invalid_task_id";
    public final AtomicBoolean q = new AtomicBoolean(false);
    public final AtomicBoolean r = new AtomicBoolean(false);
    public final AtomicInteger s = new AtomicInteger(0);
    public final AtomicBoolean t = new AtomicBoolean(false);
    public final AtomicBoolean u = new AtomicBoolean(false);
    public final AtomicBoolean v = new AtomicBoolean(false);
    public final AtomicBoolean w = new AtomicBoolean(false);
    public final AtomicBoolean x = new AtomicBoolean(false);
    public final AtomicBoolean y = new AtomicBoolean(false);
    public final AtomicInteger A = new AtomicInteger(-1);
    public final com.fyber.inneractive.sdk.util.backpresshandler.d G = new com.fyber.inneractive.sdk.util.backpresshandler.d();

    public m(com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar, com.fyber.inneractive.sdk.flow.promo.ignite.e eVar, k kVar, a aVar2, y yVar, long j) {
        this.e = aVar;
        this.g = kVar;
        this.h = aVar2;
        this.j = yVar;
        com.fyber.inneractive.sdk.ignite.j jVar = IAConfigManager.Q.F;
        this.f = jVar;
        jVar.g.add(this);
        this.b = new com.fyber.inneractive.sdk.flow.promo.ignite.controller.webview.a(this, this);
        com.fyber.inneractive.sdk.flow.promo.ignite.f fVar = new com.fyber.inneractive.sdk.flow.promo.ignite.f(this.b);
        this.a = fVar;
        this.z = new com.fyber.inneractive.sdk.flow.promo.ignite.ui.b(fVar, eVar);
        this.n = j;
        this.F = new l(this);
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str, String str2, String str3) throws JSONException {
        if (this.m.equals(str)) {
            this.v.set(false);
            e();
        }
        if (this.y.get()) {
            String str4 = I;
            IAlog.a("%s : onInstallError taskId: %s, message: %s, code: %s", str4, str, str2, str3);
            this.v.set(false);
            this.f.n();
            e();
            boolean z = true;
            if (this.m.equals(str)) {
                if (this.u.get()) {
                    IAlog.a("%s : onInstallError: install is being cancelled, ignoring. %s, %s", str4, str3, str2);
                } else if (TextUtils.equals(str3, "6")) {
                    IAlog.a("%sonInstallError APP_ALREADY_INSTALLED. %s, %s", str4, str3, str2);
                    d("onInstallationSuccess();");
                    this.w.set(true);
                    com.fyber.inneractive.sdk.flow.x xVarJ = j();
                    r rVar = this.e.c;
                    u uVar = u.IGNITE_FLOW_APP_ALREADY_INSTALLED;
                    if (xVarJ == null || !uVar.a()) {
                        return;
                    }
                    xVarJ.a(uVar, rVar);
                    return;
                }
            }
            if ((str2 != null && (str2.equals(o.NOT_CONNECTED.a()) || str2.equals(o.NO_INTERNET_CONNECTION.a()) || str2.equals(o.SESSION_EXPIRED.a()) || str2.equals(o.INSTALL_STALLED.a()))) || !this.f.o()) {
                int andIncrement = this.s.getAndIncrement();
                if (andIncrement < 2) {
                    this.D = new h(this, str2, str, str3);
                    if (!this.f.p() || !this.f.o() || this.f.f()) {
                        rd3 rd3Var = this.D;
                        d();
                        long j = 1000 << andIncrement;
                        IAlog.a("%s : scheduling reconnect attempt #%d after %d msec backoff", str4, Integer.valueOf(andIncrement + 1), Long.valueOf(j));
                        g gVar = new g(this, rd3Var);
                        this.C = gVar;
                        com.fyber.inneractive.sdk.util.r.b.postDelayed(gVar, j);
                    } else if (str2 == null || !str2.equals(o.INSTALL_STALLED.a())) {
                        g();
                    } else {
                        IAlog.a("%sInstall Stalled", str4);
                        a(false, str);
                        com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar = this.e;
                        this.f.a(aVar.a, new com.fyber.inneractive.sdk.ignite.i(aVar.b, aVar.c, this.j));
                    }
                    z = false;
                } else {
                    h();
                    if (!this.f.p()) {
                        o oVar = o.FAILED_TO_BIND_SERVICE;
                        com.fyber.inneractive.sdk.ignite.j jVar = this.f;
                        if (!jVar.i) {
                            jVar.i = true;
                            t tVar = t.IGNITE_FLOW_FAILED_TO_START;
                            String strA = oVar.a();
                            r rVarK = k();
                            IAlog.b("%s: sendErrorEvent %s, message: %s, code: %s", str4, tVar, null, strA);
                            com.fyber.inneractive.sdk.flow.x xVarJ2 = j();
                            if (xVarJ2 != null) {
                                xVarJ2.a(tVar, null, strA, rVarK);
                            }
                        }
                    }
                }
            } else if (!TextUtils.equals(str3, "21")) {
                h();
            }
            if (TextUtils.equals(str3, "21") ? false : z) {
                t tVar2 = t.IGNITE_FLOW_FAILED_TO_INSTALL_APP;
                r rVarK2 = k();
                IAlog.b("%s: sendErrorEvent %s, message: %s, code: %s", str4, tVar2, str2, str3);
                com.fyber.inneractive.sdk.flow.x xVarJ3 = j();
                if (xVarJ3 != null) {
                    xVarJ3.a(tVar2, str2, str3, rVarK2);
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void b(String str) {
        if (this.i) {
            return;
        }
        this.v.set(false);
        this.w.set(true);
        this.s.set(0);
        if (this.m.equals(str)) {
            this.f.n();
            e();
            d();
            d("onInstallationSuccess();");
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void c(String str) {
        if (this.u.get() && str != null) {
            if (str.equals(o.NOT_CONNECTED.a()) || str.equals(o.SESSION_EXPIRED.a())) {
                int andIncrement = this.s.getAndIncrement();
                if (andIncrement >= 2) {
                    if (this.f.p()) {
                        return;
                    }
                    o oVar = o.FAILED_TO_BIND_SERVICE;
                    com.fyber.inneractive.sdk.ignite.j jVar = this.f;
                    if (jVar.i) {
                        return;
                    }
                    jVar.i = true;
                    t tVar = t.IGNITE_FLOW_FAILED_TO_START;
                    String strA = oVar.a();
                    r rVarK = k();
                    IAlog.b("%s: sendErrorEvent %s, message: %s, code: %s", I, tVar, null, strA);
                    com.fyber.inneractive.sdk.flow.x xVarJ = j();
                    if (xVarJ != null) {
                        xVarJ.a(tVar, null, strA, rVarK);
                        return;
                    }
                    return;
                }
                this.D = new i(this);
                if (this.f.p() && this.f.o() && !this.f.f()) {
                    IAlog.a("%s : onCancelError while connected. Canceling again", I);
                    a(false, (String) null);
                    return;
                }
                rd3 rd3Var = this.D;
                d();
                long j = 1000 << andIncrement;
                IAlog.a("%s : scheduling reconnect attempt #%d after %d msec backoff", I, Integer.valueOf(andIncrement + 1), Long.valueOf(j));
                g gVar = new g(this, rd3Var);
                this.C = gVar;
                com.fyber.inneractive.sdk.util.r.b.postDelayed(gVar, j);
            }
        }
    }

    public final void d() {
        com.fyber.inneractive.sdk.ignite.j jVar = this.f;
        jVar.n.remove(this.D);
        g gVar = this.C;
        if (gVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(gVar);
            this.C = null;
        }
    }

    public final /* synthetic */ void e(String str) {
        com.fyber.inneractive.sdk.flow.promo.c cVar;
        IAlog.a("%s: injecting JS: %s", I, str);
        try {
            if (!v.b(str) || this.i || (cVar = this.a) == null) {
                return;
            }
            r0.a(cVar, str.trim());
        } catch (Exception unused) {
            IAlog.a("%s: Failed to inject JS", I);
        }
    }

    public final void f() {
        com.fyber.inneractive.sdk.flow.promo.a aVar;
        if (this.i) {
            return;
        }
        boolean z = true;
        this.i = true;
        this.c = false;
        this.y.set(false);
        j jVar = this.p;
        if (jVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(jVar);
            this.p = null;
        }
        e();
        d();
        e eVar = this.E;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(eVar);
            this.E = null;
        }
        this.f.g.remove(this);
        com.fyber.inneractive.sdk.flow.promo.ignite.ui.b bVar = this.z;
        if (!bVar.c.get() && bVar.d == null) {
            z = false;
        }
        if (bVar.d != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(bVar.d);
            bVar.d = null;
        }
        bVar.c.set(false);
        if (z && (aVar = bVar.b) != null) {
            aVar.a(false);
        }
        bVar.b = null;
        v.a(bVar.a);
        com.fyber.inneractive.sdk.flow.promo.a aVar2 = bVar.b;
        if (aVar2 != null) {
            aVar2.a(false);
        }
        this.G.a();
        this.g = null;
        this.h = null;
        this.H = null;
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar != null) {
            v.a(cVar);
            this.a.destroy();
            this.a = null;
        }
        this.d = null;
        IAlog.a("%s: destroy IgnitePromoWebViewController", I);
    }

    public final void g() throws JSONException {
        com.fyber.inneractive.sdk.flow.promo.ignite.model.a aVar = this.e;
        this.f.a(aVar.a, new com.fyber.inneractive.sdk.ignite.i(aVar.b, aVar.c, this.j));
        d("onShowInstallStarted();");
    }

    public final void h() {
        com.fyber.inneractive.sdk.flow.x xVar;
        d("onInstallationFailed();");
        this.f.n();
        e();
        d();
        if (this.z.c.get()) {
            this.G.a();
            this.z.a();
            com.fyber.inneractive.sdk.flow.promo.ignite.c cVar = this.H;
            if (cVar != null) {
                com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = (com.fyber.inneractive.sdk.flow.promo.ignite.e) cVar;
                com.fyber.inneractive.sdk.config.e eVar2 = IAConfigManager.Q.x.b;
                if (eVar2 == null || eVar2.b.get()) {
                    IAlog.a("%sopenClickThroughFallback: app is in background, skipping redirect", com.fyber.inneractive.sdk.flow.promo.ignite.e.m);
                    return;
                }
                if (TextUtils.isEmpty(eVar.l)) {
                    IAlog.f("%sopenClickThroughFallback: no click-through URL available", com.fyber.inneractive.sdk.flow.promo.ignite.e.m);
                    return;
                }
                try {
                    Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(eVar.l));
                    intent.addFlags(268435456);
                    com.fyber.inneractive.sdk.util.o.a.startActivity(intent);
                    eVar.a(new com.fyber.inneractive.sdk.flow.promo.observer.c(eVar.f(), eVar.g, com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE, 2));
                } catch (ActivityNotFoundException e) {
                    IAlog.f("%sopenClickThroughFallback: no handler for click-through URL: %s", com.fyber.inneractive.sdk.flow.promo.ignite.e.m, eVar.l);
                    y yVar = eVar.j;
                    xVar = yVar != null ? yVar.i : null;
                    if (xVar != null) {
                        String simpleName = e.getClass().getSimpleName();
                        String message = e.getMessage();
                        y yVar2 = xVar.a;
                        z.a(simpleName, message, yVar2.a, yVar2.b);
                    }
                } catch (Throwable th) {
                    IAlog.b("%sopenClickThroughFallback: failed to open click-through URL: %s \u2014 %s", com.fyber.inneractive.sdk.flow.promo.ignite.e.m, eVar.l, th.getMessage());
                    y yVar3 = eVar.j;
                    xVar = yVar3 != null ? yVar3.i : null;
                    if (xVar != null) {
                        String simpleName2 = th.getClass().getSimpleName();
                        String message2 = th.getMessage();
                        y yVar4 = xVar.a;
                        z.a(simpleName2, message2, yVar4.a, yVar4.b);
                    }
                }
            }
        }
    }

    public final void i() {
        if (this.l.get()) {
            IAlog.f("%s: loadPromoContent: content already loaded", I);
            return;
        }
        if (!v.b(this.e.e)) {
            IAlog.a("%s : Can't load content - missing store page url", I);
            return;
        }
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar == null) {
            IAlog.a("%s : Can't load content - webview is null", I);
            return;
        }
        this.k = this.e.e;
        WebSettings settings = cVar.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setUseWideViewPort(true);
        this.a.setBackgroundColor(0);
        this.a.setInitialScale(1);
        com.fyber.inneractive.sdk.flow.promo.c cVar2 = this.a;
        cVar2.setLongClickable(false);
        cVar2.setOnLongClickListener(new q0());
        this.a.addJavascriptInterface(this.F, "nativeInterface");
        byte[] bArrM = this.f.m();
        if (bArrM == null) {
            f(o.CREDENTIALS_ERROR.a());
            return;
        }
        this.a.postUrl(this.k, bArrM);
        this.o = System.currentTimeMillis();
        j jVar = new j(this);
        this.p = jVar;
        com.fyber.inneractive.sdk.util.r.b.postDelayed(jVar, this.n);
    }

    public final com.fyber.inneractive.sdk.flow.x j() {
        y yVar = this.j;
        if (yVar != null) {
            return yVar.i;
        }
        return null;
    }

    public final r k() {
        return this.x.get() ? r.TRUE_SINGLE_TAP : r.SINGLE_TAP;
    }

    public final void d(final String str) {
        com.fyber.inneractive.sdk.util.r.b.post(new Runnable() { // from class: ux3
            @Override // java.lang.Runnable
            public final void run() {
                this.a.e(str);
            }
        });
    }

    public final void e() {
        f fVar = this.B;
        if (fVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(fVar);
            this.B = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void b() {
    }

    public final void f(String str) {
        com.fyber.inneractive.sdk.flow.promo.c cVar = this.a;
        if (cVar != null) {
            cVar.stopLoading();
        }
        j jVar = this.p;
        if (jVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(jVar);
            this.p = null;
        }
        IAlog.a("%s : onLoadFailed: %s after %d msec", I, str, Long.valueOf(this.n));
        k kVar = this.g;
        if (kVar != null) {
            kVar.a(t.IGNITE_FLOW_FAILED_TO_LOAD_WEBPAGE, str, this.k);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.b
    public final void c() {
        com.fyber.inneractive.sdk.flow.promo.c cVar;
        j jVar = this.p;
        if (jVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(jVar);
            this.p = null;
        }
        if (this.i || (cVar = this.a) == null) {
            return;
        }
        cVar.stopLoading();
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a(int i, h1 h1Var) {
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a(HashMap map) {
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.listener.a
    public final void a(com.fyber.inneractive.sdk.network.events.b bVar, String str, String str2) {
        this.c = false;
        if (!this.l.get() && this.p != null) {
            if (str == null) {
                str = "unknown";
            }
            f(str);
            return;
        }
        if (bVar == com.fyber.inneractive.sdk.network.events.b.WEB_VIEW_CRASH_ERROR && this.l.get()) {
            this.c = false;
            this.G.a();
            this.l.set(false);
            this.z.a();
            com.fyber.inneractive.sdk.flow.x xVarJ = j();
            if (xVarJ != null) {
                y yVar = xVarJ.a;
                z.a("WebViewCrashAfterPageLoad", str, yVar.a, yVar.b);
            }
            k kVar = this.g;
            if (kVar != null) {
                kVar.c();
            }
        }
    }

    public final void a(boolean z, String str) {
        IAlog.a("%s : cancelTask: %s", I, str);
        if (str != null) {
            d();
            this.u.set(true);
            this.t.set(false);
            WeakReference weakReference = new WeakReference(this);
            com.fyber.inneractive.sdk.ignite.j jVar = this.f;
            d dVar = new d(weakReference);
            jVar.d(str);
            if (jVar.o() && !jVar.f()) {
                try {
                    IIgniteServiceAPI iIgniteServiceAPI = jVar.b;
                    Bundle bundle = jVar.c;
                    jVar.d.getClass();
                    iIgniteServiceAPI.cancel(str, bundle, new com.fyber.inneractive.sdk.ignite.a(dVar));
                } catch (Exception unused) {
                    IAlog.a("%sFailed to cancel task", "IgniteAdapter: ");
                    dVar.a(false);
                }
            } else {
                Iterator it = jVar.g.iterator();
                while (it.hasNext()) {
                    x xVar = (x) it.next();
                    if (xVar != null) {
                        xVar.c((jVar.f() ? o.SESSION_EXPIRED : o.NOT_CONNECTED).a());
                    }
                }
            }
            if (z) {
                e eVar = this.E;
                if (eVar != null) {
                    com.fyber.inneractive.sdk.util.r.b.removeCallbacks(eVar);
                    this.E = null;
                }
                e eVar2 = new e(this);
                this.E = eVar2;
                com.fyber.inneractive.sdk.util.r.b.postDelayed(eVar2, 2500L);
                com.fyber.inneractive.sdk.flow.x xVarJ = j();
                if (xVarJ == null || !this.q.compareAndSet(false, true)) {
                    return;
                }
                xVarJ.a(u.IGNITE_FLOW_CANCEL_INSTALL_CLICKED, this.e.c);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str, String str2) {
        if (this.i || str == null || str2 == null || !str2.equals(this.e.a)) {
            return;
        }
        e();
        f fVar = new f(this);
        this.B = fVar;
        com.fyber.inneractive.sdk.util.r.b.postDelayed(fVar, 20000L);
        this.m = str;
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str) {
        if (this.i || !this.m.equals(str)) {
            return;
        }
        this.v.set(true);
        this.w.set(false);
        this.f.n();
        d();
        this.A.set(-1);
        e();
        f fVar = new f(this);
        this.B = fVar;
        com.fyber.inneractive.sdk.util.r.b.postDelayed(fVar, 20000L);
        if (this.y.get()) {
            d("onInstallStart();");
        }
    }

    @Override // com.fyber.inneractive.sdk.ignite.x
    public final void a(String str, int i, double d) {
        if (!this.i && this.m.equals(str)) {
            this.f.n();
            d();
            if (i != 0) {
                if (i != 1) {
                    return;
                }
                this.A.set(2);
                e();
                if (this.y.get()) {
                    d("onInstallationProgress();");
                    return;
                }
                return;
            }
            if (this.A.get() == 2) {
                IAlog.a("%sPreventing stall timer arming while in INSTALLING_PHASE_INSTALLING", I);
                return;
            }
            this.A.set(1);
            e();
            f fVar = new f(this);
            this.B = fVar;
            com.fyber.inneractive.sdk.util.r.b.postDelayed(fVar, 20000L);
            String str2 = String.format("onDownloadProgress(%f);", Double.valueOf(d));
            if (this.y.get()) {
                d(str2);
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.webview.bridge.a
    public final void a() {
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.controller.b, com.fyber.inneractive.sdk.flow.promo.controller.webview.handler.a
    public final void a(String str, HashMap map) {
        if (str.endsWith("success")) {
            j jVar = this.p;
            if (jVar != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(jVar);
                this.p = null;
            }
            IAlog.a("%s: IgnitePromoWebViewController: onWebviewLoaded - load took %d msec", I, Long.valueOf(System.currentTimeMillis() - this.o));
            if (this.l.compareAndSet(false, true)) {
                this.c = true;
                k kVar = this.g;
                if (kVar != null) {
                    kVar.a();
                    return;
                }
                return;
            }
            return;
        }
        if (str.startsWith("exit")) {
            if (this.a == null) {
                IAlog.a("%s : Unable handle exit command: webview is null", I);
                return;
            }
            try {
                Uri uri = Uri.parse(str);
                String queryParameter = uri.getQueryParameter("target");
                boolean zEquals = TextUtils.equals("mail", uri.getAuthority());
                Intent intent = new Intent(zEquals ? "android.intent.action.SENDTO" : "android.intent.action.VIEW", Uri.parse(queryParameter));
                Context context = this.a.getContext();
                if (zEquals) {
                    intent = Intent.createChooser(intent, "Choose an application");
                }
                i0.a(context, intent);
            } catch (Throwable th) {
                z.a(th, null, null);
            }
        }
    }
}
