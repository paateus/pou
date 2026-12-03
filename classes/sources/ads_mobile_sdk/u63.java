package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import defpackage.h74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u63 extends gs implements RewardedAd {
    public final tn3 c;
    public static final /* synthetic */ v61[] e = {sv3.a(u63.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/rewarded/RewardedAdEventCallback;", 0)};
    public static final h74 d = new h74();

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u63(un1 un1Var) {
        super(un1Var);
        un1Var.getClass();
        this.c = new tn3(new t63(un1Var), null);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAd
    public final void setAdEventCallback(RewardedAdEventCallback rewardedAdEventCallback) {
        this.c.setValue(this, e[0], rewardedAdEventCallback);
    }
}
