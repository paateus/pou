package ads_mobile_sdk;

import defpackage.me3;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fz1 {
    public final ix1 a;
    public final o20 b;

    public fz1(ix1 ix1Var, o20 o20Var) {
        ix1Var.getClass();
        o20Var.getClass();
        this.a = ix1Var;
        this.b = o20Var;
    }

    public final j03 a(Map map, r31 r31Var) {
        String lowerCase;
        Boolean boolZ0;
        me3 me3Var = r31Var.p;
        if (me3Var == null) {
            zn.d(this.b, (a20) null, (s20) null, new dz1(this, r31Var, null), 3, (Object) null);
            return j03.a;
        }
        String str = (String) map.get("forceOrientation");
        String str2 = (String) map.get("allowOrientationChange");
        boolean zBooleanValue = (str2 == null || (boolZ0 = es2.Z0(str2)) == null) ? true : boolZ0.booleanValue();
        if (str != null) {
            lowerCase = str.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
        } else {
            lowerCase = null;
        }
        zn.d(this.b, (a20) null, (s20) null, new ez1(me3Var, vz0.a(lowerCase, "landscape") ? 6 : vz0.a(lowerCase, "portrait") ? 7 : zBooleanValue ? -1 : 14, null), 3, (Object) null);
        return j03.a;
    }
}
