package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ku2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public ku2(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        aw3 aw3VarA = do0.a(this.a);
        aw3 aw3VarA2 = do0.a(this.b);
        aw3 aw3VarA3 = do0.a(this.c);
        na naVar = (na) this.d.get();
        return new ju2(aw3VarA, aw3VarA2, aw3VarA3, naVar.S().C(), naVar.S().v(), naVar.J(), naVar.V());
    }
}
