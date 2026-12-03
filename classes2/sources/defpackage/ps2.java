package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class ps2 extends ao0 {
    public qs2 b0;
    public cz2 c0;
    public dz2 d0;
    public dz2 e0;
    public dz2 f0;
    public int g0;
    public int h0;
    public int i0;
    public boolean j0;

    public ps2(App app, zp2 zp2Var, g33 g33Var, do0 do0Var, go0 go0Var) {
        super(app, zp2Var, g33Var, do0Var, go0Var);
        qs2 qs2Var = (qs2) do0Var;
        this.b0 = qs2Var;
        this.g0 = qs2Var.p.d();
        this.c0 = new cz2(this.b0.B(), 27, -11602433, app.z, M());
        float f = this.d * 230.0f;
        if (this.H) {
            this.h0 = this.g0;
            int i = go0Var.c;
            this.i0 = i;
            dz2 dz2Var = new dz2(n23.q(i), 45.0f, -1, 6.0f, -16777216, app.z, f);
            this.d0 = dz2Var;
            Paint.Align align = Paint.Align.CENTER;
            dz2Var.h(align);
            int iY = this.b0.y();
            if (iY == 0 || this.i0 < iY) {
                this.b0.C(this.i0);
                zp2Var.c = true;
            }
            if (iY > 0 && this.i0 < iY) {
                this.j0 = true;
                dz2 dz2Var2 = new dz2(App.X1(xz1.l3), 30.0f, -12387537, 5.0f, -16777216, app.z, f);
                this.f0 = dz2Var2;
                dz2Var2.h(align);
            }
        }
        dz2 dz2Var3 = new dz2("", 30.0f, -1, 6.0f, -16777216, app.z, f);
        this.e0 = dz2Var3;
        dz2Var3.h(Paint.Align.CENTER);
        R();
    }

    @Override // defpackage.ao0
    public float M() {
        return this.d * 210.0f;
    }

    public final void R() {
        int iY = this.b0.y();
        String str = "";
        if (this.H && this.g0 == this.h0) {
            dz2 dz2Var = this.e0;
            if (iY != this.i0) {
                str = App.X1(xz1.u) + ": " + n23.q(iY);
            }
            dz2Var.o(str);
            return;
        }
        dz2 dz2Var2 = this.e0;
        if (iY > 0) {
            str = App.X1(xz1.u) + ": " + n23.q(iY);
        }
        dz2Var2.o(str);
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void c(Canvas canvas) {
        super.c(canvas);
        this.c0.b(canvas);
        if (!this.H || this.g0 != this.h0) {
            this.e0.c(canvas);
            return;
        }
        this.d0.c(canvas);
        if (this.j0) {
            this.f0.c(canvas);
        } else {
            this.e0.c(canvas);
        }
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public boolean q(float f, float f2) {
        if (super.q(f, f2) || !this.c0.k(f, f2)) {
            return false;
        }
        this.a.m.d(ap2.B);
        this.g0 = this.b0.x();
        this.c0.i(this.b0.B());
        R();
        return false;
    }

    @Override // defpackage.ao0, defpackage.jw2, defpackage.j60
    public void s() {
        super.s();
        float f = this.q - this.o;
        float f2 = this.o + ((this.a.s1() ? 0.55f : 0.58f) * f);
        if (this.H) {
            this.d0.l(this.r, f2);
            if (this.j0) {
                this.f0.l(this.r, this.d0.c + (this.d * 35.0f));
            }
        }
        this.e0.l(this.r, f2 + (this.d * 50.0f));
        if (this.J > 0) {
            P(this.o + (f * 0.34f));
        }
        cz2 cz2Var = this.N;
        cz2Var.j((this.p - this.m) - cz2Var.l);
        this.c0.h(this.m, this.N.d() - (this.c0.m / 2.0f));
    }
}
