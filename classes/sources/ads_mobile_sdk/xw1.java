package ads_mobile_sdk;

import ads_mobile_sdk.ao;
import ads_mobile_sdk.qr0;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
final class xw1<T> implements vc {
    private final eo a;
    private final yv3<?, ?> b;
    private final boolean c;
    private final u5 d;

    private xw1(yv3<?, ?> yv3Var, u5 u5Var, eo eoVar) {
        this.b = yv3Var;
        this.c = u5Var.h(eoVar);
        this.d = u5Var;
        this.a = eoVar;
    }

    private <UT, UB, ET extends qr0.b> boolean a(ny nyVar, er0 er0Var, u5 u5Var, qr0<ET> qr0Var, yv3<UT, UB> yv3Var, UB ub) throws np1 {
        int iC = nyVar.c();
        int iS = 0;
        if (iC != u24.a) {
            if (u24.b(iC) != 2) {
                return nyVar.u();
            }
            Object objC = u5Var.c(er0Var, this.a, u24.a(iC));
            if (objC == null) {
                return yv3Var.b((yv3<UT, UB>) ub, nyVar, 0);
            }
            u5Var.f(nyVar, objC, er0Var, qr0Var);
            return true;
        }
        Object objC2 = null;
        du duVarE = null;
        while (nyVar.a() != Integer.MAX_VALUE) {
            int iC2 = nyVar.c();
            if (iC2 != u24.c) {
                if (iC2 != u24.d) {
                    if (iC2 == u24.b || !nyVar.u()) {
                        break;
                    }
                } else if (objC2 != null) {
                    u5Var.f(nyVar, objC2, er0Var, qr0Var);
                } else {
                    duVarE = nyVar.e();
                }
            } else {
                iS = nyVar.s();
                objC2 = u5Var.c(er0Var, this.a, iS);
            }
        }
        if (nyVar.c() != u24.b) {
            throw np1.b();
        }
        if (duVarE != null) {
            if (objC2 != null) {
                int iB = nyVar.b() - 1;
                if (iB < 0) {
                    throw np1.i();
                }
                my myVarG = duVarE.g();
                myVarG.f(iB);
                u5Var.e(myVarG, objC2, er0Var, qr0Var);
            } else {
                yv3Var.a((yv3<UT, UB>) ub, iS, duVarE);
            }
        }
        return true;
    }

    @Override // ads_mobile_sdk.vc
    public boolean b(T t, T t2) {
        if (!this.b.b(t).equals(this.b.b(t2))) {
            return false;
        }
        if (this.c) {
            return this.d.b(t).equals(this.d.b(t2));
        }
        return true;
    }

    @Override // ads_mobile_sdk.vc
    public void c(T t) {
        this.b.e(t);
        this.d.j(t);
    }

    @Override // ads_mobile_sdk.vc
    public int d(T t) {
        int iHashCode = this.b.b(t).hashCode();
        return this.c ? (iHashCode * 53) + this.d.b(t).hashCode() : iHashCode;
    }

    @Override // ads_mobile_sdk.vc
    public int b(T t) {
        int iA = a(this.b, (yv3) t);
        return this.c ? iA + this.d.b(t).a() : iA;
    }

    @Override // ads_mobile_sdk.vc
    public final boolean a(T t) {
        return this.d.b(t).d();
    }

    @Override // ads_mobile_sdk.vc
    public void a(T t, ny nyVar, er0 er0Var) throws Throwable {
        a(this.b, this.d, (u5) t, nyVar, er0Var);
    }

    @Override // ads_mobile_sdk.vc
    public void a(T t, T t2) {
        ma3.a(this.b, t, t2);
        if (this.c) {
            ma3.a(this.d, t, t2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // ads_mobile_sdk.vc
    public void a(T t, byte[] bArr, int i, int i2, ao.a aVar) {
        vz0 vz0Var = (vz0) t;
        if (vz0Var.b == zv3.b()) {
            vz0Var.b = zv3.f();
        }
        defpackage.hl3.a(t);
        throw null;
    }

    private <UT, UB, ET extends qr0.b> void a(yv3<UT, UB> yv3Var, u5 u5Var, T t, ny nyVar, er0 er0Var) throws Throwable {
        yv3<UT, UB> yv3Var2;
        UB ubA = yv3Var.a(t);
        qr0<ET> qr0VarI = u5Var.i(t);
        while (nyVar.a() != Integer.MAX_VALUE) {
            try {
                xw1<T> xw1Var = this;
                yv3Var2 = yv3Var;
                u5 u5Var2 = u5Var;
                ny nyVar2 = nyVar;
                er0 er0Var2 = er0Var;
                try {
                    if (!xw1Var.a(nyVar2, er0Var2, u5Var2, qr0VarI, yv3Var2, ubA)) {
                        yv3Var2.b((Object) t, (T) ubA);
                        return;
                    }
                    this = xw1Var;
                    nyVar = nyVar2;
                    er0Var = er0Var2;
                    u5Var = u5Var2;
                    yv3Var = yv3Var2;
                } catch (Throwable th) {
                    th = th;
                    Throwable th2 = th;
                    yv3Var2.b((Object) t, (T) ubA);
                    throw th2;
                }
            } catch (Throwable th3) {
                th = th3;
                yv3Var2 = yv3Var;
            }
        }
        yv3Var.b((Object) t, (T) ubA);
    }

    @Override // ads_mobile_sdk.vc
    public T a() {
        eo eoVar = this.a;
        if (eoVar instanceof vz0) {
            return (T) ((vz0) eoVar).t();
        }
        return (T) eoVar.newBuilderForType().a();
    }

    private <UT, UB> int a(yv3<UT, UB> yv3Var, T t) {
        return yv3Var.d(yv3Var.b(t));
    }

    @Override // ads_mobile_sdk.vc
    public void a(T t, py pyVar) {
        Iterator itE = this.d.b(t).e();
        if (!itE.hasNext()) {
            a(this.b, (yv3) t, pyVar);
        } else {
            defpackage.hl3.a(((Map.Entry) itE.next()).getKey());
            throw null;
        }
    }

    private <UT, UB> void a(yv3<UT, UB> yv3Var, T t, py pyVar) {
        yv3Var.a((yv3<UT, UB>) yv3Var.b(t), pyVar);
    }

    public static <T> xw1<T> a(yv3<?, ?> yv3Var, u5 u5Var, eo eoVar) {
        return new xw1<>(yv3Var, u5Var, eoVar);
    }
}
