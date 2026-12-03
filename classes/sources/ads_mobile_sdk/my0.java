package ads_mobile_sdk;

import defpackage.hc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class my0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ yy0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public my0(yy0 yy0Var, r10 r10Var) {
        super(2, r10Var);
        this.b = yy0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new my0(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new my0(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0076, code lost:
    
        if (r10.c(r9) != r0) goto L25;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ex0 ex0Var = this.b.e;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:timeout_for_show_call_succeed:ms", hc4.a(3000, defpackage.w80.d, "gads:timeout_for_show_call_succeed:ms", "key"), yr.j)).W();
            this.a = 1;
            if (t50.b(jW, this) != objF) {
            }
            return objF;
        }
        if (i == 1) {
            n32.b(obj);
        } else {
            if (i != 2) {
                if (i == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            yy0 yy0Var = this.b;
            this.a = 3;
        }
        if (this.b.m.get()) {
            return j03.a;
        }
        f01.c("Full screen Activity took too long to start.", null);
        yy0 yy0Var2 = this.b;
        this.a = 2;
        if (yy0Var2.e(this) != objF) {
            yy0 yy0Var3 = this.b;
            this.a = 3;
        }
        return objF;
    }
}
