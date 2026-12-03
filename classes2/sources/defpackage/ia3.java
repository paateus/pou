package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceArray;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ia3 {
    public static final /* synthetic */ AtomicReferenceFieldUpdater b = AtomicReferenceFieldUpdater.newUpdater(ia3.class, Object.class, "lastScheduledTask$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater c = AtomicIntegerFieldUpdater.newUpdater(ia3.class, "producerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater d = AtomicIntegerFieldUpdater.newUpdater(ia3.class, "consumerIndex$volatile");
    public static final /* synthetic */ AtomicIntegerFieldUpdater e = AtomicIntegerFieldUpdater.newUpdater(ia3.class, "blockingTasksInBuffer$volatile");
    public final AtomicReferenceArray a = new AtomicReferenceArray(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE);
    private volatile /* synthetic */ int blockingTasksInBuffer$volatile;
    private volatile /* synthetic */ int consumerIndex$volatile;
    private volatile /* synthetic */ Object lastScheduledTask$volatile;
    private volatile /* synthetic */ int producerIndex$volatile;

    public final nu2 a(nu2 nu2Var, boolean z) {
        if (z) {
            return b(nu2Var);
        }
        nu2 nu2Var2 = (nu2) b.getAndSet(this, nu2Var);
        if (nu2Var2 == null) {
            return null;
        }
        return b(nu2Var2);
    }

    public final nu2 b(nu2 nu2Var) {
        if (e() == 127) {
            return nu2Var;
        }
        if (nu2Var.b) {
            e.incrementAndGet(this);
        }
        int i = c.get(this) & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE;
        while (this.a.get(i) != null) {
            Thread.yield();
        }
        this.a.lazySet(i, nu2Var);
        c.incrementAndGet(this);
        return null;
    }

    public final void c(nu2 nu2Var) {
        if (nu2Var == null || !nu2Var.b) {
            return;
        }
        e.decrementAndGet(this);
    }

    public final int e() {
        return c.get(this) - d.get(this);
    }

    public final int i() {
        Object obj = b.get(this);
        int iE = e();
        return obj != null ? iE + 1 : iE;
    }

    public final void j(pp0 pp0Var) {
        nu2 nu2Var = (nu2) b.getAndSet(this, null);
        if (nu2Var != null) {
            pp0Var.a(nu2Var);
        }
        while (n(pp0Var)) {
        }
    }

    public final nu2 k() {
        nu2 nu2Var = (nu2) b.getAndSet(this, null);
        return nu2Var == null ? m() : nu2Var;
    }

    public final nu2 l() {
        return o(true);
    }

    public final nu2 m() {
        nu2 nu2Var;
        while (true) {
            int i = d.get(this);
            if (i - c.get(this) == 0) {
                return null;
            }
            int i2 = i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE;
            if (d.compareAndSet(this, i, i + 1) && (nu2Var = (nu2) this.a.getAndSet(i2, null)) != null) {
                c(nu2Var);
                return nu2Var;
            }
        }
    }

    public final boolean n(pp0 pp0Var) {
        nu2 nu2VarM = m();
        if (nu2VarM == null) {
            return false;
        }
        pp0Var.a(nu2VarM);
        return true;
    }

    public final nu2 o(boolean z) {
        nu2 nu2Var;
        do {
            nu2Var = (nu2) b.get(this);
            if (nu2Var == null || nu2Var.b != z) {
                int i = d.get(this);
                int i2 = c.get(this);
                while (i != i2) {
                    if (z && e.get(this) == 0) {
                        return null;
                    }
                    i2--;
                    nu2 nu2VarQ = q(i2, z);
                    if (nu2VarQ != null) {
                        return nu2VarQ;
                    }
                }
                return null;
            }
        } while (!i0.a(b, this, nu2Var, (Object) null));
        return nu2Var;
    }

    public final nu2 p(int i) {
        int i2 = d.get(this);
        int i3 = c.get(this);
        boolean z = i == 1;
        while (i2 != i3) {
            if (z && e.get(this) == 0) {
                return null;
            }
            int i4 = i2 + 1;
            nu2 nu2VarQ = q(i2, z);
            if (nu2VarQ != null) {
                return nu2VarQ;
            }
            i2 = i4;
        }
        return null;
    }

    public final nu2 q(int i, boolean z) {
        int i2 = i & Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE;
        nu2 nu2Var = (nu2) this.a.get(i2);
        if (nu2Var == null || nu2Var.b != z || !ms.a(this.a, i2, nu2Var, null)) {
            return null;
        }
        if (z) {
            e.decrementAndGet(this);
        }
        return nu2Var;
    }

    public final long r(int i, e12 e12Var) {
        nu2 nu2VarM = i == 3 ? m() : p(i);
        if (nu2VarM == null) {
            return s(i, e12Var);
        }
        e12Var.a = nu2VarM;
        return -1L;
    }

    public final long s(int i, e12 e12Var) {
        nu2 nu2Var;
        do {
            nu2Var = (nu2) b.get(this);
            if (nu2Var == null) {
                return -2L;
            }
            if (((nu2Var.b ? 1 : 2) & i) == 0) {
                return -2L;
            }
            long jA = wu2.f.a() - nu2Var.a;
            long j = wu2.b;
            if (jA < j) {
                return j - jA;
            }
        } while (!i0.a(b, this, nu2Var, (Object) null));
        e12Var.a = nu2Var;
        return -1L;
    }
}
