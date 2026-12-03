package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gw0 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gw0(String str, String str2, r10 r10Var) {
        super(2, r10Var);
        this.b = str;
        this.c = str2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        gw0 gw0Var = new gw0(this.b, this.c, r10Var);
        gw0Var.a = obj;
        return gw0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((vv0) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        vv0 vv0Var = (vv0) this.a;
        String str = this.b;
        String str2 = this.c;
        vz0.a aVarU = vv0Var.u();
        aVarU.getClass();
        to toVar = (to) aVarU;
        toVar.getClass();
        if (str == null || str.length() == 0) {
            Map mapQ = toVar.q();
            mapQ.getClass();
            new no0(mapQ);
            str2.getClass();
            toVar.j(str2);
        } else {
            Map mapQ2 = toVar.q();
            mapQ2.getClass();
            new no0(mapQ2);
            str2.getClass();
            toVar.l(str2, str);
        }
        vz0 vz0VarB = toVar.b();
        vz0VarB.getClass();
        return (vv0) vz0VarB;
    }
}
