package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class x1 extends jw2 {
    public t1 E;
    public dz2 F;
    public fz2 G;
    public fz2 H;
    public ez2 I;
    public ez2 J;
    public cz2 K;
    public boolean L;

    public x1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, t1 t1Var, boolean z) {
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.d) + "!", false, true, false, false, true);
        this.E = t1Var;
        this.L = z;
        this.I = new ez2(t1Var.c());
        this.F = new dz2("" + t1Var.d.d(), 35.0f, -256, 5.0f, -16777216, app.z);
        this.J = new ez2(n23.t("coin/coin_sm.png"));
        if (!App.B0) {
            this.K = new cz2(App.X1(xz1.F5) + "!", 30, -12124346, app.z);
        }
        if (z) {
            app.m.d(ap2.y);
        }
    }

    @Override // defpackage.jw2
    public int B() {
        return -16777216;
    }

    @Override // defpackage.jw2
    public int C() {
        return 8;
    }

    @Override // defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.I.f(canvas);
        this.G.a(canvas);
        this.J.f(canvas);
        this.F.c(canvas);
        fz2 fz2Var = this.H;
        if (fz2Var != null) {
            fz2Var.a(canvas);
        }
        cz2 cz2Var = this.K;
        if (cz2Var != null) {
            cz2Var.b(canvas);
        }
    }

    @Override // defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        cz2 cz2Var = this.K;
        if (cz2Var == null || !cz2Var.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        String str = "#Pou " + App.X1(xz1.e);
        this.a.H3(str.concat("!"), str + ": " + this.E.d() + " ^_^");
        return true;
    }

    @Override // defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        float f = this.p - this.n;
        float f2 = this.q;
        float f3 = this.o;
        float f4 = f2 - f3;
        boolean z = f >= f4;
        ez2 ez2Var = this.I;
        float f5 = this.r;
        float f6 = this.d;
        ez2Var.x(f5 - (210.0f * f6), f3 + (f6 * 80.0f));
        String strD = this.E.d();
        float f7 = f - (this.m * 2.0f);
        ez2 ez2Var2 = this.I;
        fz2 fz2Var = new fz2(strD, (f7 - ez2Var2.k) - ez2Var2.e, Layout.Alignment.ALIGN_NORMAL, 30, -1, 6.0f, -16777216, this.a.z);
        this.G = fz2Var;
        ez2 ez2Var3 = this.I;
        float f8 = ez2Var3.k + ez2Var3.e;
        float f9 = this.m;
        fz2Var.c(f8 + f9, ez2Var3.l + f9);
        this.F.l(this.r, this.o + ((z ? 0.55f : 0.5f) * f4));
        ez2 ez2Var4 = this.J;
        float f10 = this.r;
        float f11 = this.d;
        ez2Var4.x((f10 - (f11 * 10.0f)) - ez2Var4.e, this.F.c - (f11 * 25.0f));
        String strF = this.E.f(this.L);
        if (strF != null) {
            fz2 fz2Var2 = new fz2(strF, f - (this.m * 2.0f), Layout.Alignment.ALIGN_CENTER, 30, -16711936, 5.0f, -16777216, this.a.z, f4 * 0.18f);
            this.H = fz2Var2;
            float f12 = this.m;
            ez2 ez2Var5 = this.J;
            fz2Var2.c(f12, ez2Var5.l + ez2Var5.f + (this.d * 10.0f));
        }
        cz2 cz2Var = this.K;
        if (cz2Var != null) {
            cz2Var.h(this.r - (cz2Var.l / 2.0f), this.o + (f4 * 0.75f));
        }
    }

    @Override // defpackage.jw2
    public int y() {
        return -12124346;
    }

    @Override // defpackage.j60
    public void p() {
    }

    @Override // defpackage.j60
    public void u(double d) {
    }

    @Override // defpackage.j60
    public void n(float f, float f2) {
    }

    @Override // defpackage.j60
    public void j(float f, float f2, float f3, float f4) {
    }
}
