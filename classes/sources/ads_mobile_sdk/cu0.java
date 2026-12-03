package ads_mobile_sdk;

import defpackage.pu3;
import defpackage.wg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cu0 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public cu0(vh1 vh1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vl3Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        wg4 wg4Var;
        zy zyVar = (zy) this.a.get();
        defpackage.vl3 vl3Var = this.b;
        defpackage.vl3 vl3Var2 = this.c;
        zyVar.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        if (zyVar.u) {
            Object obj = vl3Var2.get();
            obj.getClass();
            wg4Var = (wg4) obj;
        } else {
            Object obj2 = vl3Var.get();
            obj2.getClass();
            wg4Var = (wg4) obj2;
        }
        return (wg4) defpackage.xv3.c(wg4Var);
    }
}
