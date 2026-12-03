package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wd0 extends q71 {
    public ud0 p;
    public de0 q;

    public wd0(fn1 fn1Var, ud0 ud0Var, de0 de0Var) {
        super(fn1Var, 440, 110, ud0Var.e(), null, false);
        this.p = ud0Var;
        this.q = de0Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        ArrayList arrayListC = this.p.c();
        g33 g33Var = this.d;
        if (arrayListC != null) {
            g33Var.I(new ee0(this.b, this.c, g33Var, this.a, false, this.p, arrayListC, this.q));
        } else {
            g33Var.I(new vd0(this.b, this.c, g33Var, this.a, this.p, this.q));
        }
    }

    public void h(SparseArray sparseArray, SparseArray sparseArray2) {
        xd0 xd0Var = (xd0) this.q.e.a.c(this.p.g(), sparseArray, sparseArray2);
        if (xd0Var != null) {
            f(xd0Var.o());
            ez2 ez2Var = this.k;
            float f = ez2Var.f;
            float f2 = this.e;
            if (f > f2 * 105.0f) {
                float f3 = (f2 * 105.0f) / f;
                ez2Var.z(f3, f3);
            }
        }
    }
}
