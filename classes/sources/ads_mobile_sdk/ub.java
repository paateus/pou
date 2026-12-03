package ads_mobile_sdk;

import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ub implements z54 {
    public final rb a;

    public ub(rb rbVar) {
        rbVar.getClass();
        this.a = rbVar;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_SPAM;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        rb rbVar = this.a;
        fa faVarG = rbVar.g();
        String strA = faVarG.a.a(rbVar.i());
        strA.getClass();
        return new q01(new tb(strA));
    }
}
