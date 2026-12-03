package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ie0 extends l60 {
    public he0 j;
    public de0 k;
    public ez2 l;
    public dz2 m;

    public ie0(fn1 fn1Var, he0 he0Var, de0 de0Var) {
        super(fn1Var, 440.0f, he0Var.h());
        this.j = he0Var;
        this.k = de0Var;
        this.l = new ez2((Bitmap) null);
        this.m = new dz2("", 30.0f, -1, 6.0f, -16777216, ((j60) fn1Var).a.z, this.e * 175.0f);
    }

    @Override // defpackage.l60
    public void a(Canvas canvas) {
        this.l.f(canvas);
        this.m.c(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new vd0(this.b, this.c, g33Var, this.a, this.j, this.k));
    }

    public void f() {
        this.l.q(this.j.j());
        ez2 ez2Var = this.l;
        ez2Var.x(this.e * 15.0f, (this.i / 2.0f) - (ez2Var.f / 2.0f));
        this.m.o(this.j.e());
        dz2 dz2Var = this.m;
        ez2 ez2Var2 = this.l;
        float f = ez2Var2.k + ez2Var2.e;
        float f2 = this.e;
        dz2Var.l(f + (f2 * 10.0f), (this.i / 2.0f) + (f2 * 10.0f));
    }

    @Override // defpackage.l60
    public void e(double d) {
    }
}
