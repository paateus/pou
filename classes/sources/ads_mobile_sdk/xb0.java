package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.ng1;
import defpackage.s94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xb0 {
    public final aw3 a;
    public final ng1 b;
    public qb0 c;

    public xb0(aw3 aw3Var) {
        aw3Var.getClass();
        this.a = aw3Var;
        this.b = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(xb0 xb0Var, r10 r10Var) {
        sb0 sb0Var;
        ng1 ng1Var;
        qb0 qb0VarW;
        ng1 ng1Var2;
        xb0 xb0Var2;
        qb0 qb0Var;
        ng1 ng1Var3;
        if (r10Var instanceof sb0) {
            sb0Var = (sb0) r10Var;
            int i = sb0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                sb0Var.f = i - Integer.MIN_VALUE;
            } else {
                sb0Var = new sb0(xb0Var, r10Var);
            }
        }
        Object objT = sb0Var.d;
        Object objF = xz0.f();
        int i2 = sb0Var.f;
        try {
            if (i2 == 0) {
                n32.b(objT);
                ng1Var = xb0Var.b;
                sb0Var.a = xb0Var;
                sb0Var.b = ng1Var;
                sb0Var.f = 1;
                if (ng1Var.c(null, sb0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var3 = sb0Var.c;
                    qb0Var = (qb0) sb0Var.b;
                    xb0Var2 = sb0Var.a;
                    n32.b(objT);
                    try {
                        xb0Var2.c = qb0Var;
                        j03 j03Var = j03.a;
                        ng1Var.b(null);
                        qb0Var.getClass();
                        return qb0Var;
                    } finally {
                    }
                }
                xb0Var = sb0Var.a;
                n32.b(objT);
                qb0VarW = (qb0) objT;
                if (qb0VarW == null) {
                    qb0VarW = qb0.w();
                }
                ng1Var2 = xb0Var.b;
                sb0Var.a = xb0Var;
                sb0Var.b = qb0VarW;
                sb0Var.c = ng1Var2;
                sb0Var.f = 3;
                if (ng1Var2.c(null, sb0Var) != objF) {
                    xb0Var2 = xb0Var;
                    qb0Var = qb0VarW;
                    ng1Var3 = ng1Var2;
                    xb0Var2.c = qb0Var;
                    j03 j03Var2 = j03.a;
                    ng1Var.b(null);
                    qb0Var.getClass();
                    return qb0Var;
                }
                return objF;
            }
            ng1 ng1Var4 = (ng1) sb0Var.b;
            xb0 xb0Var3 = sb0Var.a;
            n32.b(objT);
            ng1Var = ng1Var4;
            xb0Var = xb0Var3;
            qb0 qb0Var2 = xb0Var.c;
            if (qb0Var2 != null) {
                return qb0Var2;
            }
            mh0 data = ((defpackage.n40) xb0Var.a.get()).getData();
            sb0Var.a = xb0Var;
            sb0Var.b = null;
            sb0Var.f = 2;
            objT = rh0.t(data, sb0Var);
            if (objT != objF) {
                qb0VarW = (qb0) objT;
                if (qb0VarW == null) {
                }
                ng1Var2 = xb0Var.b;
                sb0Var.a = xb0Var;
                sb0Var.b = qb0VarW;
                sb0Var.c = ng1Var2;
                sb0Var.f = 3;
                if (ng1Var2.c(null, sb0Var) != objF) {
                }
            }
            return objF;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        tb0 tb0Var;
        xb0 xb0Var;
        qb0 qb0Var;
        ng1 ng1Var;
        if (r10Var instanceof tb0) {
            tb0Var = (tb0) r10Var;
            int i = tb0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                tb0Var.f = i - Integer.MIN_VALUE;
            } else {
                tb0Var = new tb0(this, r10Var);
            }
        }
        Object objA = tb0Var.d;
        Object objF = xz0.f();
        int i2 = tb0Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) this.a.get();
            s94 s94Var = new s94(null);
            tb0Var.a = this;
            tb0Var.f = 1;
            objA = n40Var.a(s94Var, tb0Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = tb0Var.c;
            qb0Var = tb0Var.b;
            xb0Var = tb0Var.a;
            n32.b(objA);
            try {
                xb0Var.c = qb0Var;
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        this = tb0Var.a;
        n32.b(objA);
        qb0 qb0Var2 = (qb0) objA;
        ng1 ng1Var2 = this.b;
        tb0Var.a = this;
        tb0Var.b = qb0Var2;
        tb0Var.c = ng1Var2;
        tb0Var.f = 2;
        if (ng1Var2.c(null, tb0Var) != objF) {
            xb0Var = this;
            qb0Var = qb0Var2;
            ng1Var = ng1Var2;
            xb0Var.c = qb0Var;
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
    public static Object a(xb0 xb0Var, qb0 qb0Var, r10 r10Var) {
        vb0 vb0Var;
        qb0 qb0Var2;
        xb0 xb0Var2;
        ng1 ng1Var;
        if (r10Var instanceof vb0) {
            vb0Var = (vb0) r10Var;
            int i = vb0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                vb0Var.f = i - Integer.MIN_VALUE;
            } else {
                vb0Var = new vb0(xb0Var, r10Var);
            }
        }
        Object objA = vb0Var.d;
        Object objF = xz0.f();
        int i2 = vb0Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) xb0Var.a.get();
            wb0 wb0Var = new wb0(qb0Var, null);
            vb0Var.a = xb0Var;
            vb0Var.f = 1;
            objA = n40Var.a(wb0Var, vb0Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = vb0Var.c;
            qb0Var2 = vb0Var.b;
            xb0Var2 = vb0Var.a;
            n32.b(objA);
            try {
                xb0Var2.c = qb0Var2;
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        xb0Var = vb0Var.a;
        n32.b(objA);
        qb0Var2 = (qb0) objA;
        ng1 ng1Var2 = xb0Var.b;
        vb0Var.a = xb0Var;
        vb0Var.b = qb0Var2;
        vb0Var.c = ng1Var2;
        vb0Var.f = 2;
        if (ng1Var2.c(null, vb0Var) != objF) {
            xb0Var2 = xb0Var;
            ng1Var = ng1Var2;
            xb0Var2.c = qb0Var2;
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03.a;
        }
        return objF;
    }
}
