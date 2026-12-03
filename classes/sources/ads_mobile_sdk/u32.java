package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.gson.JsonObject;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u32 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;
    public final defpackage.vl3 h;

    public u32(defpackage.vl3 vl3Var, ol0 ol0Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, defpackage.vl3 vl3Var6, pu3 pu3Var) {
        this.a = vl3Var;
        this.b = ol0Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
        this.e = vl3Var4;
        this.f = vl3Var5;
        this.g = vl3Var6;
        this.h = pu3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new t32((o20) this.a.get(), (o20) this.b.get(), (s02) this.c.get(), (ex0) this.d.get(), (hl1) this.e.get(), (t22) this.f.get(), (BaseRequest) this.g.get(), (JsonObject) this.h.get());
    }
}
