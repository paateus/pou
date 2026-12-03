package ads_mobile_sdk;

import defpackage.la4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b01 extends Exception implements la4 {
    public final Throwable a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b01(Throwable th) {
        super(th);
        th.getClass();
        this.a = th;
    }

    @Override // defpackage.la4
    public final Throwable a() {
        return this.a;
    }
}
