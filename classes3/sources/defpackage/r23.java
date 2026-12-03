package defpackage;

import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class r23 {
    public final HashMap a = new HashMap();

    public q23[] a(int i) {
        if (!this.a.containsKey(Integer.valueOf(i))) {
            this.a.put(Integer.valueOf(i), b(i));
        }
        return (q23[]) this.a.get(Integer.valueOf(i));
    }

    public q23[] b(int i) {
        q23[] q23VarArr = new q23[i];
        for (int i2 = 0; i2 < i; i2++) {
            q23VarArr[i2] = new q23();
        }
        return q23VarArr;
    }
}
