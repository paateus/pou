package com.vungle.ads;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.b1;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.omsdk.d;
import com.vungle.ads.internal.omsdk.e;
import com.vungle.ads.internal.presenter.a;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.presenter.r;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.view.f;
import com.vungle.ads.internal.ui.view.h;
import com.vungle.ads.internal.ui.view.j;
import com.vungle.ads.internal.ui.x;
import com.vungle.ads.internal.ui.y;
import com.vungle.ads.internal.util.a0;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.y0;
import defpackage.d50;
import defpackage.i81;
import defpackage.k81;
import defpackage.vz0;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class BannerView extends RelativeLayout {
    public static final Companion Companion = new Companion(null);
    public final j3 a;
    public final i0 b;
    public int c;
    public int d;
    public j e;
    public r f;
    public y g;
    public boolean h;
    public final AtomicBoolean i;
    public final AtomicBoolean j;
    public final AtomicBoolean k;
    public final g81 l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BannerView(Context context, j3 j3Var, i0 i0Var, VungleAdSize vungleAdSize, AdConfig adConfig, b bVar) throws InstantiationException {
        super(context);
        context.getClass();
        j3Var.getClass();
        i0Var.getClass();
        vungleAdSize.getClass();
        adConfig.getClass();
        bVar.getClass();
        this.a = j3Var;
        this.b = i0Var;
        this.i = new AtomicBoolean(false);
        this.j = new AtomicBoolean(false);
        this.k = new AtomicBoolean(false);
        this.l = i81.a(new BannerView$impressionTracker$2(context));
        this.d = a0.a(context, vungleAdSize.getHeight());
        this.c = a0.a(context, vungleAdSize.getWidth());
        a aVar = new a(bVar, j3Var);
        try {
            j jVar = new j(context, i0Var.h());
            this.e = jVar;
            jVar.setCloseDelegate(new f() { // from class: com.vungle.ads.BannerView.1
                @Override // com.vungle.ads.internal.ui.view.f
                public void close() {
                    BannerView.this.finishAdInternal(false);
                }
            });
            jVar.setOnViewTouchListener(new h() { // from class: com.vungle.ads.BannerView.2
                @Override // com.vungle.ads.internal.ui.view.h
                public boolean onTouch(MotionEvent motionEvent) {
                    r rVar = BannerView.this.f;
                    if (rVar == null) {
                        return false;
                    }
                    rVar.a(motionEvent);
                    return false;
                }
            });
            k81 k81Var = k81.a;
            g81 g81VarB = i81.b(k81Var, new BannerView$special$$inlined$inject$1(context));
            d dVarB = b(i81.b(k81Var, new BannerView$special$$inlined$inject$2(context)));
            boolean z = i0Var.z();
            dVarB.getClass();
            e eVarA = d.a(z);
            g81 g81VarB2 = i81.b(k81Var, new BannerView$special$$inlined$inject$3(context));
            x xVar = new x(i0Var, j3Var, ((com.vungle.ads.internal.executor.d) a(g81VarB)).f(), c(g81VarB2));
            xVar.a(eVarA);
            r rVar = new r(jVar, i0Var, j3Var, xVar, ((com.vungle.ads.internal.executor.d) a(g81VarB)).d(), eVarA, c(g81VarB2));
            rVar.a(aVar);
            this.f = rVar;
            String watermark$vungle_ads_release = adConfig.getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                this.g = new y(context, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            aVar.a(new AdCantPlayWithoutWebView(null, 1, null).setLogEntry$vungle_ads_release(this.b.q()).logError$vungle_ads_release(), this.a.b());
            throw e;
        }
    }

    public static final com.vungle.ads.internal.executor.a a(g81 g81Var) {
        return (com.vungle.ads.internal.executor.a) g81Var.getValue();
    }

    public static final void access$checkHardwareAcceleration(BannerView bannerView) {
        bannerView.getClass();
        boolean z = u.a;
        StringBuilder sbA = l.a("hardwareAccelerated = ");
        sbA.append(bannerView.isHardwareAccelerated());
        t.c("BannerView", sbA.toString());
        if (bannerView.isHardwareAccelerated()) {
            return;
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0L, bannerView.b.h, null, 10);
    }

    public static final void access$logViewVisibleOnPlay(BannerView bannerView) throws Throwable {
        long j = bannerView.k.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        i2Var.c = Long.valueOf(j);
        AnalyticsClient.a(analyticsClient, i2Var, bannerView.b.h, 4);
        boolean z = u.a;
        t.a("BannerView", "Log metric AD_VISIBILITY: " + j);
    }

    public static final d b(g81 g81Var) {
        return (d) g81Var.getValue();
    }

    public static final com.vungle.ads.internal.platform.f c(g81 g81Var) {
        return (com.vungle.ads.internal.platform.f) g81Var.getValue();
    }

    private final b1 getImpressionTracker() {
        return (b1) this.l.getValue();
    }

    private final void setAdVisibility(boolean z) {
        r rVar;
        if (!this.h || this.i.get() || (rVar = this.f) == null) {
            return;
        }
        rVar.d.b(z);
    }

    public final void finishAdInternal(boolean z) {
        if (this.i.get()) {
            return;
        }
        this.i.set(true);
        int i = (z ? 4 : 0) | 2;
        r rVar = this.f;
        if (rVar != null) {
            boolean z2 = u.a;
            t.a("MRAIDPresenter", "stop()");
            rVar.a.b();
            rVar.d.b(false);
        }
        r rVar2 = this.f;
        if (rVar2 != null) {
            rVar2.a(i);
        }
        getImpressionTracker().a();
        try {
            ViewParent parent = getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(this);
            }
            removeAllViews();
        } catch (Exception e) {
            boolean z3 = u.a;
            t.a("BannerView", "Removing webView error: " + e);
        }
    }

    public final i0 getAdvertisement() {
        return this.b;
    }

    public final j3 getPlacement() {
        return this.a;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = u.a;
        t.a("BannerView", "onAttachedToWindow()");
        if (!this.j.getAndSet(true)) {
            r rVar = this.f;
            if (rVar != null) {
                rVar.h();
            }
            getImpressionTracker().a(this, new y0() { // from class: com.vungle.ads.BannerView.onAttachedToWindow.1
                @Override // com.vungle.ads.internal.y0
                public void onImpression(View view) throws Throwable {
                    boolean z2 = u.a;
                    t.a("BannerView", "ImpressionTracker checked the banner view become visible.");
                    BannerView.this.h = true;
                    BannerView.access$logViewVisibleOnPlay(BannerView.this);
                    BannerView.access$checkHardwareAcceleration(BannerView.this);
                    r rVar2 = BannerView.this.f;
                    if (rVar2 != null) {
                        t.a("MRAIDPresenter", "start()");
                        rVar2.a.d();
                        rVar2.d.b(true);
                    }
                }

                @Override // com.vungle.ads.internal.y0
                public void onViewInvisible(View view) throws Throwable {
                    if (BannerView.this.k.getAndSet(true)) {
                        return;
                    }
                    boolean z2 = u.a;
                    t.a("BannerView", "ImpressionTracker checked the banner view invisible on play.");
                    AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                    i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
                    i2Var.c = 1L;
                    AnalyticsClient.a(analyticsClient, i2Var, BannerView.this.getAdvertisement().h, 4);
                }
            });
        }
        j jVar = this.e;
        if (jVar != null && !vz0.a(jVar.getParent(), this)) {
            addView(this.e, this.c, this.d);
            y yVar = this.g;
            if (yVar != null) {
                addView((View) yVar, this.c, this.d);
                y yVar2 = this.g;
                if (yVar2 != null) {
                    yVar2.bringToFront();
                }
            }
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.d;
            layoutParams.width = this.c;
            requestLayout();
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAdVisibility(i == 0);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public Companion() {
        }
    }
}
