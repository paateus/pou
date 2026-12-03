package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s22 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s22(String str, r10 r10Var, boolean z) {
        super(2, r10Var);
        this.b = str;
        this.c = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        s22 s22Var = new s22(this.b, r10Var, this.c);
        s22Var.a = obj;
        return s22Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((k22) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        k22 k22Var = (k22) this.a;
        String str = this.b;
        boolean z = this.c;
        vz0.a aVarU = k22Var.u();
        aVarU.getClass();
        ua uaVar = (ua) aVarU;
        uaVar.getClass();
        Map mapJ = uaVar.j();
        mapJ.getClass();
        new no0(mapJ);
        str.getClass();
        uaVar.i(str, z);
        vz0 vz0VarB = uaVar.b();
        vz0VarB.getClass();
        return (k22) vz0VarB;
    }
}
