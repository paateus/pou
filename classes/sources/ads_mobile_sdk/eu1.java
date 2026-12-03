package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eu1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;

    public eu1(vh1 vh1Var, defpackage.vl3 vl3Var, ol0 ol0Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = ol0Var;
        this.d = vl3Var2;
        this.e = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new du1((Context) this.a.get(), (String) this.b.get(), (g30) this.c.get(), (o21) this.d.get(), (ex0) this.e.get());
    }
}
