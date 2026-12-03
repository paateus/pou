package ads_mobile_sdk;

import defpackage.hc4;
import defpackage.vm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class iq1 extends lt2 implements bn0 {
    public uw0 a;
    public fl1 b;
    public int c;
    public final /* synthetic */ yq1 d;
    public final /* synthetic */ fl1 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iq1(yq1 yq1Var, fl1 fl1Var, r10 r10Var) {
        super(2, r10Var);
        this.d = yq1Var;
        this.e = fl1Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new iq1(this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new iq1(this.d, this.e, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00aa, code lost:
    
        if (ads_mobile_sdk.uw0.a(r2, r1, (com.google.gson.JsonObject) r12, r11) != r0) goto L33;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0099  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        defpackage.wz3 wz3Var;
        uw0 uw0Var;
        fl1 fl1Var;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            vm3 vm3Var = this.d.f.s;
            vm3Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) vm3Var.a("gads:flag_update_delay_sec", hc4.a(60, defpackage.w80.e, "gads:flag_update_delay_sec", "key"), yr.l)).W();
            this.c = 1;
            if (t50.b(jW, this) != objF) {
            }
            return objF;
        }
        if (i == 1) {
            n32.b(obj);
        } else {
            if (i == 2) {
                n32.b(obj);
                yq1 yq1Var = this.d;
                uw0 uw0Var2 = yq1Var.i;
                fl1 fl1Var2 = this.e;
                wz3Var = yq1Var.p;
                if (wz3Var == null) {
                    vz0.l("consentStringsProvider");
                    wz3Var = null;
                }
                this.a = uw0Var2;
                this.b = fl1Var2;
                this.c = 3;
                g30 g30Var = (g30) wz3Var;
                g30Var.getClass();
                obj = g30.e(g30Var, this);
                if (obj != objF) {
                    uw0Var = uw0Var2;
                    fl1Var = fl1Var2;
                    this.a = null;
                    this.b = null;
                    this.c = 4;
                    uw0Var.getClass();
                }
                return objF;
            }
            if (i != 3) {
                if (i == 4) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fl1Var = this.b;
            uw0Var = this.a;
            n32.b(obj);
            this.a = null;
            this.b = null;
            this.c = 4;
            uw0Var.getClass();
        }
        defpackage.wz3 wz3Var2 = this.d.p;
        if (wz3Var2 == null) {
            vz0.l("consentStringsProvider");
            wz3Var2 = null;
        }
        defpackage.dx dxVar = ((g30) wz3Var2).C;
        this.c = 2;
        if (dxVar.h0(this) != objF) {
            yq1 yq1Var2 = this.d;
            uw0 uw0Var22 = yq1Var2.i;
            fl1 fl1Var22 = this.e;
            wz3Var = yq1Var2.p;
            if (wz3Var == null) {
            }
            this.a = uw0Var22;
            this.b = fl1Var22;
            this.c = 3;
            g30 g30Var2 = (g30) wz3Var;
            g30Var2.getClass();
            obj = g30.e(g30Var2, this);
            if (obj != objF) {
            }
        }
        return objF;
    }
}
