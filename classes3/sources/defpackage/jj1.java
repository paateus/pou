package defpackage;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class jj1 extends wx0 {
    public hj1 l;
    public tj1 m;
    public ez2 n;

    public jj1(fn1 fn1Var, hj1 hj1Var, tj1 tj1Var) {
        super(fn1Var, null, "");
        this.l = hj1Var;
        this.m = tj1Var;
        ez2 ez2Var = new ez2((Bitmap) null);
        this.n = ez2Var;
        ez2Var.o();
    }

    @Override // defpackage.wx0, defpackage.l60
    public void a(Canvas canvas) {
        super.a(canvas);
        this.n.f(canvas);
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        ArrayList arrayListC = this.l.c();
        g33 g33Var = this.d;
        if (arrayListC != null) {
            g33Var.I(new oj1(this.b, this.c, g33Var, this.a, false, this.l, arrayListC, this.m));
        } else {
            g33Var.I(new ij1(this.b, this.c, g33Var, this.a, this.l, this.m));
        }
    }

    public void h(Bitmap bitmap, float f, SparseArray sparseArray, SparseArray sparseArray2) {
        f(bitmap);
        ez2 ez2Var = this.k;
        ez2Var.l = (this.e * 103.0f) - ez2Var.f;
        kj1 kj1Var = (kj1) this.m.c.a.c(this.l.i(), sparseArray, sparseArray2);
        if (kj1Var != null) {
            this.n.q(kj1Var.o(f));
            this.n.x((this.k.i() - this.n.g) + (kj1Var.s() * this.e * f), this.k.j() + (kj1Var.t() * this.e * f));
        }
        g(this.l.g());
    }
}
