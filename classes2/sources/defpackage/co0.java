package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class co0 extends jw2 {
    public fz2 E;
    public xn0 F;

    public co0(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, xn0 xn0Var) {
        super(app, zp2Var, g33Var, j60Var, true, xn0Var.w(), false, true, false, false, false);
        this.F = xn0Var;
    }

    @Override // defpackage.jw2
    public int A() {
        return 40;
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
    }

    @Override // defpackage.j60
    public float f() {
        return (this.e.c / 2.0f) + (this.E.b() / 2.0f) + (this.l * 3.0f);
    }

    @Override // defpackage.j60
    public float g() {
        return (((this.e.c / 2.0f) - (this.E.b() / 2.0f)) - this.l) - (this.d * 60.0f);
    }

    @Override // defpackage.j60
    public void m() {
        float f = this.p - this.n;
        this.E = new fz2(this.a.b2("game" + this.F.f() + "_desc"), f - (this.m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -256, 6.0f, -16777216, this.a.z);
    }

    @Override // defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        this.E.c(this.n + this.m, this.o + (this.d * 60.0f) + this.l);
    }

    @Override // defpackage.jw2
    public int y() {
        return -1;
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
