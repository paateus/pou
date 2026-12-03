package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p43 implements z54 {
    public final String a;

    public p43(String str) {
        str.getClass();
        this.a = str;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.REQUEST_ID;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        return new q01(new o43(this.a));
    }
}
