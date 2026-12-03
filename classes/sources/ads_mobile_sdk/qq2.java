package ads_mobile_sdk;

import defpackage.ng1;
import defpackage.x84;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qq2 extends lt2 implements bn0 {
    public ng1 a;
    public rq2 b;
    public long c;
    public int d;
    public /* synthetic */ Object e;
    public final /* synthetic */ rq2 f;
    public final /* synthetic */ long g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qq2(long j, rq2 rq2Var, r10 r10Var) {
        super(2, r10Var);
        this.f = rq2Var;
        this.g = j;
    }

    public final r10 create(Object obj, r10 r10Var) {
        qq2 qq2Var = new qq2(this.g, this.f, r10Var);
        qq2Var.e = obj;
        return qq2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0070 A[Catch: all -> 0x0078, TryCatch #0 {all -> 0x0078, blocks: (B:20:0x0068, B:22:0x0070, B:24:0x0074, B:27:0x007b, B:28:0x0096), top: B:33:0x0068 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        o20 o20Var;
        ng1 ng1Var;
        o20 o20Var2;
        rq2 rq2Var;
        long j;
        Object objF = xz0.f();
        int i = this.d;
        if (i == 0) {
            n32.b(obj);
            o20Var = (o20) this.e;
            x84 x84Var = this.f.a;
            this.e = o20Var;
            this.d = 1;
            Object objW = ((pt2) x84Var).w(this);
            if (objW != xz0.f()) {
                objW = j03.a;
            }
            if (objW != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j = this.c;
            rq2Var = this.b;
            ng1Var = this.a;
            o20 o20Var3 = (o20) this.e;
            n32.b(obj);
            o20Var2 = o20Var3;
            try {
                if (!rq2Var.e.get()) {
                    b21 b21Var = rq2Var.g;
                    if (b21Var != null) {
                        a.a(b21Var, (CancellationException) null, 1, (Object) null);
                    }
                    pq2 pq2Var = new pq2(j, rq2Var, null);
                    sb0 sb0Var = sb0.a;
                    o20Var2.getClass();
                    sb0Var.getClass();
                    rq2Var.g = zn.d(o20Var2, sb0Var, (s20) null, new ws3(pq2Var, null), 2, (Object) null);
                }
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03Var;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        o20 o20Var4 = (o20) this.e;
        n32.b(obj);
        o20Var = o20Var4;
        rq2 rq2Var2 = this.f;
        ng1Var = rq2Var2.f;
        long j2 = this.g;
        this.e = o20Var;
        this.a = ng1Var;
        this.b = rq2Var2;
        this.c = j2;
        this.d = 2;
        if (ng1Var.c(null, this) != objF) {
            o20Var2 = o20Var;
            rq2Var = rq2Var2;
            j = j2;
            if (!rq2Var.e.get()) {
            }
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03Var2;
        }
        return objF;
    }
}
