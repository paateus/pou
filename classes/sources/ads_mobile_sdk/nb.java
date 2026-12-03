package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class nb implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public nb(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, pu3 pu3Var, vh1 vh1Var, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = pu3Var;
        this.d = vh1Var;
        this.e = vl3Var3;
        this.f = vl3Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new mb((Optional) this.a.get(), (Optional) this.b.get(), (j53) this.c.get(), (Context) this.d.get(), (ex0) this.e.get(), (ao0) this.f.get());
    }
}
