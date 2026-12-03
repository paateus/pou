package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.Layout;
import java.util.ArrayList;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class m2 extends jw2 {
    public ArrayList E;
    public j2 F;
    public ez2 G;
    public ez2 H;
    public ez2 I;
    public ez2 J;
    public ez2 K;
    public boolean L;
    public boolean M;
    public boolean N;
    public boolean O;
    public dz2 P;
    public dz2 Q;
    public dz2 R;
    public fz2 S;
    public cz2 T;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements m32 {
        public a() {
        }

        @Override // defpackage.m32
        public void q0() {
            m2.this.Q();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ m2 b;

        public b(m2 m2Var, boolean z) {
            this.a = z;
            this.b = m2Var;
        }

        @Override // defpackage.m32
        public void q0() {
            this.b.P(this.a);
        }
    }

    public m2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, ArrayList arrayList, j2 j2Var) {
        super(app, zp2Var, g33Var, j60Var, false, "", true);
        this.E = arrayList;
        this.H = new ez2(n23.t("icons/prev.png"));
        this.G = new ez2(n23.t("icons/next.png"));
        ez2 ez2Var = new ez2((Bitmap) null);
        this.I = ez2Var;
        ez2Var.p(Boolean.TRUE);
        this.I.o();
        dz2 dz2Var = new dz2("", 30.0f, -256, 5.0f, -16777216, app.z);
        this.P = dz2Var;
        Paint.Align align = Paint.Align.RIGHT;
        dz2Var.h(align);
        this.K = new ez2(n23.t("coin/coin_sm.png"));
        dz2 dz2Var2 = new dz2("", 26.0f, -256, 5.0f, -16777216, app.z);
        this.R = dz2Var2;
        dz2Var2.h(align);
        dz2 dz2Var3 = new dz2("", 26.0f, -256, 5.0f, -16777216, app.z);
        this.Q = dz2Var3;
        dz2Var3.h(Paint.Align.LEFT);
        this.J = new ez2(n23.t("coin/coin_sm.png"));
        U(j2Var, false);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O(g33 g33Var) {
        if (((w3) ((j60) this).b.G.f(7)).i() <= 0) {
            g33Var.I(new qt1(((j60) this).a, ((j60) this).b, g33Var, null));
        } else {
            ((j60) this).b.t0.d(7);
            ((m42) g33Var).i0();
        }
    }

    public abstract String F();

    public final j2 L() {
        int iIndexOf;
        ArrayList arrayList = this.E;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(this.F)) < this.E.size() - 1) {
            return (j2) this.E.get(iIndexOf + 1);
        }
        return null;
    }

    public final j2 M() {
        int iIndexOf;
        ArrayList arrayList = this.E;
        if (arrayList != null && (iIndexOf = arrayList.indexOf(this.F)) > 0) {
            return (j2) this.E.get(iIndexOf - 1);
        }
        return null;
    }

    public final boolean N() {
        return !R();
    }

    public void P(boolean z) {
        ((j60) this).e.j();
        if (z) {
            return;
        }
        ((j60) this).b.a(this.F.i(), ((j60) this).e);
    }

    public void Q() {
        U(this.F, true);
        if (N()) {
            S();
        }
    }

    public boolean R() {
        return false;
    }

    public abstract void S();

    public final void T() {
        String str = ((j60) this).a.getString(xz1.h) + " " + ((j60) this).a.getResources().getString(xz1.i);
        float f = this.G.k;
        ez2 ez2Var = this.H;
        fz2 fz2Var = new fz2(str, ((f - ez2Var.k) - ez2Var.e) - (((j60) this).m * 2.0f), Layout.Alignment.ALIGN_CENTER, 30, -256, 5.0f, -16777216, ((j60) this).a.z);
        this.S = fz2Var;
        ez2 ez2Var2 = this.H;
        fz2Var.c(ez2Var2.k + ez2Var2.e + ((j60) this).m, (((j60) this).s - (fz2Var.b() / 2.0f)) - (((j60) this).d * 25.0f));
        cz2 cz2Var = this.T;
        float f2 = ((j60) this).r - (cz2Var.l / 2.0f);
        fz2 fz2Var2 = this.S;
        cz2Var.h(f2, fz2Var2.b + fz2Var2.b() + (((j60) this).d * 20.0f));
    }

    public final void U(j2 j2Var, boolean z) {
        String strX1;
        this.F = j2Var;
        boolean z2 = false;
        this.L = L() != null;
        this.M = M() != null;
        this.R.o("");
        this.Q.o("");
        boolean zM = j2Var.m();
        if (!zM && j2Var.l(((j60) this).b)) {
            z2 = true;
        }
        this.N = z2;
        int iF = j2Var.f();
        if (zM) {
            this.I.q(n23.t("dialog/ok.png"));
            this.P.o(App.X1(xz1.X3));
            this.P.j(-1);
        } else if (this.N) {
            this.I.q(n23.t("dialog/buy_locked.png"));
            int i = j2Var.i();
            dz2 dz2Var = this.R;
            if (i > zp2.w0.d()) {
                strX1 = App.X1(xz1.U5);
            } else {
                strX1 = App.X1(xz1.Q2) + " " + i;
            }
            dz2Var.o(strX1);
            this.R.j(-33024);
            this.P.o(gl2.e() + "");
            this.P.j(-852902);
            dz2 dz2Var2 = this.Q;
            if (iF >= 0) {
                dz2Var2.o("" + iF);
                this.Q.j(-852902);
            } else {
                dz2Var2.o("" + j2Var.a.i());
                this.Q.j(-7340137);
            }
        } else {
            ez2 ez2Var = this.I;
            if (iF >= 0) {
                ez2Var.q(n23.t("dialog/buy_coin.png"));
                this.P.o("" + iF);
                this.P.j(-852902);
            } else {
                ez2Var.q(n23.t("dialog/buy_cash.png"));
                this.P.o("" + j2Var.a.i());
                this.P.j(-7340137);
            }
        }
        boolean zR = R();
        this.O = zR;
        if (zR) {
            if (this.T == null) {
                this.T = new cz2(App.X1(xz1.v4), 25, -3326005, ((j60) this).a.z);
            }
            if (((j60) this).i && this.S == null) {
                T();
            }
        }
        J(F());
        ((j60) this).g = !N();
        if (z) {
            s();
        }
    }

    public final void V() {
        j2 j2VarL = L();
        if (j2VarL != null) {
            ((j60) this).a.m.d(ap2.B);
            U(j2VarL, true);
            if (N()) {
                S();
            }
        }
    }

    public final void W() {
        j2 j2VarM = M();
        if (j2VarM != null) {
            ((j60) this).a.m.d(ap2.B);
            U(j2VarM, true);
            if (N()) {
                S();
            }
        }
    }

    public void c(Canvas canvas) {
        fz2 fz2Var;
        super.c(canvas);
        if (this.O && (fz2Var = this.S) != null) {
            fz2Var.a(canvas);
            this.T.b(canvas);
        }
        if (this.M) {
            this.H.f(canvas);
        }
        if (this.L) {
            this.G.f(canvas);
        }
        this.I.f(canvas);
        this.P.c(canvas);
        this.R.c(canvas);
        this.Q.c(canvas);
        if (this.N) {
            this.K.f(canvas);
            this.J.f(canvas);
        }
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
            if (this.M) {
                W();
            }
        } else if (this.L) {
            V();
        }
    }

    public void o() {
        super/*j60*/.o();
        if (N()) {
            S();
        }
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (this.L && this.G.k(f, f2, false)) {
            V();
            return true;
        }
        if (this.M && this.H.k(f, f2, false)) {
            W();
            return true;
        }
        ez2 ez2Var = this.I;
        if (ez2Var != null && ez2Var.k(f, f2, false)) {
            App.q3(750L);
            ((j60) this).a.m.d(ap2.B);
            boolean z = this.N;
            j2 j2Var = this.F;
            if (z) {
                j2Var.d(((j60) this).a, ((j60) this).b, ((j60) this).e, this, new a());
            } else {
                boolean zM = j2Var.m();
                if (zM) {
                    P(zM);
                } else {
                    this.F.c(((j60) this).a, ((j60) this).b, ((j60) this).e, this, new b(this, zM));
                }
            }
            return true;
        }
        if (!this.O || !this.T.k(f, f2)) {
            return false;
        }
        ((j60) this).a.m.d(ap2.B);
        m42 m42Var = ((j60) this).e;
        if (m42Var instanceof m42) {
            m42Var.y0(3);
            if (((w3) ((j60) this).b.G.f(7)).i() > 0) {
                ((j60) this).b.t0.d(7);
                ((j60) this).e.i0();
                ((j60) this).e.j();
            } else {
                g33 g33Var = ((j60) this).e;
                g33Var.I(new qt1(((j60) this).a, ((j60) this).b, g33Var, this));
            }
        } else {
            AppView.p(3, ((j60) this).b, new h33() { // from class: l2
                public final void a(g33 g33Var2) {
                    this.a.O(g33Var2);
                }
            });
        }
        return true;
    }

    public void s() {
        super.s();
        ez2 ez2Var = this.H;
        ez2Var.x(((j60) this).n + ((j60) this).l, ((j60) this).s - (ez2Var.f / 2.0f));
        ez2 ez2Var2 = this.G;
        ez2Var2.x((((j60) this).p - ((j60) this).l) - ez2Var2.e, ((j60) this).s - (ez2Var2.f / 2.0f));
        ez2 ez2Var3 = this.I;
        float f = ((j60) this).p;
        float f2 = ((j60) this).l;
        ez2Var3.x((f - f2) - ez2Var3.e, (((j60) this).q - f2) - ez2Var3.f);
        if (this.R.a.isEmpty()) {
            dz2 dz2Var = this.P;
            ez2 ez2Var4 = this.I;
            float f3 = ez2Var4.k;
            float f4 = ((j60) this).d;
            dz2Var.l(f3 - (10.0f * f4), ez2Var4.l + (f4 * 40.0f));
        } else {
            dz2 dz2Var2 = this.R;
            ez2 ez2Var5 = this.I;
            float f5 = ez2Var5.k;
            float f6 = ((j60) this).d;
            dz2Var2.l(f5 - (10.0f * f6), ez2Var5.l + (f6 * 20.0f));
            ez2 ez2Var6 = this.K;
            ez2 ez2Var7 = this.I;
            float f7 = ez2Var7.k;
            float f8 = ((j60) this).d;
            ez2Var6.x(f7 - (30.0f * f8), ez2Var7.l + (f8 * 27.0f));
            dz2 dz2Var3 = this.P;
            ez2 ez2Var8 = this.I;
            float f9 = ez2Var8.k;
            float f10 = ((j60) this).d;
            dz2Var3.l(f9 - (35.0f * f10), ez2Var8.l + (f10 * 50.0f));
        }
        if (!this.Q.a.isEmpty()) {
            this.J.x(((j60) this).n + ((j60) this).l, this.I.l + (((j60) this).d * 18.0f));
            this.Q.l(((j60) this).n + (((j60) this).l * 3.5f), this.I.l + (((j60) this).d * 40.0f));
        }
        if (this.O) {
            T();
        }
    }

    public void u(double d) {
        this.I.B(d);
    }

    public void p() {
    }

    public void n(float f, float f2) {
    }
}
