package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r4 implements o54 {
    public final t4 a;
    public final defpackage.n14 b;

    public r4(t4 t4Var, defpackage.n14 n14Var) {
        t4Var.getClass();
        n14Var.getClass();
        this.a = t4Var;
        this.b = n14Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("info");
        if (str == null) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        Bundle bundleA = ds1.a(str);
        if (bundleA == null) {
            xs3.a("Unable to parse ad metadata info: ".concat(str), null, 6);
            return j03.a;
        }
        this.a.a(bundleA);
        Object objA = this.b.a(bundleA, r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_AD_METADATA_CHANGED;
    }
}
