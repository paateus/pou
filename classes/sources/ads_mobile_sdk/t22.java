package ads_mobile_sdk;

import defpackage.aw3;
import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t22 extends nc1 {
    public final aw3 c;
    public final ng1 d;
    public k22 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t22(aw3 aw3Var) {
        super(s11.CUI_NAME_SDKINIT_INIT_NATIVE_AD_SETTINGS, false);
        aw3Var.getClass();
        this.c = aw3Var;
        this.d = tg1.b(false, 1, (Object) null);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, r10 r10Var, boolean z) {
        r22 r22Var;
        k22 k22Var;
        t22 t22Var;
        ng1 ng1Var;
        if (r10Var instanceof r22) {
            r22Var = (r22) r10Var;
            int i = r22Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                r22Var.f = i - Integer.MIN_VALUE;
            } else {
                r22Var = new r22(this, r10Var);
            }
        }
        Object objA = r22Var.d;
        Object objF = xz0.f();
        int i2 = r22Var.f;
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) this.c.get();
            s22 s22Var = new s22(str, null, z);
            r22Var.a = this;
            r22Var.f = 1;
            objA = n40Var.a(s22Var, r22Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = r22Var.c;
            k22Var = r22Var.b;
            t22Var = r22Var.a;
            n32.b(objA);
            try {
                t22Var.e = k22Var;
                return j03.a;
            } finally {
                ng1Var.b(null);
            }
        }
        this = r22Var.a;
        n32.b(objA);
        k22Var = (k22) objA;
        ng1 ng1Var2 = this.d;
        r22Var.a = this;
        r22Var.b = k22Var;
        r22Var.c = ng1Var2;
        r22Var.f = 2;
        if (ng1Var2.c(null, r22Var) != objF) {
            t22Var = this;
            ng1Var = ng1Var2;
            t22Var.e = k22Var;
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, r10 r10Var) {
        n22 n22Var;
        if (r10Var instanceof n22) {
            n22Var = (n22) r10Var;
            int i = n22Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                n22Var.d = i - Integer.MIN_VALUE;
            } else {
                n22Var = new n22(this, r10Var);
            }
        }
        Object objW = n22Var.b;
        Object objF = xz0.f();
        int i2 = n22Var.d;
        if (i2 == 0) {
            n32.b(objW);
            n22Var.a = str;
            n22Var.d = 1;
            objW = w(n22Var);
            if (objW == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = n22Var.a;
            n32.b(objW);
        }
        return ((k22) objW).v().get(str);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object e(long j, r10 r10Var) {
        p22 p22Var;
        k22 k22Var;
        t22 t22Var;
        ng1 ng1Var;
        if (r10Var instanceof p22) {
            p22Var = (p22) r10Var;
            int i = p22Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                p22Var.f = i - Integer.MIN_VALUE;
            } else {
                p22Var = new p22(this, r10Var);
            }
        }
        Object objA = p22Var.d;
        Object objF = xz0.f();
        int i2 = p22Var.f;
        if (i2 == 0) {
            n32.b(objA);
            defpackage.n40 n40Var = (defpackage.n40) this.c.get();
            q22 q22Var = new q22(j, null);
            p22Var.a = this;
            p22Var.f = 1;
            objA = n40Var.a(q22Var, p22Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = p22Var.c;
            k22Var = p22Var.b;
            t22Var = p22Var.a;
            n32.b(objA);
            try {
                t22Var.e = k22Var;
                return j03.a;
            } finally {
                ng1Var.b(null);
            }
        }
        this = p22Var.a;
        n32.b(objA);
        k22Var = (k22) objA;
        ng1 ng1Var2 = this.d;
        p22Var.a = this;
        p22Var.b = k22Var;
        p22Var.c = ng1Var2;
        p22Var.f = 2;
        if (ng1Var2.c(null, p22Var) != objF) {
            t22Var = this;
            ng1Var = ng1Var2;
            t22Var.e = k22Var;
            return j03.a;
        }
        return objF;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: all -> 0x0035, TryCatch #1 {all -> 0x0035, blocks: (B:13:0x0031, B:27:0x0079, B:29:0x007d, B:30:0x0084), top: B:39:0x0031 }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // ads_mobile_sdk.nc1
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object u(r10 r10Var) throws Throwable {
        o22 o22Var;
        ng1 ng1Var;
        ng1 ng1Var2;
        k22 k22VarX;
        if (r10Var instanceof o22) {
            o22Var = (o22) r10Var;
            int i = o22Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                o22Var.e = i - Integer.MIN_VALUE;
            } else {
                o22Var = new o22(this, r10Var);
            }
        }
        Object obj = o22Var.c;
        Object objF = xz0.f();
        int i2 = o22Var.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.d;
                o22Var.a = this;
                o22Var.b = ng1Var;
                o22Var.e = 1;
                if (ng1Var.c(null, o22Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = (t22) o22Var.b;
                ng1Var2 = (ng1) o22Var.a;
                try {
                    n32.b(obj);
                    k22VarX = (k22) obj;
                    if (k22VarX == null) {
                        k22VarX = k22.x();
                        k22VarX.getClass();
                    }
                    this.e = k22VarX;
                    j03 j03Var = j03.a;
                    ng1Var2.b(null);
                    return new q01(j03Var);
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = (ng1) o22Var.b;
            t22 t22Var = (t22) o22Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = t22Var;
            mh0 data = ((defpackage.n40) this.c.get()).getData();
            o22Var.a = ng1Var;
            o22Var.b = this;
            o22Var.e = 2;
            Object objT = rh0.t(data, o22Var);
            if (objT != objF) {
                ng1Var2 = ng1Var;
                obj = objT;
                k22VarX = (k22) obj;
                if (k22VarX == null) {
                }
                this.e = k22VarX;
                j03 j03Var2 = j03.a;
                ng1Var2.b(null);
                return new q01(j03Var2);
            }
            return objF;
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
    public final Object v(r10 r10Var) {
        l22 l22Var;
        if (r10Var instanceof l22) {
            l22Var = (l22) r10Var;
            int i = l22Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                l22Var.c = i - Integer.MIN_VALUE;
            } else {
                l22Var = new l22(this, r10Var);
            }
        }
        Object objW = l22Var.a;
        Object objF = xz0.f();
        int i2 = l22Var.c;
        if (i2 == 0) {
            n32.b(objW);
            l22Var.c = 1;
            objW = w(l22Var);
            if (objW == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objW);
        }
        return fn.d(((k22) objW).w());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object w(r10 r10Var) {
        m22 m22Var;
        ng1 ng1Var;
        if (r10Var instanceof m22) {
            m22Var = (m22) r10Var;
            int i = m22Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                m22Var.e = i - Integer.MIN_VALUE;
            } else {
                m22Var = new m22(this, r10Var);
            }
        }
        Object obj = m22Var.c;
        Object objF = xz0.f();
        int i2 = m22Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.d;
            m22Var.a = this;
            m22Var.b = ng1Var;
            m22Var.e = 1;
            if (ng1Var.c(null, m22Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = m22Var.b;
            t22 t22Var = m22Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = t22Var;
        }
        try {
            k22 k22Var = this.e;
            if (k22Var == null) {
                vz0.l("nativeAdSettings");
                k22Var = null;
            }
            return k22Var;
        } finally {
            ng1Var.b(null);
        }
    }
}
