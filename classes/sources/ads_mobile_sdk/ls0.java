package ads_mobile_sdk;

import android.content.Context;
import android.os.Bundle;
import defpackage.la4;
import defpackage.ng1;
import defpackage.z94;
import java.lang.reflect.Method;
import java.util.List;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ls0 {
    public final Context a;
    public final z94 b;
    public final g83 c;
    public final ex0 d;
    public final defpackage.g81 e;
    public final ng1 f;
    public String g;

    public ls0(Context context, z94 z94Var, g83 g83Var, ex0 ex0Var) {
        context.getClass();
        z94Var.getClass();
        g83Var.getClass();
        ex0Var.getClass();
        this.a = context;
        this.b = z94Var;
        this.c = g83Var;
        this.d = ex0Var;
        this.e = i81.a(new js0(this));
        this.f = tg1.b(false, 1, (Object) null);
    }

    public static j03 a(ls0 ls0Var, is0 is0Var, Bundle bundle, String str) {
        g83 g83Var = ls0Var.c;
        s11 s11Var = s11.CUI_NAME_LOG_EVENT_TO_FIREBASE_ANALYTICS;
        List listL = tv.l();
        ks3 ks3VarA = defpackage.qu3.a();
        if (hs3.c() == null) {
            tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3VarA);
            try {
                try {
                    if (ls0Var.e.getValue() != null) {
                        Method method = Class.forName(ls0Var.d.Q()).getMethod("logEvent", String.class, String.class, Bundle.class);
                        Bundle bundle2 = bundle.getBundle(is0Var.d());
                        if (bundle2 == null) {
                            bundle2 = new Bundle();
                        }
                        bundle2.putLong("_aeid", Long.parseLong(str));
                        String str2 = is0Var.a;
                        is0 is0Var2 = is0.b;
                        if (vz0.a(str2, "_ac")) {
                            bundle2.putInt("_r", 1);
                        }
                        method.invoke(ls0Var.e.getValue(), "am", is0Var.d(), bundle2);
                    }
                } catch (Exception e) {
                    xs3.a("Exception while calling Firebase Analytics SDK logEvent method", e, 4);
                    ((as3) ls0Var.b).a("FirebaseAnalyticsAdapter.invokeMethod logEvent for " + is0Var, (Throwable) e);
                }
                j03 j03Var = j03.a;
                fu.a(tu2VarA, (Throwable) null);
            } catch (Throwable th) {
                try {
                    tu2VarA.b(th);
                    if (th instanceof la4) {
                        throw th;
                    }
                    if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                        tu2VarA.a(th);
                    }
                    if (th instanceof dw2) {
                        throw new i21((dw2) th);
                    }
                    if (th instanceof CancellationException) {
                        throw new wz0(th);
                    }
                    if (th instanceof w01) {
                        throw th;
                    }
                    throw new b01(th);
                } finally {
                }
            }
        } else {
            rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
            try {
                try {
                    if (ls0Var.e.getValue() != null) {
                        Method method2 = Class.forName(ls0Var.d.Q()).getMethod("logEvent", String.class, String.class, Bundle.class);
                        Bundle bundle3 = bundle.getBundle(is0Var.d());
                        if (bundle3 == null) {
                            bundle3 = new Bundle();
                        }
                        bundle3.putLong("_aeid", Long.parseLong(str));
                        String str3 = is0Var.a;
                        is0 is0Var3 = is0.b;
                        if (vz0.a(str3, "_ac")) {
                            bundle3.putInt("_r", 1);
                        }
                        method2.invoke(ls0Var.e.getValue(), "am", is0Var.d(), bundle3);
                    }
                } catch (Exception e2) {
                    xs3.a("Exception while calling Firebase Analytics SDK logEvent method", e2, 4);
                    ((as3) ls0Var.b).a("FirebaseAnalyticsAdapter.invokeMethod logEvent for " + is0Var, (Throwable) e2);
                }
                j03 j03Var2 = j03.a;
                fu.a(rr3VarA, (Throwable) null);
            } catch (Throwable th2) {
                try {
                    rr3VarA.b(th2);
                    if (th2 instanceof la4) {
                        throw th2;
                    }
                    if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                        rr3VarA.a(th2);
                    }
                    if (th2 instanceof dw2) {
                        throw new i21((dw2) th2);
                    }
                    if (th2 instanceof CancellationException) {
                        throw new wz0(th2);
                    }
                    if (th2 instanceof w01) {
                        throw th2;
                    }
                    throw new b01(th2);
                } finally {
                }
            }
        }
        return j03.a;
    }

    public final Object a(String str) {
        try {
            if (this.e.getValue() != null) {
                return Class.forName(this.d.Q()).getMethod(str, null).invoke(this.e.getValue(), null);
            }
        } catch (Exception e) {
            xs3.a("Exception while calling Firebase Analytics SDK method", e, 4);
            ((as3) this.b).a("FirebaseAnalyticsAdapter.invokeMethod " + str, (Throwable) e);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(ls0 ls0Var, r10 r10Var) {
        ks0 ks0Var;
        ng1 ng1Var;
        if (r10Var instanceof ks0) {
            ks0Var = (ks0) r10Var;
            int i = ks0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ks0Var.e = i - Integer.MIN_VALUE;
            } else {
                ks0Var = new ks0(ls0Var, r10Var);
            }
        }
        Object obj = ks0Var.c;
        Object objF = xz0.f();
        int i2 = ks0Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = ls0Var.f;
            ks0Var.a = ls0Var;
            ks0Var.b = ng1Var;
            ks0Var.e = 1;
            if (ng1Var.c(null, ks0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = ks0Var.b;
            ls0 ls0Var2 = ks0Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            ls0Var = ls0Var2;
        }
        try {
            String string = ls0Var.g;
            if (string == null) {
                Object objA = ls0Var.a("getGmpAppId");
                string = objA != null ? objA.toString() : null;
                ls0Var.g = string;
            }
            return string;
        } finally {
            ng1Var.b(null);
        }
    }
}
