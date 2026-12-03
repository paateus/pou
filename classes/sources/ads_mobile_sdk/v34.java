package ads_mobile_sdk;

import defpackage.yd4;
import java.util.function.Supplier;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final /* synthetic */ class v34 implements Supplier {
    public final /* synthetic */ int a;
    public static final /* synthetic */ v34 c = new v34(1);
    public static final /* synthetic */ v34 b = new v34(0);

    public /* synthetic */ v34(int i) {
        this.a = i;
    }

    @Override // java.util.function.Supplier
    public final Object get() {
        return this.a != 0 ? l44.a((Object) null) : new yd4();
    }
}
