package ads_mobile_sdk;

import defpackage.ng1;
import defpackage.x84;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pq2 extends lt2 implements bn0 {
    public ng1 a;
    public rq2 b;
    public int c;
    public /* synthetic */ Object d;
    public final /* synthetic */ long e;
    public final /* synthetic */ rq2 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pq2(long j, rq2 rq2Var, r10 r10Var) {
        super(2, r10Var);
        this.e = j;
        this.f = rq2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        pq2 pq2Var = new pq2(this.e, this.f, r10Var);
        pq2Var.d = obj;
        return pq2Var;
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099 A[Catch: all -> 0x009c, TryCatch #0 {all -> 0x009c, blocks: (B:27:0x0087, B:29:0x0099, B:32:0x009e), top: B:37:0x0087 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        o20 o20Var;
        ng1 ng1Var;
        rq2 rq2Var;
        o20 o20Var2;
        ng1 ng1Var2;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            o20Var = (o20) this.d;
            long j = this.e;
            this.d = o20Var;
            this.c = 1;
            if (t50.b(j, this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                rq2Var = this.b;
                ng1Var2 = this.a;
                o20Var2 = (o20) this.d;
                n32.b(obj);
                try {
                    if (vz0.a(rq2Var.g, o20Var2.getCoroutineContext().get(b21.So))) {
                        rq2Var.g = null;
                    }
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    ng1Var2.b(null);
                    throw th;
                }
            }
            o20Var = (o20) this.d;
            n32.b(obj);
            rq2 rq2Var2 = this.f;
            ng1Var = rq2Var2.f;
            this.d = o20Var;
            this.a = ng1Var;
            this.b = rq2Var2;
            this.c = 3;
            if (ng1Var.c(null, this) != objF) {
                rq2Var = rq2Var2;
                o20Var2 = o20Var;
                ng1Var2 = ng1Var;
                if (vz0.a(rq2Var.g, o20Var2.getCoroutineContext().get(b21.So))) {
                }
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        }
        o20Var = (o20) this.d;
        n32.b(obj);
        if (this.f.e.compareAndSet(false, true)) {
            x84 x84Var = this.f.a;
            s11 s11Var = s11.CUI_NAME_PRELOAD_AD_CLOSE_TIMEOUT;
            this.d = o20Var;
            this.c = 2;
            Object objA = ((pt2) x84Var).a(s11Var, (r10) this);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA != objF) {
            }
            return objF;
        }
        rq2 rq2Var22 = this.f;
        ng1Var = rq2Var22.f;
        this.d = o20Var;
        this.a = ng1Var;
        this.b = rq2Var22;
        this.c = 3;
        if (ng1Var.c(null, this) != objF) {
        }
        return objF;
    }
}
