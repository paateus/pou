package ads_mobile_sdk;

import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d12 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ g12 b;
    public final /* synthetic */ s02 c;
    public final /* synthetic */ JsonObject d;
    public final /* synthetic */ eo2 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d12(eo2 eo2Var, s02 s02Var, g12 g12Var, JsonObject jsonObject, r10 r10Var) {
        super(2, r10Var);
        this.b = g12Var;
        this.c = s02Var;
        this.d = jsonObject;
        this.e = eo2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        g12 g12Var = this.b;
        d12 d12Var = new d12(this.e, this.c, g12Var, this.d, r10Var);
        d12Var.a = obj;
        return d12Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        o20 o20Var = (o20) this.a;
        g12 g12Var = this.b;
        zn.d(o20Var, g12Var.b, (s20) null, new v02(this.c, g12Var, this.d, null), 2, (Object) null);
        g12 g12Var2 = this.b;
        zn.d(o20Var, g12Var2.b, (s20) null, new w02(this.c, g12Var2, this.d, null), 2, (Object) null);
        g12 g12Var3 = this.b;
        zn.d(o20Var, g12Var3.b, (s20) null, new x02(this.c, g12Var3, this.d, null), 2, (Object) null);
        g12 g12Var4 = this.b;
        zn.d(o20Var, g12Var4.b, (s20) null, new y02(this.c, g12Var4, this.d, null), 2, (Object) null);
        g12 g12Var5 = this.b;
        zn.d(o20Var, g12Var5.b, (s20) null, new z02(this.e, this.c, g12Var5, this.d, null), 2, (Object) null);
        g12 g12Var6 = this.b;
        zn.d(o20Var, g12Var6.b, (s20) null, new a12(this.c, g12Var6, this.d, null), 2, (Object) null);
        g12 g12Var7 = this.b;
        zn.d(o20Var, g12Var7.b, (s20) null, new b12(this.c, g12Var7, this.d, null), 2, (Object) null);
        return zn.d(o20Var, this.b.b, (s20) null, new c12(this.d, this.c, null), 2, (Object) null);
    }
}
