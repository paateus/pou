package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class k2 extends jw2 {
    public fz2 E;
    public j2 F;
    public m32 G;
    public cz2 H;
    public cz2 I;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        @Override // defpackage.m32
        public void q0() {
            k2.this.G.q0();
            k2 k2Var = k2.this;
            j60 j60Var = ((j60) k2Var).f;
            if (j60Var != null) {
                ((j60) k2Var).e.I(j60Var);
            } else {
                ((j60) k2Var).e.j();
            }
        }
    }

    public k2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, j2 j2Var, m32 m32Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getResources().getString(xz1.V2) + "!", true, false, true, true, false);
        this.F = j2Var;
        this.G = m32Var;
        this.H = new cz2(App.X1(xz1.u6), 25, -256, app.z, ((j60) this).d * 210.0f);
        this.I = new cz2(App.X1(xz1.l6), 25, -16711936, app.z, ((j60) this).d * 210.0f);
    }

    public int B() {
        return -16777216;
    }

    public int C() {
        return 8;
    }

    public boolean a(boolean z) {
        return true;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        this.E.a(canvas);
        this.H.b(canvas);
        this.I.b(canvas);
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (!this.H.k(f, f2)) {
            if (!this.I.k(f, f2)) {
                return false;
            }
            ((j60) this).a.m.d(ap2.B);
            this.F.d(((j60) this).a, ((j60) this).b, ((j60) this).e, this, new a());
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

    public void s() throws Resources.NotFoundException {
        super.s();
        fz2 fz2Var = new fz2(((j60) this).a.getResources().getString(xz1.W2).replace("#", "" + gl2.e()), (((j60) this).p - ((j60) this).n) - (((j60) this).m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -256, 6.0f, -16777216, ((j60) this).a.z);
        this.E = fz2Var;
        fz2Var.c(((j60) this).n + ((j60) this).m, G().c + (((j60) this).d * 40.0f));
        fz2 fz2Var2 = this.E;
        float fB = fz2Var2.b + fz2Var2.b() + ((j60) this).l;
        float f = ((j60) this).q;
        float fMax = Math.max(fB, f - ((f - ((j60) this).o) * 0.22f));
        cz2 cz2Var = this.H;
        cz2Var.h((((j60) this).r - ((j60) this).m) - cz2Var.l, fMax);
        this.I.h(((j60) this).r + ((j60) this).m, this.H.e());
    }

    public int y() {
        return -31104;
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
