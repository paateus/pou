package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class v3 extends jw2 {
    public fz2 E;
    public cz2 F;

    public v3(App app, zp2 zp2Var, g33 g33Var, j60 j60Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getResources().getString(xz1.g) + "!", true);
        this.F = new cz2("Adult Potion", 25, -3326005, app.z);
    }

    @Override // defpackage.jw2
    public int B() {
        return -16777216;
    }

    @Override // defpackage.jw2
    public int C() {
        return 8;
    }

    @Override // defpackage.j60
    public boolean a(boolean z) {
        return true;
    }

    @Override // defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.E.a(canvas);
        this.F.b(canvas);
    }

    @Override // defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (!this.F.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        ((m42) this.e).y0(3);
        if (this.b.G.f(7).i() > 0) {
            this.b.t0.d(7);
            ((m42) this.e).i0();
            this.e.j();
        } else {
            g33 g33Var = this.e;
            g33Var.I(new qt1(this.a, this.b, g33Var, this));
        }
        return true;
    }

    @Override // defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        fz2 fz2Var = new fz2(this.a.getResources().getString(xz1.h) + " " + this.a.getResources().getString(xz1.i), (this.p - this.n) - (this.m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -256, 6.0f, -16777216, this.a.z);
        this.E = fz2Var;
        fz2Var.c(this.n + this.m, G().c + (this.d * 40.0f));
        fz2 fz2Var2 = this.E;
        float fB = fz2Var2.b + fz2Var2.b() + this.l;
        float f = this.q;
        float fMax = Math.max(fB, f - ((f - this.o) * 0.22f));
        cz2 cz2Var = this.F;
        cz2Var.h(this.r - (cz2Var.l / 2.0f), fMax);
    }

    @Override // defpackage.jw2
    public int y() {
        return -31104;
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
