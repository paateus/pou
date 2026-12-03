package ads_mobile_sdk;

import defpackage.me3;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class du0 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public du0(vh1 vh1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        me3 me3Var;
        zy zyVar = (zy) this.a.get();
        defpackage.vl3 vl3Var = this.b;
        defpackage.vl3 vl3Var2 = this.c;
        zyVar.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        if (zyVar.u) {
            Object obj = vl3Var2.get();
            obj.getClass();
            me3Var = (me3) obj;
        } else {
            Object obj2 = vl3Var.get();
            obj2.getClass();
            me3Var = (me3) obj2;
        }
        return (me3) defpackage.xv3.c(me3Var);
    }
}
