package ads_mobile_sdk;

import defpackage.d94;
import defpackage.in3;
import defpackage.ng1;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class dq0 {
    public final zd3 a;
    public final d94 b;
    public final ex0 c;
    public final in3 d;
    public final ng1 e;

    public dq0(zd3 zd3Var, d94 d94Var, ex0 ex0Var, in3 in3Var) {
        zd3Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        in3Var.getClass();
        this.a = zd3Var;
        this.b = d94Var;
        this.c = ex0Var;
        this.d = in3Var;
        this.e = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x00b4 A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:21:0x0051, B:38:0x00b0, B:40:0x00b4, B:44:0x00c4, B:47:0x00fd), top: B:60:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00fd A[Catch: all -> 0x010a, TRY_LEAVE, TryCatch #0 {all -> 0x010a, blocks: (B:21:0x0051, B:38:0x00b0, B:40:0x00b4, B:44:0x00c4, B:47:0x00fd), top: B:60:0x0051 }] */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0015  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(dq0 dq0Var, String str, long j, r10 r10Var) {
        cq0 cq0Var;
        long j2;
        ng1 ng1Var;
        String str2;
        Throwable th;
        ng1 ng1Var2;
        dq0 dq0Var2;
        ng1 ng1Var3;
        String str3;
        long j3;
        xp0 xp0Var;
        Object objA;
        xp0 xp0Var2;
        if (r10Var instanceof cq0) {
            cq0Var = (cq0) r10Var;
            int i = cq0Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                cq0Var.g = i - Integer.MIN_VALUE;
            } else {
                cq0Var = new cq0(dq0Var, r10Var);
            }
        }
        Object obj = cq0Var.e;
        Object objF = xz0.f();
        int i2 = cq0Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1 ng1Var4 = dq0Var.e;
                cq0Var.a = dq0Var;
                cq0Var.b = str;
                cq0Var.c = ng1Var4;
                j2 = j;
                cq0Var.d = j2;
                cq0Var.g = 1;
                if (ng1Var4.c(null, cq0Var) != objF) {
                    ng1Var = ng1Var4;
                    str2 = str;
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    xp0Var2 = (xp0) cq0Var.b;
                    ng1Var2 = (ng1) cq0Var.a;
                    try {
                        n32.b(obj);
                        xp0Var = xp0Var2;
                        ng1Var = ng1Var2;
                        ng1Var.b(null);
                        return xp0Var;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        ng1Var2.b(null);
                        throw th;
                    }
                }
                j3 = cq0Var.d;
                ng1Var3 = cq0Var.c;
                str3 = (String) cq0Var.b;
                dq0Var2 = (dq0) cq0Var.a;
                try {
                    n32.b(obj);
                    xp0Var = (xp0) obj;
                    if (xp0Var != null) {
                        String strW = xp0Var.w();
                        strW.getClass();
                        if (strW.length() != 0) {
                            ng1Var = ng1Var3;
                            ng1Var.b(null);
                            return xp0Var;
                        }
                    }
                    kq kqVarY = xp0.y();
                    kqVarY.getClass();
                    kqVarY.getClass();
                    str3.getClass();
                    kqVarY.i(str3);
                    kqVarY.h(j3);
                    vz0 vz0VarB = kqVarY.b();
                    vz0VarB.getClass();
                    xp0 xp0Var3 = (xp0) vz0VarB;
                    zd3 zd3Var = dq0Var2.a;
                    cq0Var.a = ng1Var3;
                    cq0Var.b = xp0Var3;
                    cq0Var.c = null;
                    cq0Var.g = 3;
                    zd3Var.getClass();
                    objA = zd3.a(zd3Var, new ud3(xp0Var3), cq0Var);
                    if (objA == xz0.f()) {
                        objA = j03.a;
                    }
                    if (objA != objF) {
                        ng1Var2 = ng1Var3;
                        xp0Var2 = xp0Var3;
                        xp0Var = xp0Var2;
                        ng1Var = ng1Var2;
                        ng1Var.b(null);
                        return xp0Var;
                    }
                    return objF;
                } catch (Throwable th3) {
                    th = th3;
                    ng1Var2 = ng1Var3;
                    th = th;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            j2 = cq0Var.d;
            ng1 ng1Var5 = cq0Var.c;
            String str4 = (String) cq0Var.b;
            dq0 dq0Var3 = (dq0) cq0Var.a;
            n32.b(obj);
            str2 = str4;
            ng1Var = ng1Var5;
            dq0Var = dq0Var3;
            if (str2.length() != 0 && j2 > 0) {
                zd3 zd3Var2 = dq0Var.a;
                cq0Var.a = dq0Var;
                cq0Var.b = str2;
                cq0Var.c = ng1Var;
                cq0Var.d = j2;
                cq0Var.g = 2;
                zd3Var2.getClass();
                Object objA2 = zd3.a(zd3Var2, (r10) cq0Var);
                if (objA2 != objF) {
                    long j4 = j2;
                    dq0Var2 = dq0Var;
                    ng1Var3 = ng1Var;
                    str3 = str2;
                    obj = objA2;
                    j3 = j4;
                    xp0Var = (xp0) obj;
                    if (xp0Var != null) {
                    }
                    kq kqVarY2 = xp0.y();
                    kqVarY2.getClass();
                    kqVarY2.getClass();
                    str3.getClass();
                    kqVarY2.i(str3);
                    kqVarY2.h(j3);
                    vz0 vz0VarB2 = kqVarY2.b();
                    vz0VarB2.getClass();
                    xp0 xp0Var32 = (xp0) vz0VarB2;
                    zd3 zd3Var3 = dq0Var2.a;
                    cq0Var.a = ng1Var3;
                    cq0Var.b = xp0Var32;
                    cq0Var.c = null;
                    cq0Var.g = 3;
                    zd3Var3.getClass();
                    objA = zd3.a(zd3Var3, new ud3(xp0Var32), cq0Var);
                    if (objA == xz0.f()) {
                    }
                    if (objA != objF) {
                    }
                }
                return objF;
            }
            xp0Var = null;
            ng1Var.b(null);
            return xp0Var;
        } catch (Throwable th4) {
            th = th4;
            ng1Var2 = ng1Var;
            ng1Var2.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a0, code lost:
    
        if (r2.a(r4, (r10) r0) != r1) goto L38;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0080 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:38:0x00a3, B:21:0x0044, B:31:0x007c, B:33:0x0080, B:35:0x008d), top: B:45:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r8v15 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v8, types: [ng1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(dq0 dq0Var, r10 r10Var) throws Throwable {
        aq0 aq0Var;
        ng1 ng1Var;
        dq0 dq0Var2;
        dq0 dq0Var3;
        ng1 ng1Var2;
        xp0 xp0Var;
        if (r10Var instanceof aq0) {
            aq0Var = (aq0) r10Var;
            int i = aq0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aq0Var.e = i - Integer.MIN_VALUE;
            } else {
                aq0Var = new aq0(dq0Var, r10Var);
            }
        }
        Object obj = aq0Var.c;
        Object objF = xz0.f();
        int i2 = aq0Var.e;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = dq0Var.e;
                aq0Var.a = dq0Var;
                aq0Var.b = ng1Var;
                aq0Var.e = 1;
                dq0Var2 = dq0Var;
                if (ng1Var.c(null, aq0Var) != objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                ng1 ng1Var3 = aq0Var.b;
                dq0 dq0Var4 = (dq0) aq0Var.a;
                n32.b(obj);
                ng1Var = ng1Var3;
                dq0Var2 = dq0Var4;
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1 ng1Var4 = (ng1) aq0Var.a;
                    n32.b(obj);
                    dq0Var = ng1Var4;
                    j03 j03Var = j03.a;
                    dq0Var.b(null);
                    return j03Var;
                }
                ng1 ng1Var5 = aq0Var.b;
                dq0Var3 = (dq0) aq0Var.a;
                n32.b(obj);
                ng1Var2 = ng1Var5;
                xp0Var = (xp0) obj;
                if (xp0Var != null) {
                    String strW = xp0Var.w();
                    strW.getClass();
                    dq0Var = ng1Var2;
                    if (strW.length() == 0) {
                    }
                    j03 j03Var2 = j03.a;
                    dq0Var.b(null);
                    return j03Var2;
                }
                dq0Var3.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                aq0Var.a = ng1Var2;
                aq0Var.b = null;
                aq0Var.e = 3;
                dq0Var = ng1Var2;
            }
            zd3 zd3Var = dq0Var2.a;
            aq0Var.a = dq0Var2;
            aq0Var.b = ng1Var;
            aq0Var.e = 2;
            zd3Var.getClass();
            Object objA = zd3.a(zd3Var, (r10) aq0Var);
            if (objA != objF) {
                dq0Var3 = dq0Var2;
                ng1Var2 = ng1Var;
                obj = objA;
                xp0Var = (xp0) obj;
                if (xp0Var != null) {
                }
                dq0Var3.b.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                aq0Var.a = ng1Var2;
                aq0Var.b = null;
                aq0Var.e = 3;
                dq0Var = ng1Var2;
            }
            return objF;
        } catch (Throwable th2) {
            ng1 ng1Var6 = ng1Var;
            th = th2;
            dq0Var = ng1Var6;
            dq0Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:39:0x00cf, code lost:
    
        if (r15 == r1) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0089 A[Catch: all -> 0x0035, TryCatch #0 {all -> 0x0035, blocks: (B:14:0x0030, B:41:0x00d2, B:21:0x0044, B:31:0x007c, B:33:0x0089, B:35:0x0096, B:38:0x00c5), top: B:50:0x0024 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r14v16 */
    /* JADX WARN: Type inference failed for: r14v17 */
    /* JADX WARN: Type inference failed for: r14v9 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object c(dq0 dq0Var, r10 r10Var) {
        bq0 bq0Var;
        ng1 ng1Var;
        dq0 dq0Var2;
        dq0 dq0Var3;
        ng1 ng1Var2;
        xp0 xp0Var;
        ng1 ng1Var3;
        if (r10Var instanceof bq0) {
            bq0Var = (bq0) r10Var;
            int i = bq0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bq0Var.e = i - Integer.MIN_VALUE;
            } else {
                bq0Var = new bq0(dq0Var, r10Var);
            }
        }
        Object objA = bq0Var.c;
        Object objF = xz0.f();
        int i2 = bq0Var.e;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                n32.b(objA);
                ng1Var = dq0Var.e;
                bq0Var.a = dq0Var;
                bq0Var.b = ng1Var;
                bq0Var.e = 1;
                dq0Var2 = dq0Var;
                if (ng1Var.c(null, bq0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1 ng1Var4 = (ng1) bq0Var.a;
                    n32.b(objA);
                    dq0Var = ng1Var4;
                    xp0Var = (xp0) objA;
                    ng1Var3 = dq0Var;
                    ng1Var3.b(null);
                    return xp0Var;
                }
                ng1 ng1Var5 = bq0Var.b;
                dq0Var3 = (dq0) bq0Var.a;
                n32.b(objA);
                ng1Var2 = ng1Var5;
                xp0Var = (xp0) objA;
                dq0Var3.b.getClass();
                long jCurrentTimeMillis = System.currentTimeMillis();
                if (xp0Var == null) {
                    String strW = xp0Var.w();
                    strW.getClass();
                    if (strW.length() > 0) {
                        long jX = xp0Var.x();
                        ex0 ex0Var = dq0Var3.c;
                        ex0Var.getClass();
                        a aVar = s80.b;
                        if (jCurrentTimeMillis <= jX + s80.y(((s80) ex0Var.a("gads:eoid:default_ttl", s80.k(u80.s(180, defpackage.w80.h)), yr.l)).W())) {
                            ng1Var3 = ng1Var2;
                        } else {
                            bq0Var.a = ng1Var2;
                            bq0Var.b = null;
                            bq0Var.e = 3;
                            objA = dq0Var3.a(jCurrentTimeMillis, (r10) bq0Var);
                            dq0Var = ng1Var2;
                        }
                    } else {
                        xp0Var = null;
                        ng1Var3 = ng1Var2;
                    }
                }
                ng1Var3.b(null);
                return xp0Var;
            }
            ng1 ng1Var6 = bq0Var.b;
            dq0 dq0Var4 = (dq0) bq0Var.a;
            n32.b(objA);
            ng1Var = ng1Var6;
            dq0Var2 = dq0Var4;
            zd3 zd3Var = dq0Var2.a;
            bq0Var.a = dq0Var2;
            bq0Var.b = ng1Var;
            bq0Var.e = 2;
            zd3Var.getClass();
            Object objA2 = zd3.a(zd3Var, (r10) bq0Var);
            if (objA2 != objF) {
                dq0Var3 = dq0Var2;
                ng1Var2 = ng1Var;
                objA = objA2;
                xp0Var = (xp0) objA;
                dq0Var3.b.getClass();
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                if (xp0Var == null) {
                }
                ng1Var3.b(null);
                return xp0Var;
            }
            return objF;
        } catch (Throwable th2) {
            ng1 ng1Var7 = ng1Var;
            th = th2;
            dq0Var = ng1Var7;
            dq0Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(long j, r10 r10Var) {
        zp0 zp0Var;
        if (r10Var instanceof zp0) {
            zp0Var = (zp0) r10Var;
            int i = zp0Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                zp0Var.d = i - Integer.MIN_VALUE;
            } else {
                zp0Var = new zp0(this, r10Var);
            }
        }
        Object obj = zp0Var.b;
        Object objF = xz0.f();
        int i2 = zp0Var.d;
        if (i2 != 0) {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            xp0 xp0Var = zp0Var.a;
            n32.b(obj);
            return xp0Var;
        }
        n32.b(obj);
        kq kqVarY = xp0.y();
        kqVarY.getClass();
        kqVarY.getClass();
        this.d.getClass();
        String string = UUID.randomUUID().toString();
        string.getClass();
        string.getClass();
        kqVarY.i(string);
        kqVarY.h(j);
        vz0 vz0VarB = kqVarY.b();
        vz0VarB.getClass();
        xp0 xp0Var2 = (xp0) vz0VarB;
        zd3 zd3Var = this.a;
        zp0Var.a = xp0Var2;
        zp0Var.d = 1;
        zd3Var.getClass();
        Object objA = zd3.a(zd3Var, new ud3(xp0Var2), zp0Var);
        if (objA != xz0.f()) {
            objA = j03.a;
        }
        return objA == objF ? objF : xp0Var2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(dq0 dq0Var, r10 r10Var) throws Throwable {
        yp0 yp0Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof yp0) {
            yp0Var = (yp0) r10Var;
            int i = yp0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                yp0Var.e = i - Integer.MIN_VALUE;
            } else {
                yp0Var = new yp0(dq0Var, r10Var);
            }
        }
        Object obj = yp0Var.c;
        Object objF = xz0.f();
        int i2 = yp0Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = dq0Var.e;
                yp0Var.a = dq0Var;
                yp0Var.b = ng1Var;
                yp0Var.e = 1;
                if (ng1Var.c(null, yp0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) yp0Var.a;
                try {
                    n32.b(obj);
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return j03Var;
                } catch (Throwable th2) {
                    th = th2;
                    ng1Var2.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = yp0Var.b;
            dq0 dq0Var2 = (dq0) yp0Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            dq0Var = dq0Var2;
            zd3 zd3Var = dq0Var.a;
            yp0Var.a = ng1Var;
            yp0Var.b = null;
            yp0Var.e = 2;
            zd3Var.getClass();
            Object objA = zd3.a(zd3Var, pd3.a, yp0Var);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
            if (objA != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
        } catch (Throwable th3) {
            ng1 ng1Var4 = ng1Var;
            th = th3;
            ng1Var2 = ng1Var4;
            ng1Var2.b(null);
            throw th;
        }
    }
}
