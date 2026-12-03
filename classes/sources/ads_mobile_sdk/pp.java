package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pp implements z54 {
    public final boolean a;

    public pp(boolean z) {
        this.a = z;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.BANNER_REFRESH;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        return new q01(new op(this.a));
    }
}
