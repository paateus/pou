package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lu3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ nu3 b;
    public final /* synthetic */ h41 c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e;
    public final /* synthetic */ String f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lu3(nu3 nu3Var, h41 h41Var, String str, String str2, String str3, r10 r10Var) {
        super(2, r10Var);
        this.b = nu3Var;
        this.c = h41Var;
        this.d = str;
        this.e = str2;
        this.f = str3;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new lu3(this.b, this.c, this.d, this.e, this.f, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            nu3 nu3Var = this.b;
            r31 r31Var = this.c.a;
            String str = this.d;
            String str2 = this.e;
            String str3 = this.f;
            this.a = 1;
            int i2 = nu3.b0;
            if (nu3Var.a(r31Var, str, str2, str3, (r10) this) == objF) {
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
