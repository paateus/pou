package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z92 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ defpackage.d04 c;
    public final /* synthetic */ long d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z92(boolean z, defpackage.d04 d04Var, long j, r10 r10Var) {
        super(2, r10Var);
        this.b = z;
        this.c = d04Var;
        this.d = j;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new z92(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x002b, code lost:
    
        if (r1.a(r4, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:16:0x0036, code lost:
    
        if (r1.c(r3, r6) == r0) goto L17;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0038, code lost:
    
        return r0;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            boolean z = this.b;
            defpackage.d04 d04Var = this.c;
            if (z) {
                long j = this.d;
                this.a = 1;
            } else {
                long j2 = this.d;
                this.a = 2;
            }
        } else {
            if (i != 1 && i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
