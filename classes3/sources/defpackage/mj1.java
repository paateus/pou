package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mj1 extends l60 {
    public lj1 j;
    public tj1 k;
    public ez2 l;
    public ez2 m;
    public ez2 n;
    public dz2 o;
    public dz2 p;

    public mj1(fn1 fn1Var, lj1 lj1Var, tj1 tj1Var) {
        super(fn1Var, 440.0f, 170.0f);
        this.j = lj1Var;
        this.k = tj1Var;
        this.l = new ez2((Bitmap) null);
        this.m = new ez2((Bitmap) null).o();
        this.o = new dz2(lj1Var.v().r(), 30.0f, -1, 5.0f, -16777216, this.b.z, this.e * 235.0f);
        this.n = new ez2((Bitmap) null);
        this.p = new dz2("", 25.0f, -1, 4.0f, -16777216, this.b.z);
        this.o.l(this.e * 200.0f, this.i / 2.0f);
        g();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.l.f(canvas);
        this.m.f(canvas);
        this.o.c(canvas);
        this.n.f(canvas);
        this.p.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new nj1(this.b, this.c, g33Var, this.a, this.j, this.k));
    }

    public void f(Bitmap bitmap, float f) {
        kj1 kj1VarV = this.j.v();
        this.l.q(bitmap);
        this.l.s(this.e * 100.0f, this.i / 2.0f);
        this.m.q(kj1VarV.o(f));
        this.m.x((this.l.i() - this.m.g) + (kj1VarV.s() * this.e * f), this.l.j() + (kj1VarV.t() * this.e * f));
    }

    public void g() {
        String strX1;
        int iF = this.j.f();
        if (this.j.m()) {
            this.n.q(dl2.q());
            this.p.o(App.X1(xz1.X3));
        } else if (this.j.l(this.c)) {
            this.n.q(dl2.h());
            int i = this.j.i();
            dz2 dz2Var = this.p;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
        } else {
            ez2 ez2Var = this.n;
            if (iF >= 0) {
                ez2Var.q(dl2.d());
                this.p.o(iF + "");
            } else {
                ez2Var.q(dl2.c());
                this.p.o(this.j.a.i());
            }
        }
        ez2 ez2Var2 = this.n;
        dz2 dz2Var2 = this.o;
        ez2Var2.x(dz2Var2.b, dz2Var2.c + (this.e * 20.0f));
        dz2 dz2Var3 = this.p;
        ez2 ez2Var3 = this.n;
        float f = ez2Var3.k + ez2Var3.e;
        float f2 = this.e;
        dz2Var3.l(f + (5.0f * f2), (ez2Var3.l + ez2Var3.f) - (f2 * 2.0f));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
