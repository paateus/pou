package ads_mobile_sdk;

import java.lang.reflect.InvocationTargetException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class se extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ hf b;
    public final /* synthetic */ String c;
    public final /* synthetic */ be d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public se(hf hfVar, String str, be beVar, r10 r10Var) {
        super(1, r10Var);
        this.b = hfVar;
        this.c = str;
        this.d = beVar;
    }

    public final r10 create(r10 r10Var) {
        return new se(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) throws IllegalAccessException, ok1, InstantiationException, IllegalArgumentException, InvocationTargetException {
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
        hf hfVar = this.b;
        String str = this.c;
        be beVar = this.d;
        this.a = 1;
        Object objA = hf.a(hfVar, str, beVar, (r10) this);
        return objA == objF ? objF : objA;
    }
}
