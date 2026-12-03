package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yo3 implements RewardItem {
    public final /* synthetic */ com.google.android.gms.ads.rewarded.RewardItem a;

    public yo3(com.google.android.gms.ads.rewarded.RewardItem rewardItem) {
        this.a = rewardItem;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final int getAmount() {
        return this.a.getAmount();
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem
    public final String getType() {
        return this.a.getType();
    }
}
