package defpackage;

import androidx.lifecycle.p;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class uy0 implements p.b {
    public final q33[] b;

    public uy0(q33... q33VarArr) {
        q33VarArr.getClass();
        this.b = q33VarArr;
    }

    @Override // androidx.lifecycle.p.b
    public p33 b(Class cls, b30 b30Var) {
        cls.getClass();
        b30Var.getClass();
        p33 p33Var = null;
        for (q33 q33Var : this.b) {
            if (vz0.a(q33Var.a(), cls)) {
                Object objInvoke = q33Var.b().invoke(b30Var);
                p33Var = objInvoke instanceof p33 ? (p33) objInvoke : null;
            }
        }
        if (p33Var != null) {
            return p33Var;
        }
        kn.a("No initializer set for given class ".concat(cls.getName()));
        return null;
    }
}
