package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.ReentrantLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes2.dex */
public final class Monitor {
    public final boolean a;
    public final ReentrantLock b;
    public Guard c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class Guard {
        public final Monitor a;
        public final Condition b;
        public int c = 0;
        public Guard d;

        public Guard(Monitor monitor) {
            this.a = (Monitor) Preconditions.s(monitor, "monitor");
            this.b = monitor.b.newCondition();
        }

        public abstract boolean a();
    }

    public Monitor(boolean z) {
        this.c = null;
        this.a = z;
        this.b = new ReentrantLock(z);
    }

    public void b() {
        this.b.lock();
    }

    public boolean c() {
        return this.b.isHeldByCurrentThread();
    }

    public final boolean d(Guard guard) {
        try {
            return guard.a();
        } catch (Error | RuntimeException e) {
            this.f();
            throw e;
        }
    }

    public void e() {
        ReentrantLock reentrantLock = this.b;
        try {
            if (reentrantLock.getHoldCount() == 1) {
                g();
            }
        } finally {
            reentrantLock.unlock();
        }
    }

    public final void f() {
        for (Guard guard = this.c; guard != null; guard = guard.d) {
            guard.b.signalAll();
        }
    }

    public final void g() {
        for (Guard guard = this.c; guard != null; guard = guard.d) {
            if (d(guard)) {
                guard.b.signal();
                return;
            }
        }
    }

    public Monitor() {
        this(false);
    }
}
