package ads_mobile_sdk;

import android.app.Activity;
import android.view.View;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class wo extends eq implements BannerAd {
    public final ck1 b;
    public final o53 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo(ck1 ck1Var, o53 o53Var) {
        super(ck1Var);
        ck1Var.getClass();
        o53Var.getClass();
        this.b = ck1Var;
        this.c = o53Var;
    }

    public ck1 b() {
        return this.b;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerAd
    public final AdSize getAdSize() {
        return b().m();
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerAd
    public final View getView(Activity activity) {
        activity.getClass();
        defpackage.ec3.a.getClass();
        ((f0) ((vf0) zz0.a()).E.get()).a(activity, r.e);
        return this.c;
    }

    public void setAdEventCallback(BannerAdEventCallback bannerAdEventCallback) {
        b().j().a(bannerAdEventCallback);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.banner.BannerAd
    public final View getView() {
        return this.c;
    }
}
