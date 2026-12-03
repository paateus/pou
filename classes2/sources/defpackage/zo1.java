package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class zo1 extends j60 {
    public cz2 A;
    public ez2 B;
    public ez2 C;
    public dz2 D;
    public cz2 x;
    public cz2 y;
    public cz2 z;

    public zo1(App app, zp2 zp2Var, uo0 uo0Var) {
        super(app, zp2Var, uo0Var, null, true);
        this.x = new cz2(App.X1(xz1.Y4), 30, -16711936, app.z);
        this.y = new cz2(App.X1(xz1.E5), 30, -11602433, app.z);
        if (!uo0Var.j0() || uo0Var.i0()) {
            this.z = new cz2(App.X1(xz1.X4), 30, -256, app.z);
        }
        this.A = new cz2(App.X1(xz1.Q4), 30, -42920, app.z);
        this.B = new ez2(n23.t("icons/games.png"));
        this.C = new ez2(n23.t("coin/coin_add.png"));
        dz2 dz2Var = new dz2("", 20.0f, -1, 6.0f, -16777216, app.z, this.d * 85.0f);
        this.D = dz2Var;
        dz2Var.h(Paint.Align.RIGHT);
        v();
    }

    @Override // defpackage.j60
    public boolean a(boolean z) {
        return true;
    }

    @Override // defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.x.b(canvas);
        this.y.b(canvas);
        cz2 cz2Var = this.z;
        if (cz2Var != null) {
            cz2Var.b(canvas);
        }
        this.A.b(canvas);
        this.B.f(canvas);
        this.C.f(canvas);
        this.D.c(canvas);
    }

    @Override // defpackage.j60
    public boolean q(float f, float f2) {
        if (this.x.k(f, f2)) {
            this.a.m.d(ap2.B);
            this.e.j();
            return true;
        }
        if (this.y.k(f, f2)) {
            this.a.m.d(ap2.B);
            g33 g33Var = this.e;
            g33Var.I(new ak2(this.a, this.b, g33Var, this));
            return true;
        }
        cz2 cz2Var = this.z;
        if (cz2Var != null && cz2Var.k(f, f2)) {
            this.a.m.d(ap2.B);
            boolean zJ0 = ((uo0) this.e).j0();
            g33 g33Var2 = this.e;
            if (zJ0) {
                ((uo0) g33Var2).r0();
            } else {
                ((uo0) g33Var2).B0();
            }
            return true;
        }
        if (this.A.k(f, f2)) {
            this.a.m.d(ap2.B);
            ((uo0) this.e).X();
            return true;
        }
        if (this.B.k(f, f2, false)) {
            this.a.m.d(ap2.B);
            g33 g33Var3 = this.e;
            g33Var3.I(new vo0(this.a, this.b, g33Var3, this, (ArrayList) null));
            return true;
        }
        if (!this.C.k(f, f2, false)) {
            return false;
        }
        this.a.m.d(ap2.B);
        g33 g33Var4 = this.e;
        g33Var4.I(new lv(this.a, this.b, g33Var4, this, (kv) null));
        return true;
    }

    @Override // defpackage.j60
    public void s() {
        super.s();
        float f = this.z != null ? 170.0f : 125.0f;
        float f2 = this.d;
        float f3 = 90.0f * f2;
        cz2 cz2Var = this.x;
        cz2Var.h(this.r - (cz2Var.l / 2.0f), this.s - (f * f2));
        cz2 cz2Var2 = this.y;
        cz2Var2.h(this.r - (cz2Var2.l / 2.0f), this.x.e() + f3);
        cz2 cz2Var3 = this.z;
        if (cz2Var3 != null) {
            cz2Var3.h(this.r - (cz2Var3.l / 2.0f), this.y.e() + f3);
            cz2 cz2Var4 = this.A;
            cz2Var4.h(this.r - (cz2Var4.l / 2.0f), this.z.e() + f3);
        } else {
            cz2 cz2Var5 = this.A;
            cz2Var5.h(this.r - (cz2Var5.l / 2.0f), this.y.e() + f3);
        }
        ez2 ez2Var = this.B;
        float f4 = this.n;
        float f5 = this.d;
        ez2Var.x(f4 + (15.0f * f5), this.o + (f5 * 10.0f));
        ez2 ez2Var2 = this.C;
        ez2Var2.x((this.p - this.m) - ez2Var2.e, this.o + (this.d * 10.0f));
        dz2 dz2Var = this.D;
        ez2 ez2Var3 = this.C;
        dz2Var.l(ez2Var3.k + ez2Var3.e, ez2Var3.l + (this.d * 52.0f));
    }

    @Override // defpackage.j60
    public void v() {
        this.D.o(this.b.D.E() + "");
    }

    @Override // defpackage.j60
    public void p() {
    }

    @Override // defpackage.j60
    public void u(double d) {
    }

    @Override // defpackage.j60
    public void n(float f, float f2) {
    }

    @Override // defpackage.j60
    public void j(float f, float f2, float f3, float f4) {
    }
}
