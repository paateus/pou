package ads_mobile_sdk;

import ads_mobile_sdk.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class bw0 extends lt2 implements bn0 {
    public /* synthetic */ Object a;

    public bw0(r10 r10Var) {
        super(2, r10Var);
    }

    public final r10 create(Object obj, r10 r10Var) {
        bw0 bw0Var = new bw0(r10Var);
        bw0Var.a = obj;
        return bw0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        bw0 bw0Var = new bw0((r10) obj2);
        bw0Var.a = (vv0) obj;
        return bw0Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        vz0.a aVarU = ((vv0) this.a).u();
        aVarU.getClass();
        to toVar = (to) aVarU;
        toVar.getClass();
        toVar.h(toVar.p() + 1);
        vz0 vz0VarB = toVar.b();
        vz0VarB.getClass();
        return (vv0) vz0VarB;
    }
}
