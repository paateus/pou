package ads_mobile_sdk;

import defpackage.la4;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wz0 extends CancellationException implements la4 {
    public final CancellationException a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wz0(CancellationException cancellationException) {
        super(cancellationException.getMessage());
        cancellationException.getClass();
        this.a = cancellationException;
    }

    @Override // defpackage.la4
    public final Throwable a() {
        return this.a;
    }
}
