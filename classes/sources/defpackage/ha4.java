package defpackage;

import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ha4 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return yw.a(Integer.valueOf(((String) obj2).length()), Integer.valueOf(((String) obj).length()));
    }
}
