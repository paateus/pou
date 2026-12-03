package com.vungle.ads;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.NativeAd;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.h;
import com.vungle.ads.internal.i2;
import com.vungle.ads.internal.j2;
import com.vungle.ads.internal.n1;
import com.vungle.ads.internal.o1;
import com.vungle.ads.internal.presenter.b;
import com.vungle.ads.internal.presenter.w;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.r;
import com.vungle.ads.internal.signals.j;
import com.vungle.ads.internal.ui.view.MediaView;
import com.vungle.ads.internal.ui.view.k;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import com.vungle.ads.internal.util.y;
import com.vungle.ads.nativead.NativeVideoOptions;
import defpackage.d50;
import defpackage.j03;
import defpackage.l32;
import defpackage.n32;
import defpackage.sv;
import defpackage.vz0;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class NativeAd extends BaseAd {
    public static final int BOTTOM_LEFT = 2;
    public static final int BOTTOM_RIGHT = 3;
    public static final Companion Companion = new Companion(null);
    public static final int TOP_LEFT = 0;
    public static final int TOP_RIGHT = 1;
    public final j2 A;
    public final AtomicBoolean B;
    public final NativeAd$adPlayCallback$1 C;
    public ImageView s;
    public MediaView t;
    public FrameLayout u;
    public Collection v;
    public k w;
    public int x;
    public final n1 y;
    public int z;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface AdOptionsPosition {
    }

    /* JADX WARN: Type inference failed for: r1v6, types: [com.vungle.ads.NativeAd$adPlayCallback$1] */
    public NativeAd(Context context, String str, AdConfig adConfig) {
        super(context, str, adConfig);
        this.x = 1;
        r adInternal$vungle_ads_release = getAdInternal$vungle_ads_release();
        adInternal$vungle_ads_release.getClass();
        this.y = (n1) adInternal$vungle_ads_release;
        this.A = new j2(Sdk.SDKMetric.SDKMetricType.NATIVE_AD_DISPLAY_DURATION);
        this.B = new AtomicBoolean(false);
        this.C = new b() { // from class: com.vungle.ads.NativeAd$adPlayCallback$1
            @Override // com.vungle.ads.internal.presenter.b
            public void onAdClick(String str2) throws Throwable {
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdClick$1(this.a));
                this.a.getDisplayToClickMetric$vungle_ads_release().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 displayToClickMetric$vungle_ads_release = this.a.getDisplayToClickMetric$vungle_ads_release();
                analyticsClient.a(displayToClickMetric$vungle_ads_release, this.a.getLogEntry$vungle_ads_release(), displayToClickMetric$vungle_ads_release.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdEnd(String str2) throws Throwable {
                if (this.a.getAdInternal$vungle_ads_release().i()) {
                    this.a.getAdInternal$vungle_ads_release().a(h.c);
                }
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdEnd$1(this.a));
                this.a.getShowToCloseMetric$vungle_ads_release().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 showToCloseMetric$vungle_ads_release = this.a.getShowToCloseMetric$vungle_ads_release();
                analyticsClient.a(showToCloseMetric$vungle_ads_release, this.a.getLogEntry$vungle_ads_release(), showToCloseMetric$vungle_ads_release.b);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdImpression(String str2) throws Throwable {
                this.a.getAdInternal$vungle_ads_release().a(h.e);
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdImpression$1(this.a));
                this.a.getPresentToDisplayMetric$vungle_ads_release().d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 presentToDisplayMetric$vungle_ads_release = this.a.getPresentToDisplayMetric$vungle_ads_release();
                analyticsClient.a(presentToDisplayMetric$vungle_ads_release, this.a.getLogEntry$vungle_ads_release(), presentToDisplayMetric$vungle_ads_release.b);
                this.a.getDisplayToClickMetric$vungle_ads_release().e();
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdLeftApplication(String str2) throws Throwable {
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdLeftApplication$1(this.a));
                AnalyticsClient.a(AnalyticsClient.INSTANCE, this.a.getLeaveApplicationMetric$vungle_ads_release(), this.a.getLogEntry$vungle_ads_release(), 4);
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdStart(String str2) throws Throwable {
                this.a.getAdInternal$vungle_ads_release().a(h.d);
                j signalManager$vungle_ads_release = this.a.getSignalManager$vungle_ads_release();
                synchronized (signalManager$vungle_ads_release) {
                    signalManager$vungle_ads_release.h.f++;
                }
                this.a.getAdInternal$vungle_ads_release().l.d();
                AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
                o1 o1Var = this.a.getAdInternal$vungle_ads_release().l;
                analyticsClient.a(o1Var, this.a.getLogEntry$vungle_ads_release(), o1Var.b);
                this.a.getPresentToDisplayMetric$vungle_ads_release().e();
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onAdStart$1(this.a));
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onFailure(VungleError vungleError) throws Throwable {
                vungleError.getClass();
                this.a.getAdInternal$vungle_ads_release().a(h.g);
                Handler handler = y.a;
                y.a(new NativeAd$adPlayCallback$1$onFailure$1(this.a, vungleError));
                this.a.getShowToFailMetric$vungle_ads_release().d();
                AnalyticsClient.INSTANCE.a(this.a.getShowToFailMetric$vungle_ads_release(), this.a.getLogEntry$vungle_ads_release(), vungleError.getCode() + '-' + vungleError.getErrorMessage());
            }

            @Override // com.vungle.ads.internal.presenter.b
            public void onAdRewarded(String str2) {
            }
        };
    }

    public static final void a(NativeAd nativeAd, View view) {
        nativeAd.getClass();
        nativeAd.y.w();
    }

    public final String adOptionsPositionMeta$vungle_ads_release() {
        int i = this.x;
        return i != 0 ? i != 2 ? i != 3 ? "top_right" : "bottom_right" : "bottom_left" : "top_left";
    }

    @Override // com.vungle.ads.BaseAd
    public n1 constructAdInternal$vungle_ads_release(Context context) {
        context.getClass();
        return new n1(context);
    }

    public final String getAdBodyText() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_DESCRIPTION")) == null) ? "" : str;
    }

    public final String getAdCallToActionText() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_TEXT")) == null) ? "" : str;
    }

    public final int getAdOptionsPosition() {
        return this.x;
    }

    public final String getAdSponsoredText() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("SPONSORED_BY")) == null) ? "" : str;
    }

    public final Double getAdStarRating() {
        return this.y.m();
    }

    public final String getAdTitle() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_NAME")) == null) ? "" : str;
    }

    public final String getAppIcon() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        return (linkedHashMap == null || (str = (String) linkedHashMap.get("APP_ICON")) == null) ? "" : str;
    }

    public final float getMediaAspectRatio() {
        return this.y.z;
    }

    public final MediaView getMediaView() {
        return this.t;
    }

    public final j2 getNativeDisplayDurationMetric$vungle_ads_release() {
        return this.A;
    }

    public final NativeVideoOptions getVideoOptions() {
        return this.y.q();
    }

    public final boolean hasCallToAction() {
        String str;
        LinkedHashMap linkedHashMap = this.y.u;
        if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
            str = "";
        }
        return str.length() > 0;
    }

    public final boolean hasVideoContent() {
        return this.y.r();
    }

    public final void performCTA() {
        String str;
        n1 n1Var = this.y;
        w wVar = n1Var.t;
        if (wVar != null) {
            LinkedHashMap linkedHashMap = n1Var.u;
            if (linkedHashMap == null || (str = (String) linkedHashMap.get("CTA_BUTTON_URL")) == null) {
                str = "";
            }
            wVar.a("download", (String) null, str);
        }
    }

    public final void registerViewForInteraction(FrameLayout frameLayout, MediaView mediaView, ImageView imageView, Collection<? extends View> collection) throws Throwable {
        frameLayout.getClass();
        mediaView.getClass();
        boolean z = u.a;
        StringBuilder sbA = l.a("registerViewForInteraction ");
        sbA.append(hashCode());
        t.c("NativeAd", sbA.toString());
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        i2 i2Var = new i2(Sdk.SDKMetric.SDKMetricType.PLAY_AD_API);
        StringBuilder sbA2 = l.a("ad_options_position: ");
        sbA2.append(adOptionsPositionMeta$vungle_ads_release());
        i2Var.a(sbA2.toString());
        AnalyticsClient.a(analyticsClient, i2Var, getLogEntry$vungle_ads_release(), 4);
        this.z++;
        this.A.e();
        getResponseToShowMetric$vungle_ads_release().d();
        AnalyticsClient.a(analyticsClient, getResponseToShowMetric$vungle_ads_release(), getLogEntry$vungle_ads_release());
        getAdInternal$vungle_ads_release().g().e();
        getShowToFailMetric$vungle_ads_release().e();
        getShowToCloseMetric$vungle_ads_release().e();
        if (getAdInternal$vungle_ads_release().i()) {
            if (vz0.a(this.u, frameLayout)) {
                t.a("NativeAd", "no-op when re-play it on the same root view");
                return;
            }
            unregisterView();
        }
        this.B.set(false);
        VungleError vungleErrorA = getAdInternal$vungle_ads_release().a(true);
        if (vungleErrorA != null) {
            StringBuilder sbA3 = l.a("registerViewForInteraction can NOT play. ");
            sbA3.append(hashCode());
            sbA3.append(' ');
            sbA3.append(vungleErrorA);
            t.c("NativeAd", sbA3.toString());
            if (getAdInternal$vungle_ads_release().a(vungleErrorA.getCode())) {
                getAdInternal$vungle_ads_release().a(h.g);
            }
            BaseAdListener adListener = getAdListener();
            if (adListener != null) {
                adListener.onAdFailedToPlay(this, vungleErrorA);
                return;
            }
            return;
        }
        if (!this.y.k()) {
            VungleError vungleErrorLogError$vungle_ads_release = new NativeAssetError("privacy icon or AI label is required to display.").setLogEntry$vungle_ads_release(getLogEntry$vungle_ads_release()).logError$vungle_ads_release();
            getAdInternal$vungle_ads_release().a(h.g);
            BaseAdListener adListener2 = getAdListener();
            if (adListener2 != null) {
                adListener2.onAdFailedToPlay(this, vungleErrorLogError$vungle_ads_release);
                return;
            }
            return;
        }
        this.u = frameLayout;
        this.t = mediaView;
        this.s = imageView;
        this.v = collection;
        this.y.a(frameLayout, this.C);
        if (this.w == null) {
            this.w = new k(getContext());
        }
        if (collection == null) {
            collection = sv.e(mediaView);
        }
        Iterator<T> it = collection.iterator();
        while (it.hasNext()) {
            ((View) it.next()).setOnClickListener(new View.OnClickListener() { // from class: xi1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    NativeAd.a(this.a, view);
                }
            });
        }
        k kVar = this.w;
        if (kVar != null) {
            kVar.a(frameLayout, this.x, this.y);
        }
        this.y.a(mediaView);
        mediaView.a(this.y);
        this.y.b(imageView);
        this.y.a(frameLayout, getAdConfig().getWatermark$vungle_ads_release());
        getAdInternal$vungle_ads_release().g().d();
        AnalyticsClient.a(AnalyticsClient.INSTANCE, getAdInternal$vungle_ads_release().g(), getLogEntry$vungle_ads_release());
        getAdInternal$vungle_ads_release().h().e();
    }

    public final void setAdOptionsPosition(int i) {
        this.x = i;
    }

    public final void unregisterView() throws Throwable {
        Object objB;
        boolean z = u.a;
        StringBuilder sbA = l.a("unregisterView  ");
        sbA.append(hashCode());
        t.c("NativeAd", sbA.toString());
        if (this.B.getAndSet(true)) {
            return;
        }
        this.A.d();
        this.A.a(String.valueOf(this.z));
        AnalyticsClient.a(AnalyticsClient.INSTANCE, this.A, getLogEntry$vungle_ads_release(), 4);
        Collection collection = this.v;
        if (collection != null) {
            Iterator it = collection.iterator();
            while (it.hasNext()) {
                ((View) it.next()).setOnClickListener(null);
            }
        }
        this.v = null;
        this.u = null;
        MediaView mediaView = this.t;
        if (mediaView != null) {
            mediaView.a();
        }
        this.t = null;
        k kVar = this.w;
        if (kVar != null) {
            kVar.a();
        }
        this.w = null;
        this.y.l();
        try {
            l32.a aVar = l32.b;
            ImageView imageView = this.s;
            Drawable drawable = imageView != null ? imageView.getDrawable() : null;
            if (drawable instanceof BitmapDrawable) {
                Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
                if (!bitmap.isRecycled()) {
                    bitmap.recycle();
                }
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        Throwable thE = l32.e(objB);
        if (thE != null) {
            boolean z2 = u.a;
            StringBuilder sbA2 = l.a("error msg: ");
            sbA2.append(thE.getLocalizedMessage());
            t.c("NativeAd", sbA2.toString());
        }
        ImageView imageView2 = this.s;
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        this.s = null;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(d50 d50Var) {
            this();
        }

        public Companion() {
        }
    }

    @AdOptionsPosition
    public static /* synthetic */ void getAdOptionsPosition$annotations() {
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NativeAd(Context context, String str) {
        this(context, str, new AdConfig());
        context.getClass();
        str.getClass();
    }
}
