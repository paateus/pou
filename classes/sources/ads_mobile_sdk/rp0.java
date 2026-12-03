package ads_mobile_sdk;

import com.google.gson.JsonObject;
import defpackage.bn3;
import defpackage.ja4;
import defpackage.ng1;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class rp0 implements bn3 {
    public final ng1 a = tg1.b(false, 1, (Object) null);
    public boolean b;
    public fl1 c;

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x009e A[Catch: all -> 0x00b3, PHI: r9 r11
      0x009e: PHI (r9v8 'this' ??) = (r9v18 'this' ??), (r9v19 'this' ??) binds: [B:39:0x009b, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE]
      0x009e: PHI (r11v10 java.lang.Object) = (r11v9 java.lang.Object), (r11v1 java.lang.Object) binds: [B:39:0x009b, B:21:0x004d] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #0 {all -> 0x00b3, blocks: (B:21:0x004d, B:41:0x009e, B:24:0x0057, B:38:0x0091, B:35:0x0084), top: B:52:0x0026 }] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00b2 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Type inference failed for: r9v18 */
    /* JADX WARN: Type inference failed for: r9v19 */
    /* JADX WARN: Type inference failed for: r9v8, types: [ads_mobile_sdk.fl1] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(hp0 hp0Var, r10 r10Var) throws Throwable {
        mp0 mp0Var;
        bn0 bn0Var;
        bn0 bn0Var2;
        fl1 fl1Var;
        if (r10Var instanceof mp0) {
            mp0Var = (mp0) r10Var;
            int i = mp0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                mp0Var.e = i - Integer.MIN_VALUE;
            } else {
                mp0Var = new mp0(this, r10Var);
            }
        }
        Object objB = mp0Var.c;
        Object objF = xz0.f();
        int i2 = mp0Var.e;
        try {
        } catch (Throwable th) {
            rk1 rk1Var = rk1.b;
            np0 np0Var = new np0(this, null);
            mp0Var.a = th;
            mp0Var.b = null;
            mp0Var.e = 5;
            if (zn.g(rk1Var, np0Var, mp0Var) != objF) {
                throw th;
            }
        }
        if (i2 == 0) {
            n32.b(objB);
            mp0Var.a = hp0Var;
            mp0Var.e = 1;
            objB = b(mp0Var);
            bn0Var = hp0Var;
            if (objB != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                fl1 fl1Var2 = mp0Var.b;
                bn0 bn0Var3 = (bn0) mp0Var.a;
                n32.b(objB);
                fl1Var = fl1Var2;
                bn0Var2 = bn0Var3;
                mp0Var.a = fl1Var;
                mp0Var.b = null;
                mp0Var.e = 3;
                objB = bn0Var2.invoke(fl1Var, mp0Var);
                this = fl1Var;
                if (objB == objF) {
                    ja4 ja4Var = (ja4) objB;
                    rk1 rk1Var2 = rk1.b;
                    np0 np0Var2 = new np0(this, null);
                    mp0Var.a = ja4Var;
                    mp0Var.e = 4;
                    if (zn.g(rk1Var2, np0Var2, mp0Var) != objF) {
                    }
                }
            }
            if (i2 == 3) {
                fl1 fl1Var3 = (fl1) mp0Var.a;
                n32.b(objB);
                this = fl1Var3;
                ja4 ja4Var2 = (ja4) objB;
                rk1 rk1Var22 = rk1.b;
                np0 np0Var22 = new np0(this, null);
                mp0Var.a = ja4Var2;
                mp0Var.e = 4;
                return zn.g(rk1Var22, np0Var22, mp0Var) != objF ? objF : ja4Var2;
            }
            if (i2 == 4) {
                ja4 ja4Var3 = (ja4) mp0Var.a;
                n32.b(objB);
                return ja4Var3;
            }
            if (i2 != 5) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            Throwable th2 = (Throwable) mp0Var.a;
            n32.b(objB);
            throw th2;
        }
        bn0 bn0Var4 = (bn0) mp0Var.a;
        n32.b(objB);
        bn0Var = bn0Var4;
        ja4 ja4Var4 = (ja4) objB;
        if (ja4Var4 instanceof i01) {
            return (i01) ja4Var4;
        }
        ja4Var4.getClass();
        fl1 fl1Var4 = (fl1) ((q01) ja4Var4).b;
        mp0Var.a = bn0Var;
        mp0Var.b = fl1Var4;
        mp0Var.e = 2;
        Object objD = fl1Var4.d(mp0Var);
        fl1Var = fl1Var4;
        bn0Var2 = bn0Var;
        if (objD != objF) {
            mp0Var.a = fl1Var;
            mp0Var.b = null;
            mp0Var.e = 3;
            objB = bn0Var2.invoke(fl1Var, mp0Var);
            this = fl1Var;
            if (objB == objF) {
            }
        }
    }

    public abstract Object a(String str, r10 r10Var);

    /* JADX WARN: Removed duplicated region for block: B:47:0x00b0 A[Catch: all -> 0x00d9, TryCatch #1 {all -> 0x00d9, blocks: (B:21:0x004a, B:45:0x00aa, B:47:0x00b0, B:48:0x00b6), top: B:62:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00b6 A[Catch: all -> 0x00d9, TRY_LEAVE, TryCatch #1 {all -> 0x00d9, blocks: (B:21:0x004a, B:45:0x00aa, B:47:0x00b0, B:48:0x00b6), top: B:62:0x004a }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) throws Throwable {
        jp0 jp0Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        rp0 rp0Var;
        ng1 ng1Var3;
        r31 r31Var;
        AtomicBoolean atomicBoolean;
        fl1 fl1Var;
        Object m01Var;
        Object obj;
        Throwable th;
        if (r10Var instanceof jp0) {
            jp0Var = (jp0) r10Var;
            int i = jp0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jp0Var.e = i - Integer.MIN_VALUE;
            } else {
                jp0Var = new jp0(this, r10Var);
            }
        }
        Object obj2 = jp0Var.c;
        Object objF = xz0.f();
        int i2 = jp0Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj2);
                ng1Var = this.a;
                jp0Var.a = this;
                jp0Var.b = ng1Var;
                jp0Var.e = 1;
                if (ng1Var.c(null, jp0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    fl1Var = (fl1) jp0Var.b;
                    ng1Var2 = (ng1) jp0Var.a;
                    try {
                        n32.b(obj2);
                        m01Var = new q01(fl1Var);
                        ng1Var = ng1Var2;
                        ng1Var.b(null);
                        return m01Var;
                    } catch (Throwable th2) {
                        th = th2;
                        th = th;
                        ng1Var3 = ng1Var2;
                        ng1Var3.b(null);
                        throw th;
                    }
                }
                ng1Var3 = (ng1) jp0Var.b;
                rp0Var = (rp0) jp0Var.a;
                try {
                    n32.b(obj2);
                    obj = (ja4) obj2;
                    if (!(obj instanceof i01)) {
                        Object obj3 = (i01) obj;
                        ng1Var = ng1Var3;
                        m01Var = obj3;
                        ng1Var.b(null);
                        return m01Var;
                    }
                    obj.getClass();
                    fl1 fl1Var2 = (fl1) ((q01) obj).b;
                    jp0Var.a = ng1Var3;
                    jp0Var.b = fl1Var2;
                    jp0Var.e = 3;
                    if (rp0Var.b(fl1Var2, jp0Var) != objF) {
                        ng1Var2 = ng1Var3;
                        fl1Var = fl1Var2;
                        m01Var = new q01(fl1Var);
                        ng1Var = ng1Var2;
                        ng1Var.b(null);
                        return m01Var;
                    }
                    return objF;
                } catch (Throwable th3) {
                    th = th3;
                    ng1Var3.b(null);
                    throw th;
                }
            }
            ng1 ng1Var4 = (ng1) jp0Var.b;
            rp0 rp0Var2 = (rp0) jp0Var.a;
            n32.b(obj2);
            ng1Var = ng1Var4;
            this = rp0Var2;
            fl1 fl1Var3 = this.c;
            if (this.b) {
                m01Var = new m01("EngineSingleton is stopped", kk1.a);
                ng1Var.b(null);
                return m01Var;
            }
            if (fl1Var3 != null && (r31Var = fl1Var3.a) != null && (atomicBoolean = r31Var.k) != null && !atomicBoolean.get()) {
                ng1Var2 = ng1Var;
                fl1Var = fl1Var3;
                m01Var = new q01(fl1Var);
                ng1Var = ng1Var2;
                ng1Var.b(null);
                return m01Var;
            }
            jp0Var.a = this;
            jp0Var.b = ng1Var;
            jp0Var.e = 2;
            Object objA = this.a((String) null, (r10) jp0Var);
            if (objA != objF) {
                rp0Var = this;
                ng1Var3 = ng1Var;
                obj2 = objA;
                obj = (ja4) obj2;
                if (!(obj instanceof i01)) {
                }
            }
            return objF;
        } catch (Throwable th4) {
            th = th4;
            ng1Var2 = ng1Var;
            th = th;
            ng1Var3 = ng1Var2;
            ng1Var3.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(fl1 fl1Var, r10 r10Var) throws Throwable {
        gp0 gp0Var;
        ng1 ng1Var;
        Throwable th;
        ng1 ng1Var2;
        if (r10Var instanceof gp0) {
            gp0Var = (gp0) r10Var;
            int i = gp0Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                gp0Var.f = i - Integer.MIN_VALUE;
            } else {
                gp0Var = new gp0(this, r10Var);
            }
        }
        Object obj = gp0Var.d;
        Object objF = xz0.f();
        int i2 = gp0Var.f;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.a;
                gp0Var.a = this;
                gp0Var.b = fl1Var;
                gp0Var.c = ng1Var;
                gp0Var.f = 1;
                if (ng1Var.c(null, gp0Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                ng1Var2 = (ng1) gp0Var.a;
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
            ng1 ng1Var3 = gp0Var.c;
            fl1Var = gp0Var.b;
            rp0 rp0Var = (rp0) gp0Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = rp0Var;
            gp0Var.a = ng1Var;
            gp0Var.b = null;
            gp0Var.c = null;
            gp0Var.f = 2;
            if (this.b(fl1Var, gp0Var) != objF) {
                ng1Var2 = ng1Var;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return j03Var2;
            }
            return objF;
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
    public final Object d(r10 r10Var) throws Throwable {
        lp0 lp0Var;
        if (r10Var instanceof lp0) {
            lp0Var = (lp0) r10Var;
            int i = lp0Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                lp0Var.c = i - Integer.MIN_VALUE;
            } else {
                lp0Var = new lp0(this, r10Var);
            }
        }
        Object objB = lp0Var.a;
        Object objF = xz0.f();
        int i2 = lp0Var.c;
        if (i2 == 0) {
            n32.b(objB);
            lp0Var.c = 1;
            objB = b(lp0Var);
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
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(r10 r10Var) {
        kp0 kp0Var;
        ng1 ng1Var;
        r31 r31Var;
        AtomicBoolean atomicBoolean;
        if (r10Var instanceof kp0) {
            kp0Var = (kp0) r10Var;
            int i = kp0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                kp0Var.e = i - Integer.MIN_VALUE;
            } else {
                kp0Var = new kp0(this, r10Var);
            }
        }
        Object obj = kp0Var.c;
        Object objF = xz0.f();
        int i2 = kp0Var.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.a;
            kp0Var.a = this;
            kp0Var.b = ng1Var;
            kp0Var.e = 1;
            if (ng1Var.c(null, kp0Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = kp0Var.b;
            rp0 rp0Var = kp0Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = rp0Var;
        }
        try {
            fl1 fl1Var = this.c;
            if (fl1Var == null || (r31Var = fl1Var.a) == null || (atomicBoolean = r31Var.k) == null || atomicBoolean.get()) {
                z = false;
            }
            Boolean boolA = fn.a(z);
            ng1Var.b(null);
            return boolA;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    @Override // defpackage.bn3
    public final Object a(String str, String str2, r10 r10Var) {
        UUID uuidRandomUUID = UUID.randomUUID();
        uuidRandomUUID.getClass();
        return a(new hp0(str, str2, uuidRandomUUID, null), r10Var);
    }

    @Override // defpackage.bn3
    public final Object a(JsonObject jsonObject, String str, r10 r10Var) throws Throwable {
        Object objA = a(new ip0(jsonObject, str, null), r10Var);
        return objA == xz0.f() ? objA : j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:41:0x00a9, code lost:
    
        if (zn.g(r10, r11, r0) != r1) goto L43;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:40:0x009a A[PHI: r9
      0x009a: PHI (r9v8 ads_mobile_sdk.fl1) = (r9v7 ads_mobile_sdk.fl1), (r9v14 ads_mobile_sdk.fl1) binds: [B:38:0x0097, B:20:0x0049] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ip0 ip0Var, r10 r10Var) throws Throwable {
        op0 op0Var;
        bn0 bn0Var;
        fl1 fl1Var;
        bn0 bn0Var2;
        if (r10Var instanceof op0) {
            op0Var = (op0) r10Var;
            int i = op0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                op0Var.e = i - Integer.MIN_VALUE;
            } else {
                op0Var = new op0(this, r10Var);
            }
        }
        Object objB = op0Var.c;
        Object objF = xz0.f();
        int i2 = op0Var.e;
        try {
        } catch (Throwable th) {
            rk1 rk1Var = rk1.b;
            pp0 pp0Var = new pp0(this, null);
            op0Var.a = th;
            op0Var.b = null;
            op0Var.e = 5;
            if (zn.g(rk1Var, pp0Var, op0Var) != objF) {
                throw th;
            }
        }
        if (i2 == 0) {
            n32.b(objB);
            op0Var.a = ip0Var;
            op0Var.e = 1;
            objB = b(op0Var);
            bn0Var = ip0Var;
            if (objB != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            bn0 bn0Var3 = (bn0) op0Var.a;
            n32.b(objB);
            bn0Var = bn0Var3;
        } else {
            if (i2 == 2) {
                fl1Var = op0Var.b;
                bn0 bn0Var4 = (bn0) op0Var.a;
                n32.b(objB);
                bn0Var2 = bn0Var4;
                op0Var.a = fl1Var;
                op0Var.b = null;
                op0Var.e = 3;
                if (bn0Var2.invoke(fl1Var, op0Var) != objF) {
                    rk1 rk1Var2 = rk1.b;
                    pp0 pp0Var2 = new pp0(fl1Var, null);
                    op0Var.a = null;
                    op0Var.e = 4;
                }
                return objF;
            }
            if (i2 != 3) {
                if (i2 == 4) {
                    n32.b(objB);
                    return j03.a;
                }
                if (i2 != 5) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                Throwable th2 = (Throwable) op0Var.a;
                n32.b(objB);
                throw th2;
            }
            fl1Var = (fl1) op0Var.a;
            n32.b(objB);
            rk1 rk1Var22 = rk1.b;
            pp0 pp0Var22 = new pp0(fl1Var, null);
            op0Var.a = null;
            op0Var.e = 4;
        }
        ja4 ja4Var = (ja4) objB;
        if (ja4Var instanceof i01) {
            return j03.a;
        }
        ja4Var.getClass();
        fl1Var = (fl1) ((q01) ja4Var).b;
        op0Var.a = bn0Var;
        op0Var.b = fl1Var;
        op0Var.e = 2;
        bn0Var2 = bn0Var;
        if (fl1Var.d(op0Var) != objF) {
            op0Var.a = fl1Var;
            op0Var.b = null;
            op0Var.e = 3;
            if (bn0Var2.invoke(fl1Var, op0Var) != objF) {
            }
        }
        return objF;
    }

    public Object a(fl1 fl1Var, r10 r10Var) {
        return j03.a;
    }

    /* JADX WARN: Code restructure failed: missing block: B:22:0x005b, code lost:
    
        if (r6.a(r7, (r10) r0) == r1) goto L23;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(fl1 fl1Var, r10 r10Var) {
        fp0 fp0Var;
        if (r10Var instanceof fp0) {
            fp0Var = (fp0) r10Var;
            int i = fp0Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                fp0Var.e = i - Integer.MIN_VALUE;
            } else {
                fp0Var = new fp0(this, r10Var);
            }
        }
        Object obj = fp0Var.c;
        Object objF = xz0.f();
        int i2 = fp0Var.e;
        if (i2 == 0) {
            n32.b(obj);
            fl1 fl1Var2 = this.c;
            this.c = fl1Var;
            if (fl1Var2 != null) {
                fp0Var.a = this;
                fp0Var.b = fl1Var;
                fp0Var.e = 1;
                if (fl1Var2.c(fp0Var) != objF) {
                }
                return objF;
            }
        } else {
            if (i2 != 1) {
                if (i2 == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            fl1Var = fp0Var.b;
            this = fp0Var.a;
            n32.b(obj);
        }
        fp0Var.a = null;
        fp0Var.b = null;
        fp0Var.e = 2;
    }
}
