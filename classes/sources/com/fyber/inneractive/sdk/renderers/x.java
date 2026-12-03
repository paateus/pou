package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.p0;
import com.fyber.inneractive.sdk.flow.s0;
import com.fyber.inneractive.sdk.network.z0;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.x1;
import java.util.concurrent.TimeUnit;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x implements com.fyber.inneractive.sdk.web.f0 {
    public final /* synthetic */ y a;

    public x(y yVar) {
        this.a = yVar;
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final com.fyber.inneractive.sdk.util.e0 a(String str, h1 h1Var) {
        String str2;
        y yVar = this.a;
        yVar.getClass();
        IAlog.a("%sweb view callback: onClicked", IAlog.a(yVar));
        Context contextW = this.a.w();
        y yVar2 = this.a;
        com.fyber.inneractive.sdk.interfaces.e eVar = yVar2.k;
        if (eVar != null) {
            contextW = yVar2.c(eVar.getLayout());
        }
        Context context = contextW;
        y yVar3 = this.a;
        if (!yVar3.f) {
            return new com.fyber.inneractive.sdk.util.e0(com.fyber.inneractive.sdk.util.h0.FAILED, new Exception("No context or no native click detected"));
        }
        com.fyber.inneractive.sdk.flow.z zVar = yVar3.b;
        com.fyber.inneractive.sdk.response.e eVar2 = zVar == null ? null : ((s0) zVar).b;
        if (eVar2 != null && (str2 = eVar2.l) != null && str2.trim().length() > 0) {
            IAlog.d("AD_CLICKED", new Object[0]);
            z0.b(str2);
        }
        y yVar4 = this.a;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.CLICK;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar = yVar4.I == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_DISPLAY;
        com.fyber.inneractive.sdk.cache.session.e eVar3 = IAConfigManager.Q.x.a;
        if (eVar3 != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar3, aVar, cVar));
        }
        return this.a.a(context, str, h1Var, com.fyber.inneractive.sdk.util.g.DISPLAY, false, null);
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void b(boolean z) throws JSONException {
        if (z) {
            y yVar = this.a;
            if (!yVar.s) {
                yVar.s = true;
                com.fyber.inneractive.sdk.interfaces.e eVar = yVar.k;
                if (eVar != null) {
                    yVar.d(eVar.isCloseButtonDisplay());
                }
            }
            y yVar2 = this.a;
            if (!yVar2.q) {
                yVar2.q = true;
                x1 x1Var = new x1(TimeUnit.MILLISECONDS, yVar2.r);
                yVar2.m = x1Var;
                x1Var.e = new p0(yVar2);
                x1Var.d = false;
                x1Var.c.sendEmptyMessage(1932593528);
            }
            com.fyber.inneractive.sdk.interfaces.e eVar2 = this.a.k;
            if (eVar2 == null || !eVar2.isCloseButtonDisplay()) {
                return;
            }
            y yVar3 = this.a;
            yVar3.p = false;
            com.fyber.inneractive.sdk.interfaces.e eVar3 = yVar3.k;
            if (eVar3 != null) {
                eVar3.disableCloseButton();
            }
            com.fyber.inneractive.sdk.util.a aVar = yVar3.v;
            aVar.d = 0L;
            aVar.e = 0L;
            aVar.f = 0L;
            aVar.b = false;
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void c() {
        y yVar = this.a;
        yVar.getClass();
        IAlog.a("%sweb view callback: onResize", IAlog.a(yVar));
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void d() {
        y yVar = this.a;
        yVar.getClass();
        IAlog.a("%sweb view callback: onExpand", IAlog.a(yVar));
        y yVar2 = this.a;
        yVar2.F = true;
        yVar2.R();
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void e() {
        y yVar = this.a;
        yVar.w();
        yVar.c(false);
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void onClose() {
        y yVar = this.a;
        yVar.getClass();
        IAlog.a("%sweb view callback: onClose", IAlog.a(yVar));
        y yVar2 = this.a;
        if (yVar2.F) {
            yVar2.F = false;
            yVar2.R();
            return;
        }
        if (yVar2.I == UnitDisplayType.REWARDED) {
            yVar2.Q();
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = this.a.k;
        if (eVar != null) {
            eVar.dismissAd(true);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.f0
    public final void b() {
        this.a.H();
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a() {
        y yVar = this.a;
        if (yVar.d.compareAndSet(true, false)) {
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
            if (yVar.c != null) {
                IAlog.a("%sCalling external interface onAdWillCloseInternalBrowser", IAlog.a(yVar));
                yVar.c.onAdWillCloseInternalBrowser(yVar.a);
            }
        }
        this.a.a(new WebViewRendererProcessHasGoneError());
        this.a.destroy();
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a(String str, String str2) throws JSONException {
        y yVar = this.a;
        yVar.getClass();
        IAlog.a("%sweb view callback: onSuspiciousNoUserWebActionDetected", IAlog.a(yVar));
        com.fyber.inneractive.sdk.interfaces.e eVar = this.a.k;
        if (eVar == null || eVar.getLayout() == null) {
            return;
        }
        y yVar2 = this.a;
        if (!yVar2.G) {
            com.fyber.inneractive.sdk.network.b0.a(yVar2.k.getLayout().getContext(), str, str2, this.a.b);
            y yVar3 = this.a;
            yVar3.G = true;
            IAlog.a("%sreporting auto redirect", IAlog.a(yVar3));
            return;
        }
        IAlog.a("%sredirect already reported for this ad", IAlog.a(yVar2));
    }

    @Override // com.fyber.inneractive.sdk.web.w0
    public final void a(boolean z) {
        String str;
        if (z) {
            y yVar = this.a;
            if (!yVar.A) {
                yVar.A = true;
                if (yVar.b != null) {
                    IAmraidWebViewController iAmraidWebViewController = yVar.B;
                    if (iAmraidWebViewController != null) {
                        iAmraidWebViewController.l();
                    }
                    com.fyber.inneractive.sdk.response.e eVar = ((s0) yVar.b).b;
                    if (eVar != null && (str = eVar.k) != null && str.trim().length() > 0) {
                        IAlog.e("%sfiring impression!", IAlog.a(yVar));
                        IAlog.d("AD_IMPRESSION", new Object[0]);
                        z0.b(str);
                    }
                    com.fyber.inneractive.sdk.web.m mVar = yVar.B.b;
                    if (mVar != null) {
                        mVar.a("var forceReflow = function(elem){ elem = elem || document.documentElement; elem.style.zIndex = 2147483646; var width = elem.style.width, px = elem.offsetWidth+1; elem.style.width = px+'px'; setTimeout(function(){ elem.style.zIndex = 2147483646; elem.style.width = width; elem = null; }, 0); }; forceReflow(document.documentElement);");
                    }
                    com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION;
                    com.fyber.inneractive.sdk.cache.session.enums.c cVar = yVar.I == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_DISPLAY : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_DISPLAY;
                    com.fyber.inneractive.sdk.cache.session.e eVar2 = IAConfigManager.Q.x.a;
                    if (eVar2 != null) {
                        com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar2, aVar, cVar));
                    }
                    yVar.E();
                    yVar.J();
                }
            }
        }
        y yVar2 = this.a;
        yVar2.getClass();
        IAlog.a("%sweb view callback: onVisibilityChanged: %s", IAlog.a(yVar2), Boolean.valueOf(z));
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void a(boolean z, Orientation orientation) {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.a.k;
        if (eVar != null) {
            eVar.setActivityOrientation(z, orientation);
        }
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final boolean a(String str) {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.a.k;
        if (eVar == null || eVar.getLayout() == null) {
            return false;
        }
        y yVar = this.a;
        boolean zStartRichMediaIntent = InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(yVar.c(yVar.k.getLayout()), str);
        if (zStartRichMediaIntent) {
            this.a.c(false);
        }
        return zStartRichMediaIntent;
    }

    @Override // com.fyber.inneractive.sdk.web.a0
    public final void a(IAmraidWebViewController.MraidVideoFailedToDisplayError mraidVideoFailedToDisplayError) {
        this.a.e(false);
        y yVar = this.a;
        InneractiveUnitController.EventsListener eventsListener = yVar.c;
        if (eventsListener != null) {
            ((InneractiveFullscreenAdEventsListener) eventsListener).onAdEnteredErrorState(yVar.a, mraidVideoFailedToDisplayError);
        }
    }
}
