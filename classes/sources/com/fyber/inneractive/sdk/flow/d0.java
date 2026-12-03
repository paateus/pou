package com.fyber.inneractive.sdk.flow;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.c1;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdRenderer;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListenerWithImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.OnGlobalImpressionDataListener;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import defpackage.rd3;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class d0 implements InneractiveAdRenderer, InneractiveInternalBrowserActivity.InternalBrowserListener, com.fyber.inneractive.sdk.click.f, com.fyber.inneractive.sdk.flow.promo.observer.a {
    public InneractiveAdSpot a;
    public z b;
    public InneractiveUnitController.EventsListener c;
    public final AtomicBoolean d = new AtomicBoolean(false);
    public boolean e = false;
    public boolean f = true;
    public Runnable g;
    public com.fyber.inneractive.sdk.click.r h;
    public b0 i;
    public View j;

    public final boolean A() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        z zVar = this.b;
        if (zVar == null || (rVar = zVar.c) == null || rVar.a(com.fyber.inneractive.sdk.config.global.features.c.class) == null) {
            return false;
        }
        com.fyber.inneractive.sdk.config.global.features.c cVar = (com.fyber.inneractive.sdk.config.global.features.c) this.b.c.a(com.fyber.inneractive.sdk.config.global.features.c.class);
        cVar.getClass();
        return new ArrayList(cVar.c.values()).size() > 0;
    }

    public boolean B() {
        return false;
    }

    public boolean C() {
        z zVar = this.b;
        if (zVar != null) {
            return zVar.b();
        }
        return true;
    }

    public boolean D() {
        return this instanceof com.fyber.inneractive.sdk.renderers.f0;
    }

    public final void E() {
        com.fyber.inneractive.sdk.response.e eVar;
        w();
        if (this.e || this.c == null) {
            return;
        }
        IAlog.a("%sCalling external interface onAdImpression", IAlog.a(this));
        this.c.onAdImpression(this.a);
        z zVar = this.b;
        if (zVar != null && (eVar = zVar.b) != null) {
            IAConfigManager iAConfigManager = IAConfigManager.Q;
            c1 c1Var = iAConfigManager.x;
            if (c1Var != null) {
                UnitDisplayType unitDisplayType = eVar.n;
                ImpressionData impressionData = eVar.r;
                c1Var.a(unitDisplayType, "LAST_DOMAIN_SHOWED", impressionData != null ? impressionData.getAdvertiserDomain() : null);
                c1Var.a(unitDisplayType, "LAST_APP_BUNDLE_ID", eVar.x);
                if (this.b.isVideoAd()) {
                    c1Var.a(unitDisplayType, new String[]{"LAST_VAST_SKIPED"}[0], "0");
                    c1Var.a(unitDisplayType, new String[]{"LAST_VAST_CLICKED_TYPE"}[0], "0");
                }
                c1Var.a(unitDisplayType, new String[]{"LAST_CLICKED"}[0], "0");
            }
            com.fyber.inneractive.sdk.util.z0 z0Var = iAConfigManager.A;
            com.fyber.inneractive.sdk.config.x0 x0Var = this.b.d;
            ImpressionData impressionData2 = eVar.r;
            if (x0Var != null) {
                OnGlobalImpressionDataListener onGlobalImpressionDataListener = z0Var.a;
                if (onGlobalImpressionDataListener != null) {
                    com.fyber.inneractive.sdk.config.w0 w0Var = (com.fyber.inneractive.sdk.config.w0) x0Var;
                    onGlobalImpressionDataListener.onImpression(w0Var.b, w0Var.a, impressionData2);
                }
            } else {
                z0Var.getClass();
            }
            InneractiveUnitController.EventsListener eventsListener = this.c;
            if (eventsListener instanceof InneractiveFullscreenAdEventsListenerWithImpressionData) {
                ((InneractiveFullscreenAdEventsListenerWithImpressionData) eventsListener).onAdImpression(this.a, eVar.r);
            } else if (eventsListener instanceof InneractiveAdViewEventsListenerWithImpressionData) {
                ((InneractiveAdViewEventsListenerWithImpressionData) eventsListener).onAdImpression(this.a, eVar.r);
            }
        }
        this.e = true;
    }

    public final void F() {
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdWillOpenExternalApp", IAlog.a(this));
            this.c.onAdWillOpenExternalApp(this.a);
        }
    }

    public void G() {
        View viewX = x();
        if (viewX == null || this.j == null || viewX.getParent() == null || !(viewX.getParent() instanceof ViewGroup)) {
            return;
        }
        viewX.getLayoutParams();
        ((ViewGroup) viewX.getParent()).removeView(this.j);
        e(this.j);
        this.j = null;
    }

    public final void H() {
        com.fyber.inneractive.sdk.response.e eVar;
        z zVar = this.b;
        if (zVar == null || (eVar = zVar.b) == null) {
            return;
        }
        String str = eVar.o;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        IAlog.e("%sfiring rewarded completion!", IAlog.a(this));
        IAlog.d("AD_REWARDED_COMPLETION", new Object[0]);
        com.fyber.inneractive.sdk.network.z0.b(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:44:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0124  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01c2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final com.fyber.inneractive.sdk.util.e0 a(Context context, String str, h1 h1Var, com.fyber.inneractive.sdk.util.g gVar, boolean z, com.fyber.inneractive.sdk.click.o oVar) {
        String queryParameter;
        String strReplace;
        boolean z2;
        com.fyber.inneractive.sdk.click.r rVar;
        z zVar;
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.response.e eVar2;
        z zVar2 = this.b;
        if (zVar2 != null) {
            zVar2.g = false;
        }
        if (!z && (!this.f || this.d.get())) {
            String str2 = this.d.get() ? "external/browser is already open" : "click is in grace period";
            IAlog.a("InneractiveAdRendererImpl: openClickThroughUrl - %s", str2);
            return new com.fyber.inneractive.sdk.util.e0(com.fyber.inneractive.sdk.util.h0.FAILED, new Exception(str2));
        }
        if (context != null) {
            IAlog.a("%sBlocking clicks until grace has ended", IAlog.a(this));
            this.f = false;
            Runnable runnable = this.g;
            if (runnable != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            }
            c0 c0Var = new c0(this);
            this.g = c0Var;
            com.fyber.inneractive.sdk.util.r.b.postDelayed(c0Var, 1000L);
        }
        float f = h1Var.a;
        c(z);
        if (TextUtils.isEmpty(str)) {
            IAlog.a("InneractiveAdRendererImpl: openClickThroughUrl - is empty", new Object[0]);
            return new com.fyber.inneractive.sdk.util.e0(com.fyber.inneractive.sdk.util.h0.FAILED, new Exception("empty url"));
        }
        z zVar3 = this.b;
        if (zVar3 != null && (eVar2 = zVar3.b) != null && eVar2.a()) {
            com.fyber.inneractive.sdk.ignite.j jVar = IAConfigManager.Q.F;
            if (jVar.f) {
                jVar.a((rd3) null);
            }
        }
        this.i = new b0(this, h1Var, gVar, oVar);
        if (!TextUtils.isEmpty(str)) {
            Uri uri = Uri.parse(str);
            String scheme = uri.getScheme();
            String host = uri.getHost();
            queryParameter = (scheme == null || !scheme.equals("fybernativebrowser") || host == null || !host.equals("navigate")) ? null : uri.getQueryParameter("url");
        }
        String scheme2 = !TextUtils.isEmpty(str) ? Uri.parse(str).getScheme() : null;
        if (TextUtils.isEmpty(queryParameter)) {
            strReplace = str;
            if (!strReplace.contains("FYBER_OPEN_BROWSER")) {
                z2 = true;
            }
            if (strReplace.contains("[IS_CTA_CLICK]")) {
                strReplace = strReplace.replace("[IS_CTA_CLICK]", String.valueOf(B() && gVar == com.fyber.inneractive.sdk.util.g.VIDEO_CTA));
            }
            String str3 = strReplace;
            if (x() != null) {
                v();
            }
            rVar = this.h;
            if (rVar != null) {
                rVar.f = true;
                ArrayList arrayList = rVar.j;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    ((com.fyber.inneractive.sdk.click.a) obj).a();
                }
                rVar.j.clear();
                com.fyber.inneractive.sdk.network.h1 h1Var2 = rVar.i;
                if (h1Var2 != null) {
                    h1Var2.a = true;
                }
                com.fyber.inneractive.sdk.util.a1 a1Var = rVar.a;
                a1Var.c = false;
                com.fyber.inneractive.sdk.config.e eVar3 = IAConfigManager.Q.x.b;
                if (eVar3 != null) {
                    eVar3.a.remove(a1Var);
                }
                rVar.e = null;
                this.h = null;
            }
            com.fyber.inneractive.sdk.click.r rVar2 = new com.fyber.inneractive.sdk.click.r(z2, this.b);
            rVar2.j.addAll(Arrays.asList(new com.fyber.inneractive.sdk.click.i(!z2, scheme2), new com.fyber.inneractive.sdk.click.g(this.b, this, h1Var, gVar, x()), new com.fyber.inneractive.sdk.click.d(), new com.fyber.inneractive.sdk.click.h(), new com.fyber.inneractive.sdk.click.l()));
            this.h = rVar2;
            z zVar4 = this.b;
            boolean z3 = zVar4 == null && zVar4.a(h1Var.c, gVar);
            zVar = this.b;
            if (zVar != null && zVar.b != null) {
                zVar.e();
            }
            if (this.h != null) {
                z zVar5 = this.b;
                com.fyber.inneractive.sdk.ignite.r rVar3 = (zVar5 == null || (eVar = zVar5.b) == null) ? com.fyber.inneractive.sdk.ignite.r.NONE : eVar.E;
                InneractiveAdSpot inneractiveAdSpot = this.a;
                this.h.a(context, str3, this.i, z3, rVar3, inneractiveAdSpot != null ? inneractiveAdSpot.getLocalUniqueId() : null);
            }
            com.fyber.inneractive.sdk.util.h0 h0Var = com.fyber.inneractive.sdk.util.h0.OPEN_IN_EXTERNAL_APPLICATION;
            context.getClass();
            return new com.fyber.inneractive.sdk.util.e0(h0Var, null);
        }
        strReplace = queryParameter;
        z2 = false;
        if (strReplace.contains("[IS_CTA_CLICK]")) {
        }
        String str32 = strReplace;
        if (x() != null) {
        }
        rVar = this.h;
        if (rVar != null) {
        }
        com.fyber.inneractive.sdk.click.r rVar22 = new com.fyber.inneractive.sdk.click.r(z2, this.b);
        rVar22.j.addAll(Arrays.asList(new com.fyber.inneractive.sdk.click.i(!z2, scheme2), new com.fyber.inneractive.sdk.click.g(this.b, this, h1Var, gVar, x()), new com.fyber.inneractive.sdk.click.d(), new com.fyber.inneractive.sdk.click.h(), new com.fyber.inneractive.sdk.click.l()));
        this.h = rVar22;
        z zVar42 = this.b;
        if (zVar42 == null) {
        }
        zVar = this.b;
        if (zVar != null) {
            zVar.e();
        }
        if (this.h != null) {
        }
        com.fyber.inneractive.sdk.util.h0 h0Var2 = com.fyber.inneractive.sdk.util.h0.OPEN_IN_EXTERNAL_APPLICATION;
        context.getClass();
        return new com.fyber.inneractive.sdk.util.e0(h0Var2, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:91:0x01af  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(com.fyber.inneractive.sdk.click.b bVar, h1 h1Var, com.fyber.inneractive.sdk.util.g gVar) throws JSONException {
        com.fyber.inneractive.sdk.config.global.r rVar;
        com.fyber.inneractive.sdk.config.global.r rVar2;
        com.fyber.inneractive.sdk.config.global.r rVar3;
        z zVar = this.b;
        InneractiveAdRequest inneractiveAdRequest = zVar != null ? zVar.a : null;
        com.fyber.inneractive.sdk.response.e eVar = zVar != null ? zVar.b : null;
        JSONArray jSONArrayB = (zVar == null || (rVar3 = zVar.c) == null) ? null : rVar3.b();
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.FYBER_SUCCESS_CLICK;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        com.fyber.inneractive.sdk.network.x xVar = new com.fyber.inneractive.sdk.network.x();
        int iZ = z();
        int iY = y();
        long j = bVar.e;
        if (j != 0) {
            xVar.a(Long.valueOf(j), "time_passed");
        }
        JSONArray jSONArray = new JSONArray();
        ArrayList arrayList = bVar.f;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            com.fyber.inneractive.sdk.click.j jVar = (com.fyber.inneractive.sdk.click.j) obj;
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("url", jVar.a);
                jSONObject.put("success", jVar.b);
                jSONObject.put("opened_by", jVar.c);
                jSONObject.put("reason", jVar.d);
            } catch (Exception unused) {
            }
            jSONArray.put(jSONObject);
        }
        xVar.a(jSONArray, "urls");
        xVar.a(gVar, "origin");
        if (gVar == com.fyber.inneractive.sdk.util.g.FMP_ENDCARD) {
            xVar.a(gVar.a(), "version");
        }
        if (h1Var != null && h1Var.c) {
            xVar.a(Boolean.TRUE, "is_auto_click");
        }
        if (h1Var != null) {
            if (h1Var.a > 0.0f && h1Var.b > 0.0f) {
                int iB = C() ? iZ : com.fyber.inneractive.sdk.util.o.b(iZ);
                float f = iB == 0 ? 0.0f : h1Var.a / iB;
                int iB2 = C() ? iY : com.fyber.inneractive.sdk.util.o.b(iY);
                float f2 = iB2 != 0 ? h1Var.b / iB2 : 0.0f;
                IAlog.a("Point location -  x - %.2f , y- %.2f", Float.valueOf(f), Float.valueOf(f2));
                C();
                Locale locale = Locale.ENGLISH;
                com.fyber.inneractive.sdk.network.x xVarA = xVar.a(String.format(locale, "%.2f", Float.valueOf(f)), "td_x");
                C();
                xVarA.a(String.format(locale, "%.2f", Float.valueOf(f2)), "td_y");
            }
        }
        if (C() || D()) {
            xVar.a(com.fyber.inneractive.sdk.util.o.b() == 1 ? "p" : "l", "o");
        } else if (iZ > 0 || iY > 0) {
            xVar.a(Integer.valueOf(iZ), "b_w");
            xVar.a(Integer.valueOf(iY), "b_h");
        }
        z zVar2 = this.b;
        com.fyber.inneractive.sdk.config.global.features.d dVar = (zVar2 == null || (rVar2 = zVar2.c) == null) ? null : (com.fyber.inneractive.sdk.config.global.features.d) rVar2.a(com.fyber.inneractive.sdk.config.global.features.d.class);
        if (dVar != null) {
            com.fyber.inneractive.sdk.model.vast.a aVar = dVar.e;
            if (aVar != null ? aVar.d : false) {
                if (com.fyber.inneractive.sdk.util.g.DEFAULT_ENDCARD.equals(gVar) || com.fyber.inneractive.sdk.util.g.VIDEO_CTA.equals(gVar)) {
                    xVar.a(IAConfigManager.Q.p, "cta_lng");
                } else if (com.fyber.inneractive.sdk.util.g.VIDEO_CLICK.equals(gVar)) {
                    z zVar3 = this.b;
                    com.fyber.inneractive.sdk.config.global.features.u uVar2 = (zVar3 == null || (rVar = zVar3.c) == null) ? null : (com.fyber.inneractive.sdk.config.global.features.u) rVar.a(com.fyber.inneractive.sdk.config.global.features.u.class);
                    if (uVar2 != null) {
                        Boolean boolC = uVar2.c("show_cta");
                        if (boolC != null ? boolC.booleanValue() : true) {
                        }
                    }
                }
            }
        }
        wVar.f.put(xVar.a);
        wVar.a((String) null);
    }

    public final void c(boolean z) {
        com.fyber.inneractive.sdk.response.e eVar;
        if (z) {
            IAlog.a("%s : will not notify click on fallback", IAlog.a(this));
            return;
        }
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdClicked", IAlog.a(this));
            this.c.onAdClicked(this.a);
        }
        z zVar = this.b;
        if (zVar == null || (eVar = zVar.b) == null) {
            return;
        }
        IAConfigManager.Q.x.a(eVar.n, "LAST_CLICKED", "1");
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public boolean canRefreshAd() {
        return true;
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void destroy() {
        if (this.d.compareAndSet(true, false)) {
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
            if (this.c != null) {
                IAlog.a("%sCalling external interface onAdWillCloseInternalBrowser", IAlog.a(this));
                this.c.onAdWillCloseInternalBrowser(this.a);
            }
        }
        Runnable runnable = this.g;
        if (runnable != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
            this.g = null;
        }
        this.b = null;
        this.c = null;
        this.a = null;
        if (this.h != null) {
            G();
            com.fyber.inneractive.sdk.click.r rVar = this.h;
            rVar.f = true;
            ArrayList arrayList = rVar.j;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                ((com.fyber.inneractive.sdk.click.a) obj).a();
            }
            rVar.j.clear();
            com.fyber.inneractive.sdk.network.h1 h1Var = rVar.i;
            if (h1Var != null) {
                h1Var.a = true;
            }
            com.fyber.inneractive.sdk.util.a1 a1Var = rVar.a;
            a1Var.c = false;
            com.fyber.inneractive.sdk.config.e eVar = IAConfigManager.Q.x.b;
            if (eVar != null) {
                eVar.a.remove(a1Var);
            }
            rVar.e = null;
            this.h = null;
            this.i = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public void initialize(InneractiveAdSpot inneractiveAdSpot) {
        this.a = inneractiveAdSpot;
        this.b = inneractiveAdSpot.getAdContent();
        this.c = inneractiveAdSpot.getSelectedUnitController().getEventsListener();
    }

    public final com.fyber.inneractive.sdk.ignite.r o() {
        com.fyber.inneractive.sdk.response.e eVar;
        z zVar = this.b;
        return (zVar == null || !zVar.d() || (eVar = this.b.b) == null) ? com.fyber.inneractive.sdk.ignite.r.NONE : eVar.E;
    }

    @Override // com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.InternalBrowserListener
    public final void onApplicationInBackground() {
        F();
    }

    @Override // com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity.InternalBrowserListener
    public final void onInternalBrowserDismissed() {
        IAlog.a("onInternalBrowserDismissed callback called", new Object[0]);
        if (this.d.compareAndSet(true, false)) {
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
        }
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdWillCloseInternalBrowser", IAlog.a(this));
            this.c.onAdWillCloseInternalBrowser(this.a);
        }
    }

    public void t() {
        E();
    }

    public void v() {
        View viewX = x();
        if (viewX == null || viewX.getParent() == null || !(viewX.getParent() instanceof ViewGroup) || this.j != null) {
            return;
        }
        View viewInflate = View.inflate(viewX.getContext(), R.layout.ia_layout_click_overlay, null);
        this.j = viewInflate;
        if (viewInflate != null) {
            ((ViewGroup) viewX.getParent()).addView(this.j, viewX.getLayoutParams());
            d(this.j);
        }
    }

    public Context w() {
        return com.fyber.inneractive.sdk.util.o.a(x());
    }

    public abstract View x();

    public int y() {
        return -1;
    }

    public int z() {
        return -1;
    }

    public void d(View view) {
    }

    public void e(View view) {
    }

    public final Context c(View view) {
        View view2;
        View[] viewArr = {view, x()};
        int i = 0;
        while (true) {
            if (i >= 2) {
                view2 = null;
                break;
            }
            view2 = viewArr[i];
            if (view2 != null) {
                break;
            }
            i++;
        }
        return com.fyber.inneractive.sdk.util.o.a(view2);
    }

    @Override // com.fyber.inneractive.sdk.click.f
    public final void a(com.fyber.inneractive.sdk.click.b bVar, h1 h1Var, com.fyber.inneractive.sdk.util.g gVar) throws JSONException {
        b(bVar, h1Var, gVar);
    }

    public final void a(String str, com.fyber.inneractive.sdk.click.q qVar) {
        JSONArray jSONArrayB;
        com.fyber.inneractive.sdk.response.e eVar;
        InneractiveAdRequest inneractiveAdRequest;
        z zVar = this.b;
        if (zVar != null) {
            eVar = zVar.b;
            inneractiveAdRequest = zVar.a;
            com.fyber.inneractive.sdk.config.global.r rVar = zVar.c;
            jSONArrayB = rVar != null ? rVar.b() : null;
        } else {
            jSONArrayB = null;
            eVar = null;
            inneractiveAdRequest = null;
        }
        com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.EXTERNAL_BROWSER_OPENED;
        com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
        wVar.c = uVar;
        wVar.a = inneractiveAdRequest;
        wVar.d = jSONArrayB;
        wVar.a("url", str).a("fallback", (qVar == com.fyber.inneractive.sdk.click.q.OPENED_USING_CHROME_NAVIGATE || qVar == com.fyber.inneractive.sdk.click.q.OPENED_IN_EXTERNAL_BROWSER) ? "chrome" : "na").a((String) null);
    }

    public final void a(WebViewRendererProcessHasGoneError webViewRendererProcessHasGoneError) {
        String simpleName = webViewRendererProcessHasGoneError.getClass().getSimpleName();
        String message = webViewRendererProcessHasGoneError.getMessage();
        z zVar = this.b;
        com.fyber.inneractive.sdk.network.z.a(simpleName, message, zVar != null ? zVar.a : null, zVar != null ? zVar.b : null);
        if (this.c != null) {
            IAlog.a("%sCalling external interface onAdEnteredErrorState: %s", IAlog.a(this), webViewRendererProcessHasGoneError.getMessage());
            this.c.onAdEnteredErrorState(this.a, webViewRendererProcessHasGoneError);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.promo.observer.a
    public void a(com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        if (cVar.c == com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE && cVar.d == 2) {
            F();
        }
    }
}
