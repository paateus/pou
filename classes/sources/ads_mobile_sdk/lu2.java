package ads_mobile_sdk;

import defpackage.fc4;
import defpackage.ib4;
import defpackage.ld4;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lu2 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public lu2(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, vh1 vh1Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vl3Var4;
        this.e = vl3Var5;
        this.f = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        ib4 ib4Var = (ib4) this.a.get();
        ld4 ld4Var = (ld4) this.b.get();
        fc4 fc4Var = (fc4) this.c.get();
        ts3 ts3Var = (ts3) this.d.get();
        defpackage.zt3 zt3Var = (defpackage.zt3) this.e.get();
        na naVar = (na) this.f.get();
        return new rw3(ib4Var, ld4Var, fc4Var, ts3Var, zt3Var, naVar.S().x(), naVar.S().y(), naVar.S().B());
    }
}
