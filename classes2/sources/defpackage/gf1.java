package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class gf1 extends l60 {
    public mf1 j;
    public dz2 k;
    public dz2 l;
    public dz2 m;
    public ez2 n;
    public ez2 o;
    public ez2 p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ym {
        public final /* synthetic */ ef1 a;
        public final /* synthetic */ gf1 b;

        public a(gf1 gf1Var, ef1 ef1Var) {
            this.a = ef1Var;
            this.b = gf1Var;
        }

        public void a(boolean z) {
            if (z) {
                this.a.k0(this.b.j);
            }
        }
    }

    public gf1(fn1 fn1Var, ff1 ff1Var, boolean z, boolean z2, boolean z3) {
        super(fn1Var, 143.0f, 190.0f);
        ez2 ez2Var = new ez2(null);
        this.n = ez2Var;
        ez2Var.o();
        dz2 dz2Var = new dz2("", 30.0f, -1, 6.0f, -16777216, fn1Var.a.z, ((l60) this).h);
        this.k = dz2Var;
        dz2Var.l(((l60) this).h / 2.0f, ((l60) this).e * 130.0f);
        dz2 dz2Var2 = this.k;
        Paint.Align align = Paint.Align.CENTER;
        dz2Var2.h(align);
        f(ff1Var);
        if (ff1Var != null) {
            this.q = z;
            if (z) {
                dz2 dz2Var3 = new dz2(App.X1(xz1.X1) + ": " + ff1Var.l.d(), 26.0f, -16777216, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1, fn1Var.a.z, ((l60) this).h);
                this.l = dz2Var3;
                dz2Var3.l(((l60) this).h / 2.0f, this.k.c + (((l60) this).e * 30.0f));
                this.l.h(align);
            }
            this.r = z2;
            if (z2) {
                this.p = new ez2(n23.t("coin/coin_tiny.png"));
                dz2 dz2Var4 = new dz2(ff1Var.k.d() + "", 26.0f, -16777216, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1, fn1Var.a.z, ((l60) this).h - (((l60) this).e * 22.0f));
                this.m = dz2Var4;
                dz2Var4.l(((l60) this).h / 2.0f, this.l.c + (((l60) this).e * 25.0f));
                this.m.h(align);
                Rect rectD = this.m.d();
                this.p.s(((((l60) this).h / 2.0f) - ((rectD.right - rectD.left) / 2)) - (((l60) this).e * 5.0f), this.m.c - ((rectD.bottom - rectD.top) / 2));
                this.m.b = (((l60) this).h / 2.0f) + (this.p.e / 2.0f);
            }
            this.s = z3;
            if (z3) {
                ez2 ez2Var2 = new ez2(n23.t("icons/multiplayer/crown.png"));
                this.o = ez2Var2;
                ez2Var2.s(((l60) this).h / 2.0f, ez2Var2.h);
            }
        }
    }

    public void a(Canvas canvas) {
        this.n.f(canvas);
        if (this.j != null) {
            this.k.c(canvas);
            if (this.q) {
                this.l.c(canvas);
            }
            if (this.r) {
                this.m.c(canvas);
                this.p.f(canvas);
            }
            if (this.s) {
                this.o.f(canvas);
            }
        }
    }

    public void c(float f, float f2) {
        if (this.j != null) {
            ef1 ef1Var = (ef1) ((l60) this).a;
            if (!ef1Var.j0() || this.j.b) {
                return;
            }
            ((l60) this).b.m.d(ap2.B);
            App app = ((l60) this).b;
            app.V3(null, app.getString(xz1.V4), new a(this, ef1Var));
        }
    }

    public void f(mf1 mf1Var) {
        this.j = mf1Var;
        this.s = false;
        this.r = false;
        this.q = false;
        if (mf1Var == null) {
            this.n.q(n23.t("icons/multiplayer/empty_slot.png"));
            this.n.s(((l60) this).h / 2.0f, ((l60) this).e * 60.0f);
            ez2 ez2Var = this.n;
            ez2Var.t = 1.0f;
            ez2Var.r = 1.0f;
            return;
        }
        this.k.o(mf1Var.d);
        this.n.q(mf1Var.g);
        this.n.s(((l60) this).h / 2.0f, ((l60) this).e * 60.0f);
        ez2 ez2Var2 = this.n;
        float f = ez2Var2.f;
        float f2 = ((l60) this).e;
        if (f <= f2 * 90.0f) {
            ez2Var2.t = 1.0f;
            ez2Var2.r = 1.0f;
        } else {
            float f3 = (f2 * 90.0f) / f;
            ez2Var2.t = f3;
            ez2Var2.r = f3;
        }
    }

    public void e(double d) {
    }
}
