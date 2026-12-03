package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iy1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ jy1 b;
    public final /* synthetic */ r31 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iy1(jy1 jy1Var, r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.b = jy1Var;
        this.c = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new iy1(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new iy1(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            jy1 jy1Var = this.b;
            ix1 ix1Var = jy1Var.c;
            r31 r31Var = this.c;
            String str = jy1Var.d;
            this.a = 1;
            ix1Var.getClass();
            JsonObject jsonObject = new JsonObject();
            jsonObject.B("js", str);
            Object objA = r31Var.a(jsonObject, "onReadyEventReceived", this);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA == objF) {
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
