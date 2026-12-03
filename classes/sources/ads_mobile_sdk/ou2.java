package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import defpackage.re4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ou2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public ou2(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, vh1 vh1Var, defpackage.vl3 vl3Var3) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vh1Var;
        this.d = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new nu2((zs) this.a.get(), (re4) this.b.get(), (Context) this.c.get(), (ts3) this.d.get());
    }
}
