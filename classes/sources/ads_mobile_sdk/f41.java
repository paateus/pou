package ads_mobile_sdk;

import android.webkit.WebResourceRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f41 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g41 b;
    public final /* synthetic */ WebResourceRequest c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f41(g41 g41Var, WebResourceRequest webResourceRequest, r10 r10Var) {
        super(2, r10Var);
        this.b = g41Var;
        this.c = webResourceRequest;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new f41(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new f41(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0053, code lost:
    
        if (r6.o(r5) == r0) goto L19;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            s93 s93Var = this.b.u;
            if (s93Var != null) {
                String string = this.c.getUrl().toString();
                string.getClass();
                this.a = 1;
                if (s93.a(s93Var, string, (r10) this) != objF) {
                }
                return objF;
            }
        } else {
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        g41 g41Var = this.b;
        defpackage.wd3 wd3Var = (defpackage.wd3) g41Var.p.getValue(g41Var, g41.w[4]);
        if (wd3Var != null) {
            this.a = 2;
        }
        return j03.a;
    }
}
