package defpackage;

import defpackage.d62;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class xf0 extends d62 {
    public final HashMap e = new HashMap();

    public boolean contains(Object obj) {
        return this.e.containsKey(obj);
    }

    @Override // defpackage.d62
    public d62.c d(Object obj) {
        return (d62.c) this.e.get(obj);
    }

    @Override // defpackage.d62
    public Object h(Object obj, Object obj2) {
        d62.c cVarD = d(obj);
        if (cVarD != null) {
            return cVarD.b;
        }
        this.e.put(obj, g(obj, obj2));
        return null;
    }

    @Override // defpackage.d62
    public Object i(Object obj) {
        Object objI = super.i(obj);
        this.e.remove(obj);
        return objI;
    }

    public Map.Entry k(Object obj) {
        if (contains(obj)) {
            return ((d62.c) this.e.get(obj)).d;
        }
        return null;
    }
}
