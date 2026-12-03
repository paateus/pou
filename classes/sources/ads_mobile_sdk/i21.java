package ads_mobile_sdk;

import defpackage.la4;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i21 extends CancellationException implements la4 {
    public final dw2 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i21(dw2 dw2Var) {
        super(dw2Var.getMessage());
        dw2Var.getClass();
        this.a = dw2Var;
    }

    @Override // defpackage.la4
    public final Throwable a() {
        return this.a;
    }
}
