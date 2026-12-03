package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xo3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ gp3 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xo3(gp3 gp3Var, String str, String str2, r10 r10Var) {
        super(2, r10Var);
        this.b = gp3Var;
        this.c = str;
        this.d = str2;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new xo3(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            v3 v3Var = this.b.c;
            String str = this.c;
            String str2 = this.d;
            this.a = 1;
            if (v3Var.a(str, str2, this) == objF) {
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
