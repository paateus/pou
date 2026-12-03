package defpackage;

import android.graphics.Canvas;
import android.graphics.Paint;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class gq1 extends l60 {
    public fq1 j;
    public ep1 k;
    public ep1 l;
    public dz2 m;

    public gq1(fn1 fn1Var, fq1 fq1Var, ep1 ep1Var) {
        super(fn1Var, 210.0f, 190.0f);
        this.j = fq1Var;
        this.k = ep1Var;
        dz2 dz2Var = new dz2(((eq1) fq1Var.a).v(), 30.0f, -1, 5.0f, -16777216, this.b.z);
        this.m = dz2Var;
        dz2Var.h(Paint.Align.CENTER);
        this.m.l(this.h / 2.0f, this.i - (this.e * 5.0f));
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        ep1 ep1Var = this.l;
        if (ep1Var != null) {
            ep1Var.b(canvas);
        }
        this.m.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        if (!this.j.m()) {
            this.j.x().o();
            zn1 zn1Var = this.d;
            zn1Var.I(new jp1(this.b, this.c, zn1Var, this.a, new hq1(this.j, true, this.k, zn1Var instanceof zn1 ? zn1Var.G0 : null)));
        } else {
            this.k.l(this.j);
            zp2 zp2Var = this.c;
            zp2Var.m0.d = this.j;
            g33 g33Var = this.d;
            g33Var.I(new uq1(this.b, zp2Var, g33Var, null, this.k));
        }
    }

    public void f() {
        ep1 ep1Var = new ep1();
        ep1Var.l(this.j);
        if (!this.j.m()) {
            int iP = this.j.v().p();
            ep1Var.h((gp1) this.j.w().i(iP));
            ep1Var.k((xp1) this.j.D().i(iP));
            ep1Var.m((nq1) this.j.F().i(iP));
            ep1Var.i((pp1) this.j.C().i(iP));
        }
        ep1Var.n(this.h / 2.0f, this.i - (this.e * 30.0f));
        this.l = ep1Var;
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
