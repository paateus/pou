package defpackage;

import ads_mobile_sdk.ak1;
import ads_mobile_sdk.km1;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ng3 {
    public static final AdChoicesInfo a(ak1 ak1Var) {
        ak1Var.getClass();
        String str = ak1Var.a;
        List list = ak1Var.b;
        ArrayList arrayList = new ArrayList(uv.w(list, 10));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            arrayList.add(((km1) it.next()).a());
        }
        return new AdChoicesInfo(str, arrayList);
    }
}
