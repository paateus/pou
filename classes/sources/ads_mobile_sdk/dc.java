package ads_mobile_sdk;

import defpackage.z54;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dc implements z54 {
    public final Set a;

    public dc(Set set) {
        set.getClass();
        this.a = set;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_TYPE;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        Set set = this.a;
        ArrayList arrayList = new ArrayList(uv.w(set, 10));
        Iterator it = set.iterator();
        while (it.hasNext()) {
            arrayList.add(((j53) it.next()).a);
        }
        return new q01(new cc(arrayList));
    }
}
