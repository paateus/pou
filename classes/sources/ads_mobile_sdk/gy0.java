package ads_mobile_sdk;

import defpackage.hc4;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gy0 extends lt2 implements bn0 {
    public ng1 a;
    public yy0 b;
    public int c;
    public final /* synthetic */ yy0 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy0(yy0 yy0Var, r10 r10Var) {
        super(2, r10Var);
        this.d = yy0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new gy0(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new gy0(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (r1.b((r10) r10) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:24:0x006e A[Catch: all -> 0x007b, TRY_LEAVE, TryCatch #1 {all -> 0x007b, blocks: (B:22:0x006a, B:24:0x006e), top: B:38:0x006a }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        yy0 yy0Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            ex0 ex0Var = this.d.e;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:ad_overlay:delay_page_close_timeout_ms", hc4.a(5, defpackage.w80.e, "gads:ad_overlay:delay_page_close_timeout_ms", "key"), yr.j)).W();
            this.c = 1;
            if (t50.b(jW, this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = this.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    ng1Var = ng1Var2;
                    th = th;
                    ng1Var.b(null);
                    throw th;
                }
            }
            yy0Var = this.b;
            ng1 ng1Var3 = this.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            try {
                if (!yy0Var.D) {
                    this.a = ng1Var;
                    this.b = null;
                    this.c = 3;
                }
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            } catch (Throwable th2) {
                th = th2;
                ng1Var.b(null);
                throw th;
            }
        }
        n32.b(obj);
        yy0Var = this.d;
        ng1Var = yy0Var.A;
        this.a = ng1Var;
        this.b = yy0Var;
        this.c = 2;
        if (ng1Var.c(null, this) != objF) {
            if (!yy0Var.D) {
            }
            ng1Var2 = ng1Var;
            j03 j03Var22 = j03.a;
            ng1Var2.b(null);
            return j03Var22;
        }
        return objF;
    }
}
