package ads_mobile_sdk;

import defpackage.hc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j0 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ k0 b;
    public final /* synthetic */ int c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j0(k0 k0Var, int i, r10 r10Var) {
        super(2, r10Var);
        this.b = k0Var;
        this.c = i;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new j0(this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new j0(this.b, this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ex0 ex0Var = this.b.b;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:ad_activity_delegate_map_retain_duration", hc4.a(60, defpackage.w80.e, "gads:ad_activity_delegate_map_retain_duration", "key"), yr.l)).W();
            this.a = 1;
            if (t50.b(jW, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        this.b.d.remove(fn.c(this.c));
        return j03.a;
    }
}
