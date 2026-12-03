package ads_mobile_sdk;

import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class eq2 implements o54 {
    public final i2 a;
    public final o54 b;

    public eq2(i2 i2Var, o54 o54Var) {
        i2Var.getClass();
        o54Var.getClass();
        this.a = i2Var;
        this.b = o54Var;
    }

    @Override // defpackage.o54
    public final void a(String str) {
        str.getClass();
        this.b.a(str);
    }

    @Override // defpackage.o54
    public final o54 f() {
        return this.b.f();
    }

    @Override // defpackage.o54
    public final u11 g() {
        return this.b.g();
    }

    @Override // defpackage.o54
    public final boolean i() {
        return this.b.i();
    }

    @Override // defpackage.o54
    public final String k() {
        vc1 vc1Var = this.a.J;
        if (vc1Var != null) {
            return vc1Var.e;
        }
        return null;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        return this.b.a(r31Var, map, r10Var);
    }
}
