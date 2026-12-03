package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ip0 extends lt2 implements bn0 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ JsonObject d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ip0(JsonObject jsonObject, String str, r10 r10Var) {
        super(2, r10Var);
        this.c = str;
        this.d = jsonObject;
    }

    public final r10 create(Object obj, r10 r10Var) {
        ip0 ip0Var = new ip0(this.d, this.c, r10Var);
        ip0Var.b = obj;
        return ip0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((fl1) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            fl1 fl1Var = (fl1) this.b;
            String str = this.c;
            JsonObject jsonObject = this.d;
            this.a = 1;
            if (fl1Var.a(jsonObject, str, (r10) this) == objF) {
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
