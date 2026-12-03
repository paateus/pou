package ads_mobile_sdk;

import defpackage.na4;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tc3 implements o54 {
    public final fi2 a;

    public tc3(fi2 fi2Var) {
        fi2Var.getClass();
        this.a = fi2Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("enabled");
        if (!as2.z(str, "true", true) && !as2.z(str, "false", true)) {
            return j03.a;
        }
        fi2 fi2Var = this.a;
        boolean z = Boolean.parseBoolean(str);
        fi2Var.getClass();
        try {
            Object value = fi2Var.e.getValue();
            value.getClass();
            w41 w41Var = (w41) ((na4) value);
            w41Var.getClass();
            synchronized (w41.class) {
                w41Var.a.a(Boolean.valueOf(z), "paidv2_user_option");
            }
        } catch (Exception e) {
            xs3.a("Exception while setting GpidV2 UserOption", e, 4);
        }
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_SET_PAIDV2_PERSONALIZATION_ENABLED;
    }
}
