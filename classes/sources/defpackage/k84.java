package defpackage;

import java.util.Comparator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k84 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return yw.a(String.valueOf(((Map.Entry) obj).getKey()), String.valueOf(((Map.Entry) obj2).getKey()));
    }
}
