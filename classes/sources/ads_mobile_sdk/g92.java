package ads_mobile_sdk;

import defpackage.cn1;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g92 implements defpackage.nf3 {
    public final ix1 a;
    public final Optional b;
    public final o20 c;

    public g92(ix1 ix1Var, Optional optional, o20 o20Var) {
        ix1Var.getClass();
        optional.getClass();
        o20Var.getClass();
        this.a = ix1Var;
        this.b = optional;
        this.c = o20Var;
    }

    @Override // defpackage.nf3
    public final Object b(ey3 ey3Var, r10 r10Var) {
        r31 r31Var = (r31) cn1.b(this.b);
        if (r31Var == null) {
            return j03.a;
        }
        gy3 gy3Var = ey3Var.a;
        if (gy3Var == gy3.a || gy3Var == gy3.b) {
            zn.d(this.c, (a20) null, (s20) null, new f92(this, r31Var, null), 3, (Object) null);
        }
        return j03.a;
    }
}
