package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lo2 extends l60 {
    public jo2 j;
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
            lo2.this.h();
        }
    }

    public lo2(fn1 fn1Var, jo2 jo2Var) {
        super(fn1Var, 440.0f, 110.0f);
        this.j = jo2Var;
        this.k = new ez2((Bitmap) null);
        dz2 dz2Var = new dz2(jo2Var.n(((j60) fn1Var).a), 26.0f, -1, 5.0f, -16777216, ((j60) fn1Var).a.z);
        this.m = dz2Var;
        dz2Var.l(this.e * 120.0f, this.i / 2.0f);
        h();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        String strX1;
        if (this.j.i() > 0 || this.j.e.d() == 0) {
            this.l = new ez2(dl2.q());
            this.n = new dz2(App.X1(xz1.X3), 20.0f, -1, 4.0f, -16777216, this.b.z);
        } else {
            jo2 jo2Var = this.j;
            if (jo2Var.k) {
                this.l = new ez2(dl2.h());
                if (this.j.f.d() > zp2.w0.d()) {
                    strX1 = App.X1(xz1.U5);
                } else {
                    strX1 = App.X1(xz1.Q2) + " " + this.j.f.d();
                }
                this.n = new dz2(strX1, 20.0f, -1, 4.0f, -16777216, this.b.z);
            } else if (jo2Var.e.d() > 0) {
                this.l = new ez2(dl2.d());
                this.n = new dz2(this.j.e.d() + "", 20.0f, -1, 4.0f, -16777216, this.b.z);
            } else {
                this.l = new ez2(dl2.c());
                this.n = new dz2(this.j.m, 20.0f, -1, 4.0f, -16777216, this.b.z);
            }
        }
        ez2 ez2Var = this.l;
        dz2 dz2Var = this.m;
        ez2Var.x(dz2Var.b, dz2Var.c + (this.e * 10.0f));
        dz2 dz2Var2 = this.n;
        ez2 ez2Var2 = this.l;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var2.l(f + (5.0f * f2), (ez2Var2.l + ez2Var2.f) - (f2 * 6.0f));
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
        jo2 jo2Var = this.j;
        boolean z = jo2Var.k;
        g33 g33Var = this.d;
        if (z) {
            g33Var.I(new c01(this.b, this.c, g33Var, this.a, new ml2(jo2Var, new a())));
        } else {
            g33Var.I(new mo2(this.b, this.c, g33Var, this.a, jo2Var));
        }
    }

    public void g() {
        this.k.q(this.j.k(this.b));
        this.k.s(this.e * 60.0f, this.i / 2.0f);
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
