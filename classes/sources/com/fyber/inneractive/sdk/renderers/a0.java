package com.fyber.inneractive.sdk.renderers;

import android.app.Activity;
import android.content.Context;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.activities.InneractiveInternalBrowserActivity;
import com.fyber.inneractive.sdk.activities.InneractiveRichMediaVideoPlayerActivityCore;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.c1;
import com.fyber.inneractive.sdk.config.enums.Orientation;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.q0;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.config.y0;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveContentController;
import com.fyber.inneractive.sdk.external.InneractiveFullScreenAdRewardedListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenAdEventsListener;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenVideoContentController;
import com.fyber.inneractive.sdk.external.InneractiveUnitController;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.flow.k0;
import com.fyber.inneractive.sdk.flow.o0;
import com.fyber.inneractive.sdk.flow.r0;
import com.fyber.inneractive.sdk.flow.u0;
import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.z0;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.h1;
import com.fyber.inneractive.sdk.util.x1;
import java.lang.ref.WeakReference;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a0 extends r0 implements com.fyber.inneractive.sdk.player.controller.g0, com.fyber.inneractive.sdk.rtb.watermark.a {
    public com.fyber.inneractive.sdk.player.ui.m A;
    public com.fyber.inneractive.sdk.player.controller.b B;
    public WeakReference C;
    public com.fyber.inneractive.sdk.external.f G;
    public i0 I;
    public com.fyber.inneractive.sdk.util.viewtime.c O;
    public com.fyber.inneractive.sdk.interfaces.e z;
    public boolean D = false;
    public boolean E = false;
    public boolean F = false;
    public UnitDisplayType H = UnitDisplayType.INTERSTITIAL;
    public boolean J = false;
    public final z K = new z(this);
    public final RelativeLayout.LayoutParams L = new RelativeLayout.LayoutParams(-1, -1);
    public boolean M = false;
    public boolean N = false;

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final boolean B() {
        com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
        return mVar != null && mVar.b();
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final void G() {
        View view = this.j;
        if (view != null) {
            view.setVisibility(8);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final boolean I() {
        return this.M;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final int K() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (rVar = ((v0) zVar).c) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.r) rVar.a(com.fyber.inneractive.sdk.config.global.features.r.class)).a("close_clickable_area_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final int L() {
        com.fyber.inneractive.sdk.config.global.r rVar;
        Integer numA;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (rVar = ((v0) zVar).c) == null || (numA = ((com.fyber.inneractive.sdk.config.global.features.r) rVar.a(com.fyber.inneractive.sdk.config.global.features.r.class)).a("close_visible_size_dp")) == null) {
            return -1;
        }
        return numA.intValue();
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final long M() {
        int iA;
        i0 i0Var;
        boolean zA = z0.a(Q()).a();
        if (InneractiveAdManager.isCurrentUserAChild() && !zA) {
            if (A()) {
                Integer numA = ((com.fyber.inneractive.sdk.config.global.features.c) ((v0) this.b).c.a(com.fyber.inneractive.sdk.config.global.features.c.class)).a("end_card_skip_time_sec");
                int iIntValue = numA != null ? numA.intValue() : 0;
                if (iIntValue < 0 || iIntValue > 5) {
                    iIntValue = 0;
                }
                if (iIntValue > 0) {
                    IAlog.a("%s: overriding endcard dismiss time with child mode with %d", IAlog.a(this), Integer.valueOf(iIntValue));
                    return iIntValue;
                }
            }
            IAlog.a("%s: overriding endcard dismiss time with child mode with %d", IAlog.a(this), 0);
            return 0L;
        }
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.B;
        if (bVar == null && (i0Var = this.I) != null) {
            bVar = i0Var.a;
        }
        com.fyber.inneractive.sdk.flow.endcard.k kVarJ = bVar != null ? ((com.fyber.inneractive.sdk.player.controller.z) bVar).j() : null;
        if (kVarJ != null) {
            com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVarJ.g.get() ? kVarJ.b.a() : kVarJ.a();
            iA = bVarA != null ? bVarA.f : kVarJ.f;
        } else {
            String str = com.fyber.inneractive.sdk.flow.endcard.h.d;
            iA = IAConfigManager.Q.u.b.a("vast_endcard_x_delay", 5, 0);
        }
        long j = iA;
        if (z0.a(Q()).a >= 0 && j < 0) {
            j = 0;
        }
        com.fyber.inneractive.sdk.config.o oVarA = IAConfigManager.Q.u.b.a("endcard");
        if (!zA && !InneractiveAdManager.isCurrentUserAChild()) {
            if (oVarA.a.containsKey("endcard_cr") || oVarA.a.containsKey("endcard_ci")) {
                String str2 = this.H != UnitDisplayType.REWARDED ? "endcard_ci" : "endcard_cr";
                long j2 = oVarA.a.containsKey(str2) ? Long.parseLong((String) oVarA.a.get(str2)) : j;
                if (j2 >= 0 && j2 <= 5) {
                    IAlog.a("%s : overriding endcard dismiss time for type: %s with: %d sec.", IAlog.a(this), this.H, Long.valueOf(j2));
                    this.t = true;
                    j = j2;
                }
            }
        }
        return j * 1000;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final boolean N() {
        com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
        return mVar != null && mVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void P() {
        if (this.E || this.c == null) {
            return;
        }
        this.E = true;
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar != null) {
            if (eVar.wasDismissedByUser() || IAConfigManager.Q.u.b.a("endcard").a()) {
                com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_CLOSE;
                com.fyber.inneractive.sdk.flow.z zVar = this.b;
                if (zVar != null) {
                    v0 v0Var = (v0) zVar;
                    if (v0Var.j != null) {
                        String[] strArr = {xVar.a()};
                        com.fyber.inneractive.sdk.player.t tVar = v0Var.j;
                        if (tVar != null) {
                            tVar.a("EVENT_TRACKING", strArr);
                        }
                    }
                }
                com.fyber.inneractive.sdk.model.vast.x xVar2 = com.fyber.inneractive.sdk.model.vast.x.EVENT_CLOSE_LINEAR;
                com.fyber.inneractive.sdk.flow.z zVar2 = this.b;
                if (zVar2 != null) {
                    v0 v0Var2 = (v0) zVar2;
                    if (v0Var2.j != null) {
                        String[] strArr2 = {xVar2.a()};
                        com.fyber.inneractive.sdk.player.t tVar2 = v0Var2.j;
                        if (tVar2 != null) {
                            tVar2.a("EVENT_TRACKING", strArr2);
                        }
                    }
                }
            } else {
                z0 z0VarA = z0.a(Q());
                if (z0VarA.a >= 0 && z0VarA.b <= -1) {
                }
            }
        }
        ((InneractiveFullscreenAdEventsListener) this.c).onAdDismissed(this.a);
    }

    public final com.fyber.inneractive.sdk.player.n Q() {
        com.fyber.inneractive.sdk.player.t tVar;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (tVar = ((v0) zVar).j) == null) {
            return null;
        }
        com.fyber.inneractive.sdk.player.a aVar = tVar.f;
        if (aVar instanceof com.fyber.inneractive.sdk.player.n) {
            return (com.fyber.inneractive.sdk.player.n) aVar;
        }
        return null;
    }

    public final void R() {
        x0 x0Var;
        q0 q0Var;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (x0Var = ((v0) zVar).d) == null || (q0Var = ((w0) x0Var).c) == null) {
            return;
        }
        UnitDisplayType unitDisplayType = q0Var.b;
        c1 c1Var = IAConfigManager.Q.x;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar = unitDisplayType == UnitDisplayType.REWARDED ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.CLICK;
        com.fyber.inneractive.sdk.cache.session.e eVar = c1Var.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.interfaces.e eVar, Activity activity) throws InneractiveUnitController.AdDisplayError {
        y0 y0Var;
        super.a(eVar, activity);
        this.z = eVar;
        boolean z = false;
        this.D = false;
        this.E = false;
        this.N = false;
        InneractiveUnitController selectedUnitController = this.a.getSelectedUnitController();
        if (selectedUnitController != null) {
            if (selectedUnitController instanceof InneractiveFullscreenUnitController) {
                InneractiveContentController selectedContentController = selectedUnitController.getSelectedContentController();
                if (selectedContentController != null) {
                    if (selectedContentController instanceof InneractiveFullscreenVideoContentController) {
                        this.C = new WeakReference((InneractiveFullscreenVideoContentController) selectedContentController);
                    } else {
                        IAlog.f("%sContent controller expected to be InneractiveFullscreenVideoContentController and is %s", IAlog.a(this), selectedContentController.getClass().getSimpleName());
                    }
                }
            } else {
                IAlog.f("%sWrong type of unit controller found. Expecting InneractiveFullscreenUnitController", IAlog.a(this));
            }
        }
        x0 x0Var = this.a.getAdContent().d;
        if (x0Var != null && (y0Var = ((w0) x0Var).f) != null) {
            this.H = y0Var.j;
        }
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar != null) {
            ((v0) zVar).e();
        }
        com.fyber.inneractive.sdk.flow.z zVar2 = this.b;
        com.fyber.inneractive.sdk.util.viewtime.c cVar = null;
        com.fyber.inneractive.sdk.player.t tVar = zVar2 != null ? ((v0) zVar2).j : null;
        Context context = this.z.getLayout().getContext();
        if (tVar != null) {
            com.fyber.inneractive.sdk.player.a aVar = tVar.f;
            if (aVar == null || ((com.fyber.inneractive.sdk.player.n) aVar).a == null) {
                IAlog.f("%sFull screen video ad renderer is not valid.", IAlog.a(this));
                throw new InneractiveUnitController.AdDisplayError("Full screen video could not be loaded");
            }
            f fVar = new f(tVar);
            this.I = fVar;
            this.A = fVar.a(context, ((v0) this.b).c);
            com.fyber.inneractive.sdk.player.controller.b bVarA = this.I.a(this.a, (v0) this.b);
            this.B = bVarA;
            this.I.b();
            bVarA.b(false);
            com.fyber.inneractive.sdk.player.controller.z zVar3 = (com.fyber.inneractive.sdk.player.controller.z) this.B;
            zVar3.getClass();
            zVar3.g = this;
            ((com.fyber.inneractive.sdk.player.controller.z) this.B).a(this);
            ((com.fyber.inneractive.sdk.player.ui.e) this.A).f();
            this.L.addRule(13);
            this.z.getLayout().addView((View) this.A, this.L);
            this.j = ((View) this.A).findViewById(R.id.ia_click_overlay);
            this.I.a(this.K);
            this.D = true;
            com.fyber.inneractive.sdk.player.n nVarQ = Q();
            if (nVarQ == null || this.B == null) {
                IAlog.b("%s%s is null, cannot create VideoViewTime", IAlog.a(this), nVarQ == null ? "mediaPlayerFlowManager" : "mUIController");
            } else {
                int iC = nVarQ.a.c();
                com.fyber.inneractive.sdk.flow.z zVar4 = this.b;
                com.fyber.inneractive.sdk.util.a aVar2 = this.u;
                int iL = ((com.fyber.inneractive.sdk.player.controller.z) this.B).l() * 1000;
                boolean zA = com.fyber.inneractive.sdk.player.f.a(nVarQ);
                boolean zA2 = z0.a(Q()).a();
                if (InneractiveAdManager.isCurrentUserAChild() || zA2 || this.H != UnitDisplayType.REWARDED) {
                    z = zA;
                } else if (iC > iL) {
                    z = true;
                }
                cVar = new com.fyber.inneractive.sdk.util.viewtime.c(zVar4, aVar2, z);
            }
            this.O = cVar;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x003f, code lost:
    
        if (((r3 == null || (r3 = r3.B) == null || !android.text.TextUtils.equals(r3, "1")) ? false : true) != false) goto L57;
     */
    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(boolean z) throws JSONException {
        com.fyber.inneractive.sdk.model.vast.o oVar;
        ViewGroup viewGroup;
        f(z);
        com.fyber.inneractive.sdk.player.controller.b bVar = this.B;
        com.fyber.inneractive.sdk.flow.endcard.k kVarJ = bVar != null ? ((com.fyber.inneractive.sdk.player.controller.z) bVar).j() : null;
        com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
        if ((mVar == null || (viewGroup = ((com.fyber.inneractive.sdk.player.ui.s) mVar).r) == null || viewGroup.getVisibility() != 0) && !this.J) {
            if (kVarJ != null) {
                com.fyber.inneractive.sdk.response.g gVar = kVarJ.a.d;
            }
            com.fyber.inneractive.sdk.flow.endcard.b bVarB = kVarJ != null ? kVarJ.b() : null;
            boolean z2 = z0.a(Q()).a >= 0;
            if (bVarB == null || (oVar = bVarB.c.e.f) == null || !oVar.d || z2) {
                com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
                if (eVar != null) {
                    eVar.destroy();
                    return;
                }
                return;
            }
            this.M = false;
            this.p = false;
            com.fyber.inneractive.sdk.interfaces.e eVar2 = this.k;
            if (eVar2 != null) {
                eVar2.disableCloseButton();
            }
            com.fyber.inneractive.sdk.util.a aVar = this.v;
            aVar.d = 0L;
            aVar.e = 0L;
            aVar.f = 0L;
            aVar.b = false;
            this.x = false;
            this.y = false;
            Runnable runnable = this.l;
            if (runnable != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable);
                this.l = null;
            }
            Runnable runnable2 = this.n;
            if (runnable2 != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(runnable2);
                this.n = null;
            }
            J();
            this.I.a.a(bVarB);
            com.fyber.inneractive.sdk.interfaces.e eVar3 = this.z;
            if (eVar3 != null) {
                eVar3.secondEndCardWasDisplayed();
                return;
            }
            return;
        }
        com.fyber.inneractive.sdk.interfaces.e eVar4 = this.z;
        if (eVar4 != null) {
            eVar4.destroy();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void c() {
        if (!this.F) {
            this.u.a(true);
        }
        this.F = true;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar != null) {
            eVar.destroy();
        }
        if (this.D) {
            P();
        }
        com.fyber.inneractive.sdk.player.controller.b bVar = this.B;
        if (bVar != null) {
            ((com.fyber.inneractive.sdk.player.controller.z) bVar).b(this);
            this.B.destroy();
            this.B = null;
        }
        com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
        if (mVar != null) {
            mVar.destroy();
            this.A = null;
        }
        this.z = null;
        this.C = null;
        this.O = null;
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void e() {
        R();
    }

    public final void f(boolean z) throws JSONException {
        if (N() && this.M) {
            return;
        }
        if (z) {
            com.fyber.inneractive.sdk.player.controller.b bVar = this.B;
            com.fyber.inneractive.sdk.flow.endcard.k kVarJ = bVar != null ? ((com.fyber.inneractive.sdk.player.controller.z) bVar).j() : null;
            com.fyber.inneractive.sdk.flow.endcard.o oVar = kVarJ != null ? (com.fyber.inneractive.sdk.flow.endcard.o) kVarJ.b.a(com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card) : null;
            this.v.a(oVar != null ? oVar.g().toString() : null);
            return;
        }
        com.fyber.inneractive.sdk.util.a aVar = this.v;
        aVar.d = 0L;
        aVar.e = 0L;
        aVar.f = 0L;
        aVar.b = false;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void g() {
        com.fyber.inneractive.sdk.util.viewtime.c cVar = this.O;
        if (cVar != null) {
            com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
            cVar.d = mVar != null && mVar.a();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void h() {
        if (this.d.compareAndSet(true, false)) {
            InneractiveInternalBrowserActivity.setInternalBrowserListener(null);
            if (this.c != null) {
                IAlog.a("%sCalling external interface onAdWillCloseInternalBrowser", IAlog.a(this));
                this.c.onAdWillCloseInternalBrowser(this.a);
            }
        }
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar != null) {
            eVar.dismissAd(false);
        }
        a(new WebViewRendererProcessHasGoneError());
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void i() {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar != null) {
            eVar.dismissAd(true);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void j() {
        c1 c1Var = IAConfigManager.Q.x;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar = this.H == UnitDisplayType.INTERSTITIAL ? com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.IMPRESSION;
        com.fyber.inneractive.sdk.cache.session.e eVar = c1Var.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar));
        }
        E();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void k() {
        P();
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot == null || !(inneractiveAdSpot instanceof k0)) {
            return;
        }
        ((k0) inneractiveAdSpot).a();
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void m() {
        if (this.x) {
            IAlog.a("%sactivity resumed while an overlay is shown - close flow stays paused", IAlog.a(this));
        } else {
            x1 x1Var = this.m;
            if (x1Var != null) {
                x1Var.d = false;
                x1Var.a(SystemClock.uptimeMillis());
            }
            x1 x1Var2 = this.o;
            if (x1Var2 != null) {
                x1Var2.d = false;
                x1Var2.a(SystemClock.uptimeMillis());
            }
        }
        this.v.a();
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void onPlayerError() {
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.v.a(this.C);
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar != null) {
            eVar.dismissAd(false);
        }
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onPlayerError();
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void onProgress(int i, int i2) {
        com.fyber.inneractive.sdk.util.viewtime.c cVar = this.O;
        if (cVar != null && i2 > -1) {
            cVar.a = i2;
        }
        this.u.a();
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.v.a(this.C);
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onProgress(i, i2);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void r() {
        x1 x1Var = this.m;
        if (x1Var != null) {
            x1Var.a();
        }
        x1 x1Var2 = this.o;
        if (x1Var2 != null) {
            x1Var2.a();
        }
        com.fyber.inneractive.sdk.util.a aVar = this.u;
        if (aVar.b && aVar.e == 0) {
            aVar.e = System.currentTimeMillis();
        }
        com.fyber.inneractive.sdk.util.a aVar2 = this.v;
        if (aVar2.b && aVar2.e == 0) {
            aVar2.e = System.currentTimeMillis();
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final boolean u() {
        com.fyber.inneractive.sdk.player.t tVar;
        com.fyber.inneractive.sdk.player.controller.b bVar;
        com.fyber.inneractive.sdk.interfaces.e eVar;
        com.fyber.inneractive.sdk.player.ui.m mVar;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || (tVar = ((v0) zVar).j) == null || (bVar = this.B) == null || (eVar = this.z) == null || (mVar = this.A) == null) {
            return false;
        }
        com.fyber.inneractive.sdk.player.n nVar = (com.fyber.inneractive.sdk.player.n) tVar.f;
        v0 v0Var = nVar.b;
        com.fyber.inneractive.sdk.flow.promo.ignite.e eVar2 = v0Var != null ? v0Var.h : null;
        if (eVar2 != null && eVar2.f()) {
            com.fyber.inneractive.sdk.flow.promo.controller.a aVar = eVar2.h;
            if (aVar == null || !((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) aVar).e()) {
                IAlog.f("%s: dismissPromo: unable to hide promo: controller null or not shown", com.fyber.inneractive.sdk.flow.promo.ignite.e.m);
                return true;
            }
            ((com.fyber.inneractive.sdk.flow.promo.ignite.controller.b) eVar2.h).b.z.a();
            return true;
        }
        com.fyber.inneractive.sdk.flow.promo.store.b bVar2 = nVar.w;
        if (bVar2 != null && bVar2.f()) {
            com.fyber.inneractive.sdk.flow.promo.store.b bVar3 = nVar.w;
            com.fyber.inneractive.sdk.flow.promo.controller.a aVar2 = bVar3.h;
            if (aVar2 == null || !((com.fyber.inneractive.sdk.flow.promo.store.controller.b) aVar2).e()) {
                IAlog.f("%s: dismissPromo: unable to hide promo: controller null or not shown", com.fyber.inneractive.sdk.flow.promo.store.b.m);
                return true;
            }
            ((com.fyber.inneractive.sdk.flow.promo.store.controller.b) bVar3.h).f();
            return true;
        }
        if (mVar.c()) {
            if (this.p) {
                eVar.dismissAd(true);
                return true;
            }
        } else if (bVar.b()) {
            com.fyber.inneractive.sdk.player.controller.z zVar2 = (com.fyber.inneractive.sdk.player.controller.z) bVar;
            if (zVar2.C()) {
                zVar2.f(true);
                return true;
            }
            zVar2.d(true);
        }
        return true;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final void v() {
        View view = this.j;
        if (view != null) {
            view.setVisibility(0);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void f() throws JSONException {
        this.M = true;
        o0 o0Var = this.w;
        if (o0Var != null) {
            o0Var.cancel();
            this.w = null;
        }
        if (!this.s) {
            this.s = true;
            com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
            if (eVar != null) {
                d(eVar.isCloseButtonDisplay());
            }
        }
        com.fyber.inneractive.sdk.interfaces.e eVar2 = this.z;
        if (eVar2 == null || !eVar2.isCloseButtonDisplay()) {
            return;
        }
        e(true ^ this.t);
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final boolean b(com.fyber.inneractive.sdk.flow.z zVar) {
        com.fyber.inneractive.sdk.config.p pVar;
        Boolean boolC;
        com.fyber.inneractive.sdk.config.global.r rVar;
        i0 i0Var;
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        com.fyber.inneractive.sdk.config.r rVar2 = iAConfigManager.u.b;
        rVar2.getClass();
        String str = iAConfigManager.d;
        if (rVar2.b.containsKey(str)) {
            pVar = (com.fyber.inneractive.sdk.config.p) rVar2.b.get(str);
        } else {
            pVar = new com.fyber.inneractive.sdk.config.p();
        }
        if (!pVar.a.containsKey("endcard")) {
            com.fyber.inneractive.sdk.ui.controller.b bVar = this.B;
            if (bVar == null && (i0Var = this.I) != null) {
                bVar = i0Var.a;
            }
            com.fyber.inneractive.sdk.config.global.features.u uVar = null;
            com.fyber.inneractive.sdk.flow.endcard.k kVarJ = bVar != null ? ((com.fyber.inneractive.sdk.player.controller.z) bVar).j() : null;
            com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVarJ != null ? kVarJ.b.a() : null;
            if (bVarA != null && bVarA.i() == com.fyber.inneractive.sdk.model.vast.i.Static) {
                com.fyber.inneractive.sdk.flow.z zVar2 = this.b;
                if (zVar2 != null && (rVar = ((v0) zVar2).c) != null) {
                    uVar = (com.fyber.inneractive.sdk.config.global.features.u) rVar.a(com.fyber.inneractive.sdk.config.global.features.u.class);
                }
                UnitDisplayType unitDisplayType = this.H;
                uVar.getClass();
                int i = com.fyber.inneractive.sdk.config.global.features.s.a[unitDisplayType.ordinal()];
                if (i != 1) {
                    if (i == 2 && (boolC = uVar.c("countdown_iv")) != null) {
                        return boolC.booleanValue();
                    }
                    return false;
                }
                Boolean boolC2 = uVar.c("countdown_rv");
                if (boolC2 != null) {
                    return boolC2.booleanValue();
                }
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void b(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        com.fyber.inneractive.sdk.player.controller.b bVar = this.B;
        if (bVar == null) {
            IAlog.f("Unable to register store promo observer - ui controller unavailable", new Object[0]);
        } else {
            ((com.fyber.inneractive.sdk.player.controller.z) bVar).a(aVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.external.f fVar) {
        this.G = fVar;
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final com.fyber.inneractive.sdk.util.e0 a(h1 h1Var, com.fyber.inneractive.sdk.util.g gVar) {
        Context context;
        com.fyber.inneractive.sdk.response.e eVar;
        com.fyber.inneractive.sdk.model.vast.b bVar;
        R();
        if (this.A.getContext() == null) {
            context = com.fyber.inneractive.sdk.util.o.a;
        } else {
            context = this.A.getContext();
        }
        Context context2 = context;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        return a(context2, (zVar == null || (eVar = ((v0) zVar).b) == null || (bVar = ((com.fyber.inneractive.sdk.response.g) eVar).N) == null) ? null : bVar.b, h1Var, gVar, false, null);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(boolean z, Orientation orientation) {
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar != null) {
            eVar.setActivityOrientation(z, orientation);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(String str, String str2) throws JSONException {
        IAlog.a(IAlog.a(this) + "full screen video ad renderer callback: onSuspiciousNoUserWebActionDetected", new Object[0]);
        com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
        if (eVar == null || eVar.getLayout() == null || this.z.getLayout().getContext() == null) {
            return;
        }
        if (!this.N) {
            com.fyber.inneractive.sdk.network.b0.a(this.z.getLayout().getContext(), str, str2, this.b);
            this.N = true;
            IAlog.a(IAlog.a(this) + "reporting auto redirect", new Object[0]);
            return;
        }
        IAlog.a(IAlog.a(this) + "redirect already reported for this ad", new Object[0]);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final com.fyber.inneractive.sdk.util.e0 a(String str, h1 h1Var, boolean z) {
        i0 i0Var;
        if (this.H == UnitDisplayType.INTERSTITIAL) {
            this.J = true;
        }
        com.fyber.inneractive.sdk.ui.controller.b bVar = this.B;
        if (bVar == null && (i0Var = this.I) != null) {
            bVar = i0Var.a;
        }
        com.fyber.inneractive.sdk.flow.endcard.k kVarJ = bVar != null ? ((com.fyber.inneractive.sdk.player.controller.z) bVar).j() : null;
        com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVarJ != null ? kVarJ.b.a() : null;
        if (bVarA != null) {
            R();
            com.fyber.inneractive.sdk.util.e0 e0VarA = a(bVarA.c.a, str, h1Var, bVarA.g(), false, null);
            if (e0VarA.a != com.fyber.inneractive.sdk.util.h0.FAILED) {
                v0 v0Var = bVarA.c.b;
                String[] strArr = {com.fyber.inneractive.sdk.model.vast.x.EVENT_CLICK.toString()};
                com.fyber.inneractive.sdk.player.t tVar = v0Var.j;
                if (tVar != null) {
                    tVar.a("EVENT_TRACKING", strArr);
                }
            }
            return e0VarA;
        }
        return new com.fyber.inneractive.sdk.util.e0(com.fyber.inneractive.sdk.util.h0.FAILED, new Exception("No Companion clicked"));
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(int i, boolean z) {
        com.fyber.inneractive.sdk.util.viewtime.c cVar = this.O;
        if (cVar != null && i > -1) {
            cVar.a = i;
        }
        if (cVar != null) {
            cVar.a(z);
            this.O = null;
        }
        InneractiveFullscreenVideoContentController inneractiveFullscreenVideoContentController = (InneractiveFullscreenVideoContentController) com.fyber.inneractive.sdk.util.v.a(this.C);
        if (inneractiveFullscreenVideoContentController != null) {
            inneractiveFullscreenVideoContentController.onCompleted();
        }
        c1 c1Var = IAConfigManager.Q.x;
        UnitDisplayType unitDisplayType = this.H;
        UnitDisplayType unitDisplayType2 = UnitDisplayType.REWARDED;
        com.fyber.inneractive.sdk.cache.session.enums.c cVar2 = unitDisplayType == unitDisplayType2 ? com.fyber.inneractive.sdk.cache.session.enums.c.REWARDED_VIDEO : com.fyber.inneractive.sdk.cache.session.enums.c.INTERSTITIAL_VIDEO;
        com.fyber.inneractive.sdk.cache.session.enums.a aVar = com.fyber.inneractive.sdk.cache.session.enums.a.COMPLETION;
        com.fyber.inneractive.sdk.cache.session.e eVar = c1Var.a;
        if (eVar != null) {
            com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.cache.session.d(eVar, aVar, cVar2));
        }
        if (this.H == unitDisplayType2) {
            com.fyber.inneractive.sdk.external.f fVar = this.G;
            if (fVar != null) {
                k0 k0Var = (k0) com.fyber.inneractive.sdk.util.v.a(((u0) fVar.a).mAdSpot);
                InneractiveFullScreenAdRewardedListener inneractiveFullScreenAdRewardedListener = fVar.a.b;
                if (inneractiveFullScreenAdRewardedListener != null && k0Var != null) {
                    inneractiveFullScreenAdRewardedListener.onAdRewarded(k0Var);
                }
            }
            H();
        }
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        if (zVar == null || ((v0) zVar).j == null) {
            return;
        }
        J();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0077  */
    @Override // com.fyber.inneractive.sdk.player.controller.g0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(boolean z) throws JSONException {
        com.fyber.inneractive.sdk.player.t tVar;
        com.fyber.inneractive.sdk.util.viewtime.c cVar;
        if (z) {
            com.fyber.inneractive.sdk.model.vast.x xVar = com.fyber.inneractive.sdk.model.vast.x.EVENT_SKIP;
            com.fyber.inneractive.sdk.flow.z zVar = this.b;
            if (zVar != null) {
                v0 v0Var = (v0) zVar;
                if (v0Var.j != null) {
                    String[] strArr = {xVar.a()};
                    com.fyber.inneractive.sdk.player.t tVar2 = v0Var.j;
                    if (tVar2 != null) {
                        tVar2.a("EVENT_TRACKING", strArr);
                    }
                }
            }
        }
        com.fyber.inneractive.sdk.flow.z zVar2 = this.b;
        if (zVar2 == null || (tVar = ((v0) zVar2).j) == null) {
            return;
        }
        tVar.a("TRACKING_COMPLETED", new String[0]);
        J();
        String[] strArr2 = new String[0];
        com.fyber.inneractive.sdk.player.t tVar3 = ((v0) this.b).j;
        if (tVar3 != null) {
            tVar3.a("TRACKING_COMPLETED", strArr2);
        }
        z0 z0VarA = z0.a(Q());
        if (z) {
            if (z0VarA.a >= 0 && z0VarA.b <= -1) {
                com.fyber.inneractive.sdk.interfaces.e eVar = this.z;
                if (eVar != null) {
                    eVar.destroy();
                }
            }
            cVar = this.O;
            if (cVar != null) {
                cVar.a(z);
                this.O = null;
            }
            f(z);
        }
        z0VarA.getClass();
        if (IAConfigManager.Q.u.b.a("endcard").a() && z) {
        }
        cVar = this.O;
        if (cVar != null) {
        }
        f(z);
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(View view, String str) {
        if (view != null) {
            InneractiveRichMediaVideoPlayerActivityCore.startRichMediaIntent(c(view), str);
            c(view);
            c(false);
        }
    }

    @Override // com.fyber.inneractive.sdk.player.controller.g0
    public final void a(View view) {
        c(view);
        c(false);
    }

    @Override // com.fyber.inneractive.sdk.flow.r0
    public final long a(long j) {
        if (this.t) {
            return j;
        }
        long j2 = 12;
        try {
            j2 = Long.parseLong(IAConfigManager.Q.u.b.a("vast_endcard_x_fallback_delay", Long.toString(12L)));
        } catch (Throwable unused) {
        }
        return j2 * 1000;
    }

    @Override // com.fyber.inneractive.sdk.flow.r0, com.fyber.inneractive.sdk.interfaces.f
    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.a aVar) {
        com.fyber.inneractive.sdk.player.controller.b bVar = this.B;
        if (bVar == null) {
            IAlog.f("Unable to unregister store promo observer - ui controller unavailable", new Object[0]);
        } else {
            ((com.fyber.inneractive.sdk.player.controller.z) bVar).b(aVar);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.flow.promo.observer.a
    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        super.a(cVar);
        if (this.H == UnitDisplayType.INTERSTITIAL) {
            IAlog.a("InneractiveFullscreenVideoAdRenderer: update: %s isShown: %s isClicked: %s", cVar.c, Boolean.valueOf(cVar.a), Boolean.valueOf(cVar.b));
            if (!this.J) {
                this.J = cVar.b;
            }
        }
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
            com.fyber.inneractive.sdk.player.n nVarQ = Q();
            com.fyber.inneractive.sdk.player.controller.q qVar = nVarQ != null ? nVarQ.a : null;
            if (qVar == null) {
                IAlog.a("%s : Unable to handle promo event - player is null", IAlog.a(this));
                return;
            }
            if (cVar.a) {
                qVar.i();
                return;
            }
            if (qVar.h() || N()) {
                return;
            }
            com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
            if (mVar == null || !((com.fyber.inneractive.sdk.player.ui.e) mVar).h) {
                com.fyber.inneractive.sdk.player.enums.b bVar = qVar.e;
                if (bVar != com.fyber.inneractive.sdk.player.enums.b.Completed && bVar != com.fyber.inneractive.sdk.player.enums.b.Prepared) {
                    qVar.j();
                } else {
                    qVar.a(1, true);
                }
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.rtb.watermark.a
    public final void a(FrameLayout frameLayout) {
        com.fyber.inneractive.sdk.player.ui.m mVar = this.A;
        if (mVar != null) {
            ((com.fyber.inneractive.sdk.player.ui.e) mVar).setWatermarkView(frameLayout);
        }
    }
}
