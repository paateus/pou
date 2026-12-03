package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tx3 implements o54 {
    public final a20 a;

    public tx3(a20 a20Var) {
        a20Var.getClass();
        this.a = a20Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("action");
        if (str == null || es2.f0(str)) {
            xs3.a("Action is missing from a video GMSG: " + map, null, 6);
            return j03.a;
        }
        Splitter splitter = f01.a;
        f01.b("Handling \"" + str + "\" video GMSG", null);
        q41 q41VarD = r31Var.d();
        if (q41VarD == null) {
            return j03.a;
        }
        int iHashCode = str.hashCode();
        if (iHashCode != 114148) {
            if (iHashCode != 3532159) {
                if (iHashCode == 1762557398 && str.equals("timeupdate")) {
                    Object objG = zn.g(this.a, new qx3(map, q41VarD, null), r10Var);
                    return objG == xz0.f() ? objG : j03.a;
                }
            } else if (str.equals("skip")) {
                Object objG2 = zn.g(this.a, new rx3(q41VarD, null), r10Var);
                return objG2 == xz0.f() ? objG2 : j03.a;
            }
        } else if (str.equals("src")) {
            Object objG3 = zn.g(this.a, new sx3(map, q41VarD, null), r10Var);
            return objG3 == xz0.f() ? objG3 : j03.a;
        }
        xs3.a("Unhandled video GMSG: " + map, null, 6);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_VIDEO;
    }

    @Override // defpackage.o54
    public final boolean i() {
        return true;
    }
}
