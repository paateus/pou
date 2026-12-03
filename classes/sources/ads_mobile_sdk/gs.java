package ads_mobile_sdk;

import android.app.Activity;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class gs extends eq {
    public final un1 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gs(un1 un1Var) {
        super(un1Var);
        un1Var.getClass();
        this.b = un1Var;
    }

    public final void show(Activity activity, OnUserEarnedRewardListener onUserEarnedRewardListener) {
        activity.getClass();
        onUserEarnedRewardListener.getClass();
        un1 un1Var = this.b;
        un1Var.getClass();
        activity.getClass();
        onUserEarnedRewardListener.getClass();
        fm0 fm0VarJ = un1Var.j();
        synchronized (fm0VarJ) {
            fm0VarJ.o = onUserEarnedRewardListener;
            j03 j03Var = j03.a;
        }
        un1Var.a(activity);
    }
}
