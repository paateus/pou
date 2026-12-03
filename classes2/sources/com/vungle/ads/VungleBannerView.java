package com.vungle.ads;

import android.content.Context;
import android.content.IntentFilter;
import android.os.Handler;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.RelativeLayout;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.b1;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.h0;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.model.i0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.omsdk.d;
import com.vungle.ads.internal.omsdk.e;
import com.vungle.ads.internal.presenter.a;
import com.vungle.ads.internal.presenter.f0;
import com.vungle.ads.internal.presenter.r;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.ui.view.f;
import com.vungle.ads.internal.ui.view.j;
import com.vungle.ads.internal.ui.x;
import com.vungle.ads.internal.ui.y;
import com.vungle.ads.internal.util.a0;
import com.vungle.ads.internal.util.s;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.w;
import com.vungle.ads.internal.y0;
import defpackage.d50;
import defpackage.i81;
import defpackage.j03;
import defpackage.k81;
import defpackage.lm0;
import defpackage.t71;
import defpackage.vz0;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class VungleBannerView extends RelativeLayout implements VungleAdType {
    public static final Companion Companion = new Companion(null);
    public final String a;
    public final VungleAdSize b;
    public final w c;
    public BannerAdListener d;
    public final h0 e;
    public int f;
    public int g;
    public j h;
    public r i;
    public y j;
    public boolean k;
    public final AtomicBoolean l;
    public final AtomicBoolean m;
    public final AtomicBoolean n;
    public final AtomicBoolean o;
    public final AtomicBoolean p;
    public final g81 q;
    public boolean r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public VungleBannerView(Context context, String str, VungleAdSize vungleAdSize) {
        super(context);
        context.getClass();
        str.getClass();
        vungleAdSize.getClass();
        this.a = str;
        this.b = vungleAdSize;
        this.c = new w();
        h0 h0Var = new h0(context, str, vungleAdSize, new AdConfig());
        this.e = h0Var;
        this.l = new AtomicBoolean(false);
        this.m = new AtomicBoolean(false);
        this.n = new AtomicBoolean(false);
        this.o = new AtomicBoolean(false);
        this.p = new AtomicBoolean(false);
        this.q = i81.a(new VungleBannerView$impressionTracker$2(context));
        h0Var.setAdListener(new BannerAdListener() { // from class: com.vungle.ads.VungleBannerView.1
            @Override // com.vungle.ads.BaseAdListener
            public void onAdClicked(BaseAd baseAd) {
                baseAd.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdClicked(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdEnd(BaseAd baseAd) {
                baseAd.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdEnd(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToLoad(BaseAd baseAd, VungleError vungleError) {
                baseAd.getClass();
                vungleError.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdFailedToLoad(baseAd, vungleError);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdFailedToPlay(BaseAd baseAd, VungleError vungleError) {
                baseAd.getClass();
                vungleError.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdFailedToPlay(baseAd, vungleError);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdImpression(BaseAd baseAd) {
                baseAd.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdImpression(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLeftApplication(BaseAd baseAd) {
                baseAd.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdLeftApplication(baseAd);
                }
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdLoaded(BaseAd baseAd) throws Throwable {
                baseAd.getClass();
                VungleBannerView.access$onBannerAdLoaded(VungleBannerView.this, baseAd);
            }

            @Override // com.vungle.ads.BaseAdListener
            public void onAdStart(BaseAd baseAd) {
                baseAd.getClass();
                BannerAdListener adListener = VungleBannerView.this.getAdListener();
                if (adListener != null) {
                    adListener.onAdStart(baseAd);
                }
            }
        });
    }

    public static final void access$checkHardwareAcceleration(VungleBannerView vungleBannerView) {
        vungleBannerView.getClass();
        boolean z = u.a;
        StringBuilder sbA = l.a("hardwareAccelerated = ");
        sbA.append(vungleBannerView.isHardwareAccelerated());
        t.c("VungleBannerView", sbA.toString());
        if (vungleBannerView.isHardwareAccelerated()) {
            return;
        }
        AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.HARDWARE_ACCELERATE_DISABLED, 0L, vungleBannerView.e.getLogEntry$vungle_ads_release(), null, 10);
    }

    public static final void access$finishAdInternal(VungleBannerView vungleBannerView, boolean z) {
        if (vungleBannerView.l.get()) {
            return;
        }
        vungleBannerView.l.set(true);
        int i = (z ? 4 : 0) | 2;
        r rVar = vungleBannerView.i;
        if (rVar != null) {
            boolean z2 = u.a;
            t.a("MRAIDPresenter", "stop()");
            rVar.a.b();
            rVar.d.b(false);
        }
        r rVar2 = vungleBannerView.i;
        if (rVar2 != null) {
            rVar2.a(i);
        }
        vungleBannerView.getImpressionTracker().a();
        try {
            ViewParent parent = vungleBannerView.getParent();
            if (parent != null && (parent instanceof ViewGroup)) {
                ((ViewGroup) parent).removeView(vungleBannerView);
            }
            vungleBannerView.removeAllViews();
        } catch (Exception e) {
            boolean z3 = u.a;
            t.a("VungleBannerView", "Removing webView error: " + e);
        }
    }

    public static final void access$logViewInvisibleOnPlay(VungleBannerView vungleBannerView) throws Throwable {
        if (vungleBannerView.p.getAndSet(true)) {
            return;
        }
        boolean z = u.a;
        StringBuilder sbA = l.a("ImpressionTracker checked the banner view invisible on play, log AD_VISIBILITY_INVISIBLE. ");
        sbA.append(vungleBannerView.hashCode());
        t.a("VungleBannerView", sbA.toString());
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        i2Var.c = 1L;
        AnalyticsClient.a(analyticsClient, i2Var, vungleBannerView.e.getLogEntry$vungle_ads_release(), 4);
    }

    public static final void access$logViewVisibleOnPlay(VungleBannerView vungleBannerView) throws Throwable {
        long j = vungleBannerView.p.get() ? 3L : 2L;
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.AD_VISIBILITY);
        i2Var.c = Long.valueOf(j);
        AnalyticsClient.a(analyticsClient, i2Var, vungleBannerView.e.getLogEntry$vungle_ads_release(), 4);
        boolean z = u.a;
        t.a("VungleBannerView", "Log metric AD_VISIBILITY: " + j);
    }

    public static final void access$onBannerAdLoaded(VungleBannerView vungleBannerView, BaseAd baseAd) throws Throwable {
        vungleBannerView.getClass();
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        AnalyticsClient.a(analyticsClient, new i2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API), vungleBannerView.e.getLogEntry$vungle_ads_release(), 4);
        vungleBannerView.e.getResponseToShowMetric$vungle_ads_release().d();
        o1 responseToShowMetric$vungle_ads_release = vungleBannerView.e.getResponseToShowMetric$vungle_ads_release();
        analyticsClient.a(responseToShowMetric$vungle_ads_release, vungleBannerView.e.getLogEntry$vungle_ads_release(), responseToShowMetric$vungle_ads_release.b);
        vungleBannerView.e.getAdInternal$vungle_ads_release().k.e();
        vungleBannerView.e.getShowToCloseMetric$vungle_ads_release().e();
        vungleBannerView.e.getShowToFailMetric$vungle_ads_release().e();
        VungleError vungleErrorA = vungleBannerView.e.getAdInternal$vungle_ads_release().a(true);
        h0 h0Var = vungleBannerView.e;
        if (vungleErrorA != null) {
            if (h0Var.getAdInternal$vungle_ads_release().a(vungleErrorA.getCode())) {
                vungleBannerView.e.getAdInternal$vungle_ads_release().a(h.g);
            }
            BannerAdListener bannerAdListener = vungleBannerView.d;
            if (bannerAdListener != null) {
                bannerAdListener.onAdFailedToPlay(baseAd, vungleErrorA);
                return;
            }
            return;
        }
        i0 i0Var = h0Var.getAdInternal$vungle_ads_release().c;
        j3 j3Var = vungleBannerView.e.getAdInternal$vungle_ads_release().d;
        if (i0Var == null || j3Var == null) {
            BannerAdListener bannerAdListener2 = vungleBannerView.d;
            if (bannerAdListener2 != null) {
                bannerAdListener2.onAdFailedToPlay(baseAd, new AdNotLoadedCantPlay("Ad or Placement is null").setLogEntry$vungle_ads_release(vungleBannerView.e.getLogEntry$vungle_ads_release()).logError$vungle_ads_release());
                return;
            }
            return;
        }
        vungleBannerView.e.getAdInternal$vungle_ads_release().a();
        vungleBannerView.e.getAdInternal$vungle_ads_release().k.d();
        o1 o1Var = vungleBannerView.e.getAdInternal$vungle_ads_release().k;
        analyticsClient.a(o1Var, vungleBannerView.e.getLogEntry$vungle_ads_release(), o1Var.b);
        vungleBannerView.e.getAdInternal$vungle_ads_release().l.e();
        try {
            vungleBannerView.a(i0Var, j3Var, vungleBannerView.getAdViewSize());
            vungleBannerView.n.set(true);
            BannerAdListener bannerAdListener3 = vungleBannerView.d;
            if (bannerAdListener3 != null) {
                bannerAdListener3.onAdLoaded(baseAd);
            }
            vungleBannerView.a();
        } catch (InstantiationException unused) {
        }
    }

    private final b1 getImpressionTracker() {
        return (b1) this.q.getValue();
    }

    public static /* synthetic */ void load$default(VungleBannerView vungleBannerView, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = null;
        }
        vungleBannerView.load(str);
    }

    public static /* synthetic */ void sendLossURL$default(VungleBannerView vungleBannerView, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 0.0d;
        }
        vungleBannerView.sendLossURL(d);
    }

    public static /* synthetic */ void sendWinURL$default(VungleBannerView vungleBannerView, double d, int i, Object obj) {
        if ((i & 1) != 0) {
            d = 0.0d;
        }
        vungleBannerView.sendWinURL(d);
    }

    private final void setAdVisibility(boolean z) {
        r rVar;
        if (!this.k || this.l.get() || (rVar = this.i) == null) {
            return;
        }
        rVar.d.b(z);
    }

    public final void a(i0 i0Var, j3 j3Var, VungleAdSize vungleAdSize) throws InstantiationException {
        Context context = getContext();
        context.getClass();
        this.g = a0.a(context, vungleAdSize.getHeight());
        Context context2 = getContext();
        context2.getClass();
        this.f = a0.a(context2, vungleAdSize.getWidth());
        a aVar = new a(this.e.a(), this.e.getAdInternal$vungle_ads_release().f());
        try {
            Context context3 = getContext();
            context3.getClass();
            j jVar = new j(context3, i0Var.h());
            this.h = jVar;
            jVar.setCloseDelegate(new f() { // from class: com.vungle.ads.VungleBannerView$willPresentAdView$1
                @Override // com.vungle.ads.internal.ui.view.f
                public void close() {
                    VungleBannerView.access$finishAdInternal(this.a, false);
                }
            });
            jVar.setOnViewTouchListener(new com.vungle.ads.internal.ui.view.h() { // from class: com.vungle.ads.VungleBannerView$willPresentAdView$2
                @Override // com.vungle.ads.internal.ui.view.h
                public boolean onTouch(MotionEvent motionEvent) {
                    r rVar = this.a.i;
                    if (rVar == null) {
                        return false;
                    }
                    rVar.a(motionEvent);
                    return false;
                }
            });
            Context context4 = getContext();
            context4.getClass();
            k81 k81Var = k81.a;
            g81 g81VarB = i81.b(k81Var, new VungleBannerView$willPresentAdView$$inlined$inject$1(context4));
            Context context5 = getContext();
            context5.getClass();
            d dVar = (d) i81.b(k81Var, new VungleBannerView$willPresentAdView$$inlined$inject$2(context5)).getValue();
            boolean z = i0Var.z();
            dVar.getClass();
            e eVarA = d.a(z);
            Context context6 = getContext();
            context6.getClass();
            g81 g81VarB2 = i81.b(k81Var, new VungleBannerView$willPresentAdView$$inlined$inject$3(context6));
            com.vungle.ads.internal.executor.j jVarF = ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) g81VarB.getValue())).f();
            ReentrantLock reentrantLock = f0.a;
            x xVarA = f0.a(i0Var, j3Var, jVarF, (com.vungle.ads.internal.platform.f) g81VarB2.getValue());
            this.c.a(xVarA);
            xVarA.a(eVarA);
            r rVar = new r(jVar, i0Var, j3Var, xVarA, ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) g81VarB.getValue())).d(), eVarA, (com.vungle.ads.internal.platform.f) g81VarB2.getValue());
            rVar.a(aVar);
            this.i = rVar;
            String watermark$vungle_ads_release = getAdConfig().getWatermark$vungle_ads_release();
            if (watermark$vungle_ads_release != null) {
                Context context7 = getContext();
                context7.getClass();
                this.j = new y(context7, watermark$vungle_ads_release);
            }
        } catch (InstantiationException e) {
            aVar.a(new AdCantPlayWithoutWebView(e.getMessage()).setLogEntry$vungle_ads_release(this.e.getLogEntry$vungle_ads_release()).logError$vungle_ads_release(), this.a);
            throw e;
        }
    }

    public final void finishAd() {
        Handler handler = com.vungle.ads.internal.util.y.a;
        com.vungle.ads.internal.util.y.a(new C01741());
    }

    public final AdConfig getAdConfig() {
        return this.e.getAdConfig();
    }

    public final BannerAdListener getAdListener() {
        return this.d;
    }

    public final VungleAdSize getAdSize() {
        return this.b;
    }

    public final VungleAdSize getAdViewSize() {
        return this.e.getAdViewSize();
    }

    @Override // com.vungle.ads.VungleAdType
    public String getAdapterAdFormat() {
        return this.e.getAdapterAdFormat();
    }

    public final String getCreativeId() {
        return this.e.getCreativeId();
    }

    public final String getEventId() {
        return this.e.getEventId();
    }

    public final s getLogEntry$vungle_ads_release() {
        return this.e.getLogEntry$vungle_ads_release();
    }

    public final String getPlacementId() {
        return this.a;
    }

    public final double getWinningPrice() {
        return this.e.getWinningPrice();
    }

    public final void load(VungleCSBData vungleCSBData) {
        vungleCSBData.getClass();
        this.e.load(vungleCSBData);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        boolean z = u.a;
        StringBuilder sbA = l.a("onAttachedToWindow(): ");
        sbA.append(hashCode());
        t.a("VungleBannerView", sbA.toString());
        this.o.set(true);
        if (this.e.getAdInternal$vungle_ads_release().d != null) {
            try {
                if (!this.r) {
                    getContext().registerReceiver(this.c, new IntentFilter("android.media.RINGER_MODE_CHANGED"));
                    this.r = true;
                    t.a("VungleBannerView", "registerReceiver(): " + this.c.hashCode());
                }
            } catch (Exception e) {
                boolean z2 = u.a;
                StringBuilder sbA2 = l.a("registerReceiver error: ");
                sbA2.append(e.getLocalizedMessage());
                t.b("VungleBannerView", sbA2.toString());
            }
        }
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        boolean z = u.a;
        StringBuilder sbA = l.a("onDetachedFromWindow(): ");
        sbA.append(hashCode());
        t.a("VungleBannerView", sbA.toString());
        this.o.set(false);
        if (this.e.getAdInternal$vungle_ads_release().d != null) {
            try {
                if (this.r) {
                    getContext().unregisterReceiver(this.c);
                    this.r = false;
                }
            } catch (Exception e) {
                boolean z2 = u.a;
                StringBuilder sbA2 = l.a("unregisterReceiver error: ");
                sbA2.append(e.getLocalizedMessage());
                t.b("VungleBannerView", sbA2.toString());
            }
        }
    }

    @Override // android.view.View
    public final void onWindowVisibilityChanged(int i) {
        super.onWindowVisibilityChanged(i);
        setAdVisibility(i == 0);
    }

    public final void sendLossURL() {
        sendLossURL$default(this, 0.0d, 1, null);
    }

    public final void sendWinURL() {
        sendWinURL$default(this, 0.0d, 1, null);
    }

    public final void setAdListener(BannerAdListener bannerAdListener) {
        this.d = bannerAdListener;
    }

    @Override // com.vungle.ads.VungleAdType
    public void setAdapterAdFormat(String str) {
        this.e.setAdapterAdFormat(str);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public Companion() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.vungle.ads.VungleBannerView$finishAd$1, reason: invalid class name and case insensitive filesystem */
    public static final class C01741 extends t71 implements lm0 {
        public C01741() {
            super(0);
        }

        /* renamed from: invoke, reason: collision with other method in class */
        public final void m92invoke() {
            VungleBannerView.access$finishAdInternal(VungleBannerView.this, true);
        }

        @Override // defpackage.lm0
        public /* bridge */ /* synthetic */ Object invoke() {
            m92invoke();
            return j03.a;
        }
    }

    public final void sendLossURL(double d) {
        this.e.sendLossURL(d);
    }

    public final void sendWinURL(double d) {
        this.e.sendWinURL(d);
    }

    public final void load(String str) {
        this.e.load(str);
    }

    public final void load() {
        this.e.load();
    }

    public final void a() {
        if (this.l.get()) {
            boolean z = u.a;
            t.c("VungleBannerView", "renderAd() - destroyed");
            return;
        }
        if (!this.n.get()) {
            boolean z2 = u.a;
            t.a("VungleBannerView", "renderAd() - not ready: not downloaded.");
            return;
        }
        if (!this.o.get()) {
            boolean z3 = u.a;
            t.a("VungleBannerView", "renderAd() - not ready: not attached.");
            return;
        }
        if (!this.m.getAndSet(true)) {
            r rVar = this.i;
            if (rVar != null) {
                rVar.h();
            }
            getImpressionTracker().a(this, new y0() { // from class: com.vungle.ads.VungleBannerView$renderAd$1
                @Override // com.vungle.ads.internal.y0
                public void onImpression(View view) throws Throwable {
                    boolean z4 = u.a;
                    t.a("VungleBannerView", "ImpressionTracker checked the banner view become visible.");
                    this.a.k = true;
                    VungleBannerView.access$logViewVisibleOnPlay(this.a);
                    VungleBannerView.access$checkHardwareAcceleration(this.a);
                    r rVar2 = this.a.i;
                    if (rVar2 != null) {
                        t.a("MRAIDPresenter", "start()");
                        rVar2.a.d();
                        rVar2.d.b(true);
                    }
                }

                @Override // com.vungle.ads.internal.y0
                public void onViewInvisible(View view) throws Throwable {
                    VungleBannerView.access$logViewInvisibleOnPlay(this.a);
                }
            });
        }
        j jVar = this.h;
        if (jVar != null && !vz0.a(jVar.getParent(), this)) {
            ViewParent parent = jVar.getParent();
            ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
            if (viewGroup != null) {
                viewGroup.removeView(jVar);
            }
            addView(jVar, this.f, this.g);
        }
        y yVar = this.j;
        if (yVar != null && !vz0.a(yVar.getParent(), this)) {
            ViewParent parent2 = yVar.getParent();
            ViewGroup viewGroup2 = parent2 instanceof ViewGroup ? (ViewGroup) parent2 : null;
            if (viewGroup2 != null) {
                viewGroup2.removeView(yVar);
            }
            addView((View) yVar, this.f, this.g);
            yVar.bringToFront();
        }
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        if (layoutParams != null) {
            layoutParams.height = this.g;
            layoutParams.width = this.f;
            requestLayout();
        }
    }
}
