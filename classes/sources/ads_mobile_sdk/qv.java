package ads_mobile_sdk;

import defpackage.hc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class qv extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ uv b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qv(uv uvVar, r10 r10Var) {
        super(2, r10Var);
        this.b = uvVar;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new qv(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new qv(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:15:0x0062  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:12:0x0059 -> B:14:0x005c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        ex0 ex0Var;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ex0Var = this.b.f;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:chrome_variations_refresh_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            uv.a(this.b);
            ex0Var = this.b.f;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:chrome_variations_refresh_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                ex0 ex0Var2 = this.b.f;
                ex0Var2.getClass();
                a aVar = s80.b;
                long jW = ((s80) ex0Var2.a("gads:chrome_variations_refresh_interval_min", hc4.a(30, defpackage.w80.f, "gads:chrome_variations_refresh_interval_min", "key"), yr.m)).W();
                this.a = 1;
                if (t50.b(jW, this) == objF) {
                    return objF;
                }
                uv.a(this.b);
                ex0Var = this.b.f;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:chrome_variations_refresh_enabled", Boolean.TRUE, yr.b)).booleanValue()) {
                    return j03.a;
                }
            }
        }
    }
}
