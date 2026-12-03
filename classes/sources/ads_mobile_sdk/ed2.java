package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ed2 extends lt2 implements nm0 {
    public int a;
    public final /* synthetic */ kd2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ed2(kd2 kd2Var, r10 r10Var) {
        super(1, r10Var);
        this.b = kd2Var;
    }

    public final r10 create(r10 r10Var) {
        return new ed2(this.b, r10Var);
    }

    public final Object invoke(Object obj) {
        return new ed2(this.b, (r10) obj).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x003e, code lost:
    
        if (zn.g(r1, r4, r5) == r0) goto L17;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            if (au.a != bu.d) {
                this.a = 1;
                if (ub3.a(this) != objF) {
                }
                return objF;
            }
            return j03.a;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            this.b.i.a();
            return j03.a;
        }
        n32.b(obj);
        kd2 kd2Var = this.b;
        a20 a20Var = kd2Var.d;
        dd2 dd2Var = new dd2(kd2Var, null);
        this.a = 2;
    }
}
