package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lq2 extends wx0 {
    public jq2 l;
    public vq2 m;

    public lq2(fn1 fn1Var, jq2 jq2Var, vq2 vq2Var) {
        super(fn1Var, null, "");
        this.l = jq2Var;
        this.m = vq2Var;
        if (jq2.k(jq2Var.a())) {
            float f = this.e * 100.0f;
            this.i = f;
            this.h = f;
            this.k.s(f / 2.0f, f / 2.0f);
        }
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        ArrayList arrayListC = this.l.c();
        g33 g33Var = this.d;
        if (arrayListC != null) {
            g33Var.I(new qq2(this.b, this.c, g33Var, this.a, false, this.l, arrayListC, this.m));
        } else {
            g33Var.I(new kq2(this.b, this.c, g33Var, this.a, this.l, this.m));
        }
    }

    public void h(SparseArray sparseArray, SparseArray sparseArray2) {
        f(this.l.g(this.m.c.a, sparseArray, sparseArray2));
        g(this.l.h());
    }
}
