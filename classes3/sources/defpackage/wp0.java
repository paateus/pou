package defpackage;

import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wp0 extends ew {
    public tp0 o;
    public ez2 p;
    public dz2 q;
    public dz2 r;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ll2 {
        public a() {
        }

        @Override // defpackage.ll2
        public void a() {
            wp0.this.g();
        }
    }

    public wp0(fn1 fn1Var, tp0 tp0Var) {
        super(fn1Var, 215, 100, mw.c(tp0Var.m()), false);
        this.o = tp0Var;
        dz2 dz2Var = new dz2(((j60) fn1Var).a.b2(mw.f(tp0Var.m())), 30.0f, -1, 5.0f, -16777216, ((j60) fn1Var).a.z);
        this.q = dz2Var;
        float f = this.e;
        dz2Var.l(f * 10.0f, (this.i / 2.0f) - (f * 10.0f));
        g();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void g() {
        String strX1;
        if (this.o.i() > 0 || this.o.e.d() == 0) {
            this.p = new ez2(dl2.q());
            this.r = new dz2(App.X1(xz1.X3), 20.0f, -1, 4.0f, -16777216, this.b.z);
        } else {
            tp0 tp0Var = this.o;
            if (tp0Var.k) {
                this.p = new ez2(dl2.h());
                if (this.o.f.d() > zp2.w0.d()) {
                    strX1 = App.X1(xz1.U5);
                } else {
                    strX1 = App.X1(xz1.Q2) + " " + this.o.f.d();
                }
                this.r = new dz2(strX1, 20.0f, -1, 4.0f, -16777216, this.b.z);
            } else if (tp0Var.e.d() > 0) {
                this.p = new ez2(dl2.d());
                this.r = new dz2(this.o.e.d() + "", 20.0f, -1, 4.0f, -16777216, this.b.z);
            } else {
                this.p = new ez2(dl2.c());
                this.r = new dz2(this.o.m, 20.0f, -1, 4.0f, -16777216, this.b.z);
            }
        }
        ez2 ez2Var = this.p;
        dz2 dz2Var = this.q;
        ez2Var.x(dz2Var.b, dz2Var.c + (this.e * 10.0f));
        dz2 dz2Var2 = this.r;
        ez2 ez2Var2 = this.p;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var2.l(f + (5.0f * f2), (ez2Var2.l + ez2Var2.f) - (f2 * 6.0f));
    }

    @Override // defpackage.ew, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.q.c(canvas);
        this.p.f(canvas);
        this.r.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        tp0 tp0Var = this.o;
        boolean z = tp0Var.k;
        zn1 zn1Var = this.d;
        if (z) {
            zn1Var.I(new c01(this.b, this.c, zn1Var, this.a, new ml2(tp0Var, new a())));
        } else {
            zn1Var.I(new xp0(this.b, this.c, zn1Var, this.a, tp0Var));
        }
    }
}
