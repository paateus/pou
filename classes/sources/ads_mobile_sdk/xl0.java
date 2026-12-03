package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdValue;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xl0 extends lt2 implements bn0 {
    public final /* synthetic */ fm0 a;
    public final /* synthetic */ AdValue b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xl0(r10 r10Var, fm0 fm0Var, AdValue adValue) {
        super(2, r10Var);
        this.a = fm0Var;
        this.b = adValue;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xl0(r10Var, this.a, this.b);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new xl0((r10) obj2, this.a, this.b).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AdEventCallback adEventCallbackF = this.a.f();
        if (adEventCallbackF != null) {
            adEventCallbackF.c(this.b);
        }
        return j03.a;
    }
}
