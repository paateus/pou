package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bd implements AdLoadCallback {
    public final /* synthetic */ AdLoadCallback a;
    public final /* synthetic */ AdView b;

    public bd(AdLoadCallback adLoadCallback, AdView adView) {
        this.a = adLoadCallback;
        this.b = adView;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
    public final void onAdFailedToLoad(LoadAdError loadAdError) {
        loadAdError.getClass();
        this.a.onAdFailedToLoad(loadAdError);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback
    public final void onAdLoaded(Object obj) {
        BannerAd bannerAd = (BannerAd) obj;
        bannerAd.getClass();
        defpackage.ec3.a.getClass();
        zn.d((o20) ((vf0) zz0.a()).u.get(), (a20) null, (s20) null, new ad(this.a, bannerAd, this.b, null), 3, (Object) null);
    }
}
