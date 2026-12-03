package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hs0 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public hs0(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, vh1 vh1Var, ol0 ol0Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vh1Var;
        this.d = ol0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new gs0((BaseRequest) this.a.get(), (ls0) this.b.get(), (i2) this.c.get(), (o20) this.d.get());
    }
}
