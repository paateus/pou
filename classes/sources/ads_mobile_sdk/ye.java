package ads_mobile_sdk;

import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ye extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ hf b;
    public final /* synthetic */ Map.Entry c;
    public final /* synthetic */ d12 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye(hf hfVar, Map.Entry entry, d12 d12Var, r10 r10Var) {
        super(2, r10Var);
        this.b = hfVar;
        this.c = entry;
        this.d = d12Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ye(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            hf hfVar = this.b;
            Object key = this.c.getKey();
            key.getClass();
            Object value = this.c.getValue();
            value.getClass();
            long j = this.d.a;
            this.a = 1;
            if (hf.a(hfVar, (String) key, (be) value, j, this) == objF) {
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
