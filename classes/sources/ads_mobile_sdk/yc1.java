package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import defpackage.re4;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yc1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;

    public yc1(vh1 vh1Var, defpackage.vl3 vl3Var, vh1 vh1Var2, vh1 vh1Var3, defpackage.vl3 vl3Var2) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vh1Var2;
        this.d = vh1Var3;
        this.e = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new xc1((zs) this.a.get(), (re4) this.b.get(), (Map) this.c.get(), (Context) this.d.get(), (ts3) this.e.get());
    }
}
