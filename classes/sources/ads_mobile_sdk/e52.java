package ads_mobile_sdk;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e52 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ JsonElement b;
    public final /* synthetic */ g52 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e52(JsonElement jsonElement, g52 g52Var, r10 r10Var) {
        super(2, r10Var);
        this.b = jsonElement;
        this.c = g52Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new e52(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new e52(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws ok1 {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ds1 ds1Var = ds1.a;
            JsonObject jsonObjectA = ds1.a(this.b);
            if (jsonObjectA == null) {
                return null;
            }
            g52 g52Var = this.c;
            this.a = 1;
            obj = g52.a(g52Var, jsonObjectA, (r10) this);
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
        return (defpackage.vn3) obj;
    }
}
