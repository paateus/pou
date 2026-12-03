package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uk0 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public uk0(vh1 vh1Var, ol0 ol0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, vh1 vh1Var2, vh1 vh1Var3, defpackage.vl3 vl3Var3) {
        this.a = vh1Var;
        this.b = ol0Var;
        this.c = vl3Var;
        this.d = vl3Var2;
        this.e = vh1Var2;
        this.f = vh1Var3;
        this.g = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Context context = (Context) this.a.get();
        o20 o20Var = (o20) this.b.get();
        ok0 ok0Var = (ok0) this.c.get();
        ex0 ex0Var = (ex0) this.d.get();
        BaseRequest baseRequest = (BaseRequest) this.e.get();
        i2 i2Var = (i2) this.f.get();
        ks3 ks3Var = (ks3) this.g.get();
        context.getClass();
        o20Var.getClass();
        ok0Var.getClass();
        ex0Var.getClass();
        baseRequest.getClass();
        i2Var.getClass();
        ks3Var.getClass();
        return new tk0(context, o20Var, ok0Var, ex0Var, baseRequest.s(), i2Var.z, i2Var.A, ks3Var);
    }
}
