package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sr1 extends wx0 {
    public qr1 l;
    public zr1 m;

    public sr1(fn1 fn1Var, qr1 qr1Var, zr1 zr1Var) {
        super(fn1Var, null, "");
        this.l = qr1Var;
        this.m = zr1Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        ArrayList arrayListC = this.l.c();
        g33 g33Var = this.d;
        if (arrayListC != null) {
            g33Var.I(new as1(this.b, this.c, g33Var, this.a, this.l, arrayListC, this.m));
        } else {
            g33Var.I(new rr1(this.b, this.c, g33Var, this.a, this.l, this.m));
        }
    }

    public void h(SparseArray sparseArray, SparseArray sparseArray2) {
        tr1 tr1Var = (tr1) this.m.c.a.c(this.l.h(), sparseArray, sparseArray2);
        if (tr1Var != null) {
            f(tr1Var.q(true));
            ez2 ez2Var = this.k;
            float f = ez2Var.f;
            float f2 = this.e;
            if (f > f2 * 100.0f) {
                float f3 = (f2 * 100.0f) / f;
                ez2Var.z(f3, f3);
            }
        }
        g(this.l.g());
    }
}
