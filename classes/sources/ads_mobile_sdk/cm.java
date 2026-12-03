package ads_mobile_sdk;

import android.content.Context;
import defpackage.d94;
import defpackage.pu3;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cm implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public cm(vh1 vh1Var, ol0 ol0Var, defpackage.vl3 vl3Var) {
        this.a = vh1Var;
        this.b = ol0Var;
        this.c = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new bm((Context) this.a.get(), (z94) this.b.get(), (d94) this.c.get());
    }
}
