package ads_mobile_sdk;

import android.net.Uri;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l52 implements o54 {
    public final v3 a;
    public final d63 b;

    public l52(v3 v3Var, d63 d63Var) {
        v3Var.getClass();
        d63Var.getClass();
        this.a = v3Var;
        this.b = d63Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("u");
        if (str == null || str.length() == 0) {
            xs3.a("Impression URL in native GMSG is null or empty", null, 6);
            return j03.a;
        }
        d63 d63Var = this.b;
        Uri uri = Uri.parse(str);
        v3 v3Var = this.a;
        Boolean boolA = fn.a(true);
        new n03();
        new tn1();
        new m33();
        new zb();
        d63Var.getClass();
        uri.getClass();
        d63Var.c.a(uri, d63Var.a, d63Var.b, v3Var, boolA, (ks3) null);
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_NATIVE_IMPRESSION_FLOW_CONTROL;
    }
}
