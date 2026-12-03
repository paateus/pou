package com.fyber.inneractive.sdk.renderers;

import android.content.Context;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.config.q0;
import com.fyber.inneractive.sdk.config.w0;
import com.fyber.inneractive.sdk.config.x0;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveAdSpot;
import com.fyber.inneractive.sdk.external.InneractiveAdViewUnitController;
import com.fyber.inneractive.sdk.external.InneractiveFullscreenUnitController;
import com.fyber.inneractive.sdk.flow.j0;
import com.fyber.inneractive.sdk.flow.s0;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.ui.IFyberAdIdentifier;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.i1;
import com.fyber.inneractive.sdk.util.m0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p extends com.fyber.inneractive.sdk.flow.d0 implements com.fyber.inneractive.sdk.interfaces.d, com.fyber.inneractive.sdk.util.a0 {
    public m A;
    public ImageView B;
    public InneractiveAdViewUnitController l;
    public IAmraidWebViewController m;
    public j n;
    public ViewGroup p;
    public n q;
    public k s;
    public d y;
    public l z;
    public long k = 0;
    public boolean o = false;
    public long r = 0;
    public int t = 0;
    public long u = 0;
    public boolean v = false;
    public boolean w = true;
    public boolean x = false;
    public final com.fyber.inneractive.sdk.flow.c C = new com.fyber.inneractive.sdk.flow.c(new g(this));

    public final void I() {
        if (this.s != null) {
            IAlog.a("%scancelling refreen runnable", IAlog.a(this));
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(this.s);
            this.s = null;
        }
    }

    public final void J() {
        d dVar = this.y;
        if (dVar != null) {
            dVar.g = false;
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar.j);
        }
        if (this.m != null) {
            I();
            com.fyber.inneractive.sdk.flow.c cVar = this.C;
            cVar.a.clear();
            cVar.c = false;
            com.fyber.inneractive.sdk.flow.z zVar = this.b;
            if (zVar != null) {
                com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = ((s0) zVar).h;
                if (eVar != null) {
                    eVar.d.remove(this);
                }
                ((s0) this.b).destroy();
            }
            this.m = null;
            this.b = null;
            ViewGroup viewGroup = this.p;
            if (viewGroup != null) {
                viewGroup.removeView(this.q);
            }
            n nVar = this.q;
            if (nVar != null) {
                nVar.removeAllViews();
                this.q = null;
            }
        }
        this.v = false;
    }

    public final int K() {
        q0 q0Var;
        int iIntValue;
        int i = this.t;
        if (i == -1) {
            IAlog.a("%sreturning disable value for banner refresh", IAlog.a(this));
            return 0;
        }
        if (i <= 0) {
            x0 x0Var = this.a.getAdContent().d;
            if (x0Var != null && (q0Var = ((w0) x0Var).c) != null) {
                Integer num = q0Var.a;
                IAlog.a("%sreturning refreshConfig = %d", IAlog.a(this), num);
                if (num != null) {
                    iIntValue = num.intValue();
                }
            }
            IAlog.a("%sgetRefreshInterval: returning 0. Refresh is disabled", IAlog.a(this));
            return 0;
        }
        IAlog.a("%sreturning overriden refresh interval = %d", IAlog.a(this), Integer.valueOf(this.t));
        iIntValue = this.t;
        return iIntValue * 1000;
    }

    public final boolean L() {
        x0 x0Var;
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        return (zVar == null || (x0Var = ((s0) zVar).d) == null || ((w0) x0Var).c == null || ((w0) x0Var).c.b == null || !((w0) x0Var).c.b.isFullscreenUnit()) ? false : true;
    }

    public final void M() {
        InneractiveAdViewUnitController inneractiveAdViewUnitController;
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController == null || iAmraidWebViewController.b == null) {
            return;
        }
        IAlog.a("%srefreshing ad", IAlog.a(this));
        if ((!this.m.p() || this.m.N == com.fyber.inneractive.sdk.mraid.f0.RESIZED) && (inneractiveAdViewUnitController = this.l) != null) {
            this.r = 0L;
            inneractiveAdViewUnitController.refreshAd();
        }
    }

    public final void N() {
        com.fyber.inneractive.sdk.web.m mVar;
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController == null || (mVar = iAmraidWebViewController.b) == null || !mVar.getIsVisible() || this.r == 0 || this.m.p() || this.m.N == com.fyber.inneractive.sdk.mraid.f0.RESIZED) {
            return;
        }
        if (!this.w) {
            if (this.k < System.currentTimeMillis() - this.r) {
                this.u = 1L;
            } else {
                this.u = this.k - (System.currentTimeMillis() - this.r);
            }
        }
        IAlog.a("%sresuming refresh runnable mRefreshTimeStamp %d", IAlog.a(this), Long.valueOf(this.u));
        a(false, this.u);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void a(ViewGroup viewGroup) {
        com.fyber.inneractive.sdk.rtb.watermark.b bVar;
        int i;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        n nVar;
        InneractiveAdSpot inneractiveAdSpot = this.a;
        if (inneractiveAdSpot == null) {
            IAlog.f("%sYou must set the spot to render before calling renderAd", IAlog.a(this));
            return;
        }
        this.o = false;
        this.e = false;
        if (viewGroup != null) {
            this.p = viewGroup;
            this.l = (InneractiveAdViewUnitController) inneractiveAdSpot.getSelectedUnitController();
        } else if (!this.x) {
            J();
            boolean z = this.a.getAdContent() instanceof s0;
            InneractiveAdSpot inneractiveAdSpot2 = this.a;
            if (!z) {
                IAlog.f("InneractiveAdViewMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", inneractiveAdSpot2.getAdContent());
                return;
            }
            this.b = (s0) inneractiveAdSpot2.getAdContent();
        }
        com.fyber.inneractive.sdk.flow.z zVar = this.b;
        IAmraidWebViewController iAmraidWebViewController = zVar != null ? ((s0) zVar).j : null;
        this.m = iAmraidWebViewController;
        if (iAmraidWebViewController != null) {
            if (this.n == null) {
                this.n = new j(this);
            }
            iAmraidWebViewController.setListener(this.n);
            com.fyber.inneractive.sdk.flow.promo.ignite.e eVar = ((s0) this.b).h;
            if (eVar != null) {
                eVar.d.add(this);
            }
            InneractiveAdRequest inneractiveAdRequest = ((s0) this.b).a;
            int i2 = -1;
            if (L()) {
                n nVar2 = new n(this.p.getContext(), 1.5f);
                this.q = nVar2;
                IAmraidWebViewController iAmraidWebViewController2 = this.m;
                ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -1);
                com.fyber.inneractive.sdk.web.m mVar = iAmraidWebViewController2.b;
                if (mVar != null) {
                    nVar2.addView(mVar, layoutParams);
                    m0.a.a(nVar2.getContext(), iAmraidWebViewController2.b, iAmraidWebViewController2);
                    com.fyber.inneractive.sdk.web.m mVar2 = iAmraidWebViewController2.b;
                    if (mVar2 != null) {
                        mVar2.setTapListener(iAmraidWebViewController2);
                    }
                }
                this.p.addView(this.q, new ViewGroup.LayoutParams(-2, -2));
            } else {
                this.q = new n(this.p.getContext(), 0.0f);
                s0 s0Var = (s0) this.b;
                com.fyber.inneractive.sdk.response.f fVar = (com.fyber.inneractive.sdk.response.f) s0Var.b;
                i1 i1VarA = a(fVar.e, fVar.f, s0Var.d);
                this.m.setAdDefaultSize(i1VarA.a, i1VarA.b);
                IAmraidWebViewController iAmraidWebViewController3 = this.m;
                View view = iAmraidWebViewController3.b;
                if (view != null || com.fyber.inneractive.sdk.util.o.a == null) {
                    ViewParent parent = view != null ? view.getParent() : null;
                    if (parent instanceof ViewGroup) {
                        ((ViewGroup) parent).removeView(view);
                    }
                    RelativeLayout.LayoutParams layoutParamsA = com.fyber.inneractive.sdk.util.v.a(i1VarA.a, i1VarA.b, 13);
                    IAmraidWebViewController iAmraidWebViewController4 = this.m;
                    n nVar3 = this.q;
                    com.fyber.inneractive.sdk.web.m mVar3 = iAmraidWebViewController4.b;
                    if (mVar3 != null) {
                        nVar3.addView(mVar3, layoutParamsA);
                        m0.a.a(nVar3.getContext(), iAmraidWebViewController4.b, iAmraidWebViewController4);
                        com.fyber.inneractive.sdk.web.m mVar4 = iAmraidWebViewController4.b;
                        if (mVar4 != null) {
                            mVar4.setTapListener(iAmraidWebViewController4);
                        }
                    }
                    this.p.addView(this.q);
                    n nVar4 = this.q;
                    ViewGroup.LayoutParams layoutParams2 = nVar4.getLayoutParams();
                    layoutParams2.width = -2;
                    layoutParams2.height = -2;
                    nVar4.setLayoutParams(layoutParams2);
                    InneractiveAdSpot inneractiveAdSpot3 = this.a;
                    if (inneractiveAdSpot3 != null && inneractiveAdSpot3.getAdContent() != null && (viewGroup2 = this.p) != null) {
                        Context context = viewGroup2.getContext();
                        com.fyber.inneractive.sdk.flow.i iVar = new com.fyber.inneractive.sdk.flow.i(context, false, this.a.getAdContent().a, this.a.getAdContent().b, this.a.getAdContent().c);
                        ViewGroup viewGroup4 = (ViewGroup) LayoutInflater.from(context).inflate(R.layout.ia_layout_fyber_ad_identifier_relative, this.p, false);
                        IFyberAdIdentifier.Corner corner = IFyberAdIdentifier.Corner.BOTTOM_LEFT;
                        IFyberAdIdentifier iFyberAdIdentifier = iVar.d;
                        iFyberAdIdentifier.k = corner;
                        iFyberAdIdentifier.a(viewGroup4);
                        viewGroup4.setVisibility(0);
                        IAmraidWebViewController iAmraidWebViewController5 = this.m;
                        if (iAmraidWebViewController5 == null) {
                            viewGroup3 = null;
                        } else {
                            viewGroup3 = iAmraidWebViewController5.b;
                            if (viewGroup3 != null && viewGroup3.getParent() != null) {
                                viewGroup3 = (ViewGroup) viewGroup3.getParent();
                            }
                        }
                        if (viewGroup3 != null && x() != null) {
                            ViewGroup.LayoutParams layoutParams3 = x().getLayoutParams();
                            IAmraidWebViewController iAmraidWebViewController6 = this.m;
                            viewGroup3.addView(viewGroup4, layoutParams3);
                            iAmraidWebViewController6.a(viewGroup4, com.fyber.inneractive.sdk.measurement.tracker.d.IdentifierView);
                        }
                    }
                    InneractiveAdSpot inneractiveAdSpot4 = this.a;
                    if (inneractiveAdSpot4 != null && (inneractiveAdSpot4 instanceof j0) && this.m != null && this.q != null && view != null && (bVar = ((j0) inneractiveAdSpot4).m) != null) {
                        ImageView imageView = bVar.a;
                        this.B = imageView;
                        if (imageView != null) {
                            if (L()) {
                                i = -1;
                            } else {
                                i2 = i1VarA.a;
                                i = i1VarA.b;
                            }
                            if (this.z == null) {
                                l lVar = new l(this);
                                this.z = lVar;
                                view.addOnLayoutChangeListener(lVar);
                            }
                            if (this.A == null) {
                                m mVar5 = new m(this);
                                this.A = mVar5;
                                view.addOnAttachStateChangeListener(mVar5);
                            }
                            this.B.setLayoutParams(com.fyber.inneractive.sdk.util.v.a(i2, i, 13));
                            this.q.addView(this.B);
                            IAmraidWebViewController iAmraidWebViewController7 = this.m;
                            i1 i1Var = new i1(i2, i);
                            iAmraidWebViewController7.o0 = bVar;
                            iAmraidWebViewController7.p0 = i1Var;
                            ImageView imageView2 = bVar.a;
                            if (imageView2 != null) {
                                iAmraidWebViewController7.a(imageView2, com.fyber.inneractive.sdk.measurement.tracker.d.Watermark);
                            }
                        }
                    }
                } else if (this.x) {
                    FrameLayout frameLayout = new FrameLayout(this.p.getContext());
                    frameLayout.setBackgroundResource(R.color.ia_blank_background);
                    this.p.removeAllViews();
                    this.p.addView(frameLayout, new FrameLayout.LayoutParams(i1VarA.a, i1VarA.b, 17));
                } else {
                    this.x = true;
                    iAmraidWebViewController3.b = iAmraidWebViewController3.a(((s0) this.b).c);
                    try {
                        iAmraidWebViewController3.h();
                        iAmraidWebViewController3.b.loadDataWithBaseURL(iAmraidWebViewController3.p, iAmraidWebViewController3.q, "text/html", "utf-8", null);
                    } catch (Throwable unused) {
                        FrameLayout frameLayout2 = new FrameLayout(this.p.getContext());
                        frameLayout2.setBackgroundResource(R.color.ia_blank_background);
                        this.p.removeAllViews();
                        this.p.addView(frameLayout2, new FrameLayout.LayoutParams(i1VarA.a, i1VarA.b, 17));
                    }
                }
            }
            com.fyber.inneractive.sdk.flow.z zVar2 = this.b;
            com.fyber.inneractive.sdk.response.f fVar2 = zVar2 != null ? (com.fyber.inneractive.sdk.response.f) ((s0) zVar2).b : null;
            if (fVar2 != null && (nVar = this.q) != null) {
                d dVar = new d(fVar2, nVar, new i(this));
                this.y = dVar;
                dVar.h = false;
                dVar.d = 1;
                dVar.e = 0.0f;
                int i3 = fVar2.s;
                if (i3 >= 1) {
                    dVar.d = Math.min(i3, 100);
                }
                float f = fVar2.t;
                if (f >= -1.0f) {
                    dVar.e = f;
                }
                if (dVar.e >= 0.0f) {
                    IAlog.a("IAVisibilityTracker: startTrackingVisibility", new Object[0]);
                    dVar.c = 0.0f;
                    dVar.f = System.currentTimeMillis();
                    dVar.g = true;
                    dVar.a();
                }
            }
        } else {
            IAlog.f("InneractiveAdViewMraidAdRenderer.renderAd: Spot ad content is not the right content :( %s", zVar);
        }
        com.fyber.inneractive.sdk.util.b0 b0Var = com.fyber.inneractive.sdk.util.z.a;
        if (b0Var.a.contains(this)) {
            return;
        }
        b0Var.a.add(this);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final boolean b(View view) {
        return view != null && view.equals(this.p);
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final boolean canRefreshAd() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null && (iAmraidWebViewController.p() || this.m.N == com.fyber.inneractive.sdk.mraid.f0.RESIZED)) {
            return false;
        }
        com.fyber.inneractive.sdk.flow.c cVar = this.C;
        return !cVar.a.contains(com.fyber.inneractive.sdk.flow.b.PROMO);
    }

    public final void d(boolean z) {
        if (this.s != null) {
            this.w = z;
            I();
            this.u = this.k - (System.currentTimeMillis() - this.r);
            IAlog.a("%sPause refresh time : time remaning:%d ,refreshInterval: %d", IAlog.a(this), Long.valueOf(this.u), Long.valueOf(this.k));
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.external.InneractiveAdRenderer
    public final void destroy() {
        com.fyber.inneractive.sdk.web.m mVar;
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null && (mVar = iAmraidWebViewController.b) != null) {
            l lVar = this.z;
            if (lVar != null) {
                mVar.removeOnLayoutChangeListener(lVar);
            }
            m mVar2 = this.A;
            if (mVar2 != null) {
                mVar.removeOnAttachStateChangeListener(mVar2);
            }
        }
        this.B = null;
        I();
        J();
        this.n = null;
        com.fyber.inneractive.sdk.util.z.a.a.remove(this);
        k kVar = this.s;
        if (kVar != null) {
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(kVar);
        }
        super.destroy();
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final void e(View view) {
        com.fyber.inneractive.sdk.measurement.tracker.e eVar;
        IAmraidWebViewController iAmraidWebViewController = this.m;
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

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int n() {
        return this.m.e0;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void p() {
        com.fyber.inneractive.sdk.web.m mVar;
        IAlog.a("%sgot onAdRefreshFailed", IAlog.a(this));
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController == null || (mVar = iAmraidWebViewController.b) == null) {
            return;
        }
        if (!mVar.getIsVisible() || com.fyber.inneractive.sdk.util.z.a.b || this.m.p() || this.m.N == com.fyber.inneractive.sdk.mraid.f0.RESIZED) {
            IAlog.a("%sview is not visible or screen is locked or webView is Expanded or web is Resised. Waiting for visibility change", IAlog.a(this));
            this.u = 1L;
            return;
        }
        IAlog.a("%sview is visible and screen is unlocked: refreshing ad and webView is not expanded", IAlog.a(this));
        long jK = K();
        this.k = jK;
        if (jK != 0) {
            a(false, 10000L);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void s() {
        d dVar = this.y;
        if (dVar != null) {
            dVar.g = false;
            com.fyber.inneractive.sdk.util.r.b.removeCallbacks(dVar.j);
        }
        n nVar = this.q;
        if (nVar != null) {
            nVar.removeAllViews();
            this.q = null;
        }
        ViewGroup viewGroup = this.p;
        if (viewGroup != null) {
            viewGroup.removeAllViews();
            this.p = null;
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final View x() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return iAmraidWebViewController.b;
        }
        return null;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final int y() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return (iAmraidWebViewController.b == null || !iAmraidWebViewController.p()) ? com.fyber.inneractive.sdk.util.o.c(this.m.e0) : com.fyber.inneractive.sdk.util.o.c(this.m.b.getHeight());
        }
        return -1;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final int z() {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            return (iAmraidWebViewController.b == null || !iAmraidWebViewController.p()) ? com.fyber.inneractive.sdk.util.o.c(this.m.d0) : com.fyber.inneractive.sdk.util.o.c(this.m.b.getWidth());
        }
        return -1;
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void l() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void q() {
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final int d() {
        return this.m.d0;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0
    public final void d(View view) {
        IAmraidWebViewController iAmraidWebViewController = this.m;
        if (iAmraidWebViewController != null) {
            iAmraidWebViewController.a(view, com.fyber.inneractive.sdk.measurement.tracker.d.ProgressOverlay);
        }
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final boolean a(com.fyber.inneractive.sdk.flow.z zVar) {
        return zVar instanceof s0;
    }

    @Override // com.fyber.inneractive.sdk.flow.d0, com.fyber.inneractive.sdk.flow.promo.observer.a
    public final void a(com.fyber.inneractive.sdk.flow.promo.observer.c cVar) {
        super.a(cVar);
        if (cVar.c == com.fyber.inneractive.sdk.flow.promo.observer.b.IGNITE) {
            com.fyber.inneractive.sdk.util.r.b.post(new h(this, cVar));
        }
    }

    public final void a(boolean z, long j) {
        IAmraidWebViewController iAmraidWebViewController;
        com.fyber.inneractive.sdk.web.m mVar;
        if (!TextUtils.isEmpty(this.a.getMediationNameString()) || j == 0 || (this.a.getSelectedUnitController() instanceof InneractiveFullscreenUnitController) || this.t == -1 || (iAmraidWebViewController = this.m) == null || (mVar = iAmraidWebViewController.b) == null) {
            return;
        }
        if (!mVar.getIsVisible()) {
            IAlog.a("%sstartRefreshTimer called but ad is not visible", IAlog.a(this));
            return;
        }
        this.r = System.currentTimeMillis();
        this.k = z ? this.k : j;
        IAlog.a("%sstartRefreshTimer in %d msec, mRefreshInterval = %d", IAlog.a(this), Long.valueOf(j), Long.valueOf(this.k));
        if (j > 1) {
            k kVar = this.s;
            if (kVar != null) {
                com.fyber.inneractive.sdk.util.r.b.removeCallbacks(kVar);
            }
            I();
            k kVar2 = new k(this);
            this.s = kVar2;
            com.fyber.inneractive.sdk.util.r.b.postDelayed(kVar2, j);
            return;
        }
        M();
    }

    public static i1 a(int i, int i2, x0 x0Var) {
        int iA;
        int iA2;
        q0 q0Var;
        IAlog.a("View layout params: response width and height: %d, %d", Integer.valueOf(i), Integer.valueOf(i2));
        if (i > 0 && i2 > 0) {
            iA = com.fyber.inneractive.sdk.util.o.a(i);
            iA2 = com.fyber.inneractive.sdk.util.o.a(i2);
        } else {
            UnitDisplayType unitDisplayType = UnitDisplayType.BANNER;
            if (x0Var != null && (q0Var = ((w0) x0Var).c) != null) {
                unitDisplayType = q0Var.b;
            }
            if (unitDisplayType.equals(UnitDisplayType.MRECT)) {
                iA = com.fyber.inneractive.sdk.util.o.a(o.RECTANGLE_WIDTH.value);
                iA2 = com.fyber.inneractive.sdk.util.o.a(o.RECTANGLE_HEIGHT.value);
            } else if (com.fyber.inneractive.sdk.util.k.j()) {
                iA = com.fyber.inneractive.sdk.util.o.a(o.BANNER_TABLET_WIDTH.value);
                iA2 = com.fyber.inneractive.sdk.util.o.a(o.BANNER_TABLET_HEIGHT.value);
            } else {
                iA = com.fyber.inneractive.sdk.util.o.a(o.BANNER_WIDTH.value);
                iA2 = com.fyber.inneractive.sdk.util.o.a(o.BANNER_HEIGHT.value);
            }
        }
        IAlog.e("View layout params: final scaled width and height: %d, %d", Integer.valueOf(iA), Integer.valueOf(iA2));
        return new i1(iA, iA2);
    }

    @Override // com.fyber.inneractive.sdk.interfaces.d
    public final void a(int i) {
        this.t = i;
    }
}
