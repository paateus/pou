package ads_mobile_sdk;

import defpackage.ng1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p02 {
    public final ng1 a = tg1.a(false);
    public Object b;

    public p02(Object obj) {
        this.b = obj;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ct3 ct3Var, dt3 dt3Var, r10 r10Var) throws Throwable {
        n02 n02Var;
        ng1 ng1Var;
        nm0 nm0Var;
        nm0 nm0Var2;
        ng1 ng1Var2;
        p02 p02Var;
        if (r10Var instanceof n02) {
            n02Var = (n02) r10Var;
            int i = n02Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                n02Var.g = i - Integer.MIN_VALUE;
            } else {
                n02Var = new n02(this, r10Var);
            }
        }
        Object obj = n02Var.e;
        Object objF = xz0.f();
        int i2 = n02Var.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = this.a;
                n02Var.a = this;
                n02Var.b = ct3Var;
                n02Var.c = dt3Var;
                n02Var.d = ng1Var;
                n02Var.g = 1;
                nm0Var2 = ct3Var;
                nm0Var = dt3Var;
                if (ng1Var.c(null, n02Var) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                this = (p02) n02Var.c;
                ng1Var2 = (ng1) n02Var.b;
                p02Var = n02Var.a;
                try {
                    n32.b(obj);
                    this.b = obj;
                    this = p02Var;
                    Object obj2 = this.b;
                    obj2.getClass();
                    ng1Var2.b(null);
                    return obj2;
                } catch (Throwable th) {
                    th = th;
                    ng1Var = ng1Var2;
                    ng1Var.b(null);
                    throw th;
                }
            }
            ng1 ng1Var3 = n02Var.d;
            nm0 nm0Var3 = (nm0) n02Var.c;
            nm0 nm0Var4 = (nm0) n02Var.b;
            p02 p02Var2 = n02Var.a;
            n32.b(obj);
            ng1Var = ng1Var3;
            this = p02Var2;
            nm0Var2 = nm0Var4;
            nm0Var = nm0Var3;
            Object obj3 = this.b;
            if (obj3 != null && !((Boolean) nm0Var2.invoke(obj3)).booleanValue()) {
                ng1Var2 = ng1Var;
                Object obj22 = this.b;
                obj22.getClass();
                ng1Var2.b(null);
                return obj22;
            }
            n02Var.a = this;
            n02Var.b = ng1Var;
            n02Var.c = this;
            n02Var.d = null;
            n02Var.g = 2;
            Object objInvoke = nm0Var.invoke(n02Var);
            if (objInvoke != objF) {
                ng1 ng1Var4 = ng1Var;
                obj = objInvoke;
                ng1Var2 = ng1Var4;
                p02Var = this;
                this.b = obj;
                this = p02Var;
                Object obj222 = this.b;
                obj222.getClass();
                ng1Var2.b(null);
                return obj222;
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
    public final Object a(r10 r10Var) {
        m02 m02Var;
        ng1 ng1Var;
        if (r10Var instanceof m02) {
            m02Var = (m02) r10Var;
            int i = m02Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                m02Var.e = i - Integer.MIN_VALUE;
            } else {
                m02Var = new m02(this, r10Var);
            }
        }
        Object obj = m02Var.c;
        Object objF = xz0.f();
        int i2 = m02Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.a;
            m02Var.a = this;
            m02Var.b = ng1Var;
            m02Var.e = 1;
            if (ng1Var.c(null, m02Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = m02Var.b;
            p02 p02Var = m02Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = p02Var;
        }
        try {
            return this.b;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(Object obj, r10 r10Var) {
        o02 o02Var;
        ng1 ng1Var;
        if (r10Var instanceof o02) {
            o02Var = (o02) r10Var;
            int i = o02Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                o02Var.f = i - Integer.MIN_VALUE;
            } else {
                o02Var = new o02(this, r10Var);
            }
        }
        Object obj2 = o02Var.d;
        Object objF = xz0.f();
        int i2 = o02Var.f;
        if (i2 == 0) {
            n32.b(obj2);
            ng1Var = this.a;
            o02Var.a = this;
            o02Var.b = obj;
            o02Var.c = ng1Var;
            o02Var.f = 1;
            if (ng1Var.c(null, o02Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = o02Var.c;
            obj = o02Var.b;
            p02 p02Var = o02Var.a;
            n32.b(obj2);
            ng1Var = ng1Var2;
            this = p02Var;
        }
        try {
            this.b = obj;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }
}
