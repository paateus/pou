package defpackage;

import android.util.SparseArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ij0 extends o2 {
    public ij0() {
        super(new gj0(), null);
    }

    @Override // defpackage.o2
    public j2 f(jl2 jl2Var) {
        return new hj0(jl2Var, this);
    }

    @Override // defpackage.o2
    public void n(String str, int i, int i2) {
        if (str.equals("")) {
            return;
        }
        try {
            m(new JSONObject(str), i, i2);
            if (i2 < 74) {
                hj0 hj0Var = (hj0) i(201);
                hj0Var.f.a(3);
                hj0Var.g.f(3);
                b(hj0Var);
                hj0 hj0Var2 = (hj0) i(304);
                hj0Var2.f.a(5);
                hj0Var2.g.f(5);
                b(hj0Var2);
            }
        } catch (Exception unused) {
        }
    }

    @Override // defpackage.o2
    public void o() {
        SparseArray sparseArray = new SparseArray();
        SparseArray sparseArray2 = new SparseArray();
        e(201, sparseArray, sparseArray2).f.g(3);
        e(304, sparseArray, sparseArray2).f.g(5);
    }
}
