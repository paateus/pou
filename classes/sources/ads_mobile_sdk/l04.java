package ads_mobile_sdk;

import defpackage.cn1;
import java.util.Optional;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l04 implements defpackage.k14 {
    public final Optional a;
    public final o20 b;
    public final ex0 c;

    public l04(Optional optional, o20 o20Var, ex0 ex0Var) {
        optional.getClass();
        o20Var.getClass();
        ex0Var.getClass();
        this.a = optional;
        this.b = o20Var;
        this.c = ex0Var;
    }

    @Override // defpackage.k14
    public final j03 a(boolean z) {
        ex0 ex0Var = this.c;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:pause_webview_when_not_visible", Boolean.TRUE, yr.b)).booleanValue()) {
            r31 r31Var = (r31) cn1.b(this.a);
            if (r31Var == null) {
                return j03.a;
            }
            o20 o20Var = this.b;
            if (z) {
                j04 j04Var = new j04(r31Var, null);
                sb0 sb0Var = sb0.a;
                o20Var.getClass();
                sb0Var.getClass();
                zn.d(o20Var, sb0Var, (s20) null, new ws3(j04Var, null), 2, (Object) null);
            } else {
                k04 k04Var = new k04(r31Var, null);
                sb0 sb0Var2 = sb0.a;
                o20Var.getClass();
                sb0Var2.getClass();
                zn.d(o20Var, sb0Var2, (s20) null, new ws3(k04Var, null), 2, (Object) null);
            }
        }
        return j03.a;
    }
}
