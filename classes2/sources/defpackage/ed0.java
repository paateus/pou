package defpackage;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ed0 extends dd0 implements s50 {
    public final Executor d;

    public ed0(Executor executor) {
        this.d = executor;
        gy.a(u());
    }

    public final void O(a20 a20Var, RejectedExecutionException rejectedExecutionException) {
        j21.c(a20Var, vc0.a("The task was rejected", rejectedExecutionException));
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        Executor executorU = u();
        ExecutorService executorService = executorU instanceof ExecutorService ? (ExecutorService) executorU : null;
        if (executorService != null) {
            executorService.shutdown();
        }
    }

    @Override // defpackage.s50
    public h70 d(long j, Runnable runnable, a20 a20Var) {
        long j2;
        Runnable runnable2;
        a20 a20Var2;
        Executor executorU = u();
        ScheduledFuture scheduledFutureJ0 = null;
        ScheduledExecutorService scheduledExecutorService = executorU instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorU : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            runnable2 = runnable;
            a20Var2 = a20Var;
            scheduledFutureJ0 = j0(scheduledExecutorService, runnable2, a20Var2, j2);
        } else {
            j2 = j;
            runnable2 = runnable;
            a20Var2 = a20Var;
        }
        return scheduledFutureJ0 != null ? new g70(scheduledFutureJ0) : e50.i.d(j2, runnable2, a20Var2);
    }

    public boolean equals(Object obj) {
        return (obj instanceof ed0) && ((ed0) obj).u() == u();
    }

    @Override // defpackage.s50
    public void h(long j, xp xpVar) {
        long j2;
        Executor executorU = u();
        ScheduledFuture scheduledFutureJ0 = null;
        ScheduledExecutorService scheduledExecutorService = executorU instanceof ScheduledExecutorService ? (ScheduledExecutorService) executorU : null;
        if (scheduledExecutorService != null) {
            j2 = j;
            scheduledFutureJ0 = j0(scheduledExecutorService, new q32(this, xpVar), xpVar.getContext(), j2);
        } else {
            j2 = j;
        }
        if (scheduledFutureJ0 != null) {
            bq.c(xpVar, new tp(scheduledFutureJ0));
        } else {
            e50.i.h(j2, xpVar);
        }
    }

    public int hashCode() {
        return System.identityHashCode(u());
    }

    @Override // defpackage.h20
    public void j(a20 a20Var, Runnable runnable) {
        try {
            Executor executorU = u();
            n0.a();
            executorU.execute(runnable);
        } catch (RejectedExecutionException e) {
            n0.a();
            O(a20Var, e);
            c70.b().j(a20Var, runnable);
        }
    }

    public final ScheduledFuture j0(ScheduledExecutorService scheduledExecutorService, Runnable runnable, a20 a20Var, long j) {
        try {
            return scheduledExecutorService.schedule(runnable, j, TimeUnit.MILLISECONDS);
        } catch (RejectedExecutionException e) {
            this.O(a20Var, e);
            return null;
        }
    }

    @Override // defpackage.h20
    public String toString() {
        return u().toString();
    }

    @Override // defpackage.dd0
    public Executor u() {
        return this.d;
    }
}
