package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b7 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ o6 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(o6 o6Var, r10 r10Var) {
        super(2, r10Var);
        this.b = o6Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        b7 b7Var = new b7(this.b, r10Var);
        b7Var.a = obj;
        return b7Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        b7 b7Var = new b7(this.b, (r10) obj2);
        b7Var.a = (u7) obj;
        return b7Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        u7 u7Var = (u7) this.a;
        o6 o6Var = this.b;
        vz0.a aVarU = u7Var.u();
        aVarU.getClass();
        hm hmVar = (hm) aVarU;
        hmVar.getClass();
        Map mapJ = hmVar.j();
        mapJ.getClass();
        new no0(mapJ);
        String strB = o6Var.B();
        strB.getClass();
        strB.getClass();
        hmVar.i(strB, o6Var);
        vz0 vz0VarB = hmVar.b();
        vz0VarB.getClass();
        return (u7) vz0VarB;
    }
}
