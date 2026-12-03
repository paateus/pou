package defpackage;

import android.graphics.Canvas;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class oy extends jw2 {
    public fz2 E;
    public j2 F;
    public cz2 G;
    public cz2 H;
    public m32 I;

    public oy(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, j2 j2Var, m32 m32Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getResources().getString(xz1.f0), true, false);
        this.F = j2Var;
        this.I = m32Var;
        this.G = new cz2(app.getString(xz1.x3), 25, -256, app.z);
        this.H = new cz2(app.getString(xz1.G), 25, -16711936, app.z);
    }

    public boolean a(boolean z) {
        return true;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        this.E.a(canvas);
        this.G.b(canvas);
        this.H.b(canvas);
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (!this.G.k(f, f2)) {
            if (!this.H.k(f, f2)) {
                return false;
            }
            ((j60) this).a.m.d(ap2.B);
            this.F.c(((j60) this).a, ((j60) this).b, ((j60) this).e, ((j60) this).f, this.I);
            return true;
        }
        ((j60) this).a.m.d(ap2.B);
        j60 j60Var = ((j60) this).f;
        g33 g33Var = ((j60) this).e;
        if (j60Var != null) {
            g33Var.I(j60Var);
        } else {
            g33Var.j();
        }
        return true;
    }

    public void s() {
        super.s();
        float f = ((j60) this).p - ((j60) this).n;
        float f2 = ((j60) this).q - ((j60) this).o;
        fz2 fz2Var = new fz2(((j60) this).a.getString(xz1.h0).replace("#", "" + this.F.f()), f - (((j60) this).m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -256, 6.0f, -16777216, ((j60) this).a.z);
        this.E = fz2Var;
        fz2Var.c(((j60) this).n + ((j60) this).m, ((j60) this).o + (f2 * 0.3f));
        fz2 fz2Var2 = this.E;
        float fB = fz2Var2.b + fz2Var2.b() + ((j60) this).l;
        float f3 = ((j60) this).q;
        float fMax = Math.max(fB, f3 - ((f3 - ((j60) this).o) * 0.22f));
        cz2 cz2Var = this.G;
        cz2Var.h((((j60) this).r - ((j60) this).m) - cz2Var.l, fMax);
        this.H.h(((j60) this).r + ((j60) this).m, this.G.e());
    }

    public void p() {
    }

    public void u(double d) {
    }

    public void n(float f, float f2) {
    }

    public void j(float f, float f2, float f3, float f4) {
    }
}
