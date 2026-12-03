package ads_mobile_sdk;

import defpackage.hc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class po2 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ ro2 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public po2(ro2 ro2Var, r10 r10Var) {
        super(2, r10Var);
        this.b = ro2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new po2(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new po2(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x0052, code lost:
    
        if (ads_mobile_sdk.ro2.a(r8, r7) == r0) goto L15;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ex0 ex0Var = this.b.c;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:play_prewarm_manager_connection_duration", hc4.a(180, defpackage.w80.e, "gads:play_prewarm_manager_connection_duration", "key"), yr.l)).W();
            this.a = 1;
            if (t50.b(jW, this) != objF) {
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
        ro2 ro2Var = this.b;
        this.a = 2;
    }
}
