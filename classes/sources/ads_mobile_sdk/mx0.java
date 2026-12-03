package ads_mobile_sdk;

import android.util.Log;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mx0 implements o54 {
    public final o20 a;

    public mx0(o20 o20Var) {
        o20Var.getClass();
        this.a = o20Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("height");
        Integer numQ = str != null ? zr2.q(str) : null;
        if (numQ != null && r31Var.a() != numQ.intValue()) {
            r31Var.a(numQ.intValue());
            Log.v("GoogleMobileAds", "New fluid height: " + numQ);
            xs3.a(this.a, new lx0(r31Var, null));
        }
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_FLUID_HEIGHT;
    }
}
