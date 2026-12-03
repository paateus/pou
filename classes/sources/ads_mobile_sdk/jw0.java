package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.aw3;
import defpackage.d94;
import defpackage.ng1;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jw0 {
    public final aw3 a;
    public final ng1 b;
    public vv0 c;

    public jw0(aw3 aw3Var, d94 d94Var) {
        aw3Var.getClass();
        d94Var.getClass();
        this.a = aw3Var;
        this.b = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(jw0 jw0Var, String str, String str2, r10 r10Var) {
        fw0 fw0Var;
        vv0 vv0Var;
        jw0 jw0Var2;
        ng1 ng1Var;
        if (r10Var instanceof fw0) {
            fw0Var = (fw0) r10Var;
            int i = fw0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                fw0Var.f = i - Integer.MIN_VALUE;
            } else {
                fw0Var = new fw0(jw0Var, r10Var);
            }
        }
        Object objA = fw0Var.d;
        Object objF = xz0.f();
        int i2 = fw0Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) jw0Var.a.get();
            gw0 gw0Var = new gw0(str2, str, null);
            fw0Var.a = jw0Var;
            fw0Var.f = 1;
            objA = n40Var.a(gw0Var, fw0Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = fw0Var.c;
            vv0Var = fw0Var.b;
            jw0Var2 = fw0Var.a;
            n32.b(objA);
            try {
                jw0Var2.c = vv0Var;
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        jw0Var = fw0Var.a;
        n32.b(objA);
        vv0Var = (vv0) objA;
        ng1 ng1Var2 = jw0Var.b;
        fw0Var.a = jw0Var;
        fw0Var.b = vv0Var;
        fw0Var.c = ng1Var2;
        fw0Var.f = 2;
        if (ng1Var2.c(null, fw0Var) != objF) {
            jw0Var2 = jw0Var;
            ng1Var = ng1Var2;
            jw0Var2.c = vv0Var;
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a4 A[Catch: all -> 0x00a7, TRY_LEAVE, TryCatch #1 {all -> 0x00a7, blocks: (B:35:0x00a0, B:37:0x00a4), top: B:51:0x00a0 }] */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00a9  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object b(jw0 jw0Var, r10 r10Var) {
        zv0 zv0Var;
        ng1 ng1Var;
        vv0 vv0VarX;
        ng1 ng1Var2;
        jw0 jw0Var2;
        vv0 vv0Var;
        ng1 ng1Var3;
        vv0 vv0Var2;
        if (r10Var instanceof zv0) {
            zv0Var = (zv0) r10Var;
            int i = zv0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                zv0Var.f = i - Integer.MIN_VALUE;
            } else {
                zv0Var = new zv0(jw0Var, r10Var);
            }
        }
        Object objT = zv0Var.d;
        Object objF = xz0.f();
        int i2 = zv0Var.f;
        try {
            if (i2 == 0) {
                n32.b(objT);
                ng1Var = jw0Var.b;
                zv0Var.a = jw0Var;
                zv0Var.b = ng1Var;
                zv0Var.f = 1;
                if (ng1Var.c(null, zv0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var3 = zv0Var.c;
                    vv0Var = (vv0) zv0Var.b;
                    jw0Var2 = zv0Var.a;
                    n32.b(objT);
                    try {
                        vv0Var2 = jw0Var2.c;
                        if (vv0Var2 != null) {
                            jw0Var2.c = vv0Var;
                        } else {
                            vv0Var = vv0Var2;
                        }
                        ng1Var.b(null);
                        vv0Var.getClass();
                        return vv0Var;
                    } finally {
                    }
                }
                jw0Var = zv0Var.a;
                n32.b(objT);
                vv0VarX = (vv0) objT;
                if (vv0VarX == null) {
                    vv0VarX = vv0.x();
                }
                ng1Var2 = jw0Var.b;
                zv0Var.a = jw0Var;
                zv0Var.b = vv0VarX;
                zv0Var.c = ng1Var2;
                zv0Var.f = 3;
                if (ng1Var2.c(null, zv0Var) != objF) {
                    jw0Var2 = jw0Var;
                    vv0Var = vv0VarX;
                    ng1Var3 = ng1Var2;
                    vv0Var2 = jw0Var2.c;
                    if (vv0Var2 != null) {
                    }
                    ng1Var.b(null);
                    vv0Var.getClass();
                    return vv0Var;
                }
                return objF;
            }
            ng1 ng1Var4 = (ng1) zv0Var.b;
            jw0 jw0Var3 = zv0Var.a;
            n32.b(objT);
            ng1Var = ng1Var4;
            jw0Var = jw0Var3;
            vv0 vv0Var3 = jw0Var.c;
            if (vv0Var3 != null) {
                return vv0Var3;
            }
            mh0 data = ((defpackage.n40) jw0Var.a.get()).getData();
            zv0Var.a = jw0Var;
            zv0Var.b = null;
            zv0Var.f = 2;
            objT = rh0.t(data, zv0Var);
            if (objT != objF) {
                vv0VarX = (vv0) objT;
                if (vv0VarX == null) {
                }
                ng1Var2 = jw0Var.b;
                zv0Var.a = jw0Var;
                zv0Var.b = vv0VarX;
                zv0Var.c = ng1Var2;
                zv0Var.f = 3;
                if (ng1Var2.c(null, zv0Var) != objF) {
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
    public static /* synthetic */ Object c(jw0 jw0Var, r10 r10Var) {
        aw0 aw0Var;
        ng1 ng1Var;
        if (r10Var instanceof aw0) {
            aw0Var = (aw0) r10Var;
            int i = aw0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                aw0Var.e = i - Integer.MIN_VALUE;
            } else {
                aw0Var = new aw0(jw0Var, r10Var);
            }
        }
        Object obj = aw0Var.c;
        Object objF = xz0.f();
        int i2 = aw0Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = jw0Var.b;
            aw0Var.a = jw0Var;
            aw0Var.b = ng1Var;
            aw0Var.e = 1;
            if (ng1Var.c(null, aw0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = aw0Var.b;
            jw0 jw0Var2 = aw0Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            jw0Var = jw0Var2;
        }
        try {
            vv0 vv0Var = jw0Var.c;
            mapB = vv0Var != null ? vv0Var.B() : null;
            return mapB == null ? dc1.i() : mapB;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(jw0 jw0Var, r10 r10Var) {
        yv0 yv0Var;
        if (r10Var instanceof yv0) {
            yv0Var = (yv0) r10Var;
            int i = yv0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                yv0Var.c = i - Integer.MIN_VALUE;
            } else {
                yv0Var = new yv0(jw0Var, r10Var);
            }
        }
        Object objA = yv0Var.a;
        Object objF = xz0.f();
        int i2 = yv0Var.c;
        if (i2 == 0) {
            n32.b(objA);
            yv0Var.c = 1;
            objA = jw0Var.a(yv0Var);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA);
        }
        k30 k30Var = (k30) objA;
        if (!k30Var.C()) {
            return null;
        }
        yh yhVarZ = qb0.z();
        yhVarZ.getClass();
        yhVarZ.getClass();
        hj2 hj2VarA = k30Var.A();
        hj2VarA.getClass();
        hj2VarA.getClass();
        yhVarZ.h(hj2VarA);
        yp2 yp2VarB = k30Var.B();
        yp2VarB.getClass();
        yp2VarB.getClass();
        yhVarZ.i(yp2VarB);
        Map mapL = yhVarZ.l();
        mapL.getClass();
        new no0(mapL);
        Map mapV = k30Var.v();
        mapV.getClass();
        mapV.getClass();
        yhVarZ.j(mapV);
        vz0 vz0VarB = yhVarZ.b();
        vz0VarB.getClass();
        return (qb0) vz0VarB;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        xv0 xv0Var;
        if (r10Var instanceof xv0) {
            xv0Var = (xv0) r10Var;
            int i = xv0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                xv0Var.c = i - Integer.MIN_VALUE;
            } else {
                xv0Var = new xv0(this, r10Var);
            }
        }
        Object objB = xv0Var.a;
        Object objF = xz0.f();
        int i2 = xv0Var.c;
        if (i2 == 0) {
            n32.b(objB);
            xv0Var.c = 1;
            objB = b(this, xv0Var);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objB);
        }
        k30 k30VarW = ((vv0) objB).w();
        k30VarW.getClass();
        return k30VarW;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(jw0 jw0Var, k30 k30Var, JsonObject jsonObject, boolean z, r10 r10Var) {
        hw0 hw0Var;
        vv0 vv0Var;
        jw0 jw0Var2;
        ng1 ng1Var;
        if (r10Var instanceof hw0) {
            hw0Var = (hw0) r10Var;
            int i = hw0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                hw0Var.f = i - Integer.MIN_VALUE;
            } else {
                hw0Var = new hw0(jw0Var, r10Var);
            }
        }
        Object objA = hw0Var.d;
        Object objF = xz0.f();
        int i2 = hw0Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) jw0Var.a.get();
            iw0 iw0Var = new iw0(k30Var, jsonObject, null, z);
            hw0Var.a = jw0Var;
            hw0Var.f = 1;
            objA = n40Var.a(iw0Var, hw0Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = hw0Var.c;
            vv0Var = hw0Var.b;
            jw0Var2 = hw0Var.a;
            n32.b(objA);
            try {
                jw0Var2.c = vv0Var;
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        jw0Var = hw0Var.a;
        n32.b(objA);
        vv0Var = (vv0) objA;
        ng1 ng1Var2 = jw0Var.b;
        hw0Var.a = jw0Var;
        hw0Var.b = vv0Var;
        hw0Var.c = ng1Var2;
        hw0Var.f = 2;
        if (ng1Var2.c(null, hw0Var) != objF) {
            jw0Var2 = jw0Var;
            ng1Var = ng1Var2;
            jw0Var2.c = vv0Var;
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
    public final Object b(r10 r10Var) {
        cw0 cw0Var;
        jw0 jw0Var;
        vv0 vv0Var;
        ng1 ng1Var;
        if (r10Var instanceof cw0) {
            cw0Var = (cw0) r10Var;
            int i = cw0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                cw0Var.f = i - Integer.MIN_VALUE;
            } else {
                cw0Var = new cw0(this, r10Var);
            }
        }
        Object objA = cw0Var.d;
        Object objF = xz0.f();
        int i2 = cw0Var.f;
        try {
        } catch (Exception e) {
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
        }
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) this.a.get();
            defpackage.ul3 ul3Var = new defpackage.ul3(null);
            cw0Var.a = this;
            cw0Var.f = 1;
            objA = n40Var.a(ul3Var, cw0Var);
            if (objA == objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = cw0Var.c;
            vv0Var = cw0Var.b;
            jw0Var = cw0Var.a;
            n32.b(objA);
            try {
                jw0Var.c = vv0Var;
                j03 j03Var = j03.a;
                ng1Var.b(null);
                return j03.a;
            } catch (Throwable th) {
                ng1Var.b(null);
                throw th;
            }
        }
        this = cw0Var.a;
        n32.b(objA);
        vv0 vv0Var2 = (vv0) objA;
        ng1 ng1Var2 = this.b;
        cw0Var.a = this;
        cw0Var.b = vv0Var2;
        cw0Var.c = ng1Var2;
        cw0Var.f = 2;
        if (ng1Var2.c(null, cw0Var) != objF) {
            jw0Var = this;
            vv0Var = vv0Var2;
            ng1Var = ng1Var2;
            jw0Var.c = vv0Var;
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return j03.a;
        }
        return objF;
    }
}
