package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class mu3 extends lt2 implements bn0 {
    public final /* synthetic */ nu3 a;
    public final /* synthetic */ Context b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mu3(nu3 nu3Var, Context context, r10 r10Var) {
        super(2, r10Var);
        this.a = nu3Var;
        this.b = context;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new mu3(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new mu3(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        nu3 nu3Var = this.a;
        Context context = this.b;
        int i = nu3.b0;
        nu3Var.a(context);
        return j03.a;
    }
}
