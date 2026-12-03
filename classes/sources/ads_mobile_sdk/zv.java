package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zv implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public zv(pu3 pu3Var, defpackage.vl3 vl3Var, vh1 vh1Var, defpackage.vl3 vl3Var2) {
        this.a = pu3Var;
        this.b = vl3Var;
        this.c = vh1Var;
        this.d = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new yv((j53) this.a.get(), (pn) this.b.get(), (BaseRequest) this.c.get(), (o00) this.d.get());
    }
}
