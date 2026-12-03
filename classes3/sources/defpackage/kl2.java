package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class kl2 extends jw2 {
    public gl2 E;
    public ez2 F;
    public ez2 G;
    public ez2 H;
    public boolean I;
    public boolean J;
    public dz2 K;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements hl2 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ kl2 b;

        public a(kl2 kl2Var, boolean z) {
            this.a = z;
            this.b = kl2Var;
        }

        @Override // defpackage.hl2
        public void a() {
            kl2 kl2Var = this.b;
            kl2Var.K(kl2Var.E, this.a);
        }
    }

    public kl2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, gl2 gl2Var) {
        super(app, zp2Var, g33Var, j60Var, false, "", true);
        this.G = new ez2(n23.t("icons/prev.png"));
        this.F = new ez2(n23.t("icons/next.png"));
        ez2 ez2Var = new ez2((Bitmap) null);
        this.H = ez2Var;
        ez2Var.p(Boolean.TRUE);
        this.H.o();
        dz2 dz2Var = new dz2("", 30.0f, -256, 5.0f, -16777216, app.z);
        this.K = dz2Var;
        dz2Var.h(Paint.Align.RIGHT);
        M(gl2Var);
    }

    private void N() {
        gl2 gl2VarC = this.E.c();
        if (gl2VarC != null) {
            ((j60) this).a.m.d(ap2.B);
            M(gl2VarC);
            J(L(gl2VarC));
        }
    }

    private void O() {
        gl2 gl2VarD = this.E.d();
        if (gl2VarD != null) {
            ((j60) this).a.m.d(ap2.B);
            M(gl2VarD);
            J(L(gl2VarD));
        }
    }

    public void K(gl2 gl2Var, boolean z) {
        ((j60) this).e.j();
        if (z) {
            return;
        }
        ((j60) this).b.a(gl2Var.f.d(), ((j60) this).e);
    }

    public abstract String L(gl2 gl2Var);

    public final void M(gl2 gl2Var) {
        String strX1;
        this.E = gl2Var;
        this.I = gl2Var.c() != null;
        this.J = gl2Var.d() != null;
        if (gl2Var.k) {
            this.H.q(n23.t("dialog/buy_locked.png"));
            dz2 dz2Var = this.K;
            StringBuilder sb = new StringBuilder("Locked: ");
            if (gl2Var.f.d() > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + gl2Var.f.d();
            }
            sb.append(strX1);
            dz2Var.a = sb.toString();
            this.K.j(-31744);
            return;
        }
        if (gl2Var.i() > 0 || gl2Var.e.d() == 0) {
            this.H.q(n23.t("dialog/ok.png"));
            this.K.a = App.X1(xz1.X3);
            this.K.j(-1);
            return;
        }
        int iD = gl2Var.e.d();
        ez2 ez2Var = this.H;
        if (iD > 0) {
            ez2Var.q(n23.t("dialog/buy_coin.png"));
            this.K.a = "" + gl2Var.e.d();
            this.K.j(-852902);
            return;
        }
        ez2Var.q(n23.t("dialog/buy_cash.png"));
        this.K.a = "" + gl2Var.m;
        this.K.j(-7340137);
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        if (this.J) {
            this.G.f(canvas);
        }
        if (this.I) {
            this.F.f(canvas);
        }
        this.H.f(canvas);
        this.K.c(canvas);
    }

    public float f() {
        float fK0;
        float f;
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            fK0 = m42Var.e0();
            f = ((j60) this).l;
        } else {
            if (!(m42Var instanceof zn1)) {
                return super/*j60*/.f();
            }
            fK0 = ((zn1) m42Var).k0();
            f = ((j60) this).l;
        }
        return fK0 - f;
    }

    public void j(float f, float f2, float f3, float f4) {
        if (f3 > f) {
            if (this.J) {
                O();
            }
        } else if (this.I) {
            N();
        }
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (this.I && this.F.k(f, f2, false)) {
            N();
            return true;
        }
        if (this.J && this.G.k(f, f2, false)) {
            O();
            return true;
        }
        ez2 ez2Var = this.H;
        if (ez2Var == null || !ez2Var.k(f, f2, false)) {
            return false;
        }
        App.q3(750L);
        ((j60) this).a.m.d(ap2.B);
        gl2 gl2Var = this.E;
        if (!gl2Var.k) {
            this.E.a(((j60) this).a, ((j60) this).b, ((j60) this).e, this, new a(this, gl2Var.i() > 0));
        }
        return true;
    }

    public void s() {
        super.s();
        ez2 ez2Var = this.G;
        ez2Var.x(((j60) this).n + ((j60) this).l, ((j60) this).s - (ez2Var.f / 2.0f));
        ez2 ez2Var2 = this.F;
        ez2Var2.x((((j60) this).p - ((j60) this).l) - ez2Var2.e, ((j60) this).s - (ez2Var2.f / 2.0f));
        ez2 ez2Var3 = this.H;
        float f = ((j60) this).p;
        float f2 = ((j60) this).l;
        ez2Var3.x((f - f2) - ez2Var3.e, (((j60) this).q - f2) - ez2Var3.f);
        dz2 dz2Var = this.K;
        ez2 ez2Var4 = this.H;
        float f3 = ez2Var4.k;
        float f4 = ((j60) this).d;
        dz2Var.l(f3 - (10.0f * f4), ez2Var4.l + (f4 * 40.0f));
        J(L(this.E));
    }

    public void u(double d) {
        this.H.B(d);
    }

    public void p() {
    }

    public void n(float f, float f2) {
    }
}
