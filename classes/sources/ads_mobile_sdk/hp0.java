package ads_mobile_sdk;

import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class hp0 extends lt2 implements bn0 {
    public int a;
    public /* synthetic */ Object b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ UUID e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hp0(String str, String str2, UUID uuid, r10 r10Var) {
        super(2, r10Var);
        this.c = str;
        this.d = str2;
        this.e = uuid;
    }

    public final r10 create(Object obj, r10 r10Var) {
        hp0 hp0Var = new hp0(this.c, this.d, this.e, r10Var);
        hp0Var.b = obj;
        return hp0Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((fl1) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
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
        fl1 fl1Var = (fl1) this.b;
        String str = this.c;
        String str2 = this.d;
        UUID uuid = this.e;
        this.a = 1;
        fl1Var.getClass();
        Object objA = fl1.a(fl1Var, str, str2, uuid, this);
        return objA == objF ? objF : objA;
    }
}
