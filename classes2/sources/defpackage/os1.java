package defpackage;

import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class os1 {
    public static final int a(y82 y82Var, y82[] y82VarArr) {
        y82Var.getClass();
        y82VarArr.getClass();
        int iHashCode = (y82Var.a().hashCode() * 31) + Arrays.hashCode(y82VarArr);
        Iterable iterableA = b92.a(y82Var);
        Iterator it = iterableA.iterator();
        int iHashCode2 = 1;
        int i = 1;
        while (true) {
            int iHashCode3 = 0;
            if (!it.hasNext()) {
                break;
            }
            int i2 = i * 31;
            String strA = ((y82) it.next()).a();
            if (strA != null) {
                iHashCode3 = strA.hashCode();
            }
            i = i2 + iHashCode3;
        }
        Iterator it2 = iterableA.iterator();
        while (it2.hasNext()) {
            int i3 = iHashCode2 * 31;
            f92 kind = ((y82) it2.next()).getKind();
            iHashCode2 = i3 + (kind != null ? kind.hashCode() : 0);
        }
        return (((iHashCode * 31) + i) * 31) + iHashCode2;
    }
}
