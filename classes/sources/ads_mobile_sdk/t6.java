package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t6 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t6(String str, r10 r10Var) {
        super(2, r10Var);
        this.b = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        t6 t6Var = new t6(this.b, r10Var);
        t6Var.a = obj;
        return t6Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        t6 t6Var = new t6(this.b, (r10) obj2);
        t6Var.a = (u7) obj;
        return t6Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        u7 u7Var = (u7) this.a;
        String str = this.b;
        vz0.a aVarU = u7Var.u();
        aVarU.getClass();
        hm hmVar = (hm) aVarU;
        hmVar.getClass();
        Map mapJ = hmVar.j();
        mapJ.getClass();
        new no0(mapJ);
        str.getClass();
        hmVar.h(str);
        vz0 vz0VarB = hmVar.b();
        vz0VarB.getClass();
        return (u7) vz0VarB;
    }
}
