package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.bn3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e30 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g30 b;
    public final /* synthetic */ JsonObject c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e30(g30 g30Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.b = g30Var;
        this.c = jsonObject;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new e30(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new e30(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            bn3 bn3Var = this.b.e;
            JsonObject jsonObject = this.c;
            this.a = 1;
            bn3Var.getClass();
            String string = jsonObject.toString();
            string.getClass();
            obj = ((rp0) bn3Var).a("google.afma.sdkConstants.deleteEoidFromStorage", string, (r10) this);
            if (obj == objF) {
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
