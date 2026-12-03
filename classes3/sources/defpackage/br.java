package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class br extends jw2 {
    public h2 E;
    public pq F;
    public fz2 G;
    public dz2 H;
    public dz2 I;
    public ez2 J;
    public ez2 K;
    public ez2 L;
    public boolean M;
    public boolean N;
    public boolean O;
    public boolean P;
    public int Q;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public a() {
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            br.this.P = false;
            br brVar = br.this;
            if (z) {
                brVar.U();
            } else {
                brVar.Q = 10;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements kv {
        public final /* synthetic */ j60 a;
        public final /* synthetic */ br b;

        public b(br brVar, j60 j60Var) {
            this.a = j60Var;
            this.b = brVar;
        }

        @Override // defpackage.kv
        public void a(int i) {
            ((j60) this.b).e.I(this.a);
        }
    }

    public br(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, h2 h2Var) {
        super(app, zp2Var, g33Var, j60Var, true, "", true);
        this.E = h2Var;
        this.F = h2Var.v();
        J(S());
        this.J = new ez2(n23.t("icons/less.png"));
        ez2 ez2Var = new ez2(n23.t("icons/more.png"));
        this.K = ez2Var;
        ez2Var.p(Boolean.TRUE);
        dz2 dz2Var = new dz2("", 30.0f, -1, 5.0f, -16777216, app.z);
        this.I = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        dz2 dz2Var2 = new dz2("", 30.0f, -256, 5.0f, -16777216, app.z);
        this.H = dz2Var2;
        dz2Var2.h(Paint.Align.RIGHT);
        this.L = new ez2(dl2.d());
        V();
    }

    public abstract int N();

    public abstract int O();

    public abstract int P();

    public abstract int Q();

    public abstract String R();

    public abstract String S();

    public abstract void T(int i);

    public final void U() {
        int iE = ((j60) this).b.D.E();
        int iP = P();
        if (iE < iP) {
            g33 g33Var = ((j60) this).e;
            g33Var.I(new vk1(((j60) this).a, ((j60) this).b, g33Var, this, iP - iE, false, new b(this, this)));
            return;
        }
        ((j60) this).b.D.f.a(iP);
        ((j60) this).e.P();
        int iN = N() + 1;
        T(iN);
        ((j60) this).b.a(iN * 10, ((j60) this).e);
        ((j60) this).a.m.d(ap2.q);
        this.Q++;
        V();
    }

    public final void V() {
        int iN = N();
        int iO = O();
        boolean z = false;
        boolean z2 = iN < iO;
        this.M = z2;
        this.N = iN > 1;
        if (z2 && iN == Q()) {
            z = true;
        }
        this.O = z;
        if (z) {
            this.H.o("" + P());
            ez2 ez2Var = this.L;
            dz2 dz2Var = this.H;
            float fG = (dz2Var.b - dz2Var.g()) - (((j60) this).d * 5.0f);
            ez2 ez2Var2 = this.L;
            ez2Var.x(fG - ez2Var2.e, this.H.c - ez2Var2.f);
        }
        this.I.o(((j60) this).a.getString(xz1.Q2) + " " + iN + " / " + iO);
    }

    public boolean a(boolean z) {
        return true;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        fz2 fz2Var = this.G;
        if (fz2Var != null) {
            fz2Var.a(canvas);
        }
        if (this.N) {
            this.J.f(canvas);
        }
        if (this.M) {
            this.K.f(canvas);
        }
        if (this.O) {
            this.H.c(canvas);
            this.L.f(canvas);
        }
        this.I.c(canvas);
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (!this.M || !this.K.k(f, f2, false) || this.P) {
            if (!this.N || !this.J.k(f, f2, false)) {
                return false;
            }
            ((j60) this).a.m.d(ap2.B);
            T(N() - 1);
            V();
            return true;
        }
        ((j60) this).a.m.d(ap2.B);
        if (!this.O) {
            T(N() + 1);
            V();
        } else if (this.Q == 4) {
            this.P = true;
            App app = ((j60) this).a;
            app.V3((String) null, app.getString(xz1.g0).replace("#", "" + P()), new a());
        } else {
            U();
        }
        return true;
    }

    public void s() {
        super.s();
        float f = ((j60) this).q - ((j60) this).o;
        fz2 fz2Var = new fz2(R(), (((j60) this).p - ((j60) this).n) - (((j60) this).m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -256, 6.0f, -16777216, ((j60) this).a.z);
        this.G = fz2Var;
        fz2Var.c(((j60) this).n + ((j60) this).m, ((j60) this).o + (0.4f * f));
        this.J.x(((j60) this).n + ((j60) this).m, ((j60) this).o + (f * 0.8f));
        ez2 ez2Var = this.K;
        ez2Var.x((((j60) this).p - ((j60) this).m) - ez2Var.e, this.J.l);
        this.H.l(((j60) this).p - ((j60) this).m, this.K.l - ((j60) this).l);
        ez2 ez2Var2 = this.L;
        dz2 dz2Var = this.H;
        float fG = (dz2Var.b - dz2Var.g()) - (((j60) this).d * 5.0f);
        ez2 ez2Var3 = this.L;
        ez2Var2.x(fG - ez2Var3.e, this.H.c - ez2Var3.f);
        this.I.l(((j60) this).r, this.J.l + (((j60) this).l * 4.0f));
    }

    public void u(double d) {
        this.K.B(d);
    }

    public void p() {
    }

    public void n(float f, float f2) {
    }

    public void j(float f, float f2, float f3, float f4) {
    }
}
