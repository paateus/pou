package ads_mobile_sdk;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g81 {
    public String b;
    public p53 d;
    public o50 e;
    public String f;
    public int a = -1;
    public Map c = new LinkedHashMap();

    /* JADX WARN: Removed duplicated region for block: B:14:0x004d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final g81 a(Map map) {
        Map linkedHashMap;
        if (map != null) {
            ArrayList arrayList = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                defpackage.lo1 lo1VarA = xx2.a((String) entry.getKey(), bw.c0((List) entry.getValue(), ", ", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null));
                if (lo1VarA != null) {
                    arrayList.add(lo1VarA);
                }
            }
            Map mapT = dc1.t(arrayList);
            if (mapT == null || (linkedHashMap = dc1.x(mapT)) == null) {
                linkedHashMap = new LinkedHashMap();
            }
        }
        this.c = linkedHashMap;
        return this;
    }

    public final h81 a() {
        int i = this.a;
        if (i >= 0) {
            return new h81(i, this.b, this.c, this.d, this.e, this.f, 0);
        }
        throw new IllegalStateException(("Invalid status code: " + i).toString());
    }
}
