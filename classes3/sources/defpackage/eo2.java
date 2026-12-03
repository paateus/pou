package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class eo2 extends jw2 {
    public Bitmap E;
    public String F;
    public String G;
    public ez2 H;
    public cz2 I;
    public cz2 J;
    public boolean K;
    public boolean L;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ir2 {
        public a() {
        }

        @Override // defpackage.ir2
        public void a(String str) {
            boolean z = str != null;
            ((j60) eo2.this).a.e4(App.X1(z ? xz1.e5 : xz1.X0));
            eo2.this.D().p(Boolean.valueOf(z));
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements ym {
        public b() {
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            ((j60) eo2.this).a.e4(App.X1(z ? xz1.o0 : xz1.V0));
            if (z) {
                eo2.this.D().p(Boolean.FALSE);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c implements ir2 {
        public c() {
        }

        @Override // defpackage.ir2
        public void a(String str) {
            eo2 eo2Var = eo2.this;
            if (str != null) {
                ((j60) eo2Var).a.G3(str);
            } else {
                ((j60) eo2Var).a.e4(App.X1(xz1.Y0));
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d implements ir2 {
        public final /* synthetic */ ir2 a;
        public final /* synthetic */ eo2 b;

        public d(eo2 eo2Var, ir2 ir2Var) {
            this.a = ir2Var;
            this.b = eo2Var;
        }

        @Override // defpackage.ir2
        public void a(String str) {
            eo2 eo2Var = this.b;
            if (str != null) {
                eo2Var.I.i(App.X1(xz1.n0));
                this.b.I.g(-65536);
                eo2 eo2Var2 = this.b;
                eo2Var2.G = str;
                eo2Var2.L = true;
            } else {
                eo2Var.I.i(App.X1(xz1.b5));
            }
            this.a.a(str);
            this.b.I.c();
            this.b.K = false;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e implements ym {
        public final /* synthetic */ ym a;
        public final /* synthetic */ eo2 b;

        public e(eo2 eo2Var, ym ymVar) {
            this.a = ymVar;
            this.b = eo2Var;
        }

        @Override // defpackage.ym
        public void a(boolean z) {
            eo2 eo2Var = this.b;
            if (z) {
                eo2Var.I.i(App.X1(xz1.b5));
                this.b.I.g(-16711936);
                this.b.L = false;
            } else {
                eo2Var.I.i(App.X1(xz1.n0));
            }
            this.a.a(z);
            this.b.I.c();
            this.b.K = false;
        }
    }

    public eo2(App app, zp2 zp2Var, g33 g33Var, String str) {
        super(app, zp2Var, g33Var, (j60) null, true, str, false, true, true, true, false);
        this.H = new ez2((Bitmap) null).o();
        this.I = new cz2("", 30, -16711936, app.z, ((j60) this).d * 220.0f);
        if (App.B0) {
            return;
        }
        this.J = new cz2(App.X1(xz1.F5), 30, -256, app.z, ((j60) this).d * 220.0f);
    }

    public void H() {
        ((j60) this).a.m.d(ap2.B);
        g33 g33Var = ((j60) this).e;
        g33Var.I(new fo2(((j60) this).a, ((j60) this).b, g33Var, this));
        D().p(Boolean.FALSE);
    }

    public final void N(String str, ym ymVar) {
        if (this.K) {
            return;
        }
        this.K = true;
        this.I.i(App.X1(xz1.p0));
        this.I.a();
        ((j60) this).a.M1(str, new e(this, ymVar));
    }

    public final void O(ir2 ir2Var) {
        if (this.K) {
            return;
        }
        this.K = true;
        this.I.i(App.X1(xz1.f5));
        this.I.a();
        ((j60) this).a.E3(this.E, this.F, new d(this, ir2Var));
    }

    public void P(Bitmap bitmap, String str, boolean z) {
        this.E = bitmap;
        this.H.q(bitmap);
        ez2 ez2Var = this.H;
        float f = ((j60) this).r;
        float f2 = ((j60) this).o;
        ez2Var.s(f, (f2 + ((((j60) this).q - f2) / 2.0f)) - ((j60) this).l);
        this.F = str;
        this.L = z;
        this.I.i(App.X1(z ? xz1.n0 : xz1.b5));
        this.I.g(z ? -65536 : -16711936);
    }

    public boolean a(boolean z) {
        return true;
    }

    public void c(Canvas canvas) {
        super.c(canvas);
        this.H.f(canvas);
        this.I.b(canvas);
        cz2 cz2Var = this.J;
        if (cz2Var != null) {
            cz2Var.b(canvas);
        }
    }

    public boolean q(float f, float f2) {
        if (super.q(f, f2)) {
            return true;
        }
        if (this.I.k(f, f2)) {
            ((j60) this).a.m.d(ap2.B);
            if (this.L) {
                N(this.G, new b());
            } else {
                O(new a());
            }
            return true;
        }
        cz2 cz2Var = this.J;
        if (cz2Var == null || !cz2Var.k(f, f2)) {
            return false;
        }
        ((j60) this).a.m.d(ap2.B);
        if (this.L) {
            ((j60) this).a.G3(this.G);
        } else {
            O(new c());
        }
        return true;
    }

    public void s() {
        super.s();
        float f = ((j60) this).p - ((j60) this).n;
        float f2 = ((j60) this).q - ((j60) this).o;
        ez2 ez2Var = this.H;
        float f3 = ez2Var.e;
        float f4 = 0.5f;
        float f5 = f3 * 0.5f;
        float f6 = ez2Var.f;
        float f7 = f6 * 0.5f;
        if (f5 > f) {
            f4 = f / f3;
        } else if (f7 > f2) {
            f4 = f2 / f6;
        }
        ez2Var.s(((j60) this).r, ((j60) this).s);
        this.H.z(f4, f4);
        cz2 cz2Var = this.I;
        cz2Var.h(((j60) this).n + ((j60) this).m, (((j60) this).q - (((j60) this).l * 2.0f)) - cz2Var.m);
        cz2 cz2Var2 = this.J;
        if (cz2Var2 != null) {
            cz2Var2.h((((j60) this).p - ((j60) this).m) - cz2Var2.l, this.I.e());
        }
    }

    public void u(double d2) {
        D().B(d2);
    }

    public Bitmap w() {
        return n23.t("icons/photos.png");
    }

    public void p() {
    }

    public void n(float f, float f2) {
    }

    public void j(float f, float f2, float f3, float f4) {
    }
}
