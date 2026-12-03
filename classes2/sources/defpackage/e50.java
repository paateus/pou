package defpackage;

import defpackage.rc0;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class e50 extends rc0 implements Runnable {
    private static volatile Thread _thread;
    private static volatile int debugStatus;
    public static final e50 i;
    public static final long j;

    static {
        Long l;
        e50 e50Var = new e50();
        i = e50Var;
        qc0.y0(e50Var, false, 1, null);
        try {
            l = Long.getLong("kotlinx.coroutines.DefaultExecutor.keepAlive", 1000L);
        } catch (SecurityException unused) {
            l = 1000L;
        }
        j = TimeUnit.MILLISECONDS.toNanos(l.longValue());
    }

    @Override // defpackage.sc0
    public Thread N0() {
        Thread thread = _thread;
        return thread == null ? i1() : thread;
    }

    @Override // defpackage.sc0
    public void O0(long j2, rc0.c cVar) {
        m1();
    }

    @Override // defpackage.rc0
    public void T0(Runnable runnable) {
        if (j1()) {
            m1();
        }
        super.T0(runnable);
    }

    @Override // defpackage.rc0, defpackage.s50
    public h70 d(long j2, Runnable runnable, a20 a20Var) {
        return e1(j2, runnable);
    }

    public final synchronized void h1() {
        if (k1()) {
            debugStatus = 3;
            b1();
            notifyAll();
        }
    }

    public final synchronized Thread i1() {
        Thread thread;
        thread = _thread;
        if (thread == null) {
            thread = new Thread(this, "kotlinx.coroutines.DefaultExecutor");
            _thread = thread;
            thread.setContextClassLoader(i.getClass().getClassLoader());
            thread.setDaemon(true);
            thread.start();
        }
        return thread;
    }

    public final boolean j1() {
        return debugStatus == 4;
    }

    public final boolean k1() {
        int i2 = debugStatus;
        return i2 == 2 || i2 == 3;
    }

    public final synchronized boolean l1() {
        if (k1()) {
            return false;
        }
        debugStatus = 1;
        notifyAll();
        return true;
    }

    public final void m1() {
        throw new RejectedExecutionException("DefaultExecutor was shut down. This error indicates that Dispatchers.shutdown() was invoked prior to completion of exiting coroutines, leaving coroutines in incomplete state. Please refer to Dispatchers.shutdown documentation for more details");
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zZ0;
        mv2.a.d(this);
        n0.a();
        try {
            if (!l1()) {
                if (zZ0) {
                    return;
                } else {
                    return;
                }
            }
            long j2 = Long.MAX_VALUE;
            while (true) {
                Thread.interrupted();
                long jC0 = C0();
                if (jC0 == Long.MAX_VALUE) {
                    n0.a();
                    long jNanoTime = System.nanoTime();
                    if (j2 == Long.MAX_VALUE) {
                        j2 = j + jNanoTime;
                    }
                    long j3 = j2 - jNanoTime;
                    if (j3 <= 0) {
                        _thread = null;
                        h1();
                        n0.a();
                        if (Z0()) {
                            return;
                        }
                        N0();
                        return;
                    }
                    jC0 = h02.f(jC0, j3);
                } else {
                    j2 = Long.MAX_VALUE;
                }
                if (jC0 > 0) {
                    if (k1()) {
                        _thread = null;
                        h1();
                        n0.a();
                        if (Z0()) {
                            return;
                        }
                        N0();
                        return;
                    }
                    n0.a();
                    LockSupport.parkNanos(this, jC0);
                }
            }
        } finally {
            _thread = null;
            h1();
            n0.a();
            if (!Z0()) {
                N0();
            }
        }
    }

    @Override // defpackage.rc0, defpackage.qc0
    public void shutdown() {
        debugStatus = 4;
        super.shutdown();
    }

    @Override // defpackage.h20
    public String toString() {
        return "DefaultExecutor";
    }
}
