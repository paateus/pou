package ads_mobile_sdk;

import android.os.SystemClock;
import defpackage.d94;
import defpackage.ng1;
import java.util.LinkedHashMap;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u43 {
    public final ex0 a;
    public final d94 b;
    public final ng1 c;
    public final LinkedHashMap d;

    public u43(ex0 ex0Var, d94 d94Var) {
        ex0Var.getClass();
        d94Var.getClass();
        this.a = ex0Var;
        this.b = d94Var;
        this.c = tg1.b(false, 1, (Object) null);
        this.d = new LinkedHashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(u43 u43Var, String str, r10 r10Var) {
        r43 r43Var;
        ng1 ng1Var;
        if (r10Var instanceof r43) {
            r43Var = (r43) r10Var;
            int i = r43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                r43Var.f = i - Integer.MIN_VALUE;
            } else {
                r43Var = new r43(u43Var, r10Var);
            }
        }
        Object obj = r43Var.d;
        Object objF = xz0.f();
        int i2 = r43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = u43Var.c;
            r43Var.a = u43Var;
            r43Var.b = str;
            r43Var.c = ng1Var;
            r43Var.f = 1;
            if (ng1Var.c(null, r43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = r43Var.c;
            str = r43Var.b;
            u43 u43Var2 = r43Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            u43Var = u43Var2;
        }
        if (str != null) {
            try {
                i12 i12Var = new i12(u43Var.a.d());
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (i12Var.e(lowerCase)) {
                    aj ajVar = (aj) u43Var.d.get(str);
                    if (ajVar == null) {
                        ajVar = new aj();
                    }
                    u43Var.b.getClass();
                    ajVar.add(fn.d(SystemClock.elapsedRealtime()));
                    while (!ajVar.isEmpty()) {
                        u43Var.b.getClass();
                        long jElapsedRealtime = SystemClock.elapsedRealtime() - ((Number) ajVar.first()).longValue();
                        ex0 ex0Var = u43Var.a;
                        ex0Var.getClass();
                        a aVar = s80.b;
                        if (jElapsedRealtime <= s80.y(((s80) ex0Var.a("gads:request_throttler_window_ms", s80.k(u80.s(3000, defpackage.w80.d)), yr.j)).W())) {
                            break;
                        }
                        yv.I(ajVar);
                    }
                    int size = ajVar.size();
                    ex0 ex0Var2 = u43Var.a;
                    ex0Var2.getClass();
                    if (size > ((Number) ex0Var2.a("gads:request_throttler:max_failed_queries", 3, yr.f)).intValue()) {
                        yv.I(ajVar);
                    }
                    u43Var.d.put(str, ajVar);
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    return j03Var;
                }
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        j03 j03Var2 = j03.a;
        ng1Var.b(null);
        return j03Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(u43 u43Var, String str, r10 r10Var) {
        s43 s43Var;
        u43 u43Var2;
        ng1 ng1Var;
        if (r10Var instanceof s43) {
            s43Var = (s43) r10Var;
            int i = s43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                s43Var.f = i - Integer.MIN_VALUE;
            } else {
                s43Var = new s43(u43Var, r10Var);
            }
        }
        Object obj = s43Var.d;
        Object objF = xz0.f();
        int i2 = s43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1 ng1Var2 = u43Var.c;
            s43Var.a = u43Var;
            s43Var.b = str;
            s43Var.c = ng1Var2;
            s43Var.f = 1;
            if (ng1Var2.c(null, s43Var) == objF) {
                return objF;
            }
            u43Var2 = u43Var;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = s43Var.c;
            str = s43Var.b;
            u43Var2 = s43Var.a;
            n32.b(obj);
        }
        try {
            if (str == null) {
                return j03.a;
            }
            ng1Var.b(null);
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(u43 u43Var, String str, r10 r10Var) {
        t43 t43Var;
        ng1 ng1Var;
        if (r10Var instanceof t43) {
            t43Var = (t43) r10Var;
            int i = t43Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                t43Var.f = i - Integer.MIN_VALUE;
            } else {
                t43Var = new t43(u43Var, r10Var);
            }
        }
        Object obj = t43Var.d;
        Object objF = xz0.f();
        int i2 = t43Var.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = u43Var.c;
            t43Var.a = u43Var;
            t43Var.b = str;
            t43Var.c = ng1Var;
            t43Var.f = 1;
            if (ng1Var.c(null, t43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = t43Var.c;
            str = t43Var.b;
            u43 u43Var2 = t43Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            u43Var = u43Var2;
        }
        if (str != null) {
            try {
                i12 i12Var = new i12(u43Var.a.d());
                String lowerCase = str.toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                if (i12Var.e(lowerCase)) {
                    aj ajVar = (aj) u43Var.d.get(str);
                    if (ajVar != null && !ajVar.isEmpty()) {
                        int size = ajVar.size();
                        ex0 ex0Var = u43Var.a;
                        ex0Var.getClass();
                        if (size >= ((Number) ex0Var.a("gads:request_throttler:max_failed_queries", 3, yr.f)).intValue()) {
                            ex0 ex0Var2 = u43Var.a;
                            ex0Var2.getClass();
                            a aVar = s80.b;
                            long jY = s80.y(((s80) ex0Var2.a("gads:request_throttler_timeout_ms", s80.k(u80.s(5000, defpackage.w80.d)), yr.j)).W());
                            u43Var.b.getClass();
                            if (jY > SystemClock.elapsedRealtime() - ((Number) ajVar.last()).longValue()) {
                                return fn.a(true);
                            }
                        }
                        return fn.a(false);
                    }
                    return fn.a(false);
                }
            } finally {
                ng1Var.b(null);
            }
        }
        return fn.a(false);
    }

    public final Object a(String str, xa2 xa2Var) {
        return c(this, str, xa2Var);
    }
}
