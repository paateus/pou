package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qo1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public qo1(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, vh1 vh1Var, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, kf0 kf0Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vh1Var;
        this.d = vl3Var3;
        this.e = vl3Var4;
        this.f = kf0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new po1((BaseRequest) this.a.get(), (l43) this.b.get(), (Context) this.c.get(), (f0) this.d.get(), (hm0) this.e.get(), this.f);
    }
}
