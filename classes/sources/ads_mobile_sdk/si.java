package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class si extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ String b;
    public final /* synthetic */ e11 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public si(String str, e11 e11Var, r10 r10Var) {
        super(2, r10Var);
        this.b = str;
        this.c = e11Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        si siVar = new si(this.b, this.c, r10Var);
        siVar.a = obj;
        return siVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((ri) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        ri riVar = (ri) this.a;
        String str = this.b;
        e11 e11Var = this.c;
        vz0.a aVarU = riVar.u();
        aVarU.getClass();
        qj qjVar = (qj) aVarU;
        qjVar.getClass();
        Map mapJ = qjVar.j();
        mapJ.getClass();
        new no0(mapJ);
        str.getClass();
        e11Var.getClass();
        qjVar.i(str, e11Var);
        vz0 vz0VarB = qjVar.b();
        vz0VarB.getClass();
        return (ri) vz0VarB;
    }
}
