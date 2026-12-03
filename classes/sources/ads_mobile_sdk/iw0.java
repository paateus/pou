package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.gson.Gson;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iw0 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ JsonObject b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ k30 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iw0(k30 k30Var, JsonObject jsonObject, r10 r10Var, boolean z) {
        super(2, r10Var);
        this.b = jsonObject;
        this.c = z;
        this.d = k30Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        iw0 iw0Var = new iw0(this.d, this.b, r10Var, this.c);
        iw0Var.a = obj;
        return iw0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((vv0) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        vv0 vv0Var = (vv0) this.a;
        JsonObject jsonObject = this.b;
        boolean z = this.c;
        k30 k30Var = this.d;
        vz0.a aVarU = vv0Var.u();
        aVarU.getClass();
        to toVar = (to) aVarU;
        toVar.getClass();
        if (jsonObject != null) {
            String json = new Gson().toJson(jsonObject);
            json.getClass();
            json.getClass();
            toVar.n(json);
            if (z) {
                toVar.h(0);
            }
        }
        toVar.r();
        k30Var.getClass();
        toVar.i(k30Var);
        vz0 vz0VarB = toVar.b();
        vz0VarB.getClass();
        return (vv0) vz0VarB;
    }
}
