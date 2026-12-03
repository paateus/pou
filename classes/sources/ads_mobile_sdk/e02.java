package ads_mobile_sdk;

import defpackage.dq3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class e02 implements dq3 {
    public final dq3 a;
    public final dq3 b;
    public final nm0 c;

    public e02(dq3 dq3Var, dq3 dq3Var2, nm0 nm0Var) {
        dq3Var.getClass();
        dq3Var2.getClass();
        nm0Var.getClass();
        this.a = dq3Var;
        this.b = dq3Var2;
        this.c = nm0Var;
    }

    @Override // defpackage.dq3
    public final defpackage.vt3 a(String str) {
        str.getClass();
        defpackage.vt3 vt3VarA = this.b.a(str);
        if (vt3VarA != null) {
            return new d02(vt3VarA, this);
        }
        if (this.a.a(str) != null) {
            return this.a.a(str);
        }
        return null;
    }
}
