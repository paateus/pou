package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class kx1 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ mx1 b;
    public final /* synthetic */ r31 c;
    public final /* synthetic */ String d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kx1(mx1 mx1Var, r31 r31Var, String str, r10 r10Var) {
        super(2, r10Var);
        this.b = mx1Var;
        this.c = r31Var;
        this.d = str;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new kx1(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ix1 ix1Var = this.b.b;
            r31 r31Var = this.c;
            String str = this.d;
            this.a = 1;
            ix1Var.getClass();
            if (ix1.a(r31Var, str, "createCalendarEvent", this) == objF) {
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
