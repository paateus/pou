package defpackage;

import java.util.Collections;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class uj2 {
    public static Set a(Set set) {
        set.getClass();
        return ((rj2) set).e();
    }

    public static Set b() {
        return new rj2();
    }

    public static Set c(int i) {
        return new rj2(i);
    }

    public static Set d(Object obj) {
        Set setSingleton = Collections.singleton(obj);
        setSingleton.getClass();
        return setSingleton;
    }
}
