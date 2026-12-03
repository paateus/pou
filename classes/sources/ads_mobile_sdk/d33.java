package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d33 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ nm0 b;
    public final /* synthetic */ e33 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d33(e33 e33Var, r10 r10Var, nm0 nm0Var) {
        super(1, r10Var);
        this.b = nm0Var;
        this.c = e33Var;
    }

    public final r10 create(r10 r10Var) {
        return new d33(this.c, r10Var, this.b);
    }

    public final Object invoke(Object obj) {
        nm0 nm0Var = this.b;
        return new d33(this.c, (r10) obj, nm0Var).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0043, code lost:
    
        if (ads_mobile_sdk.e33.a(r3, r8, (r10) r7) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            nm0 nm0Var = this.b;
            this.a = 1;
            obj = nm0Var.invoke(this);
            if (obj != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        long jW = ((s80) obj).W();
        long jG = this.c.g();
        e33 e33Var = this.c;
        long jN = s80.N(jW, jG);
        this.a = 2;
    }
}
