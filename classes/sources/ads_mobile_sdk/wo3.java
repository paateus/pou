package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wo3 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ gp3 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wo3(gp3 gp3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = gp3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new wo3(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new wo3(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0039, code lost:
    
        if (r7.r(r6) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            long j = this.b.b.W;
            this.a = 1;
            if (t50.b(j, this) != objF) {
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
        v3 v3Var = this.b.c;
        this.a = 2;
    }
}
