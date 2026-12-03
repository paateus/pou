package defpackage;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j91 extends h20 implements s50 {
    public static final /* synthetic */ AtomicIntegerFieldUpdater i = AtomicIntegerFieldUpdater.newUpdater(j91.class, "runningWorkers$volatile");
    public final /* synthetic */ s50 c;
    public final h20 d;
    public final int e;
    public final String f;
    public final ta1 g;
    public final Object h;
    private volatile /* synthetic */ int runningWorkers$volatile;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public final class a implements Runnable {
        public Runnable a;

        public a(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            int i = 0;
            while (true) {
                try {
                    this.a.run();
                } catch (Throwable th) {
                    l20.a(sb0.a, th);
                }
                Runnable runnableW0 = j91.this.w0();
                if (runnableW0 == null) {
                    return;
                }
                try {
                    this.a = runnableW0;
                    i++;
                    if (i >= 16 && v60.d(j91.this.d, j91.this)) {
                        v60.c(j91.this.d, j91.this, this);
                        return;
                    }
                } catch (Throwable th2) {
                    Object obj = j91.this.h;
                    j91 j91Var = j91.this;
                    synchronized (obj) {
                        j91.q0().decrementAndGet(j91Var);
                        throw th2;
                    }
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public j91(h20 h20Var, int i2, String str) {
        s50 s50Var = h20Var instanceof s50 ? (s50) h20Var : null;
        this.c = s50Var == null ? f50.a() : s50Var;
        this.d = h20Var;
        this.e = i2;
        this.f = str;
        this.g = new ta1(false);
        this.h = new Object();
    }

    public static final /* synthetic */ AtomicIntegerFieldUpdater q0() {
        return i;
    }

    @Override // defpackage.s50
    public h70 d(long j, Runnable runnable, a20 a20Var) {
        return this.c.d(j, runnable, a20Var);
    }

    @Override // defpackage.s50
    public void h(long j, xp xpVar) {
        this.c.h(j, xpVar);
    }

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        Runnable runnableW0;
        this.g.a(runnable);
        if (i.get(this) >= this.e || !y0() || (runnableW0 = w0()) == null) {
            return;
        }
        try {
            v60.c(this.d, this, new a(runnableW0));
        } catch (Throwable th) {
            i.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.h20
    public void m(a20 a20Var, Runnable runnable) {
        Runnable runnableW0;
        this.g.a(runnable);
        if (i.get(this) >= this.e || !y0() || (runnableW0 = w0()) == null) {
            return;
        }
        try {
            this.d.m(this, new a(runnableW0));
        } catch (Throwable th) {
            i.decrementAndGet(this);
            throw th;
        }
    }

    @Override // defpackage.h20
    public h20 o(int i2, String str) {
        k91.a(i2);
        return i2 >= this.e ? k91.b(this, str) : super.o(i2, str);
    }

    @Override // defpackage.h20
    public String toString() {
        String str = this.f;
        if (str != null) {
            return str;
        }
        return this.d + ".limitedParallelism(" + this.e + ')';
    }

    public final Runnable w0() {
        while (true) {
            Runnable runnable = (Runnable) this.g.e();
            if (runnable != null) {
                return runnable;
            }
            synchronized (this.h) {
                i.decrementAndGet(this);
                if (this.g.c() == 0) {
                    return null;
                }
                i.incrementAndGet(this);
            }
        }
    }

    public final boolean y0() {
        synchronized (this.h) {
            if (i.get(this) >= this.e) {
                return false;
            }
            i.incrementAndGet(this);
            return true;
        }
    }
}
