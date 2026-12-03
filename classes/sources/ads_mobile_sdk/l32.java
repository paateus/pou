package ads_mobile_sdk;

import android.content.Context;
import defpackage.pu3;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l32 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public l32(vh1 vh1Var, defpackage.vl3 vl3Var, ol0 ol0Var) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = ol0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new k32((Context) this.a.get(), (ex0) this.b.get(), (z94) this.c.get());
    }
}
