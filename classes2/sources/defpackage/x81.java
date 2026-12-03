package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class x81 extends jw2 {
    public int E;
    public dz2 F;
    public dz2 G;
    public fz2 H;
    public fz2 I;
    public ez2 J;
    public ez2 K;
    public cz2 L;

    public x81(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i, int i2) {
        super(app, zp2Var, g33Var, j60Var, true, App.X1(xz1.R2), false, true, false, false, true);
        this.E = i;
        this.J = new ez2(n23.t("achievements/Level.png"));
        dz2 dz2Var = new dz2("" + i, 35.0f, -256, 8.0f, -16777216, app.z);
        this.F = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        this.H = new fz2(App.X1(xz1.Q2) + " " + i + " !", this.d * 260.0f, Layout.Alignment.ALIGN_NORMAL, 30, -1, 6.0f, -16777216, app.z);
        StringBuilder sb = new StringBuilder("");
        sb.append(i2);
        this.G = new dz2(sb.toString(), 35.0f, -256, 5.0f, -16777216, app.z);
        this.K = new ez2(n23.t("coin/coin_sm.png"));
        if (!App.B0) {
            this.L = new cz2(App.X1(xz1.F5) + "!", 30, -12124346, app.z);
        }
        app.m.d(ap2.y);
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
        this.J.f(canvas);
        this.F.c(canvas);
        this.H.a(canvas);
        this.K.f(canvas);
        this.G.c(canvas);
        fz2 fz2Var = this.I;
        if (fz2Var != null) {
            fz2Var.a(canvas);
        }
        cz2 cz2Var = this.L;
        if (cz2Var != null) {
            cz2Var.b(canvas);
        }
    }

    @Override // defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        cz2 cz2Var = this.L;
        if (cz2Var == null || !cz2Var.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        App app = this.a;
        String str = App.X1(xz1.R2) + " #Pou!";
        StringBuilder sb = new StringBuilder();
        sb.append(App.X1(xz1.E2).replace("#", this.E + ""));
        sb.append(" #Pou");
        app.H3(str, sb.toString());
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
        ez2 ez2Var = this.J;
        float f5 = this.r;
        float f6 = this.d;
        ez2Var.x(f5 - (210.0f * f6), f3 + (f6 * 80.0f));
        dz2 dz2Var = this.F;
        ez2 ez2Var2 = this.J;
        dz2Var.l(ez2Var2.k + (ez2Var2.e / 2.0f), ez2Var2.l + (this.d * 80.0f));
        fz2 fz2Var = this.H;
        ez2 ez2Var3 = this.J;
        float f7 = ez2Var3.k + ez2Var3.e;
        float f8 = this.m;
        fz2Var.c(f7 + f8, ez2Var3.l + (f8 * 2.0f));
        this.G.l(this.r, this.o + ((z ? 0.55f : 0.5f) * f4));
        ez2 ez2Var4 = this.K;
        float f9 = this.r;
        float f10 = this.d;
        ez2Var4.x((f9 - (10.0f * f10)) - ez2Var4.e, this.G.c - (f10 * 25.0f));
        cz2 cz2Var = this.L;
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
