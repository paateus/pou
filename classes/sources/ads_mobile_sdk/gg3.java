package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gg3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public gg3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new fg3((ex0) this.a.get(), (p70) this.b.get(), (SignalRequest) this.c.get());
    }
}
