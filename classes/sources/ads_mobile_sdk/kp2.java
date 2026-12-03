package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kp2 implements o54 {
    public final o54 a;
    public String b;

    public kp2(i2 i2Var, o54 o54Var) {
        i2Var.getClass();
        o54Var.getClass();
        this.a = o54Var;
        vc1 vc1Var = i2Var.J;
        this.b = vc1Var != null ? vc1Var.e : null;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        return this.a.a(r31Var, map, r10Var);
    }

    @Override // defpackage.o54
    public final o54 f() {
        return this.a.f();
    }

    @Override // defpackage.o54
    public final u11 g() {
        return this.a.g();
    }

    @Override // defpackage.o54
    public final boolean i() {
        return this.a.i();
    }

    @Override // defpackage.o54
    public final String k() {
        return this.b;
    }

    @Override // defpackage.o54
    public final void a(String str) {
        str.getClass();
        this.b = str;
    }
}
