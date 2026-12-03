package defpackage;

import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class vj2 extends uj2 {
    public static Set e() {
        return xb0.a;
    }

    public static final Set f(Set set) {
        set.getClass();
        int size = set.size();
        return size != 0 ? size != 1 ? set : uj2.d(set.iterator().next()) : e();
    }

    public static Set g(Object... objArr) {
        objArr.getClass();
        return oj.o0(objArr);
    }
}
