package defpackage;

import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fy0 extends wx0 {
    public boolean l;

    public fy0(fn1 fn1Var, boolean z) {
        super(fn1Var, n23.t("icons/shops/open_door.png"), App.Y1(z ? "inside" : "outside"));
        this.l = z;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        boolean z = this.l;
        zp2 zp2Var = this.c;
        if (z) {
            AppView.p(zp2Var.e(), this.c, new h33() { // from class: dy0
                public final void a(g33 g33Var) {
                    this.a.j(g33Var);
                }
            });
        } else {
            AppView.o(zp2Var.c(), this.c.d(), this.c, new h33() { // from class: ey0
                public final void a(g33 g33Var) {
                    this.a.k(g33Var);
                }
            });
        }
    }

    public final /* synthetic */ void j(g33 g33Var) {
        g33Var.I(new el2(this.b, this.c, g33Var, null, ((m42) g33Var).x0));
    }

    public final /* synthetic */ void k(g33 g33Var) {
        g33Var.I(new el2(this.b, this.c, g33Var, null, ((zn1) g33Var).G0));
    }
}
