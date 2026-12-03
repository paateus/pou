package ads_mobile_sdk;

import defpackage.pu3;
import defpackage.vg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ns3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;

    public ns3(ol0 ol0Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4) {
        this.a = ol0Var;
        this.b = vl3Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
        this.e = vl3Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new ms3(this.a, (defpackage.dm3) this.b.get(), (ex0) this.c.get(), (vg4) this.d.get(), (ja1) this.e.get());
    }
}
