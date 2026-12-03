package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.d94;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class cb3 {
    public final o20 a;
    public final aw3 b;
    public final d94 c;
    public final ng1 d;
    public o50 e;

    public cb3(o20 o20Var, aw3 aw3Var, d94 d94Var) {
        o20Var.getClass();
        aw3Var.getClass();
        d94Var.getClass();
        this.a = o20Var;
        this.b = aw3Var;
        this.c = d94Var;
        this.d = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(cb3 cb3Var, String str, r10 r10Var) {
        ya3 ya3Var;
        ua3 ua3Var;
        cb3 cb3Var2;
        ng1 ng1Var;
        if (r10Var instanceof ya3) {
            ya3Var = (ya3) r10Var;
            int i = ya3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ya3Var.f = i - Integer.MIN_VALUE;
            } else {
                ya3Var = new ya3(cb3Var, r10Var);
            }
        }
        Object objA = ya3Var.d;
        Object objF = xz0.f();
        int i2 = ya3Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) cb3Var.b.get();
            za3 za3Var = new za3(cb3Var, str, null);
            ya3Var.a = cb3Var;
            ya3Var.f = 1;
            objA = n40Var.a(za3Var, ya3Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = ya3Var.c;
            ua3Var = ya3Var.b;
            cb3Var2 = ya3Var.a;
            n32.b(objA);
            try {
                cb3Var2.e = cx.b(ua3Var);
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        cb3Var = ya3Var.a;
        n32.b(objA);
        ua3Var = (ua3) objA;
        ng1 ng1Var2 = cb3Var.d;
        ya3Var.a = cb3Var;
        ya3Var.b = ua3Var;
        ya3Var.c = ng1Var2;
        ya3Var.f = 2;
        if (ng1Var2.c(null, ya3Var) != objF) {
            cb3Var2 = cb3Var;
            ng1Var = ng1Var2;
            cb3Var2.e = cx.b(ua3Var);
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(cb3 cb3Var, String str, r10 r10Var) {
        ab3 ab3Var;
        ua3 ua3Var;
        cb3 cb3Var2;
        ng1 ng1Var;
        if (r10Var instanceof ab3) {
            ab3Var = (ab3) r10Var;
            int i = ab3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                ab3Var.f = i - Integer.MIN_VALUE;
            } else {
                ab3Var = new ab3(cb3Var, r10Var);
            }
        }
        Object objA = ab3Var.d;
        Object objF = xz0.f();
        int i2 = ab3Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) cb3Var.b.get();
            bb3 bb3Var = new bb3(cb3Var, str, null);
            ab3Var.a = cb3Var;
            ab3Var.f = 1;
            objA = n40Var.a(bb3Var, ab3Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = ab3Var.c;
            ua3Var = ab3Var.b;
            cb3Var2 = ab3Var.a;
            n32.b(objA);
            try {
                cb3Var2.e = cx.b(ua3Var);
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        cb3Var = ab3Var.a;
        n32.b(objA);
        ua3Var = (ua3) objA;
        ng1 ng1Var2 = cb3Var.d;
        ab3Var.a = cb3Var;
        ab3Var.b = ua3Var;
        ab3Var.c = ng1Var2;
        ab3Var.f = 2;
        if (ng1Var2.c(null, ab3Var) != objF) {
            cb3Var2 = cb3Var;
            ng1Var = ng1Var2;
            cb3Var2.e = cx.b(ua3Var);
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(cb3 cb3Var, r10 r10Var) {
        wa3 wa3Var;
        ng1 ng1Var;
        if (r10Var instanceof wa3) {
            wa3Var = (wa3) r10Var;
            int i = wa3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                wa3Var.e = i - Integer.MIN_VALUE;
            } else {
                wa3Var = new wa3(cb3Var, r10Var);
            }
        }
        Object obj = wa3Var.c;
        Object objF = xz0.f();
        int i2 = wa3Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = cb3Var.d;
                wa3Var.a = cb3Var;
                wa3Var.b = ng1Var;
                wa3Var.e = 1;
                if (ng1Var.c(null, wa3Var) != objF) {
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = wa3Var.b;
            cb3 cb3Var2 = wa3Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            cb3Var = cb3Var2;
            o50 o50VarB = cb3Var.e;
            if (o50VarB == null) {
                o50VarB = zn.b(cb3Var.a, (a20) null, (s20) null, new xa3(cb3Var, null), 3, (Object) null);
                cb3Var.e = o50VarB;
            }
            ng1Var.b(null);
            wa3Var.a = null;
            wa3Var.b = null;
            wa3Var.e = 2;
            Object objG = o50VarB.G(wa3Var);
            return objG == objF ? objF : objG;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }
}
