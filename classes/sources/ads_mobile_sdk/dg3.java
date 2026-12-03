package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.appopen.AppOpenSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.rewardedinterstitial.RewardedInterstitialSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialSignalRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dg3 implements pu3 {
    public final defpackage.vl3 a;

    public dg3(vh1 vh1Var) {
        this.a = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        SignalRequest signalRequest = (SignalRequest) this.a.get();
        signalRequest.getClass();
        return signalRequest instanceof AppOpenSignalRequest ? j53.e : signalRequest instanceof BannerSignalRequest ? j53.f : signalRequest instanceof IconSignalRequest ? j53.g : signalRequest instanceof InterstitialSignalRequest ? j53.h : signalRequest instanceof NativeSignalRequest ? j53.i : signalRequest instanceof RewardedSignalRequest ? j53.j : signalRequest instanceof RewardedInterstitialSignalRequest ? j53.k : signalRequest instanceof SwipeableInterstitialSignalRequest ? j53.l : j53.d;
    }
}
