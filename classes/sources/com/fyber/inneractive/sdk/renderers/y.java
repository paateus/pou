package com.fyber.inneractive.sdk.renderers;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.CreativeType;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.q0;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.flow.k0;
import com.fyber.inneractive.sdk.flow.r0;
import com.fyber.inneractive.sdk.flow.s0;
import com.fyber.inneractive.sdk.flow.u0;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IFyberAdIdentifier;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.m0;
import com.fyber.inneractive.sdk.util.x1;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y extends r0 implements com.fyber.inneractive.sdk.rtb.watermark.a {
    public IAmraidWebViewController B;
    public x1 H;
    public com.fyber.inneractive.sdk.external.f L;
    public com.fyber.inneractive.sdk.util.viewtime.b M;
    public x z;
    public boolean A = false;
    public boolean C = false;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public boolean G = false;
    public UnitDisplayType I = UnitDisplayType.INTERSTITIAL;
    public boolean J = false;
    public boolean K = false;

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final boolean I() {
        return !this.E && this.B.X;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final int K() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (rVar = ((s0) zVar).c) == null || rVar.a(com.fyber.inneractive.sdk.config.global.features.e.class) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.e) ((s0) this.b).c.a(com.fyber.inneractive.sdk.config.global.features.e.class)).a("close_clickable_area_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final int L() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (rVar = ((s0) zVar).c) == null || rVar.a(com.fyber.inneractive.sdk.config.global.features.e.class) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.e) ((s0) this.b).c.a(com.fyber.inneractive.sdk.config.global.features.e.class)).a("close_visible_size_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x00bb  */
    @Override // com.fyber.inneractive.sdk.flow.r0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final long M() {
        int iB;
        com.fyber.inneractive.sdk.response.e eVar;
        z0 z0Var;
        int iMin = 5;
        if (this.I == UnitDisplayType.REWARDED) {
            IAmraidWebViewController iAmraidWebViewController = this.B;
            if (iAmraidWebViewController != null) {
                synchronized (com.fyber.inneractive.sdk.web.h0.s0) {
                    z0Var = iAmraidWebViewController.q0;
                }
            } else {
                z0Var = z0.c;
            }
            iB = z0Var.a() ? z0Var.a : IAConfigManager.Q.u.b.a("rewarded_mraid_delay", 31, 30);
            IAlog.a("%sGetting rewarded total delay of %d seconds", IAlog.a(this), Integer.valueOf(iB));
        } else {
            z0 z0VarP = P();
            if (z0VarP.a()) {
                iB = z0VarP.a;
            } else {
                com.fyber.inneractive.sdk.config.v vVar = IAConfigManager.Q.u;
                if (vVar == null) {
                    iB = 5;
                } else {
                    com.fyber.inneractive.sdk.config.r rVar = vVar.b;
                    int iB2 = rVar.b("mraid_x_delay_v2", 5, 0);
                    com.fyber.inneractive.sdk.config.o oVarA = rVar.a("int_configuration");
                    if (oVarA != null && oVarA.a.containsKey("close_d")) {
                        iB = oVarA.a.containsKey("close_d") ? Integer.parseInt((String) oVarA.a.get("close_d")) : 5;
                        if (iB < 0 || iB > 30) {
                            iB = 5;
                        }
                        this.t = true;
                    } else if (this.I == UnitDisplayType.INTERSTITIAL) {
                        CreativeType creativeType = CreativeType.PLAYABLE;
                        com.fyber.inneractive.sdk.flow.z zVar = this.b;
                        iB = creativeType.equals((zVar == null || (eVar = ((s0) zVar).b) == null) ? null : ((com.fyber.inneractive.sdk.response.f) eVar).J) ? rVar.b("d_ad_int_pl", iB2, 5) : iB2;
                    }
                }
            }
        }
        if (InneractiveAdManager.isCurrentUserAChild()) {
            if (A()) {
                Integer numA = ((com.fyber.inneractive.sdk.config.global.features.c) ((s0) this.b).c.a(com.fyber.inneractive.sdk.config.global.features.c.class)).a("skip_time_sec");
                int iIntValue = numA != null ? numA.intValue() : 5;
                if (iIntValue >= 0 && iIntValue <= 8) {
                    iMin = iIntValue;
                }
            } else {
                iMin = Math.min(iB, 5);
            }
            iB = Math.min(iMin, iB);
        }
        return iB * 1000;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final boolean N() {
        return false;
    }

    public final z0 P() {
        z0 z0Var;
        IAmraidWebViewController iAmraidWebViewController = this.B;
        if (iAmraidWebViewController == null) {
            return z0.c;
        }
        synchronized (com.fyber.inneractive.sdk.web.h0.s0) {
            z0Var = iAmraidWebViewController.q0;
        }
        return z0Var;
    }

    public final void Q() {
        IAlog.a("%sprovide reward called", IAlog.a(this));
        if (this.K) {
            IAlog.a("%sreward was already provided", IAlog.a(this));
            return;
        }
        IAlog.a("%sreward sent", IAlog.a(this));
        if (this.L != null) {
            com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.COMPLETION;
            com.fyber.inneractive.sdk.cache.session.enums.c cVar = com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_DISPLAY;
            com.fyber.inneractive.sdk.cache.session.e eVar = IAConfigManager.Q.x.a;
            if (eVar != null) {
                com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
            }
            com.fyber.inneractive.sdk.external.f fVar = this.L;
            k0 k0Var = (k0) com.fyber.inneractive.sdk.util.v.a(((u0) fVar.a).mAdSpot);
            InneractiveFullScreenAdRewardedListener inneractiveFullScreenAdRewardedListener = fVar.a.b;
            if (inneractiveFullScreenAdRewardedListener != null && k0Var != null) {
                inneractiveFullScreenAdRewardedListener.onAdRewarded(k0Var);
            }
        }
        IAmraidWebViewController iAmraidWebViewController = this.B;
        if (iAmraidWebViewController == null || !iAmraidWebViewController.D) {
            H();
        }
        this.K = true;
    }

    public final void R() {
        IAmraidWebViewController iAmraidWebViewController;
        if (this.b == null || (iAmraidWebViewController = this.B) == null) {
            IAlog.a("updateWebViewLayoutParams called, but web view is invalid", new Object[0]);
            return;
        }
        com.fyber.inneractive.sdk.web.m mVar = iAmraidWebViewController.b;
        if (mVar != null) {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            layoutParams.gravity = 17;
            mVar.setLayoutParams(layoutParams);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        z0 z0Var;
        x0 x0Var;
        super.a(eVar, activity);
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        q0 q0Var = (zVar == null || (x0Var = ((s0) zVar).d) == null) ? null : ((w0) x0Var).c;
        if (q0Var == null) {
            IAlog.f("%sNo display config for full screen mraid ad renderer! Cannot render", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("No display config for full screen mraid");
        }
        IAmraidWebViewController iAmraidWebViewController = zVar != null ? ((s0) zVar).j : null;
        this.B = iAmraidWebViewController;
        if (iAmraidWebViewController == null || iAmraidWebViewController.b == null) {
            IAlog.f("%sWeb view controller content is not valid. Web view might have crashed", IAlog.a(this));
            throw new InneractiveUnitController.AdDisplayError("Web view could not be loaded");
        }
        ((s0) zVar).e();
        this.I = q0Var.b;
        this.C = false;
        this.D = false;
        this.M = new com.fyber.inneractive.sdk.util.viewtime.b(this.a);
        this.k = eVar;
        if (this.B == null) {
            IAlog.f("InneractiveFullscreenMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", this.b);
            return;
        }
        View closeButton = eVar.getCloseButton();
        if (closeButton != null) {
            this.B.a(closeButton, com.fyber.inneractive.sdk.measurement.tracker.d.CloseButton);
        }
        com.fyber.inneractive.sdk.response.f fVar = (com.fyber.inneractive.sdk.response.f) ((s0) this.b).b;
        int i = fVar.e;
        int i2 = fVar.f;
        boolean z = (i == 300 && i2 == 250) || (i == 600 && i2 == 500);
        this.E = z;
        if (z) {
            this.B.setAdDefaultSize(com.fyber.inneractive.sdk.util.o.a(i), com.fyber.inneractive.sdk.util.o.a(i2));
        }
        if (this.z == null) {
            this.z = new x(this);
        }
        this.B.setListener(this.z);
        b(this);
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot != null && inneractiveAdSpot.getAdContent() != null && activity != null) {
            com.fyber.inneractive.sdk.flow.z adContent = this.a.getAdContent();
            com.fyber.inneractive.sdk.flow.i iVar = new com.fyber.inneractive.sdk.flow.i(activity, false, adContent.a, adContent.b, adContent.c);
            ViewGroup viewGroup = (ViewGroup) activity.findViewById(R.id.ia_identifier_overlay);
            IFyberAdIdentifier.Corner corner = IFyberAdIdentifier.Corner.BOTTOM_LEFT;
            IFyberAdIdentifier iFyberAdIdentifier = iVar.d;
            iFyberAdIdentifier.k = corner;
            iFyberAdIdentifier.a(viewGroup);
            viewGroup.setVisibility(0);
            this.B.a(viewGroup, com.fyber.inneractive.sdk.measurement.tracker.d.IdentifierView);
        }
        R();
        IAmraidWebViewController iAmraidWebViewController2 = this.B;
        ViewGroup layout = this.k.getLayout();
        InneractiveAdRequest inneractiveAdRequest = ((s0) this.b).a;
        com.fyber.inneractive.sdk.web.m mVar = iAmraidWebViewController2.b;
        if (mVar != null) {
            layout.addView(mVar);
            m0.a.a(layout.getContext(), iAmraidWebViewController2.b, iAmraidWebViewController2);
            com.fyber.inneractive.sdk.web.m mVar2 = iAmraidWebViewController2.b;
            if (mVar2 != null) {
                mVar2.setTapListener(iAmraidWebViewController2);
            }
        }
        this.C = true;
        if (this.I == UnitDisplayType.REWARDED) {
            TimeUnit timeUnit = TimeUnit.SECONDS;
            IAmraidWebViewController iAmraidWebViewController3 = this.B;
            if (iAmraidWebViewController3 != null) {
                synchronized (com.fyber.inneractive.sdk.web.h0.s0) {
                    z0Var = iAmraidWebViewController3.q0;
                }
            } else {
                z0Var = z0.c;
            }
            x1 x1Var = new x1(timeUnit, z0Var.a() ? z0Var.a : IAConfigManager.Q.u.b.a("rewarded_mraid_delay", 31, 30));
            this.H = x1Var;
            x1Var.e = new v(this);
            x1Var.d = false;
            x1Var.c.sendEmptyMessage(1932593528);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void b(boolean z) throws JSONException {
        if (!I()) {
            com.fyber.inneractive.sdk.util.a aVar = this.v;
            if (z) {
                aVar.a((String) null);
            } else {
                aVar.d = 0L;
                aVar.e = 0L;
                aVar.f = 0L;
                aVar.b = false;
            }
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = this.k;
        if (eVar != null) {
            eVar.destroy();
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final void d(View view) {
        IAmraidWebViewController iAmraidWebViewController = this.B;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.a(view, com.fyber.inneractive.sdk.measurement.tracker.d.ProgressOverlay);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        InneractiveUnitController.EventsListener eventsListener;
        a(this);
        if (this.C && !this.D && (eventsListener = this.c) != null) {
            this.D = true;
            ((InneractiveFullscreenAdEventsListener) eventsListener).onAdDismissed(this.a);
        }
        this.z = null;
        x1 x1Var = this.H;
        if (x1Var != null) {
            x1Var.e = null;
            this.H = null;
        }
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final void e(View view) {
        com.fyber.inneractive.sdk.measurement.tracker.e eVar;
        IAmraidWebViewController iAmraidWebViewController = this.B;
        if (iAmraidWebViewController == null || (eVar = iAmraidWebViewController.I) == null) {
            return;
        }
        try {
            k3 k3Var = eVar.a;
            if (k3Var == null || view == null) {
                return;
            }
            k3Var.e(view);
        } catch (Throwable unused) {
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void k() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        InneractiveUnitController.EventsListener eventsListener;
        if (this.I == UnitDisplayType.REWARDED && this.J) {
            Q();
        }
        if (!this.D && (eventsListener = this.c) != null) {
            this.D = true;
            ((InneractiveFullscreenAdEventsListener) eventsListener).onAdDismissed(this.a);
        }
        com.fyber.inneractive.sdk.util.viewtime.b bVar = this.M;
        if (bVar != null && bVar.c != 0) {
            String strA = com.fyber.inneractive.sdk.util.c0.a(System.currentTimeMillis(), bVar.c, bVar.e);
            InneractiveAdSpot inneractiveAdSpot = bVar.b;
            com.fyber.inneractive.sdk.flow.z adContent = inneractiveAdSpot != null ? inneractiveAdSpot.getAdContent() : null;
            com.fyber.inneractive.sdk.network.u uVar = com.fyber.inneractive.sdk.network.u.INTERSTITIAL_VIEW_TIME;
            InneractiveAdRequest inneractiveAdRequest = adContent != null ? adContent.a : null;
            com.fyber.inneractive.sdk.response.e eVar = adContent != null ? adContent.b : null;
            JSONArray jSONArrayB = (adContent == null || (rVar = adContent.c) == null) ? null : rVar.b();
            com.fyber.inneractive.sdk.network.w wVar = new com.fyber.inneractive.sdk.network.w(eVar);
            wVar.c = uVar;
            wVar.a = inneractiveAdRequest;
            wVar.d = jSONArrayB;
            wVar.a("time", strA);
            wVar.a((String) null);
            bVar.c = 0L;
            bVar.d = 0L;
            bVar.e = 0L;
        }
        InneractiveAdSpot inneractiveAdSpot2 = this.a;
        if (inneractiveAdSpot2 == null || !(inneractiveAdSpot2 instanceof k0)) {
            return;
        }
        ((k0) inneractiveAdSpot2).a();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void m() {
        x1 x1Var;
        if (this.x) {
            IAlog.a("%sactivity resumed while an overlay is shown - close flow stays paused", IAlog.a(this));
        } else {
            x1 x1Var2 = this.m;
            if (x1Var2 != null) {
                x1Var2.d = false;
                x1Var2.a(SystemClock.uptimeMillis());
            }
            x1 x1Var3 = this.o;
            if (x1Var3 != null) {
                x1Var3.d = false;
                x1Var3.a(SystemClock.uptimeMillis());
            }
        }
        if (this.I == UnitDisplayType.REWARDED && (x1Var = this.H) != null) {
            x1Var.d = false;
            x1Var.a(SystemClock.uptimeMillis());
        }
        com.fyber.inneractive.sdk.util.viewtime.b bVar = this.M;
        if (bVar != null) {
            if (bVar.c == 0) {
                bVar.c = System.currentTimeMillis();
            }
            if (bVar.d > 0) {
                bVar.e += System.currentTimeMillis() - bVar.d;
                bVar.d = 0L;
            }
        }
        this.v.a();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void r() {
        x1 x1Var;
        x1 x1Var2 = this.m;
        if (x1Var2 != null) {
            x1Var2.a();
        }
        x1 x1Var3 = this.o;
        if (x1Var3 != null) {
            x1Var3.a();
        }
        if (this.I == UnitDisplayType.REWARDED && (x1Var = this.H) != null) {
            x1Var.a();
        }
        com.fyber.inneractive.sdk.util.viewtime.b bVar = this.M;
        if (bVar != null) {
            bVar.d = System.currentTimeMillis();
        }
        com.fyber.inneractive.sdk.util.a aVar = this.v;
        if (aVar.b && aVar.e == 0) {
            aVar.e = System.currentTimeMillis();
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final boolean u() {
        boolean z;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = zVar != null ? ((s0) zVar).h : null;
        if (eVar != null && eVar.f()) {
            com.fyber.inneractive.sdk.flow.promo.controller.a aVar = eVar.h;
            if (aVar == null || !((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) aVar).e()) {
                IAlog.f("%s: dismissPromo: unable to hide promo: controller null or not shown", com.fyber.inneractive.sdk.flow.promo.ignite.e.m);
            } else {
                ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) eVar.h).b.z.a();
            }
            return true;
        }
        if (this.k == null) {
            z = true;
        } else if (this.I == UnitDisplayType.REWARDED) {
            if (this.J) {
                Q();
            }
            z = this.J;
        } else {
            z = this.p;
        }
        if (!z) {
            return true;
        }
        com.fyber.inneractive.sdk.interfaces.e eVar2 = this.k;
        if (eVar2 == null) {
            return false;
        }
        eVar2.dismissAd(true);
        return true;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final Context w() {
        IAmraidWebViewController iAmraidWebViewController = this.B;
        return c(iAmraidWebViewController != null ? iAmraidWebViewController.b : null);
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void b(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = zVar != null ? ((s0) zVar).h : null;
        if (eVar == null) {
            IAlog.f("%sUnable to register promo observer - ignite promo manager unavailable", IAlog.a(this));
        } else {
            eVar.d.add(aVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final /* bridge */ /* synthetic */ boolean b(com.fyber.inneractive.sdk.flow.z zVar) {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a() {
        R();
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = zVar != null ? ((s0) zVar).h : null;
        if (eVar == null) {
            IAlog.f("%sUnable to unregister promo observer - ignite promo manager unavailable", IAlog.a(this));
        } else {
            eVar.d.remove(aVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.flow.promo.observer.a
    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        super.a(cVar);
        if (cVar.c == com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE) {
            if (cVar.a) {
                if (!this.x) {
                    this.x = true;
                    IAlog.a("%spausing close flow - overlay shown", IAlog.a(this));
                    x1 x1Var = this.m;
                    if (x1Var != null) {
                        x1Var.a();
                    }
                    x1 x1Var2 = this.o;
                    if (x1Var2 != null) {
                        x1Var2.a();
                    }
                }
            } else {
                O();
            }
            if (this.B == null) {
                IAlog.a("%sUnable to handle promo video event - web view controller is null", IAlog.a(this));
            } else {
                com.fyber.inneractive.sdk.util.r.b.post(new w(this, cVar));
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final long a(long j) {
        if (this.I == UnitDisplayType.REWARDED) {
            return 0L;
        }
        if (this.t) {
            return j;
        }
        long j2 = 13;
        try {
            j2 = Long.parseLong(IAConfigManager.Q.u.b.a("mraid_x_fallback_delay", Long.toString(13L)));
        } catch (Throwable unused) {
        }
        return j2 * 1000;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.external.f fVar) {
        this.L = fVar;
    }

    @Override // com.fyber.inneractive.sdk.rtb.watermark.a
    public final void a(FrameLayout frameLayout) {
        IAmraidWebViewController iAmraidWebViewController = this.B;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.a(frameLayout, com.fyber.inneractive.sdk.measurement.tracker.d.Watermark);
        }
    }
}
