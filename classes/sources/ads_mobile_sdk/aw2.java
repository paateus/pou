package ads_mobile_sdk;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class aw2 {
    private static final aw2 c = new aw2();
    private final ConcurrentMap<Class<?>, vc> b = new ConcurrentHashMap();
    private final fu1 a = new fu1();

    private aw2() {
    }

    private <T extends vz0<?, ?>> vc a(Class<T> cls) {
        vc vcVarA = this.a.a(cls);
        yh1.a(vcVarA, "schema");
        vc vcVarPutIfAbsent = this.b.putIfAbsent(cls, vcVarA);
        return vcVarPutIfAbsent != null ? vcVarPutIfAbsent : vcVarA;
    }

    public <T extends vz0<?, ?>> vc b(Class<T> cls) {
        vc vcVar = this.b.get(cls);
        return vcVar == null ? a(cls) : vcVar;
    }

    public <T extends vz0<?, ?>> vc a(T t) {
        return b(t.getClass());
    }

    public static aw2 a() {
        return c;
    }
}
