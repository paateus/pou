package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import defpackage.bq3;
import defpackage.fd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gs0 implements fd4, bq3 {
    public final BaseRequest a;
    public final ls0 b;
    public final i2 c;
    public final o20 d;

    public gs0(BaseRequest baseRequest, ls0 ls0Var, i2 i2Var, o20 o20Var) {
        baseRequest.getClass();
        ls0Var.getClass();
        i2Var.getClass();
        o20Var.getClass();
        this.a = baseRequest;
        this.b = ls0Var;
        this.c = i2Var;
        this.d = o20Var;
    }

    @Override // defpackage.bq3
    public final Object a(RewardItem rewardItem, r10 r10Var) {
        Object objA = this.b.a("generateEventId");
        String string = objA != null ? objA.toString() : null;
        if (string == null) {
            return j03.a;
        }
        String strS = this.a.s();
        if (strS == null) {
            return j03.a;
        }
        Bundle bundleA = defpackage.go.a(xx2.a("_ai", strS), xx2.a("reward_type", rewardItem.getType()), xx2.a("reward_value", fn.c(rewardItem.getAmount())));
        Bundle bundle = this.c.q;
        is0 is0Var = is0.b;
        bundle.putBundle("_ar", bundleA);
        o20 o20Var = this.d;
        fs0 fs0Var = new fs0(this, bundle, string, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(fs0Var, null), 2, (Object) null);
        return j03.a;
    }

    @Override // defpackage.fd4
    public final Object b(boolean z, r10 r10Var) {
        String strS = this.a.s();
        if (strS == null) {
            return j03.a;
        }
        o20 o20Var = this.d;
        es0 es0Var = new es0(this, strS, z, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(es0Var, null), 2, (Object) null);
        return j03.a;
    }
}
