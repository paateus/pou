package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnAdMetadataChangedListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t63 extends t71 implements nm0 {
    public final /* synthetic */ un1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t63(un1 un1Var) {
        super(1);
        this.a = un1Var;
    }

    public final Object invoke(Object obj) {
        j03 j03Var;
        RewardedAdEventCallback rewardedAdEventCallback = (RewardedAdEventCallback) obj;
        fm0 fm0VarJ = this.a.j();
        synchronized (fm0VarJ) {
            fm0VarJ.i = rewardedAdEventCallback;
            fm0VarJ.a((AdEventCallback) rewardedAdEventCallback);
            fm0VarJ.a((OnAdMetadataChangedListener) rewardedAdEventCallback);
            j03Var = j03.a;
        }
        return j03Var;
    }
}
