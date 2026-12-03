package ads_mobile_sdk;

import defpackage.v94;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class d {
    public final LinkedHashMap a;

    public d(int i) {
        this.a = v94.a(i);
    }

    public final void a(String str, defpackage.vl3 vl3Var) {
        LinkedHashMap linkedHashMap = this.a;
        if (vl3Var != null) {
            linkedHashMap.put(str, vl3Var);
        } else {
            vo.a("provider");
        }
    }
}
