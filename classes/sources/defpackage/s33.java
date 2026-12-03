package defpackage;

import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class s33 {
    public final Map a = new LinkedHashMap();

    public final void a() {
        Iterator it = this.a.values().iterator();
        while (it.hasNext()) {
            ((p33) it.next()).a();
        }
        this.a.clear();
    }

    public final p33 b(String str) {
        str.getClass();
        return (p33) this.a.get(str);
    }

    public final Set c() {
        return new HashSet(this.a.keySet());
    }

    public final void d(String str, p33 p33Var) {
        str.getClass();
        p33Var.getClass();
        p33 p33Var2 = (p33) this.a.put(str, p33Var);
        if (p33Var2 != null) {
            p33Var2.d();
        }
    }
}
