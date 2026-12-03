package defpackage;

import android.content.res.Resources;
import android.graphics.Canvas;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class c01 extends jw2 {
    public fz2 E;
    public ml2 F;
    public cz2 G;
    public cz2 H;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements kv {
        public final /* synthetic */ j60 a;
        public final /* synthetic */ c01 b;

        public a(c01 c01Var, j60 j60Var) {
            this.a = j60Var;
            this.b = c01Var;
        }

        @Override // defpackage.kv
        public void a(int i) {
            boolean z = this.b.F.a.k;
            c01 c01Var = this.b;
            if (!z) {
                ((j60) c01Var).e.j();
                return;
            }
            int iE = ((j60) c01Var).b.D.E();
            int iE2 = gl2.e();
            c01 c01Var2 = this.b;
            if (iE >= iE2) {
                c01Var2.M();
            } else {
                ((j60) c01Var2).e.I(this.a);
            }
        }
    }

    public c01(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ml2 ml2Var) {
        super(app, zp2Var, g33Var, j60Var, true, app.getResources().getString(xz1.V2) + "!", true, false, true, true, false);
        this.F = ml2Var;
        this.G = new cz2(App.X1(xz1.u6), 25, -256, app.z, ((j60) this).d * 210.0f);
        this.H = new cz2(App.X1(xz1.l6), 25, -16711936, app.z, ((j60) this).d * 210.0f);
    }

    public int B() {
        return -16777216;
    }

    public int C() {
        return 8;
    }

    public final void M() {
        ml2 ml2Var = this.F;
        gl2 gl2Var = ml2Var.a;
        if (gl2Var.k) {
            gl2Var.k = false;
            gl2Var.l = true;
            ml2Var.a();
            ((j60) this).b.D.f.a(gl2.e());
            g33 g33Var = ((j60) this).e;
            if (g33Var != null) {
                g33Var.P();
            }
            ((j60) this).a.m.d(ap2.y);
            j60 j60Var = ((j60) this).f;
            g33 g33Var2 = ((j60) this).e;
            if (j60Var != null) {
                g33Var2.I(j60Var);
            } else {
                g33Var2.j();
            }
        }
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
        if (this.G.k(f, f2)) {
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
        if (!this.H.k(f, f2)) {
            return false;
        }
        ((j60) this).a.m.d(ap2.B);
        if (!this.F.a.k) {
            ((j60) this).e.j();
        } else if (((j60) this).b.D.E() >= gl2.e()) {
            M();
        } else {
            g33 g33Var2 = ((j60) this).e;
            g33Var2.I(new vk1(((j60) this).a, ((j60) this).b, g33Var2, this, gl2.e() - ((j60) this).b.D.E(), true, new a(this, this)));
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
        cz2 cz2Var = this.G;
        cz2Var.h((((j60) this).r - ((j60) this).m) - cz2Var.l, fMax);
        this.H.h(((j60) this).r + ((j60) this).m, this.G.e());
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
