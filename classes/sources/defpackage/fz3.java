package defpackage;

import ads_mobile_sdk.d9;
import java.util.Comparator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fz3 implements Comparator {
    @Override // java.util.Comparator
    public final int compare(Object obj, Object obj2) {
        return yw.a(Long.valueOf(((d9) obj).w()), Long.valueOf(((d9) obj2).w()));
    }
}
