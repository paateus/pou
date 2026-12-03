package ads_mobile_sdk;

import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jg3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;

    public jg3(gg3 gg3Var, defpackage.vl3 vl3Var) {
        this.a = gg3Var;
        this.b = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        fg3 fg3Var = (fg3) this.a.get();
        ex0 ex0Var = (ex0) this.b.get();
        fg3Var.getClass();
        ex0Var.getClass();
        lg3 lg3Var = lg3.a;
        qf3 qf3Var = qf3.b;
        ph3 ph3Var = ph3.a;
        fg3Var.getClass();
        return new jb2(fg3Var, lg3Var, qf3Var, defpackage.xn3.a(ex0Var, y11.AD_RESPONSE_ENCRYPTION_KEY));
    }
}
