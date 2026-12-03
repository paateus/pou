package defpackage;

import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class am0 extends wx0 {
    public am0(fn1 fn1Var) {
        super(fn1Var, n23.t("icons/phone/friends.png"), ((j60) fn1Var).a.getString(xz1.r1));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void i(g33 g33Var, App app, zp2 zp2Var, o1 o1Var) {
        g33Var.I(new wl0(app, zp2Var, g33Var, this.a, o1Var, true, null));
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        final App app = this.b;
        final zp2 zp2Var = this.c;
        final g33 g33Var = this.d;
        app.m.d(ap2.B);
        y13 y13Var = zp2Var.b;
        if (y13Var == null) {
            app.h.V(zp2Var, g33Var, this.a, new p1() { // from class: zl0
                @Override // defpackage.p1
                public final void a(o1 o1Var) {
                    this.a.i(g33Var, app, zp2Var, o1Var);
                }
            });
        } else {
            g33Var.I(new wl0(app, zp2Var, g33Var, this.a, y13Var, true, null));
        }
    }
}
