package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.dn3;
import java.util.List;
import java.util.WeakHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class hs3 {
    public static final WeakHashMap a = new WeakHashMap();
    public static final defpackage.il3 b = new defpackage.il3();

    public static void a(rr3 rr3Var) {
        uj2 uj2VarE;
        s11 s11Var;
        rr3Var.getClass();
        gs3 gs3VarB = b();
        rr3 rr3VarA = gs3VarB.a();
        if (rr3VarA == null) {
            sr3.a("Tried to end trace " + rr3Var.e().c.name() + " (" + rr3Var.c() + "), but there was no active trace. If this is a test, did you forget to add a TraceThreadContextElement to your CoroutineScope?");
        }
        if (rr3Var != rr3VarA) {
            sr3.a("Tried to end trace " + rr3Var.e().c.name() + " (" + rr3Var.c() + "), but that trace is not the current trace. The current trace is " + ((rr3VarA == null || (uj2VarE = rr3VarA.e()) == null || (s11Var = uj2VarE.c) == null) ? null : s11Var.name()) + " (" + (rr3VarA != null ? Integer.valueOf(rr3VarA.c()) : null) + ").");
        }
        a(gs3VarB, rr3VarA != null ? rr3VarA.d() : null);
        rr3Var.a();
    }

    public static gs3 b() {
        defpackage.il3 il3Var = b;
        Object gs3Var = il3Var.get();
        if (gs3Var == null) {
            gs3Var = new gs3(null, SystemClock.currentThreadTimeMillis(), null);
            Thread threadCurrentThread = Thread.currentThread();
            WeakHashMap weakHashMap = a;
            synchronized (weakHashMap) {
            }
            il3Var.set(gs3Var);
        }
        return (gs3) gs3Var;
    }

    public static rr3 c() {
        return b().a;
    }

    public static fx1 b(s11 s11Var, List list, boolean z) {
        sr3.a("Attempted to start a trace " + s11Var.name() + " without a parent. Did you forget to start a root trace or propagate an existing one?");
        return dn3.a(s11Var, list, z);
    }

    public static rr3 a(s11 s11Var, List list, boolean z) {
        rr3 rr3VarB;
        s11Var.getClass();
        list.getClass();
        rr3 rr3Var = b().a;
        if (rr3Var != null) {
            rr3VarB = rr3Var.a(s11Var, list, z);
        } else {
            rr3VarB = b(s11Var, list, z);
        }
        a(b(), rr3VarB);
        return rr3VarB;
    }

    public static rr3 a(gs3 gs3Var, rr3 rr3Var) {
        rr3 rr3Var2 = gs3Var.a;
        if (rr3Var2 == rr3Var) {
            return rr3Var;
        }
        long jCurrentThreadTimeMillis = SystemClock.currentThreadTimeMillis();
        if (rr3Var2 != null) {
            a aVar = s80.b;
            rr3Var2.e.addAndGet(s80.y(u80.t(jCurrentThreadTimeMillis - gs3Var.b, defpackage.w80.d)));
        }
        gs3Var.b = jCurrentThreadTimeMillis;
        gs3Var.a = rr3Var;
        fs3 fs3Var = gs3Var.c;
        if (fs3Var == null) {
            return rr3Var2;
        }
        fs3Var.a = rr3Var;
        return rr3Var2;
    }

    public static rr3 a() {
        rr3 rr3Var = b().a;
        if (rr3Var != null) {
            return rr3Var;
        }
        fx1 fx1VarB = b(s11.CUI_NAME_UNKNOWN, tv.l(), true);
        a(b(), fx1VarB);
        return fx1VarB;
    }
}
