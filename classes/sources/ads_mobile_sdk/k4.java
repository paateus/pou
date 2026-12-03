package ads_mobile_sdk;

import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k4 implements defpackage.wd3 {
    public final qn a;
    public final j53 b;
    public final bn2 c;
    public final AtomicBoolean d;
    public final AtomicBoolean e;

    public k4(qn qnVar, j53 j53Var, bn2 bn2Var) {
        qnVar.getClass();
        j53Var.getClass();
        bn2Var.getClass();
        this.a = qnVar;
        this.b = j53Var;
        this.c = bn2Var;
        this.d = new AtomicBoolean(false);
        this.e = new AtomicBoolean(false);
    }

    @Override // defpackage.wd3
    public final Object a(r10 r10Var) {
        if (this.d.getAndSet(false)) {
            qn qnVar = this.a;
            j53 j53Var = this.b;
            qnVar.getClass();
            j53Var.getClass();
            AtomicInteger atomicInteger = (AtomicInteger) qnVar.d.get(j53Var);
            if (atomicInteger != null) {
                atomicInteger.decrementAndGet();
            }
        }
        if (this.e.getAndSet(false)) {
            qn qnVar2 = this.a;
            j53 j53Var2 = this.b;
            qnVar2.getClass();
            j53Var2.getClass();
            AtomicInteger atomicInteger2 = (AtomicInteger) qnVar2.e.get(j53Var2);
            if (atomicInteger2 != null) {
                atomicInteger2.decrementAndGet();
            }
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object h(r10 r10Var) throws ok1 {
        switch (this.b.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 5:
                break;
            case 1:
            case 4:
            case 6:
            case 7:
            case 8:
                if (this.e.getAndSet(false)) {
                    qn qnVar = this.a;
                    j53 j53Var = this.b;
                    qnVar.getClass();
                    j53Var.getClass();
                    AtomicInteger atomicInteger = (AtomicInteger) qnVar.e.get(j53Var);
                    if (atomicInteger != null) {
                        atomicInteger.decrementAndGet();
                        break;
                    }
                }
                break;
            default:
                defpackage.iq3.a();
                return null;
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object j(r10 r10Var) {
        Object objA;
        if (this.d.getAndSet(true)) {
            objA = j03.a;
        } else {
            this.a.a(this.b);
            bn2 bn2Var = this.c;
            j4 j4Var = new j4(this.a, this.b, this.d, this.e);
            bn2Var.getClass();
            objA = bn2.a(bn2Var, this, j4Var, r10Var);
            if (objA != xz0.f()) {
                objA = j03.a;
            }
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // defpackage.wd3
    public final Object p(r10 r10Var) throws ok1 {
        switch (this.b.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 5:
                break;
            case 1:
            case 4:
            case 6:
            case 7:
            case 8:
                if (!this.e.getAndSet(true)) {
                    this.a.b(this.b);
                    break;
                }
                break;
            default:
                defpackage.iq3.a();
                return null;
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) throws ok1 {
        switch (this.b.ordinal()) {
            case 0:
            case 2:
            case 3:
            case 5:
                if (!this.e.getAndSet(true)) {
                    this.a.b(this.b);
                    break;
                }
                break;
            case 1:
            case 4:
            case 6:
            case 7:
            case 8:
                break;
            default:
                defpackage.iq3.a();
                return null;
        }
        return j03.a;
    }
}
