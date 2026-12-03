package ads_mobile_sdk;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o3 extends lt2 implements bn0 {
    public /* synthetic */ Object a;
    public final /* synthetic */ kq0 b;
    public final /* synthetic */ String c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o3(kq0 kq0Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = kq0Var;
        this.c = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        o3 o3Var = new o3(this.b, this.c, r10Var);
        o3Var.a = obj;
        return o3Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        o20 o20Var = (o20) this.a;
        for (Map.Entry entry : this.b.b.entrySet()) {
            n3 n3Var = new n3(this.c, (String) entry.getKey(), (defpackage.kz3) entry.getValue(), null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(n3Var, null), 2, (Object) null);
        }
        return j03.a;
    }
}
