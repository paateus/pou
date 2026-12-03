package ads_mobile_sdk;

import android.os.SystemClock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class i31 extends lt2 implements bn0 {
    public r31 a;
    public int b;
    public final /* synthetic */ r31 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i31(r31 r31Var, r10 r10Var) {
        super(2, r10Var);
        this.c = r31Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new i31(this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new i31(this.c, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x006b, code lost:
    
        if (r11 == r0) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        i31 i31Var;
        r31 r31Var;
        ir3 ir3Var;
        Object objF = xz0.f();
        int i = this.b;
        if (i == 0) {
            n32.b(obj);
            r31 r31Var2 = this.c;
            ir3 ir3Var2 = r31Var2.v;
            if (ir3Var2 != null) {
                mb0 mb0Var = r31Var2.d;
                this.b = 1;
                mb0Var.getClass();
                String str = ir3Var2.a;
                a aVar = s80.b;
                mb0Var.c.getClass();
                i31Var = this;
                Object objA = mb0Var.a("awfllc", str, u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), (r10) i31Var);
                if (objA != xz0.f()) {
                    objA = j03.a;
                }
                if (objA != objF) {
                }
                return objF;
            }
            r31Var = i31Var.c;
            ir3Var = r31Var.w;
            if (ir3Var == null) {
                mb0 mb0Var2 = r31Var.d;
                i31Var.a = r31Var;
                i31Var.b = 2;
                mb0Var2.getClass();
                obj = mb0.a(mb0Var2, "native:view_load", (r10) i31Var);
            }
            r31Var.w = ir3Var;
            return j03.a;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r31Var = this.a;
            n32.b(obj);
            ir3Var = (ir3) obj;
            r31Var.w = ir3Var;
            return j03.a;
        }
        n32.b(obj);
        i31Var = this;
        r31Var = i31Var.c;
        ir3Var = r31Var.w;
        if (ir3Var == null) {
        }
        r31Var.w = ir3Var;
        return j03.a;
    }
}
