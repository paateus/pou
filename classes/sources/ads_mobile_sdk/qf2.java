package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qf2 extends lt2 implements cn0 {
    public int a;
    public /* synthetic */ r31 b;

    public qf2(r10 r10Var) {
        super(3, r10Var);
    }

    public final Object invoke(Object obj, Object obj2, Object obj3) {
        qf2 qf2Var = new qf2((r10) obj3);
        qf2Var.b = (r31) obj;
        return qf2Var.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            r31 r31Var = this.b;
            JsonObject jsonObject = new JsonObject();
            this.a = 1;
            if (r31Var.a(jsonObject, "onSdkAdUserInteractionClick", this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
