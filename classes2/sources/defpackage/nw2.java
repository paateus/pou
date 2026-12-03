package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class nw2 extends j60 {
    public ez2 A;
    public ez2 B;
    public boolean C;
    public ao0 x;
    public dz2 y;
    public fz2 z;

    public nw2(App app, zp2 zp2Var, g33 g33Var, ao0 ao0Var) {
        super(app, zp2Var, g33Var, null, true);
        this.x = ao0Var;
        this.C = app.t1();
        dz2 dz2Var = new dz2(app.getResources().getString(xz1.g6), 40.0f, -1, 8.0f, -65536, app.z);
        this.y = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        ez2 ez2Var = new ez2(zp2Var.L.b.o(app));
        this.A = ez2Var;
        ez2Var.p(Boolean.valueOf(!this.C));
        this.A.o();
        ez2 ez2Var2 = new ez2(this.C ? n23.t("potions/4_ad.png") : zp2Var.G.f(4).l(app));
        this.B = ez2Var2;
        ez2Var2.p(Boolean.TRUE);
        this.B.o();
    }

    @Override // defpackage.j60
    public boolean a(boolean z) {
        return true;
    }

    @Override // defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.y.c(canvas);
        this.z.a(canvas);
        this.A.f(canvas);
        this.B.f(canvas);
    }

    @Override // defpackage.j60
    public boolean q(float f, float f2) {
        if (this.A.k(f, f2, false)) {
            this.a.m.d(ap2.B);
            g33 g33Var = this.e;
            if (g33Var instanceof m42) {
                ((m42) g33Var).y0(5);
                this.e.j();
            } else {
                AppView.p(5, this.b, null);
            }
            return true;
        }
        if (!this.B.k(f, f2, false)) {
            return false;
        }
        this.a.m.d(ap2.B);
        if (this.C && this.a.t1()) {
            this.e.I(this.x);
            this.a.Z3(40);
        } else {
            g33 g33Var2 = this.e;
            if (g33Var2 instanceof m42) {
                ((m42) g33Var2).y0(3);
                this.e.j();
                y();
            } else {
                AppView.p(3, this.b, new h33() { // from class: mw2
                    @Override // defpackage.h33
                    public final void a(g33 g33Var3) {
                        this.a.x(g33Var3);
                    }
                });
            }
        }
        return true;
    }

    @Override // defpackage.j60
    public void s() {
        super.s();
        float f = this.p - this.n;
        float f2 = this.q;
        float f3 = this.o;
        float f4 = f2 - f3;
        this.y.l(this.r, f3 + (0.15f * f4));
        fz2 fz2Var = new fz2(this.a.getResources().getString(xz1.h6), f - (this.m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -1, 5.0f, -16777216, this.a.z);
        this.z = fz2Var;
        fz2Var.c(this.m, this.y.c + (this.d * 20.0f));
        ez2 ez2Var = this.A;
        ez2Var.x((this.r - (this.d * 20.0f)) - ez2Var.e, this.o + (f4 * 0.68f));
        this.B.x(this.r + (this.d * 20.0f), this.A.l);
    }

    @Override // defpackage.j60
    public void u(double d) {
        this.A.B(d);
        this.B.B(d);
    }

    public final /* synthetic */ void x(g33 g33Var) {
        y();
    }

    public final void y() {
        ar2 ar2VarR = this.b.t0.r(4);
        zp2 zp2Var = this.b;
        if (ar2VarR != null) {
            zp2Var.t0.d(4);
            ((m42) AppView.s).i0();
        } else if (zp2Var.t0.r(8) != null) {
            this.b.t0.d(8);
            ((m42) AppView.s).i0();
        } else {
            g33 g33Var = AppView.s;
            g33Var.I(new qt1(this.a, this.b, g33Var, (j60) null));
        }
    }

    @Override // defpackage.j60
    public void p() {
    }

    @Override // defpackage.j60
    public void n(float f, float f2) {
    }

    @Override // defpackage.j60
    public void j(float f, float f2, float f3, float f4) {
    }
}
