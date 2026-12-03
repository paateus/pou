package ads_mobile_sdk;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class r42 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ v42 b;
    public final /* synthetic */ JsonElement c;
    public final /* synthetic */ boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r42(v42 v42Var, JsonElement jsonElement, boolean z, r10 r10Var) {
        super(2, r10Var);
        this.b = v42Var;
        this.c = jsonElement;
        this.d = z;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new r42(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws ok1 {
        Object objF = xz0.f();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        v42 v42Var = this.b;
        ds1 ds1Var = ds1.a;
        JsonObject jsonObjectA = ds1.a(this.c);
        boolean z = this.d;
        this.a = 1;
        int i2 = v42.h;
        Object objA = v42Var.a(jsonObjectA, z, (r10) this);
        return objA == objF ? objF : objA;
    }
}
