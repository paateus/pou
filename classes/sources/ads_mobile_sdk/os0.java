package ads_mobile_sdk;

import android.os.Bundle;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class os0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ qs0 b;
    public final /* synthetic */ is0 c;
    public final /* synthetic */ Bundle d;
    public final /* synthetic */ String e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public os0(qs0 qs0Var, is0 is0Var, Bundle bundle, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = qs0Var;
        this.c = is0Var;
        this.d = bundle;
        this.e = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new os0(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ls0 ls0Var = this.b.a;
            is0 is0Var = this.c;
            Bundle bundle = this.d;
            String str = this.e;
            this.a = 1;
            ls0Var.getClass();
            if (ls0.a(ls0Var, is0Var, bundle, str) == objF) {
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
