package ads_mobile_sdk;

import ads_mobile_sdk.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yd3 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ nm0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yd3(nm0 nm0Var, r10 r10Var) {
        super(2, r10Var);
        this.b = nm0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        yd3 yd3Var = new yd3(this.b, r10Var);
        yd3Var.a = obj;
        return yd3Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        yd3 yd3Var = new yd3(this.b, (r10) obj2);
        yd3Var.a = (od3) obj;
        return yd3Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        od3 od3Var = (od3) this.a;
        nm0 nm0Var = this.b;
        vz0.a aVarU = od3Var.u();
        aVarU.getClass();
        xf xfVar = (xf) aVarU;
        xfVar.getClass();
        nm0Var.invoke(new be3(xfVar));
        vz0 vz0VarB = xfVar.b();
        vz0VarB.getClass();
        return (od3) vz0VarB;
    }
}
