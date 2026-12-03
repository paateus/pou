package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class uf1 extends ew {
    public rf1 o;
    public ut1 p;
    public ez2 q;
    public dz2 r;
    public dz2 s;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            uf1.this.g();
        }
    }

    public uf1(fn1 fn1Var, rf1 rf1Var, ut1 ut1Var) {
        super(fn1Var, 215, 100, mw.c(rf1Var.n()), false);
        this.o = rf1Var;
        this.p = ut1Var;
        dz2 dz2Var = new dz2(rf1Var.o(((j60) fn1Var).a), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.r = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        String strX1;
        if (this.o.i() > 0 || this.o.e.d() == 0) {
            this.q = new ez2(dl2.q());
            this.s = new dz2(App.X1(xz1.X3), 25.0f, -1, 4.0f, -16777216, this.b.z);
        } else {
            rf1 rf1Var = this.o;
            if (rf1Var.k) {
                this.q = new ez2(dl2.h());
                if (this.o.f.d() > zp2.w0.d()) {
                    strX1 = App.X1(xz1.U5);
                } else {
                    strX1 = App.X1(xz1.Q2) + " " + this.o.f.d();
                }
                this.s = new dz2(strX1, 25.0f, -1, 4.0f, -16777216, this.b.z);
            } else if (rf1Var.e.d() > 0) {
                this.q = new ez2(dl2.d());
                this.s = new dz2(this.o.e.d() + "", 25.0f, -1, 4.0f, -16777216, this.b.z);
            } else {
                this.q = new ez2(dl2.c());
                this.s = new dz2(this.o.m, 25.0f, -1, 4.0f, -16777216, this.b.z);
            }
        }
        ez2 ez2Var = this.q;
        dz2 dz2Var = this.r;
        ez2Var.x(dz2Var.b, dz2Var.c + (this.e * 20.0f));
        dz2 dz2Var2 = this.s;
        ez2 ez2Var2 = this.q;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var2.l(f + (5.0f * f2), (ez2Var2.l + ez2Var2.f) - (f2 * 2.0f));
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
        rf1 rf1Var = this.o;
        boolean z = rf1Var.k;
        g33 g33Var = this.d;
        if (z) {
            g33Var.I(new c01(this.b, this.c, g33Var, this.a, new ml2(rf1Var, new a())));
        } else {
            g33Var.I(new vf1(this.b, this.c, g33Var, this.a, rf1Var, this.p));
        }
    }
}
