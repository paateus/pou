package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class s62 extends l60 {
    public p62 j;
    public ez2 k;
    public ez2 l;
    public dz2 m;
    public dz2 n;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            s62.this.g();
        }
    }

    public s62(fn1 fn1Var, p62 p62Var) {
        super(fn1Var, 440.0f, 140.0f);
        this.j = p62Var;
        this.k = new ez2((Bitmap) null);
        dz2 dz2Var = new dz2(p62Var.p(), 40.0f, -1, 8.0f, -16777216, ((j60) fn1Var).a.z);
        this.m = dz2Var;
        float f = this.e;
        dz2Var.l(20.0f * f, (this.i / 2.0f) - (f * 10.0f));
        g();
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.k.f(canvas);
        this.m.c(canvas);
        this.l.f(canvas);
        this.n.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        p62 p62Var = this.j;
        boolean z = p62Var.k;
        zn1 zn1Var = this.d;
        if (z) {
            zn1Var.I(new c01(this.b, this.c, zn1Var, this.a, new ml2(p62Var, new a())));
        } else {
            zn1Var.I(new t62(this.b, this.c, zn1Var, this.a, p62Var));
        }
    }

    public void f() {
        this.k.q(this.j.r(this.b));
        this.k.s(this.h / 2.0f, this.i / 2.0f);
    }

    public void g() {
        String strX1;
        if (this.j.i() > 0 || this.j.e.d() == 0) {
            this.l = new ez2(dl2.q());
            this.n = new dz2(App.X1(xz1.X3), 25.0f, -1, 4.0f, -16777216, this.b.z);
        } else {
            p62 p62Var = this.j;
            if (p62Var.k) {
                this.l = new ez2(dl2.h());
                if (this.j.f.d() > zp2.w0.d()) {
                    strX1 = App.X1(xz1.U5);
                } else {
                    strX1 = App.X1(xz1.Q2) + " " + this.j.f.d();
                }
                this.n = new dz2(strX1, 25.0f, -1, 4.0f, -16777216, this.b.z);
            } else if (p62Var.e.d() > 0) {
                this.l = new ez2(dl2.d());
                this.n = new dz2(this.j.e.d() + "", 25.0f, -1, 4.0f, -16777216, this.b.z);
            } else {
                this.l = new ez2(dl2.c());
                this.n = new dz2(this.j.m, 25.0f, -1, 4.0f, -16777216, this.b.z);
            }
        }
        ez2 ez2Var = this.l;
        dz2 dz2Var = this.m;
        ez2Var.x(dz2Var.b, dz2Var.c + (this.e * 20.0f));
        dz2 dz2Var2 = this.n;
        ez2 ez2Var2 = this.l;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var2.l(f + (5.0f * f2), (ez2Var2.l + ez2Var2.f) - (f2 * 2.0f));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
