package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k93 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public k93(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, c93 c93Var, pu3 pu3Var, vh1 vh1Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = c93Var;
        this.e = pu3Var;
        this.f = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new j93((ex0) this.a.get(), (Optional) this.b.get(), (Optional) this.c.get(), (b93) this.d.get(), (j53) this.e.get(), (BaseRequest) this.f.get());
    }
}
