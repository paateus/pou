package defpackage;

import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fo0 extends wx0 {
    public do0 l;

    public fo0(fn1 fn1Var, do0 do0Var) {
        super(fn1Var, null, "");
        this.l = do0Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        xo0 xo0Var = this.c.K;
        int i = xo0Var.d;
        if (i == 0 || this.l.o != i) {
            do0 do0Var = this.l;
            int i2 = i + 1;
            xo0Var.d = i2;
            do0Var.o = i2;
        }
        final xn0 xn0VarV = this.l.v();
        if (!xn0VarV.D()) {
            if (xn0VarV.F()) {
                AppView.n(this.l, this.c);
                return;
            } else {
                xn0VarV.I(this.b, this.c, this.l);
                return;
            }
        }
        if (!xn0VarV.B()) {
            g33 g33Var = this.d;
            if (g33Var.b > g33Var.c) {
                AppView.p(4, this.c, new h33() { // from class: eo0
                    public final void a(g33 g33Var2) {
                        this.a.i(xn0VarV, g33Var2);
                    }
                });
                return;
            }
        }
        g33 g33Var2 = this.d;
        g33Var2.I(xn0VarV.s(this.b, this.c, g33Var2, this.l, (go0) null));
    }

    public final /* synthetic */ void i(xn0 xn0Var, g33 g33Var) {
        g33Var.I(xn0Var.s(this.b, this.c, g33Var, this.l, (go0) null));
    }

    public void j() {
        f(this.l.v().y());
        g(this.l.v().w());
    }
}
