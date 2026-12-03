package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.d94;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ro2 {
    public final o20 a;
    public final d94 b;
    public final ex0 c;
    public final eu2 d;
    public final g83 e;
    public final ng1 f;
    public long g;
    public defpackage.hj3 h;
    public b21 i;

    public ro2(o20 o20Var, d94 d94Var, ex0 ex0Var, eu2 eu2Var, g83 g83Var) {
        o20Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        eu2Var.getClass();
        g83Var.getClass();
        this.a = o20Var;
        this.b = d94Var;
        this.c = ex0Var;
        this.d = eu2Var;
        this.e = g83Var;
        this.f = tg1.b(false, 1, (Object) null);
        this.g = -1L;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(ro2 ro2Var, r10 r10Var) {
        oo2 oo2Var;
        ng1 ng1Var;
        ro2Var.getClass();
        if (r10Var instanceof oo2) {
            oo2Var = (oo2) r10Var;
            int i = oo2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                oo2Var.e = i - Integer.MIN_VALUE;
            } else {
                oo2Var = new oo2(ro2Var, r10Var);
            }
        }
        Object obj = oo2Var.c;
        Object objF = xz0.f();
        int i2 = oo2Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = ro2Var.f;
            oo2Var.a = ro2Var;
            oo2Var.b = ng1Var;
            oo2Var.e = 1;
            if (ng1Var.c(null, oo2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = oo2Var.b;
            ro2 ro2Var2 = oo2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            ro2Var = ro2Var2;
        }
        try {
            ro2Var.b.getClass();
            long jElapsedRealtime = SystemClock.elapsedRealtime() - ro2Var.g;
            ex0 ex0Var = ro2Var.c;
            ex0Var.getClass();
            a aVar = s80.b;
            if (jElapsedRealtime > s80.y(((s80) ex0Var.a("gads:play_prewarm_manager_connection_duration", s80.k(u80.s(180, defpackage.w80.e)), yr.l)).W())) {
                defpackage.hj3 hj3Var = ro2Var.h;
                if (hj3Var != null) {
                    iu2 iu2Var = ((du2) hj3Var).a;
                    if (iu2Var.a != null) {
                        iu2.c.a("detach", new Object[0]);
                        lc3 lc3Var = iu2Var.a;
                        lc3Var.getClass();
                        lc3Var.b(new gc3(lc3Var));
                    }
                }
                ro2Var.h = null;
            }
            j03 j03Var = j03.a;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
