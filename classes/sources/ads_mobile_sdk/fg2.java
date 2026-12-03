package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fg2 implements z54 {
    public final kd2 a;
    public final String b;
    public final ex0 c;
    public final o21 d;

    public fg2(kd2 kd2Var, String str, ex0 ex0Var, o21 o21Var) {
        kd2Var.getClass();
        str.getClass();
        ex0Var.getClass();
        o21Var.getClass();
        this.a = kd2Var;
        this.b = str;
        this.c = ex0Var;
        this.d = o21Var;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.OMID;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        String strG;
        String str;
        if (bw.P(this.c.i0(), this.a.g()) && this.d.c()) {
            strG = null;
            str = null;
        } else {
            strG = this.a.g();
            str = this.c.j0() + this.b;
        }
        return new q01(new eg2(this.a.g(), strG, str));
    }
}
