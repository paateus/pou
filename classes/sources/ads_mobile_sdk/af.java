package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class af extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ defpackage.du3 b;
    public final /* synthetic */ Context c;
    public final /* synthetic */ be d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public af(defpackage.du3 du3Var, Context context, be beVar, r10 r10Var) {
        super(2, r10Var);
        this.b = du3Var;
        this.c = context;
        this.d = beVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new af(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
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
        defpackage.du3 du3Var = this.b;
        Context context = this.c;
        be beVar = this.d;
        this.a = 1;
        Object objA = du3Var.a(context, beVar, this);
        return objA == objF ? objF : objA;
    }
}
