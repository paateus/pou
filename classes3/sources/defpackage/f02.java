package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class f02 extends q71 {
    public a23 p;

    public f02(fn1 fn1Var, a23 a23Var) {
        super(fn1Var, 440, 100, ((j60) fn1Var).a.getString(xz1.R4), n23.t("icons/refresh.png"), true);
        this.p = a23Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        a23 a23Var = this.p;
        App app = this.b;
        if (a23Var != null) {
            app.h.K(a23Var);
        } else {
            app.h.n0();
        }
    }

    @Override // defpackage.q71, defpackage.l60
    public void e(double d) {
    }
}
