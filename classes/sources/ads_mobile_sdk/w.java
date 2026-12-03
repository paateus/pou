package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.hc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ f0 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w(f0 f0Var, r10 r10Var) {
        super(2, r10Var);
        this.b = f0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new w(this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new w(this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        j03 j03Var;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            ex0 ex0Var = this.b.f;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:app_activity_tracker:notify_background_listeners_delay_ms", hc4.a(500, defpackage.w80.d, "gads:app_activity_tracker:notify_background_listeners_delay_ms", "key"), yr.j)).W();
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
        f0 f0Var = this.b;
        synchronized (f0Var) {
            try {
                if (f0Var.l && !f0Var.i()) {
                    f01.b("App is now backgrounded", null);
                    f0Var.o = true;
                    a aVar2 = s80.b;
                    f0Var.g.getClass();
                    long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                    for (defpackage.u24 u24Var : f0Var.h) {
                        o20 o20Var = f0Var.e;
                        v vVar = new v(u24Var, jT, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        zn.d(o20Var, sb0Var, (s20) null, new ws3(vVar, null), 2, (Object) null);
                    }
                }
                j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j03Var;
    }
}
