package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class on1 extends l60 {
    public ArrayList j;
    public nn1 k;
    public ut1 l;
    public ez2 m;
    public ez2 n;
    public dz2 o;
    public dz2 p;

    public on1(fn1 fn1Var, ArrayList arrayList, nn1 nn1Var, ut1 ut1Var) {
        super(fn1Var, 440.0f, nn1Var.v().n().l());
        this.j = arrayList;
        this.k = nn1Var;
        this.l = ut1Var;
        this.m = new ez2((Bitmap) null);
        dz2 dz2Var = new dz2(nn1Var.v().t(), 26.0f, -1, 5.0f, -16777216, ((j60) fn1Var).a.z, this.e * 205.0f);
        this.o = dz2Var;
        dz2Var.l(this.e * 220.0f, this.i / 2.0f);
        this.n = new ez2((Bitmap) null);
        this.p = new dz2("", 25.0f, -1, 4.0f, -16777216, this.b.z);
        g();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.m.f(canvas);
        this.o.c(canvas);
        this.n.f(canvas);
        this.p.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new pn1(this.b, this.c, g33Var, this.a, this.j, this.k, this.l));
    }

    public void f(ut1 ut1Var) {
        this.m.q(this.k.v().u(this.b, this.c, ut1Var, 0.48f, this.k));
        ez2 ez2Var = this.m;
        float fMax = Math.max(this.e * 100.0f, ez2Var.g);
        ez2 ez2Var2 = this.m;
        ez2Var.x(fMax - ez2Var2.g, (this.i - (this.e * 10.0f)) - ez2Var2.f);
    }

    public void g() {
        String strX1;
        int iF = this.k.f();
        if (this.k.m()) {
            this.n.q(dl2.q());
            this.p.o(App.X1(xz1.X3));
        } else if (this.k.l(this.c)) {
            this.n.q(dl2.h());
            int i = this.k.i();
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
                this.p.o(this.k.a.i());
            }
        }
        ez2 ez2Var2 = this.n;
        dz2 dz2Var2 = this.o;
        ez2Var2.x(dz2Var2.b, dz2Var2.c + (this.e * 10.0f));
        dz2 dz2Var3 = this.p;
        ez2 ez2Var3 = this.n;
        float f = ez2Var3.k + ez2Var3.e;
        float f2 = this.e;
        dz2Var3.l(f + (5.0f * f2), (ez2Var3.l + ez2Var3.f) - (f2 * 6.0f));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
