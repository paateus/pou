package ads_mobile_sdk;

import com.google.common.base.Splitter;
import defpackage.aw3;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zd3 {
    public final aw3 a;
    public final ng1 b;
    public od3 c;

    public zd3(aw3 aw3Var) {
        aw3Var.getClass();
        this.a = aw3Var;
        this.b = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(zd3 zd3Var, nm0 nm0Var, r10 r10Var) {
        xd3 xd3Var;
        od3 od3Var;
        zd3 zd3Var2;
        ng1 ng1Var;
        if (r10Var instanceof xd3) {
            xd3Var = (xd3) r10Var;
            int i = xd3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                xd3Var.f = i - Integer.MIN_VALUE;
            } else {
                xd3Var = new xd3(zd3Var, r10Var);
            }
        }
        Object objA = xd3Var.d;
        Object objF = xz0.f();
        int i2 = xd3Var.f;
        try {
        } catch (Throwable th) {
            Splitter splitter = f01.a;
            f01.c("Failed to update shared settings: " + th, null);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) zd3Var.a.get();
            yd3 yd3Var = new yd3(nm0Var, null);
            xd3Var.a = zd3Var;
            xd3Var.f = 1;
            objA = n40Var.a(yd3Var, xd3Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = xd3Var.c;
            od3Var = xd3Var.b;
            zd3Var2 = xd3Var.a;
            n32.b(objA);
            try {
                zd3Var2.c = od3Var;
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th2) {
                ng1Var.b(null);
                throw th2;
            }
        }
        zd3Var = xd3Var.a;
        n32.b(objA);
        od3Var = (od3) objA;
        ng1 ng1Var2 = zd3Var.b;
        xd3Var.a = zd3Var;
        xd3Var.b = od3Var;
        xd3Var.c = ng1Var2;
        xd3Var.f = 2;
        if (ng1Var2.c(null, xd3Var) != objF) {
            zd3Var2 = zd3Var;
            ng1Var = ng1Var2;
            zd3Var2.c = od3Var;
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
    public static Object b(zd3 zd3Var, r10 r10Var) {
        rd3 rd3Var;
        if (r10Var instanceof rd3) {
            rd3Var = (rd3) r10Var;
            int i = rd3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                rd3Var.c = i - Integer.MIN_VALUE;
            } else {
                rd3Var = new rd3(zd3Var, r10Var);
            }
        }
        Object objC = rd3Var.a;
        Object objF = xz0.f();
        int i2 = rd3Var.c;
        if (i2 == 0) {
            n32.b(objC);
            rd3Var.c = 1;
            zd3Var.getClass();
            objC = c(zd3Var, rd3Var);
            if (objC == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objC);
        }
        return fn.a(((od3) objC).y());
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(zd3 zd3Var, r10 r10Var) {
        sd3 sd3Var;
        ng1 ng1Var;
        od3 od3VarV;
        ng1 ng1Var2;
        zd3 zd3Var2;
        od3 od3Var;
        ng1 ng1Var3;
        if (r10Var instanceof sd3) {
            sd3Var = (sd3) r10Var;
            int i = sd3Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                sd3Var.f = i - Integer.MIN_VALUE;
            } else {
                sd3Var = new sd3(zd3Var, r10Var);
            }
        }
        Object objT = sd3Var.d;
        Object objF = xz0.f();
        int i2 = sd3Var.f;
        try {
            if (i2 == 0) {
                n32.b(objT);
                ng1Var = zd3Var.b;
                sd3Var.a = zd3Var;
                sd3Var.b = ng1Var;
                sd3Var.f = 1;
                if (ng1Var.c(null, sd3Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var3 = sd3Var.c;
                    od3Var = (od3) sd3Var.b;
                    zd3Var2 = sd3Var.a;
                    n32.b(objT);
                    try {
                        zd3Var2.c = od3Var;
                        j03 j03Var = j03.a;
                        ng1Var.b(null);
                        od3Var.getClass();
                        return od3Var;
                    } finally {
                    }
                }
                zd3Var = sd3Var.a;
                n32.b(objT);
                od3VarV = (od3) objT;
                if (od3VarV == null) {
                    od3VarV = od3.v();
                }
                ng1Var2 = zd3Var.b;
                sd3Var.a = zd3Var;
                sd3Var.b = od3VarV;
                sd3Var.c = ng1Var2;
                sd3Var.f = 3;
                if (ng1Var2.c(null, sd3Var) != objF) {
                    zd3Var2 = zd3Var;
                    od3Var = od3VarV;
                    ng1Var3 = ng1Var2;
                    zd3Var2.c = od3Var;
                    j03 j03Var2 = j03.a;
                    ng1Var.b(null);
                    od3Var.getClass();
                    return od3Var;
                }
                return objF;
            }
            ng1 ng1Var4 = (ng1) sd3Var.b;
            zd3 zd3Var3 = sd3Var.a;
            n32.b(objT);
            ng1Var = ng1Var4;
            zd3Var = zd3Var3;
            od3 od3Var2 = zd3Var.c;
            if (od3Var2 != null) {
                return od3Var2;
            }
            mh0 data = ((defpackage.n40) zd3Var.a.get()).getData();
            sd3Var.a = zd3Var;
            sd3Var.b = null;
            sd3Var.f = 2;
            objT = rh0.t(data, sd3Var);
            if (objT != objF) {
                od3VarV = (od3) objT;
                if (od3VarV == null) {
                }
                ng1Var2 = zd3Var.b;
                sd3Var.a = zd3Var;
                sd3Var.b = od3VarV;
                sd3Var.c = ng1Var2;
                sd3Var.f = 3;
                if (ng1Var2.c(null, sd3Var) != objF) {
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
    public static Object d(zd3 zd3Var, r10 r10Var) {
        td3 td3Var;
        if (r10Var instanceof td3) {
            td3Var = (td3) r10Var;
            int i = td3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                td3Var.c = i - Integer.MIN_VALUE;
            } else {
                td3Var = new td3(zd3Var, r10Var);
            }
        }
        Object objC = td3Var.a;
        Object objF = xz0.f();
        int i2 = td3Var.c;
        if (i2 == 0) {
            n32.b(objC);
            td3Var.c = 1;
            zd3Var.getClass();
            objC = c(zd3Var, td3Var);
            if (objC == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objC);
        }
        return fn.c(((od3) objC).z());
    }

    public final Object a(int i, j jVar) {
        Object objA = a(this, new wd3(i), jVar);
        return objA == xz0.f() ? objA : j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(zd3 zd3Var, r10 r10Var) {
        qd3 qd3Var;
        if (r10Var instanceof qd3) {
            qd3Var = (qd3) r10Var;
            int i = qd3Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                qd3Var.c = i - Integer.MIN_VALUE;
            } else {
                qd3Var = new qd3(zd3Var, r10Var);
            }
        }
        Object objC = qd3Var.a;
        Object objF = xz0.f();
        int i2 = qd3Var.c;
        if (i2 == 0) {
            n32.b(objC);
            qd3Var.c = 1;
            zd3Var.getClass();
            objC = c(zd3Var, qd3Var);
            if (objC == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objC);
        }
        od3 od3Var = (od3) objC;
        if (od3Var.A()) {
            return od3Var.w();
        }
        return null;
    }
}
