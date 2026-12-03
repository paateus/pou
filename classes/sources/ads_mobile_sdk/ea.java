package ads_mobile_sdk;

import defpackage.nk3;
import defpackage.o44;
import defpackage.pu3;
import defpackage.qv3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ea implements pu3 {
    public final nk3 a;
    public final defpackage.vl3 b;

    public ea(nk3 nk3Var, hd0 hd0Var) {
        this.a = nk3Var;
        this.b = hd0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        nk3 nk3Var = this.a;
        qv3 qv3Var = (qv3) this.b.get();
        nk3Var.getClass();
        return (o44) defpackage.xv3.c((o44) new rd0(((qd0) qv3Var).a).f.get());
    }
}
