package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class fn2 extends l60 {
    public en2 j;
    public ln2 k;
    public ez2 l;
    public ez2 m;
    public dz2 n;
    public dz2 o;
    public boolean p;

    public fn2(fn1 fn1Var, en2 en2Var, ln2 ln2Var) {
        super(fn1Var, 440.0f, 110.0f);
        this.j = en2Var;
        this.k = ln2Var;
        this.l = new ez2((Bitmap) null);
        this.n = new dz2("", 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 255.0f);
        this.m = new ez2((Bitmap) null);
        this.o = new dz2("", 25.0f, -1, 4.0f, -16777216, this.b.z);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        if (this.p) {
            this.l.f(canvas);
            this.n.c(canvas);
            this.m.f(canvas);
            this.o.c(canvas);
        }
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new gn2(this.b, this.c, g33Var, this.a, this.j, this.k));
    }

    public void f() {
        dn2 dn2VarV = this.j.v();
        this.l.q(dn2VarV.r(1.0f));
        ez2 ez2Var = this.l;
        ez2Var.x(this.e * 15.0f, (this.i / 2.0f) - (ez2Var.f / 2.0f));
        this.n.o(dn2VarV.t());
        dz2 dz2Var = this.n;
        ez2 ez2Var2 = this.l;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var.l(f + (20.0f * f2), (this.i / 2.0f) - (f2 * 10.0f));
        g();
        this.p = true;
    }

    public void g() {
        String strX1;
        int iF = this.j.f();
        if (this.j.m()) {
            this.m.q(dl2.q());
            this.o.o(App.X1(xz1.X3));
        } else if (this.j.l(this.c)) {
            this.m.q(dl2.h());
            int i = this.j.i();
            dz2 dz2Var = this.o;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
        } else {
            ez2 ez2Var = this.m;
            if (iF >= 0) {
                ez2Var.q(dl2.d());
                this.o.o(iF + "");
            } else {
                ez2Var.q(dl2.c());
                this.o.o(this.j.a.i());
            }
        }
        ez2 ez2Var2 = this.m;
        dz2 dz2Var2 = this.n;
        ez2Var2.x(dz2Var2.b, dz2Var2.c + (this.e * 20.0f));
        dz2 dz2Var3 = this.o;
        ez2 ez2Var3 = this.m;
        float f = ez2Var3.k + ez2Var3.e;
        float f2 = this.e;
        dz2Var3.l(f + (5.0f * f2), (ez2Var3.l + ez2Var3.f) - (f2 * 2.0f));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
