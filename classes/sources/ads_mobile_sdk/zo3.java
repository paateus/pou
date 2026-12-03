package ads_mobile_sdk;

import com.google.android.gms.ads.rewarded.RewardItem;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zo3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ gp3 b;
    public final /* synthetic */ RewardItem c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zo3(gp3 gp3Var, RewardItem rewardItem, r10 r10Var) {
        super(2, r10Var);
        this.b = gp3Var;
        this.c = rewardItem;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new zo3(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new zo3(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.rn3 rn3Var = this.b.d;
            yo3 yo3Var = new yo3(this.c);
            this.a = 1;
            if (rn3Var.a((com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem) yo3Var, (r10) this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
