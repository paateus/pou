package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xm0 extends t71 implements lm0 {
    public final /* synthetic */ an0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xm0(an0 an0Var) {
        super(0);
        this.a = an0Var;
    }

    public final Object invoke() {
        return Boolean.valueOf(this.a.e.hasSystemFeature("com.google.android.feature.services_updater") && this.a.e.hasSystemFeature("cn.google.services"));
    }
}
