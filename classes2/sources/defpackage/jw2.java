package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;
import me.pou.app.view.AppView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class jw2 extends j60 {
    public ez2 A;
    public ez2 B;
    public boolean C;
    public boolean D;
    public dz2 x;
    public dz2 y;
    public ez2 z;

    public jw2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, String str, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6) {
        super(app, zp2Var, g33Var, j60Var, z);
        this.x = new dz2(str, A(), y(), C(), B(), app.z);
        if (z5 || (z4 && j60Var != null)) {
            this.A = new ez2(w());
        }
        if (z3) {
            this.z = new ez2(x());
        }
        this.C = z6;
        if (z2) {
            this.B = new ez2(n23.t("coin/coin_add.png"));
            dz2 dz2Var = new dz2("", 20.0f, -1, 6.0f, -16777216, app.z, this.d * 85.0f);
            this.y = dz2Var;
            dz2Var.h(Paint.Align.RIGHT);
            v();
        }
    }

    public int A() {
        return 35;
    }

    public int B() {
        return -1;
    }

    public int C() {
        return 4;
    }

    public ez2 D() {
        return this.A;
    }

    public ez2 E() {
        return this.z;
    }

    public String F() {
        return this.x.f();
    }

    public dz2 G() {
        return this.x;
    }

    public void H() {
        this.a.m.d(ap2.B);
        j60 j60Var = this.f;
        g33 g33Var = this.e;
        if (j60Var != null) {
            g33Var.I(j60Var);
        } else {
            g33Var.j();
        }
    }

    public void I() {
        j60 j60Var;
        this.a.m.d(ap2.B);
        if (!this.C || (j60Var = this.f) == null) {
            this.e.j();
        } else {
            this.e.I(j60Var);
        }
    }

    public void J(String str) {
        this.x.o(str);
    }

    @Override // defpackage.j60
    public boolean b() {
        return AppView.m >= 1.5f;
    }

    @Override // defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.x.c(canvas);
        ez2 ez2Var = this.A;
        if (ez2Var != null) {
            ez2Var.f(canvas);
        }
        ez2 ez2Var2 = this.z;
        if (ez2Var2 != null) {
            ez2Var2.f(canvas);
        }
        ez2 ez2Var3 = this.B;
        if (ez2Var3 == null || !this.D) {
            return;
        }
        ez2Var3.f(canvas);
        this.y.c(canvas);
    }

    @Override // defpackage.j60
    public boolean q(float f, float f2) {
        ez2 ez2Var = this.z;
        if (ez2Var != null && ez2Var.k(f, f2, false)) {
            I();
            return true;
        }
        ez2 ez2Var2 = this.A;
        if (ez2Var2 != null && ez2Var2.k(f, f2, false)) {
            H();
            return true;
        }
        ez2 ez2Var3 = this.B;
        if (ez2Var3 == null || !this.D || !ez2Var3.k(f, f2, false)) {
            return false;
        }
        j60 j60Var = this.e.b0;
        if (j60Var == null || !(j60Var instanceof lv)) {
            this.a.m.d(ap2.B);
            g33 g33Var = this.e;
            g33Var.I(new lv(this.a, this.b, g33Var, this, (kv) null));
        }
        return true;
    }

    @Override // defpackage.j60
    public void s() {
        super.s();
        float f = this.o + this.l;
        float f2 = this.n;
        float f3 = this.m;
        float f4 = f2 + f3;
        float f5 = this.p - f3;
        ez2 ez2Var = this.A;
        if (ez2Var != null) {
            ez2Var.x(f4, f);
            f4 += this.A.e + this.m;
        }
        ez2 ez2Var2 = this.z;
        if (ez2Var2 != null) {
            float f6 = f5 - ez2Var2.e;
            ez2Var2.x(f6, f);
            f5 = f6 - this.m;
        }
        if (this.B != null) {
            if (this.e.o()) {
                this.D = false;
            } else {
                this.D = true;
                ez2 ez2Var3 = this.B;
                ez2Var3.x(f5 - ez2Var3.e, f);
                dz2 dz2Var = this.y;
                ez2 ez2Var4 = this.B;
                dz2Var.l(ez2Var4.k + ez2Var4.e, ez2Var4.l + (this.d * 52.0f));
                f5 -= (this.d * 70.0f) + this.m;
            }
        }
        if (this.D && AppView.m >= 0.63f) {
            this.x.h(Paint.Align.LEFT);
            this.x.l(f4, this.o + (z() * this.l));
            this.x.k(f5 - f4);
            return;
        }
        this.x.h(Paint.Align.CENTER);
        this.x.l(this.r, this.o + (this.l * 5.0f));
        float f7 = this.r;
        if (f5 - f7 > f7 - f4) {
            f5 = f7 + (f7 - f4);
        } else {
            f4 = f7 - (f5 - f7);
        }
        this.x.k(f5 - f4);
    }

    @Override // defpackage.j60
    public void v() {
        dz2 dz2Var = this.y;
        if (dz2Var != null) {
            dz2Var.o(this.b.D.E() + "");
        }
    }

    public Bitmap w() {
        return n23.t("dialog/back.png");
    }

    public Bitmap x() {
        return n23.t("dialog/close.png");
    }

    public int y() {
        return -16777216;
    }

    public float z() {
        return 4.8f;
    }

    public jw2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, String str, boolean z2, boolean z3) {
        this(app, zp2Var, g33Var, j60Var, z, str, z2, z3, true, false, false);
    }

    public jw2(App app, zp2 zp2Var, g33 g33Var, j60 j60Var, boolean z, String str, boolean z2) {
        this(app, zp2Var, g33Var, j60Var, z, str, z2, true, true, false, false);
    }
}
