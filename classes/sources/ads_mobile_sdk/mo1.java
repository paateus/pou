package ads_mobile_sdk;

import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mo1 extends eq implements InterstitialAd {
    public final defpackage.n34 b;
    public final tn3 c;
    public static final /* synthetic */ v61[] e = {sv3.a(mo1.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/interstitial/InterstitialAdEventCallback;", 0)};
    public static final defpackage.vv3 d = new defpackage.vv3();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mo1(defpackage.n34 n34Var) {
        super(n34Var);
        n34Var.getClass();
        this.b = n34Var;
        this.c = new tn3(new lo1(this), null);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd
    public final void setAdEventCallback(InterstitialAdEventCallback interstitialAdEventCallback) {
        this.c.setValue(this, e[0], interstitialAdEventCallback);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAd
    public final void show(Activity activity) {
        activity.getClass();
        this.b.a(activity);
    }
}
