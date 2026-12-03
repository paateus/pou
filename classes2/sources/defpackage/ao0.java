package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.Layout;
import com.unity3d.services.UnityAdsConstants;
import java.util.ArrayList;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ao0 extends jw2 {
    public do0 E;
    public xn0 F;
    public boolean G;
    public boolean H;
    public int I;
    public int J;
    public ez2 K;
    public ez2 L;
    public ez2 M;
    public cz2 N;
    public cz2 O;
    public cz2 P;
    public ez2 Q;
    public ez2 R;
    public ez2 S;
    public dz2 T;
    public dz2 U;
    public dz2 V;
    public dz2 W;
    public fz2 X;
    public fz2 Y;
    public long Z;
    public c62 a0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements lo0 {
        public final /* synthetic */ j60 a;
        public final /* synthetic */ ao0 b;

        public a(ao0 ao0Var, j60 j60Var) {
            this.a = j60Var;
            this.b = ao0Var;
        }

        public void a(ArrayList arrayList, int i, int i2, int i3) {
            ao0 ao0Var = this.b;
            g33 g33Var = ao0Var.e;
            g33Var.I(new mo0(ao0Var.a, ao0Var.b, g33Var, this.a, ao0Var.E, arrayList));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements m32 {
        public final /* synthetic */ j60 a;
        public final /* synthetic */ ao0 b;

        public b(ao0 ao0Var, j60 j60Var) {
            this.a = j60Var;
            this.b = ao0Var;
        }

        public void q0() {
            ao0 ao0Var = this.b;
            g33 g33Var = ao0Var.e;
            g33Var.I(new c72(ao0Var.a, ao0Var.b, g33Var, this.a, ao0Var.E));
        }
    }

    public ao0(App app, zp2 zp2Var, g33 g33Var, do0 do0Var, go0 go0Var) {
        super(app, zp2Var, g33Var, null, true, "", true, true, true, true, false);
        this.E = do0Var;
        xn0 xn0VarV = do0Var.v();
        this.F = xn0VarV;
        this.G = xn0VarV.E();
        if (go0Var != null) {
            this.H = true;
            J(App.X1(xz1.T1));
            this.Y = new fz2(go0Var.b, g33Var.b - (this.d * 150.0f), Layout.Alignment.ALIGN_CENTER, 35, go0Var.a ? -8323200 : -32640, 6.0f, -16777216, app.z, g33Var.c * 0.1f);
            if (!go0Var.a) {
                this.K = new ez2(n23.t("icons/help.png"));
            }
            int i = go0Var.c;
            this.I = i;
            if (this.G && i > 0) {
                int iD = do0Var.l.d();
                int i2 = this.I;
                if (i2 > iD) {
                    do0Var.l.g(i2);
                    do0Var.m.g(285);
                    zp2Var.c = true;
                }
                float f = this.d * 230.0f;
                dz2 dz2Var = new dz2(App.X1(xz1.h5) + ": " + this.I, 35.0f, -1, 6.0f, -16777216, app.z, f);
                this.T = dz2Var;
                Paint.Align align = Paint.Align.CENTER;
                dz2Var.h(align);
                if (!App.B0) {
                    this.O = new cz2(App.X1(xz1.F5), 20, -256, app.z, this.d * 100.0f);
                }
                if (!App.D0) {
                    this.P = new cz2(App.X1(xz1.l5), 20, -256, app.z, this.d * 100.0f);
                }
                if (iD > 0 && this.I > iD) {
                    dz2 dz2Var2 = new dz2(App.X1(xz1.k3), 30.0f, -12387537, 5.0f, -16777216, app.z, f);
                    this.U = dz2Var2;
                    dz2Var2.h(align);
                }
                app.h.h.a(this.E, this.I);
            }
            int i3 = go0Var.d;
            this.J = i3;
            if (i3 > 0) {
                this.V = new dz2("" + this.J, 30.0f, -1, 6.0f, -16777216, app.z);
                this.Q = new ez2(n23.t("coin/coin.png"));
                if (app.t1()) {
                    boolean z = this.J < 30;
                    StringBuilder sb = new StringBuilder("icons/video");
                    sb.append(z ? "30" : "X2");
                    sb.append(".png");
                    ez2 ez2Var = new ez2(n23.t(sb.toString()));
                    this.M = ez2Var;
                    ez2Var.p(Boolean.valueOf(!z));
                    this.a0 = new c62(z ? 30 : this.J);
                }
            }
            this.Z = SystemClock.elapsedRealtime() + 1000;
        } else {
            J(this.F.w());
            int iD2 = do0Var.l.d();
            this.I = iD2;
            if (this.G && iD2 > 0) {
                float f2 = this.d * 230.0f;
                dz2 dz2Var3 = new dz2(App.X1(xz1.v) + ":", 35.0f, -1, 6.0f, -16777216, app.z, f2);
                this.T = dz2Var3;
                Paint.Align align2 = Paint.Align.CENTER;
                dz2Var3.h(align2);
                dz2 dz2Var4 = new dz2("" + this.I, 40.0f, -1, 6.0f, -16777216, app.z, f2);
                this.U = dz2Var4;
                dz2Var4.h(align2);
                if (!App.B0) {
                    this.O = new cz2(App.X1(xz1.F5), 20, -256, app.z, this.d * 100.0f);
                }
                if (!App.D0) {
                    this.P = new cz2(App.X1(xz1.l5), 20, -256, app.z, this.d * 100.0f);
                }
            }
        }
        this.N = new cz2(App.X1(this.H ? xz1.p4 : xz1.q4), 30, -16711936, app.z, M());
        if (this.T != null) {
            this.R = new ez2(null);
            dz2 dz2Var5 = new dz2("", 20.0f, -16777216, 3.0f, -1, app.z);
            this.W = dz2Var5;
            dz2Var5.h(Paint.Align.CENTER);
        }
        if (this.F.J()) {
            this.S = new ez2(n23.t("games/PvP.png"));
        }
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

    @Override // defpackage.jw2
    public void H() {
        this.a.m.d(ap2.B);
        g33 g33Var = this.e;
        g33Var.I(new vo0(this.a, this.b, g33Var, this, (ArrayList) null));
    }

    @Override // defpackage.jw2
    public void I() {
        this.a.m.d(ap2.B);
        g33 g33Var = this.e;
        if ((g33Var instanceof m42) || (g33Var instanceof zn1)) {
            g33Var.j();
        } else {
            AppView.p(this.b.e(), this.b, null);
        }
    }

    public float M() {
        return this.d * 450.0f;
    }

    public final /* synthetic */ void N(j60 j60Var, o1 o1Var) {
        this.a.h.J(this.E, 1, new a(this, j60Var));
    }

    public final /* synthetic */ void O(j60 j60Var, o1 o1Var) {
        this.a.h.m0(new b(this, j60Var));
    }

    public void P(float f) {
        float fG = this.Q.e + (this.d * 10.0f) + this.V.g();
        ez2 ez2Var = this.M;
        this.Q.x(this.r - ((fG + (ez2Var != null ? (this.d * 20.0f) + ez2Var.e : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT)) * 0.5f), f);
        dz2 dz2Var = this.V;
        ez2 ez2Var2 = this.Q;
        float f2 = ez2Var2.k + ez2Var2.e;
        float f3 = this.d;
        dz2Var.l(f2 + (10.0f * f3), (ez2Var2.l + ez2Var2.f) - (f3 * 5.0f));
        ez2 ez2Var3 = this.M;
        if (ez2Var3 != null) {
            dz2 dz2Var2 = this.V;
            float fG2 = dz2Var2.b + dz2Var2.g();
            float f4 = this.d;
            ez2Var3.x(fG2 + (20.0f * f4), this.Q.l - (f4 * 7.0f));
        }
    }

    public final void Q() {
        float f = this.T.c - (this.l * 4.0f);
        cz2 cz2Var = this.O;
        if (cz2Var != null) {
            cz2Var.h((this.p - this.m) - cz2Var.l, f);
        }
        cz2 cz2Var2 = this.P;
        if (cz2Var2 != null) {
            float f2 = (this.p - this.m) - cz2Var2.l;
            cz2 cz2Var3 = this.O;
            cz2Var2.h(f2, cz2Var3 != null ? cz2Var3.m + f + this.l : f);
        }
        ez2 ez2Var = this.R;
        if (ez2Var != null) {
            ez2Var.x(this.m, f);
            if (this.W.a.equals("")) {
                return;
            }
            dz2 dz2Var = this.W;
            float fI = this.R.i();
            ez2 ez2Var2 = this.R;
            dz2Var.l(fI, ez2Var2.l + (ez2Var2.f * 0.6f));
        }
    }

    @Override // defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        ez2 ez2Var = this.K;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        ez2 ez2Var2 = this.L;
        if (ez2Var2 != null) {
            ez2Var2.f(canvas);
        }
        if (this.H) {
            this.Y.a(canvas);
        } else {
            this.X.a(canvas);
        }
        if (this.I > 0) {
            if (this.G) {
                this.T.c(canvas);
                dz2 dz2Var = this.U;
                if (dz2Var != null) {
                    dz2Var.c(canvas);
                }
                cz2 cz2Var = this.O;
                if (cz2Var != null) {
                    cz2Var.b(canvas);
                }
                cz2 cz2Var2 = this.P;
                if (cz2Var2 != null) {
                    cz2Var2.b(canvas);
                }
            }
            ez2 ez2Var3 = this.R;
            if (ez2Var3 != null) {
                ez2Var3.f(canvas);
                this.W.c(canvas);
            }
        }
        if (this.H && this.J > 0) {
            this.Q.f(canvas);
            this.V.c(canvas);
            ez2 ez2Var4 = this.M;
            if (ez2Var4 != null) {
                ez2Var4.f(canvas);
            }
        }
        this.N.b(canvas);
        ez2 ez2Var5 = this.S;
        if (ez2Var5 != null) {
            ez2Var5.f(canvas);
        }
    }

    @Override // defpackage.j60
    public App.w d(boolean z) {
        return App.w.b;
    }

    @Override // defpackage.j60
    public void o() {
        super.o();
        if (this.i) {
            return;
        }
        t1 t1Var = null;
        if (this.H) {
            this.b.v0.c(this.F.r(), this.e);
            this.b.a(this.J, this.e);
            this.a.D3();
            App app = this.a;
            if (app.z0 % 3 == 0) {
                app.M3(null);
            }
        } else {
            this.a.p1();
        }
        if (this.R != null) {
            ArrayList arrayListF = this.b.v0.f(this.F.r());
            if (arrayListF.size() > 0) {
                int size = arrayListF.size();
                int i = 0;
                while (true) {
                    if (i >= size) {
                        break;
                    }
                    Object obj = arrayListF.get(i);
                    i++;
                    t1 t1Var2 = (t1) obj;
                    if (!t1Var2.c) {
                        t1Var = t1Var2;
                        break;
                    }
                }
                if (t1Var == null) {
                    t1Var = (t1) arrayListF.get(arrayListF.size() - 1);
                }
            }
            if (t1Var != null) {
                this.R.q(t1Var.c());
                if (t1Var.c) {
                    return;
                }
                this.R.n(50);
                this.W.o(((int) (t1Var.e(this.b) * 100.0f)) + "%");
                dz2 dz2Var = this.W;
                float fI = this.R.i();
                ez2 ez2Var = this.R;
                dz2Var.l(fI, ez2Var.l + (ez2Var.f * 0.6f));
            }
        }
    }

    @Override // defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        cz2 cz2Var;
        cz2 cz2Var2;
        if (SystemClock.elapsedRealtime() < this.Z || super.q(f, f2)) {
            return true;
        }
        if (this.N.k(f, f2)) {
            this.a.m.d(ap2.B);
            zp2 zp2Var = this.b;
            if (zp2Var.x <= 30.0d) {
                g33 g33Var = this.e;
                g33Var.I(new nw2(this.a, zp2Var, g33Var, this));
            } else if (this.F.D()) {
                this.a.h.V(this.b, this.e, this, new p1() { // from class: yn0
                    public final void a(o1 o1Var) {
                        this.a.N(this, o1Var);
                    }
                });
            } else {
                boolean zF = this.F.F();
                g33 g33Var2 = this.e;
                if (zF) {
                    ((uo0) g33Var2).B0();
                } else {
                    g33Var2.j();
                }
            }
            return true;
        }
        ez2 ez2Var = this.S;
        if (ez2Var != null && ez2Var.k(f, f2, false)) {
            this.a.m.d(ap2.B);
            g33 g33Var3 = this.e;
            App app = this.a;
            zp2 zp2Var2 = this.b;
            g33Var3.I(new xy1(app, zp2Var2, g33Var3, this, this.F.u(app, zp2Var2, this.E)));
        } else {
            if (this.I > 0 && this.G && (cz2Var2 = this.O) != null && cz2Var2.k(f, f2)) {
                this.a.m.d(ap2.B);
                String strReplace = App.X1(xz1.G5).replace("#", "" + this.I).replace("@", this.F.w());
                StringBuilder sb = new StringBuilder();
                sb.append(App.X1(xz1.H5).replace("#", "" + this.I).replace("@", this.F.w()));
                sb.append(" ^_^ #Pou");
                this.a.H3(strReplace, sb.toString());
                return true;
            }
            if (this.I > 0 && this.G && (cz2Var = this.P) != null && cz2Var.k(f, f2)) {
                this.a.m.d(ap2.B);
                this.a.h.V(this.b, this.e, this, new p1() { // from class: zn0
                    public final void a(o1 o1Var) {
                        this.a.O(this, o1Var);
                    }
                });
                return true;
            }
            ez2 ez2Var2 = this.R;
            if (ez2Var2 != null && ez2Var2.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                g33 g33Var4 = this.e;
                g33Var4.I(new v1(this.a, this.b, g33Var4, this, this.F.r()));
                return true;
            }
            ez2 ez2Var3 = this.K;
            if (ez2Var3 != null && ez2Var3.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                g33 g33Var5 = this.e;
                g33Var5.I(new co0(this.a, this.b, g33Var5, this, this.F));
                return true;
            }
            ez2 ez2Var4 = this.L;
            if (ez2Var4 != null && ez2Var4.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                if (this.a.t1()) {
                    this.L = null;
                    s();
                    this.a.Y3(hv.D());
                } else {
                    this.a.P3(null, App.X1(xz1.A3));
                }
                return true;
            }
            ez2 ez2Var5 = this.M;
            if (ez2Var5 != null && ez2Var5.k(f, f2, false)) {
                this.a.m.d(ap2.B);
                if (this.a.t1()) {
                    this.M = null;
                    s();
                    this.a.Y3(this.a0.d());
                } else {
                    this.a.P3(null, App.X1(xz1.A3));
                }
                return true;
            }
        }
        return false;
    }

    @Override // defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        float f = this.p - this.n;
        float f2 = this.q - this.o;
        dz2 dz2VarG = G();
        ez2 ez2VarE = E();
        if (this.H) {
            this.Y.c(this.m + (this.d * 55.0f), dz2VarG.c + (this.l * 3.0f));
            if (this.G && this.I > 0) {
                this.T.l(this.r, this.o + (0.48f * f2));
                dz2 dz2Var = this.U;
                if (dz2Var != null) {
                    dz2Var.l(this.r, this.T.c + (this.d * 35.0f));
                }
                Q();
            }
            if (this.J > 0) {
                P(this.o + ((this.U != null ? 0.61f : 0.58f) * f2));
            }
        } else {
            fz2 fz2Var = new fz2(this.a.b2("game" + this.E.e() + "_desc"), f - (this.m * 2.0f), Layout.Alignment.ALIGN_CENTER, 35, -10700, 6.0f, -16777216, this.a.z, f2 * 0.3f);
            this.X = fz2Var;
            if (!this.G || this.I <= 0) {
                fz2Var.c(this.m, this.o + (0.4f * f2));
            } else {
                fz2Var.c(this.m, dz2VarG.c + (this.l * 3.0f));
                this.T.l(this.r, this.o + (0.58f * f2));
                this.U.l(this.r, this.T.c + (this.d * 50.0f));
                Q();
            }
        }
        cz2 cz2Var = this.N;
        cz2Var.h(this.r - (cz2Var.l / 2.0f), this.o + (f2 * 0.8f));
        ez2 ez2Var = this.S;
        if (ez2Var != null) {
            ez2Var.x((f - (this.d * 15.0f)) - ez2Var.e, this.N.d() - this.S.h);
        }
        float f3 = ez2VarE.l + ez2VarE.f + this.l;
        ez2 ez2Var2 = this.K;
        if (ez2Var2 != null) {
            ez2Var2.x((this.p - this.m) - ez2Var2.e, f3);
        }
        ez2 ez2Var3 = this.L;
        if (ez2Var3 != null) {
            ez2Var3.x(this.m, f3);
        }
    }

    @Override // defpackage.j60
    public void u(double d) {
        ez2 ez2Var = this.M;
        if (ez2Var != null) {
            ez2Var.B(d);
        }
    }

    @Override // defpackage.jw2
    public Bitmap w() {
        return n23.t("icons/games.png");
    }

    @Override // defpackage.jw2
    public Bitmap x() {
        g33 g33Var = this.e;
        return ((g33Var instanceof m42) || (g33Var instanceof zn1)) ? super.x() : n23.t("icons/home.png");
    }

    @Override // defpackage.jw2
    public int y() {
        return -1;
    }

    @Override // defpackage.jw2
    public float z() {
        return 5.5f;
    }

    @Override // defpackage.j60
    public void p() {
    }

    @Override // defpackage.j60
    public void n(float f, float f2) {
    }

    @Override // defpackage.j60
    public void j(float f, float f2, float f3, float f4) {
    }
}
