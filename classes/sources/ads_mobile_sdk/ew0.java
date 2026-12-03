package ads_mobile_sdk;

import ads_mobile_sdk.vz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ew0 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ew0(String str, r10 r10Var) {
        super(2, r10Var);
        this.b = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        ew0 ew0Var = new ew0(this.b, r10Var);
        ew0Var.a = obj;
        return ew0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        ew0 ew0Var = new ew0(this.b, (r10) obj2);
        ew0Var.a = (vv0) obj;
        return ew0Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        vv0 vv0Var = (vv0) this.a;
        String str = this.b;
        vz0.a aVarU = vv0Var.u();
        aVarU.getClass();
        to toVar = (to) aVarU;
        toVar.getClass();
        str.getClass();
        toVar.m(str);
        vz0 vz0VarB = toVar.b();
        vz0VarB.getClass();
        return (vv0) vz0VarB;
    }
}
