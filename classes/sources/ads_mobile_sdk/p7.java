package ads_mobile_sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p7 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ long b;
    public final /* synthetic */ q7 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p7(long j, q7 q7Var, r10 r10Var) {
        super(2, r10Var);
        this.b = j;
        this.c = q7Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new p7(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new p7(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x004d  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x0055 -> B:13:0x0024). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        long jCurrentTimeMillis;
        q7 q7Var;
        long jT;
        Object objF = xz0.f();
        int i = this.a;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                this.c.b.getClass();
                jCurrentTimeMillis = System.currentTimeMillis();
                q7Var = this.c;
                this.a = 2;
                if (q7Var.a(jCurrentTimeMillis, (r10) this) != objF) {
                }
                return objF;
            }
            if (i == 2) {
                n32.b(obj);
                q7 q7Var2 = this.c;
                this.a = 3;
                if (q7Var2.c(this) != objF) {
                    a aVar = s80.b;
                    jT = u80.t(this.b, defpackage.w80.d);
                    this.a = 1;
                    if (t50.b(jT, this) != objF) {
                        this.c.b.getClass();
                        jCurrentTimeMillis = System.currentTimeMillis();
                        q7Var = this.c;
                        this.a = 2;
                        if (q7Var.a(jCurrentTimeMillis, (r10) this) != objF) {
                            q7 q7Var22 = this.c;
                            this.a = 3;
                            if (q7Var22.c(this) != objF) {
                            }
                        }
                    }
                }
                return objF;
            }
            if (i != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
        }
        n32.b(obj);
        a aVar2 = s80.b;
        jT = u80.t(this.b, defpackage.w80.d);
        this.a = 1;
        if (t50.b(jT, this) != objF) {
        }
        return objF;
    }
}
