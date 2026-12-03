package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kg3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public kg3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        bu3 bu3Var = (bu3) this.a.get();
        ex0 ex0Var = (ex0) this.b.get();
        SignalRequest signalRequest = (SignalRequest) this.c.get();
        bu3Var.getClass();
        ex0Var.getClass();
        signalRequest.getClass();
        lg3 lg3Var = lg3.a;
        qf3 qf3Var = qf3.b;
        ph3 ph3Var = ph3.a;
        bu3Var.getClass();
        return new pu(bu3Var, qf3Var, ph3Var, defpackage.xn3.a(ex0Var, y11.TRUSTLESS_TOKEN), new hg3(ex0Var, signalRequest));
    }
}
