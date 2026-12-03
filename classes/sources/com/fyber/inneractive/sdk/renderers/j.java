package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.view.ViewGroup;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.q0;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.external.InneractiveAdViewEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.s0;
import com.fyber.inneractive.sdk.network.z0;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j implements com.fyber.inneractive.sdk.web.f0 {
    public final /* synthetic */ p a;

    public j(p pVar) {
        this.a = pVar;
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a(boolean z) {
        x0 x0Var;
        q0 q0Var;
        p pVar = this.a;
        pVar.getClass();
        IAlog.a("%sweb view callback: onVisibilityChanged: %s", IAlog.a(pVar), Boolean.valueOf(z));
        p pVar2 = this.a;
        if (!z) {
            d dVar = pVar2.y;
            if (dVar != null && dVar.g) {
                dVar.g = false;
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar.j);
            }
            this.a.d(false);
            return;
        }
        if (pVar2.o) {
            d dVar2 = pVar2.y;
            if (dVar2 != null && !dVar2.h && !dVar2.g && dVar2.f != 0) {
                dVar2.f = 0L;
                dVar2.g = true;
                dVar2.a();
            }
            this.a.N();
            return;
        }
        IAlog.a("%sonShownForTheFirstTime called", IAlog.a(pVar2));
        com.fyber.inneractive.sdk.flow.z zVar = pVar2.b;
        com.fyber.inneractive.sdk.response.e eVar = zVar != null ? ((s0) zVar).b : null;
        if (eVar != null) {
            IAmraidWebViewController iAmraidWebViewController = pVar2.m;
            if (iAmraidWebViewController != null) {
                iAmraidWebViewController.l();
            }
            String str = eVar.k;
            if (str != null && str.trim().length() > 0) {
                IAlog.e("%sfiring impression!", IAlog.a(pVar2));
                IAlog.d("AD_IMPRESSION", new Object[0]);
                z0.b(str);
            }
            pVar2.E();
        }
        long jK = pVar2.K();
        pVar2.k = jK;
        if (jK != 0) {
            pVar2.a(true, jK);
        }
        com.fyber.inneractive.sdk.flow.z zVar2 = pVar2.b;
        if (zVar2 != null && (x0Var = ((s0) zVar2).d) != null && (q0Var = ((w0) x0Var).c) != null) {
            com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION;
            com.fyber.inneractive.sdk.cache.session.enums.c cVar = q0Var.b == UnitDisplayType.MRECT ? com.fyber.inneractive.sdk.cache.session.enums.c.RECTANGLE_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.BANNER_DISPLAY;
            com.fyber.inneractive.sdk.cache.session.e eVar2 = IAConfigManager.Q.x.a;
            if (eVar2 != null) {
                com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar2, aVar, cVar));
            }
        }
        this.a.o = true;
    }

    @Override // com.fyber.inneractive.sdk.web.f0
    public final void b() {
        this.a.H();
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void c() {
        this.a.d(true);
        p pVar = this.a;
        pVar.getClass();
        IAlog.a("%sweb view callback: onResize", IAlog.a(pVar));
        com.fyber.inneractive.sdk.flow.c cVar = this.a.C;
        com.fyber.inneractive.sdk.flow.b bVar = com.fyber.inneractive.sdk.flow.b.MRAID_RESIZE;
        cVar.a.add(bVar);
        cVar.a(bVar);
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void d() {
        p pVar = this.a;
        pVar.getClass();
        IAlog.a("%sweb view callback: onExpand", IAlog.a(pVar));
        com.fyber.inneractive.sdk.flow.c cVar = this.a.C;
        com.fyber.inneractive.sdk.flow.b bVar = com.fyber.inneractive.sdk.flow.b.MRAID_EXPAND;
        cVar.a.add(bVar);
        cVar.a(bVar);
        this.a.d(true);
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void e() {
        p pVar = this.a;
        pVar.w();
        pVar.c(false);
        this.a.F();
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void onClose() {
        p pVar = this.a;
        pVar.getClass();
        IAlog.a("%sweb view callback: onClose", IAlog.a(pVar));
        com.fyber.inneractive.sdk.flow.c cVar = this.a.C;
        com.fyber.inneractive.sdk.flow.b bVar = com.fyber.inneractive.sdk.flow.b.MRAID_EXPAND;
        cVar.a.remove(bVar);
        cVar.a(bVar);
        com.fyber.inneractive.sdk.flow.c cVar2 = this.a.C;
        com.fyber.inneractive.sdk.flow.b bVar2 = com.fyber.inneractive.sdk.flow.b.MRAID_RESIZE;
        cVar2.a.remove(bVar2);
        cVar2.a(bVar2);
        this.a.N();
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void b(boolean z) {
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final com.fyber.inneractive.sdk.util.e0 a(String str, h1 h1Var) {
        x0 x0Var;
        q0 q0Var;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar;
        String str2;
        p pVar = this.a;
        pVar.getClass();
        IAlog.a("%sweb view callback: onClicked", IAlog.a(pVar));
        ViewGroup viewGroup = this.a.p;
        Context context = (viewGroup == null || viewGroup.getContext() == null) ? com.fyber.inneractive.sdk.util.o.a : this.a.p.getContext();
        if (context != null) {
            p pVar2 = this.a;
            if (pVar2.f) {
                com.fyber.inneractive.sdk.flow.z zVar = pVar2.b;
                com.fyber.inneractive.sdk.response.e eVar = zVar != null ? ((s0) zVar).b : null;
                if (eVar != null && (str2 = eVar.l) != null && str2.trim().length() > 0) {
                    IAlog.d("AD_CLICKED", new Object[0]);
                    z0.b(str2);
                }
                com.fyber.inneractive.sdk.flow.z zVar2 = this.a.b;
                if (zVar2 != null && (x0Var = ((s0) zVar2).d) != null && (q0Var = ((w0) x0Var).c) != null) {
                    com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.CLICK;
                    if (q0Var.b == UnitDisplayType.MRECT) {
                        cVar = com.fyber.inneractive.sdk.cache.session.enums.c.RECTANGLE_DISPLAY;
                    } else {
                        cVar = com.fyber.inneractive.sdk.cache.session.enums.c.BANNER_DISPLAY;
                    }
                    com.fyber.inneractive.sdk.cache.session.e eVar2 = IAConfigManager.Q.x.a;
                    if (eVar2 != null) {
                        com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar2, aVar, cVar));
                    }
                }
                return this.a.a(context, str, h1Var, com.fyber.inneractive.sdk.util.g.DISPLAY, false, null);
            }
        }
        return new com.fyber.inneractive.sdk.util.e0(com.fyber.inneractive.sdk.util.h0.FAILED, new Exception("No context or no native click detected"));
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a() {
        this.a.a(new WebViewRendererProcessHasGoneError());
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a(String str, String str2) throws JSONException {
        p pVar = this.a;
        pVar.getClass();
        IAlog.a("%sweb view callback: onSuspiciousNoUserWebActionDetected", IAlog.a(pVar));
        ViewGroup viewGroup = this.a.p;
        if (viewGroup == null || viewGroup.getContext() == null) {
            return;
        }
        p pVar2 = this.a;
        if (!pVar2.v) {
            com.fyber.inneractive.sdk.network.b0.a(pVar2.p.getContext(), str, str2, this.a.b);
            p pVar3 = this.a;
            pVar3.v = true;
            IAlog.a("%sreporting auto redirect", IAlog.a(pVar3));
            return;
        }
        IAlog.a("%sredirect already reported for this ad", IAlog.a(pVar2));
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void a(boolean z, Orientation orientation) {
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final boolean a(String str) {
        boolean zStartRichMediaIntent = InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(com.fyber.inneractive.sdk.util.o.a(this.a.x()), str);
        if (zStartRichMediaIntent) {
            p pVar = this.a;
            if (pVar.c != null) {
                pVar.c(false);
            }
        }
        return zStartRichMediaIntent;
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void a(IAmraidWebViewController.MraidVideoFailedToDisplayError mraidVideoFailedToDisplayError) {
        p pVar = this.a;
        InneractiveUnitController.EventsListener eventsListener = pVar.c;
        if (eventsListener != null) {
            ((InneractiveAdViewEventsListener) eventsListener).onAdEnteredErrorState(pVar.a, mraidVideoFailedToDisplayError);
        }
    }
}
