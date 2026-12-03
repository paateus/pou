package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f14 extends lt2 implements bn0 {
    public ng1 a;
    public r14 b;
    public int c;
    public final /* synthetic */ r14 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f14(r14 r14Var, r10 r10Var) {
        super(2, r10Var);
        this.d = r14Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new f14(this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new f14(this.d, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0080 A[Catch: all -> 0x003f, TryCatch #0 {all -> 0x003f, blocks: (B:12:0x0030, B:14:0x0034, B:16:0x0038, B:21:0x0042, B:23:0x004a, B:26:0x0080, B:27:0x00a8), top: B:32:0x0030 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        r14 r14Var;
        ng1 ng1Var;
        b21 b21Var;
        Object objF = xz0.f();
        int i = this.c;
        if (i == 0) {
            n32.b(obj);
            r14 r14Var2 = this.d;
            ng1 ng1Var2 = r14Var2.o;
            this.a = ng1Var2;
            this.b = r14Var2;
            this.c = 1;
            if (ng1Var2.c(null, this) == objF) {
                return objF;
            }
            r14Var = r14Var2;
            ng1Var = ng1Var2;
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            r14Var = this.b;
            ng1Var = this.a;
            n32.b(obj);
        }
        try {
            if (r14Var.m != null && ((b21Var = r14Var.r) == null || !b21Var.isActive())) {
                if (r14Var.q != 0) {
                    r14Var.k.getClass();
                    long jElapsedRealtime = SystemClock.elapsedRealtime() - r14Var.q;
                    ex0 ex0Var = r14Var.c;
                    ex0Var.getClass();
                    a aVar = s80.b;
                    if (jElapsedRealtime >= s80.y(((s80) ex0Var.a("gads:webview_optimize_profile_throttle_duration", s80.k(u80.s(30, defpackage.w80.e)), yr.l)).W())) {
                        r14Var.k.getClass();
                        r14Var.q = SystemClock.elapsedRealtime();
                        o20 o20Var = r14Var.e;
                        e14 e14Var = new e14(r14Var, null);
                        sb0 sb0Var = sb0.a;
                        o20Var.getClass();
                        sb0Var.getClass();
                        r14Var.r = zn.d(o20Var, sb0Var, (s20) null, new ws3(e14Var, null), 2, (Object) null);
                    }
                }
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
