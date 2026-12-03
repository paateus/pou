package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hg3 extends t71 implements lm0 {
    public final /* synthetic */ ex0 a;
    public final /* synthetic */ SignalRequest b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hg3(ex0 ex0Var, SignalRequest signalRequest) {
        super(0);
        this.a = ex0Var;
        this.b = signalRequest;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.a.U().contains(String.valueOf(this.b.D().getNumber())));
    }
}
