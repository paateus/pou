package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vh1 implements pu3, aw3 {
    public static final vh1 b = new vh1(null);
    public final Object a;

    public vh1(Object obj) {
        this.a = obj;
    }

    public static vh1 a(Object obj) {
        if (obj != null) {
            return new vh1(obj);
        }
        vo.a("instance cannot be null");
        return null;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return this.a;
    }
}
