package ads_mobile_sdk;

import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class x23 implements nh0 {
    public final /* synthetic */ b21 a;

    public x23(b21 b21Var) {
        this.a = b21Var;
    }

    public final Object emit(Object obj, r10 r10Var) {
        this.a.c(new dz2(new CancellationException("Ad request cancelled by publisher action.")));
        return j03.a;
    }
}
