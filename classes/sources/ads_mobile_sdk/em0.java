package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class em0 extends lt2 implements bn0 {
    public final /* synthetic */ fm0 a;
    public final /* synthetic */ RewardItem b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public em0(r10 r10Var, fm0 fm0Var, RewardItem rewardItem) {
        super(2, r10Var);
        this.a = fm0Var;
        this.b = rewardItem;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new em0(r10Var, this.a, this.b);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new em0((r10) obj2, this.a, this.b).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        OnUserEarnedRewardListener onUserEarnedRewardListener;
        xz0.f();
        n32.b(obj);
        fm0 fm0Var = this.a;
        synchronized (fm0Var) {
            onUserEarnedRewardListener = fm0Var.o;
        }
        if (onUserEarnedRewardListener != null) {
            onUserEarnedRewardListener.a(this.b);
        }
        return j03.a;
    }
}
