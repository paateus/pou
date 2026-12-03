package ads_mobile_sdk;

import defpackage.wm3;
import defpackage.y74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ox2 implements nh0 {
    public final /* synthetic */ a20 a;
    public final /* synthetic */ wm3 b;

    public ox2(a20 a20Var, wm3 wm3Var) {
        this.a = a20Var;
        this.b = wm3Var;
    }

    public final Object emit(Object obj, r10 r10Var) {
        y74 y74Var = (y74) obj;
        if (y74Var instanceof rx2) {
            Object objG = zn.g(this.a, new lx2(this.b, y74Var, null), r10Var);
            return objG == xz0.f() ? objG : j03.a;
        }
        if (!(y74Var instanceof qx2)) {
            return j03.a;
        }
        Object objG2 = zn.g(this.a, new nx2(this.b, y74Var, null), r10Var);
        return objG2 == xz0.f() ? objG2 : j03.a;
    }
}
