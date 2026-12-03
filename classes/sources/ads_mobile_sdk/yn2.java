package ads_mobile_sdk;

import defpackage.hc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yn2 extends lt2 implements bn0 {
    public int a;
    public int b;
    public final /* synthetic */ do2 c;
    public final /* synthetic */ ao2 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yn2(do2 do2Var, ao2 ao2Var, r10 r10Var) {
        super(2, r10Var);
        this.c = do2Var;
        this.d = ao2Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new yn2(this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new yn2(this.c, this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0064  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:17:0x005e -> B:19:0x0061). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        int i;
        Object objF = xz0.f();
        int i2 = this.b;
        if (i2 == 0) {
            n32.b(obj);
            if (this.c.i == null) {
                ex0 ex0Var = this.d.h.a;
                ex0Var.getClass();
                a aVar = s80.b;
                int iA = (int) s80.A(((s80) ex0Var.a("gads:picture_in_picture:close_button_delay_ms", hc4.a(3000, defpackage.w80.d, "gads:picture_in_picture:close_button_delay_ms", "key"), yr.j)).W());
                if (iA > 0) {
                    i = iA;
                    do2 do2Var = this.c;
                    if (i > 0) {
                    }
                }
            }
            this.c.a(new xn2(this.d));
            return j03.a;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        i = this.a;
        n32.b(obj);
        i--;
        do2 do2Var2 = this.c;
        if (i > 0) {
            do2Var2.b(i);
            this.a = i;
            this.b = 1;
            if (t50.a(1000L, this) == objF) {
                return objF;
            }
            i--;
            do2 do2Var22 = this.c;
            if (i > 0) {
                sn2 sn2Var = do2Var22.j;
                if (sn2Var != null) {
                    do2Var22.removeView(sn2Var);
                    do2Var22.j = null;
                    do2Var22.k = null;
                }
                this.c.a(new xn2(this.d));
                return j03.a;
            }
        }
    }
}
