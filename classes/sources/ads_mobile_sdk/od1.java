package ads_mobile_sdk;

import com.google.gson.Gson;
import defpackage.d94;
import defpackage.pu3;
import defpackage.vf4;
import defpackage.zd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class od1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public od1(ol0 ol0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        vf4 vf4Var = zd4.a;
        this.a = ol0Var;
        this.b = vl3Var;
        this.c = vf4Var;
        this.d = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new nd1((if1) this.a.get(), (d94) this.b.get(), (Gson) this.c.get(), (ex0) this.d.get());
    }
}
