package defpackage;

import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class dm extends g {
    public final Thread d;
    public final qc0 e;

    public dm(a20 a20Var, Thread thread, qc0 qc0Var) {
        super(a20Var, true, true);
        this.d = thread;
        this.e = qc0Var;
    }

    @Override // defpackage.o21
    public void E(Object obj) {
        if (vz0.a(Thread.currentThread(), this.d)) {
            return;
        }
        Thread thread = this.d;
        n0.a();
        LockSupport.unpark(thread);
    }

    public final Object X0() throws Throwable {
        n0.a();
        try {
            qc0 qc0Var = this.e;
            if (qc0Var != null) {
                qc0.y0(qc0Var, false, 1, null);
            }
            while (true) {
                try {
                    qc0 qc0Var2 = this.e;
                    long jC0 = qc0Var2 != null ? qc0Var2.C0() : Long.MAX_VALUE;
                    if (b()) {
                        break;
                    }
                    n0.a();
                    LockSupport.parkNanos(this, jC0);
                    if (Thread.interrupted()) {
                        I(new InterruptedException());
                    }
                } catch (Throwable th) {
                    qc0 qc0Var3 = this.e;
                    if (qc0Var3 != null) {
                        qc0.O(qc0Var3, false, 1, null);
                    }
                    throw th;
                }
            }
            qc0 qc0Var4 = this.e;
            if (qc0Var4 != null) {
                qc0.O(qc0Var4, false, 1, null);
            }
            n0.a();
            Object objH = p21.h(j0());
            gx gxVar = objH instanceof gx ? (gx) objH : null;
            if (gxVar == null) {
                return objH;
            }
            throw gxVar.a;
        } catch (Throwable th2) {
            n0.a();
            throw th2;
        }
    }

    @Override // defpackage.o21
    public boolean q0() {
        return true;
    }
}
