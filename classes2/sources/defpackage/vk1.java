package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.text.Layout;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class vk1 extends jw2 {
    public int E;
    public boolean F;
    public kv G;
    public fz2 H;
    public cz2 I;
    public cz2 J;

    public vk1(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, int i, boolean z, kv kvVar) {
        super(app, zp2Var, g33Var, j60Var, true, app.getResources().getString(xz1.B3), false, false, true, true, false);
        this.E = i;
        this.G = kvVar;
        this.F = z;
        this.I = new cz2(App.X1(xz1.r4), 25, -256, app.z, this.d * 210.0f);
        this.J = new cz2(App.X1(xz1.m2), 25, -16711936, app.z, this.d * 210.0f);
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
        this.H.a(canvas);
        this.I.b(canvas);
        this.J.b(canvas);
    }

    @Override // defpackage.j60
    public void o() {
        super.o();
        if (this.i) {
            return;
        }
        this.a.m.d(ap2.z);
    }

    @Override // defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (this.I.k(f, f2)) {
            this.a.m.d(ap2.B);
            g33 g33Var = this.e;
            g33Var.I(new vo0(this.a, this.b, g33Var, this, (ArrayList) null));
            return true;
        }
        if (!this.J.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        g33 g33Var2 = this.e;
        g33Var2.I(new lv(this.a, this.b, g33Var2, this, this.G));
        return true;
    }

    @Override // defpackage.jw2, defpackage.j60
    public void s() throws Resources.NotFoundException {
        super.s();
        StringBuilder sb = new StringBuilder();
        sb.append(this.a.getResources().getString(this.F ? xz1.e0 : xz1.d0).replace("#", "" + this.E));
        sb.append("\n\n");
        sb.append(this.a.getResources().getString(xz1.c0));
        fz2 fz2Var = new fz2(sb.toString(), (this.p - this.n) - (this.m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -256, 6.0f, -16777216, this.a.z);
        this.H = fz2Var;
        fz2Var.c(this.n + this.m, G().c + (this.d * 40.0f));
        fz2 fz2Var2 = this.H;
        float fB = fz2Var2.b + fz2Var2.b() + this.l;
        float f = this.q;
        float fMax = Math.max(fB, f - ((f - this.o) * 0.22f));
        cz2 cz2Var = this.I;
        cz2Var.h((this.r - this.m) - cz2Var.l, fMax);
        this.J.h(this.r + this.m, this.I.e());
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
