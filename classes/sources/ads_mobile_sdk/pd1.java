package ads_mobile_sdk;

import com.google.gson.Gson;
import defpackage.d94;
import defpackage.pu3;
import defpackage.vf4;
import defpackage.zd4;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pd1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;
    public final defpackage.vl3 h;
    public final defpackage.vl3 i;

    public pd1(ol0 ol0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, vh1 vh1Var2) {
        vf4 vf4Var = zd4.a;
        this.a = ol0Var;
        this.b = vl3Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
        this.e = vh1Var;
        this.f = vl3Var4;
        this.g = vf4Var;
        this.h = vl3Var5;
        this.i = vh1Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new md1((if1) this.a.get(), (j53) this.b.get(), (Optional) this.c.get(), (String) this.d.get(), ((Boolean) this.e.get()).booleanValue(), (d94) this.f.get(), (Gson) this.g.get(), (ex0) this.h.get(), (Optional) this.i.get());
    }
}
