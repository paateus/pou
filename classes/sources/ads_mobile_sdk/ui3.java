package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ui3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public ui3(tp1 tp1Var, defpackage.vl3 vl3Var) {
        this.a = tp1Var;
        this.b = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        sp1 sp1Var = (sp1) this.a.get();
        ex0 ex0Var = (ex0) this.b.get();
        sp1Var.getClass();
        ex0Var.getClass();
        lg3 lg3Var = lg3.b;
        qf3 qf3Var = qf3.b;
        ph3 ph3Var = ph3.a;
        sp1Var.getClass();
        return new jb2(sp1Var, lg3Var, qf3Var, defpackage.xn3.a(ex0Var, y11.IS_DEVICE_HELD));
    }
}
