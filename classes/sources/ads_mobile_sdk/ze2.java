package ads_mobile_sdk;

import android.view.View;
import android.webkit.WebView;
import defpackage.ig4;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ze2 extends es {
    public final kd2 c;
    public final i2 d;
    public final ng1 e;
    public aq1 f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ze2(kd2 kd2Var, i2 i2Var, ex0 ex0Var, a20 a20Var) {
        super(ex0Var, a20Var);
        kd2Var.getClass();
        i2Var.getClass();
        ex0Var.getClass();
        a20Var.getClass();
        this.c = kd2Var;
        this.d = i2Var;
        this.e = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00d2  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r11v7, types: [android.webkit.WebView] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(ze2 ze2Var, r31 r31Var, boolean z, r10 r10Var) throws Throwable {
        xe2 xe2Var;
        ng1 ng1Var;
        r31 r31Var2;
        Boolean bool;
        ng1 ng1Var2;
        ze2 ze2Var2;
        if (r10Var instanceof xe2) {
            xe2Var = (xe2) r10Var;
            int i = xe2Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                xe2Var.g = i - Integer.MIN_VALUE;
            } else {
                xe2Var = new xe2(ze2Var, r10Var);
            }
        }
        Object obj = xe2Var.e;
        Object objF = xz0.f();
        int i2 = xe2Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = ze2Var.e;
                xe2Var.a = ze2Var;
                xe2Var.b = r31Var;
                xe2Var.c = ng1Var;
                xe2Var.d = z;
                xe2Var.g = 1;
                r31Var2 = r31Var;
                if (ng1Var.c(null, xe2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ze2Var = (ze2) xe2Var.c;
                ng1Var2 = (ng1) xe2Var.b;
                ze2Var2 = xe2Var.a;
                try {
                    n32.b(obj);
                    ze2Var.f = (aq1) obj;
                    Boolean boolA = fn.a(ze2Var2.f != null);
                    ng1Var2.b(null);
                    return boolA;
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            z = xe2Var.d;
            ng1 ng1Var3 = (ng1) xe2Var.c;
            ?? r11 = (WebView) xe2Var.b;
            ze2 ze2Var3 = xe2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            ze2Var = ze2Var3;
            r31Var2 = r11;
            if (ze2Var.d.P && (bool = (Boolean) ze2Var.c.f.b("IsActive", fd2.a)) != null && bool.booleanValue() && ze2Var.d.T.c) {
                ex0 ex0Var = ze2Var.a;
                ex0Var.getClass();
                if (((Boolean) ex0Var.a("gads:omid_javascript_session_service:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                    if (ze2Var.f == null) {
                        ye2 ye2Var = new ye2(ze2Var, r31Var2, z, null);
                        xe2Var.a = ze2Var;
                        xe2Var.b = ng1Var;
                        xe2Var.c = ze2Var;
                        xe2Var.g = 2;
                        Object objA = ze2Var.a(ye2Var, xe2Var);
                        if (objA != objF) {
                            ng1 ng1Var4 = ng1Var;
                            obj = objA;
                            ng1Var2 = ng1Var4;
                            ze2Var2 = ze2Var;
                            ze2Var.f = (aq1) obj;
                            Boolean boolA2 = fn.a(ze2Var2.f != null);
                            ng1Var2.b(null);
                            return boolA2;
                        }
                        return objF;
                    }
                    f01.c("Already started javascript session service", null);
                }
            }
            Boolean boolA3 = fn.a(false);
            ng1Var.b(null);
            return boolA3;
        } catch (Throwable th2) {
            th = th2;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(ze2 ze2Var, ig4 ig4Var, r10 r10Var) throws Throwable {
        se2 se2Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        j03 j03Var;
        ze2 ze2Var2;
        if (r10Var instanceof se2) {
            se2Var = (se2) r10Var;
            int i = se2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                se2Var.f = i - Integer.MIN_VALUE;
            } else {
                se2Var = new se2(ze2Var, r10Var);
            }
        }
        Object obj = se2Var.d;
        Object objF = xz0.f();
        int i2 = se2Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = ze2Var.e;
                se2Var.a = ze2Var;
                se2Var.b = ig4Var;
                se2Var.c = ng1Var;
                se2Var.f = 1;
                if (ng1Var.c(null, se2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) se2Var.b;
                ze2Var2 = se2Var.a;
                try {
                    n32.b(obj);
                    ze2Var2.f = null;
                    j03Var = j03.a;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    return j03Var;
                } catch (Throwable th) {
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = se2Var.c;
            ig4Var = (ig4) se2Var.b;
            ze2 ze2Var3 = se2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            ze2Var = ze2Var3;
            aq1 aq1Var = ze2Var.f;
            if (aq1Var != null) {
                te2 te2Var = new te2(ze2Var, aq1Var, ig4Var, null);
                se2Var.a = ze2Var;
                se2Var.b = ng1Var;
                se2Var.c = null;
                se2Var.f = 2;
                if (ze2Var.a(te2Var, se2Var) != objF) {
                    ze2Var2 = ze2Var;
                    ng1Var2 = ng1Var;
                    ze2Var2.f = null;
                    j03Var = j03.a;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    return j03Var;
                }
                return objF;
            }
            j03Var = null;
            ng1Var.b(null);
            return j03Var;
        } catch (Throwable th2) {
            th = th2;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:27:0x0071, code lost:
    
        if (r6.a(r4, r0) == r1) goto L28;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(ze2 ze2Var, h41 h41Var, r10 r10Var) throws Throwable {
        ue2 ue2Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof ue2) {
            ue2Var = (ue2) r10Var;
            int i = ue2Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ue2Var.f = i - Integer.MIN_VALUE;
            } else {
                ue2Var = new ue2(ze2Var, r10Var);
            }
        }
        Object obj = ue2Var.d;
        Object objF = xz0.f();
        int i2 = ue2Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = ze2Var.e;
                ue2Var.a = ze2Var;
                ue2Var.b = h41Var;
                ue2Var.c = ng1Var;
                ue2Var.f = 1;
                if (ng1Var.c(null, ue2Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) ue2Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = ue2Var.c;
            h41Var = ue2Var.b;
            ze2 ze2Var2 = (ze2) ue2Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            ze2Var = ze2Var2;
            aq1 aq1Var = ze2Var.f;
            if (aq1Var != null) {
                ve2 ve2Var = new ve2(h41Var, ze2Var, aq1Var, null);
                ue2Var.a = ng1Var;
                ue2Var.b = null;
                ue2Var.c = null;
                ue2Var.f = 2;
            }
            ng1Var2 = ng1Var;
            j03 j03Var2 = j03.a;
            ng1Var2.b(null);
            return j03Var2;
        } catch (Throwable th3) {
            th = th3;
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(ze2 ze2Var, r10 r10Var) {
        we2 we2Var;
        ng1 ng1Var;
        if (r10Var instanceof we2) {
            we2Var = (we2) r10Var;
            int i = we2Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                we2Var.e = i - Integer.MIN_VALUE;
            } else {
                we2Var = new we2(ze2Var, r10Var);
            }
        }
        Object obj = we2Var.c;
        Object objF = xz0.f();
        int i2 = we2Var.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = ze2Var.e;
            we2Var.a = ze2Var;
            we2Var.b = ng1Var;
            we2Var.e = 1;
            if (ng1Var.c(null, we2Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = we2Var.b;
            ze2 ze2Var2 = we2Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            ze2Var = ze2Var2;
        }
        try {
            if (ze2Var.f == null) {
                z = false;
            }
            return fn.a(z);
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:28:0x008a, code lost:
    
        if (r8.a(r7, r1) == r2) goto L29;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v11 */
    /* JADX WARN: Type inference failed for: r14v4, types: [ng1] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(ze2 ze2Var, View view, tx0 tx0Var, String str, r10 r10Var) {
        qe2 qe2Var;
        View view2;
        tx0 tx0Var2;
        String str2;
        ze2 ze2Var2;
        ng1 ng1Var;
        if (r10Var instanceof qe2) {
            qe2Var = (qe2) r10Var;
            int i = qe2Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                qe2Var.h = i - Integer.MIN_VALUE;
            } else {
                qe2Var = new qe2(ze2Var, r10Var);
            }
        }
        Object obj = qe2Var.f;
        Object objF = xz0.f();
        int i2 = qe2Var.h;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1 ng1Var2 = ze2Var.e;
                qe2Var.a = ze2Var;
                qe2Var.b = view;
                qe2Var.c = tx0Var;
                qe2Var.d = str;
                qe2Var.e = ng1Var2;
                qe2Var.h = 1;
                if (ng1Var2.c(null, qe2Var) != objF) {
                    view2 = view;
                    tx0Var2 = tx0Var;
                    str2 = str;
                    ze2Var2 = ze2Var;
                    ng1Var = ng1Var2;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1 ng1Var3 = (ng1) qe2Var.a;
                n32.b(obj);
                ze2Var = ng1Var3;
                return j03.a;
            }
            ng1 ng1Var4 = qe2Var.e;
            String str3 = qe2Var.d;
            tx0 tx0Var3 = qe2Var.c;
            View view3 = qe2Var.b;
            ze2Var2 = (ze2) qe2Var.a;
            n32.b(obj);
            str2 = str3;
            tx0Var2 = tx0Var3;
            view2 = view3;
            ng1Var = ng1Var4;
            aq1 aq1Var = ze2Var2.f;
            if (aq1Var == null) {
                ze2Var = ng1Var;
            } else {
                re2 re2Var = new re2(ze2Var2, aq1Var, view2, tx0Var2, str2, null);
                qe2Var.a = ng1Var;
                qe2Var.b = null;
                qe2Var.c = null;
                qe2Var.d = null;
                qe2Var.e = null;
                qe2Var.h = 2;
                ze2Var = ng1Var;
            }
            return j03.a;
        } finally {
            ze2Var.b(null);
        }
    }
}
