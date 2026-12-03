package ads_mobile_sdk;

import android.os.Bundle;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kt1 implements o54 {
    public final ls0 a;
    public final i2 b;

    public kt1(ls0 ls0Var, i2 i2Var) {
        ls0Var.getClass();
        i2Var.getClass();
        this.a = ls0Var;
        this.b = i2Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("eventName");
        if (str == null) {
            return j03.a;
        }
        String str2 = (String) map.get("eventId");
        if (str2 == null) {
            return j03.a;
        }
        is0 is0Var = is0.b;
        if (!vz0.a(str, "_ac")) {
            is0Var = is0.c;
            if (!vz0.a(str, "_ai")) {
                return j03.a;
            }
        }
        ls0 ls0Var = this.a;
        Bundle bundle = this.b.q;
        ls0Var.getClass();
        j03 j03VarA = ls0.a(ls0Var, is0Var, bundle, str2);
        return j03VarA == xz0.f() ? j03VarA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_LOG_SCION_EVENT;
    }
}
