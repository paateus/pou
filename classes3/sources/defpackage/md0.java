package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class md0 extends ew {
    public ld0 o;
    public td0 p;
    public ez2 q;
    public dz2 r;
    public dz2 s;

    public md0(fn1 fn1Var, ld0 ld0Var, td0 td0Var) {
        super(fn1Var, 215, 100, ld0Var.v().n() - 16777216, false);
        this.o = ld0Var;
        this.p = td0Var;
        dz2 dz2Var = new dz2(ld0Var.v().p(), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.r = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
        this.q = new ez2((Bitmap) null);
        this.s = new dz2("", 25.0f, -1, 4.0f, -16777216, this.b.z);
        f();
    }

    @Override // defpackage.ew, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.r.c(canvas);
        this.q.f(canvas);
        this.s.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new nd0(this.b, this.c, g33Var, this.a, this.o, this.p));
    }

    public void f() {
        String strX1;
        int iF = this.o.f();
        if (this.o.m()) {
            this.q.q(dl2.q());
            this.s.o(App.X1(xz1.X3));
        } else if (this.o.l(this.c)) {
            this.q.q(dl2.h());
            int i = this.o.i();
            dz2 dz2Var = this.s;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
        } else {
            ez2 ez2Var = this.q;
            if (iF >= 0) {
                ez2Var.q(dl2.d());
                this.s.o(iF + "");
            } else {
                ez2Var.q(dl2.c());
                this.s.o(this.o.a.i());
            }
        }
        ez2 ez2Var2 = this.q;
        dz2 dz2Var2 = this.r;
        ez2Var2.x(dz2Var2.b, dz2Var2.c + (this.e * 20.0f));
        dz2 dz2Var3 = this.s;
        ez2 ez2Var3 = this.q;
        float f = ez2Var3.k + ez2Var3.e;
        float f2 = this.e;
        dz2Var3.l(f + (5.0f * f2), (ez2Var3.l + ez2Var3.f) - (f2 * 2.0f));
    }
}
