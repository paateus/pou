package com.vungle.ads.internal.executor;

import com.iab.omid.library.vungle.internal.l;
import com.vungle.ads.OutOfMemory;
import com.vungle.ads.internal.executor.j;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.y;
import java.util.concurrent.BlockingQueue;
import java.util.concurrent.Callable;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class j extends ThreadPoolExecutor implements AutoCloseable {
    public static final /* synthetic */ int b = 0;
    public final c a;

    static {
        new g();
    }

    public j(int i, int i2, long j, TimeUnit timeUnit, BlockingQueue blockingQueue, c cVar) {
        super(i, i2, j, timeUnit, (BlockingQueue<Runnable>) blockingQueue, cVar);
        this.a = cVar;
        allowCoreThreadTimeOut(true);
    }

    public static final void b(j jVar) {
        jVar.getClass();
        StringBuilder sbA = l.a("submit error in ");
        sbA.append(jVar.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public static final void c(j jVar) {
        jVar.getClass();
        StringBuilder sbA = l.a("submit error with result in ");
        sbA.append(jVar.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final void a(Runnable runnable, Runnable runnable2) {
        runnable.getClass();
        runnable2.getClass();
        try {
            super.execute(g.a(runnable, runnable2));
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "execute exception with fail", e);
            runnable2.run();
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("execute error with fail in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            runnable2.run();
        }
    }

    @Override // java.lang.AutoCloseable
    public /* synthetic */ void close() throws InterruptedException {
        y.a(this);
    }

    @Override // java.util.concurrent.ThreadPoolExecutor, java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.getClass();
        try {
            super.execute(g.a(runnable, new Runnable() { // from class: pt3
                @Override // java.lang.Runnable
                public final void run() {
                    j.a(this.a);
                }
            }));
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "execute exception", e);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("execute error in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Callable callable) {
        callable.getClass();
        try {
            Future futureSubmit = super.submit(g.b(callable, new i(this)));
            futureSubmit.getClass();
            return futureSubmit;
        } catch (Exception e) {
            boolean z = u.a;
            t.b("VungleThreadPool", "submit exception callable: " + e);
            return new b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("submit error callable in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            return new b(null);
        }
    }

    public static final void a(j jVar) {
        jVar.getClass();
        StringBuilder sbA = l.a("execute error in ");
        sbA.append(jVar.a());
        new OutOfMemory(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
    }

    public final String a() {
        String str;
        c cVar = this.a;
        return (cVar == null || (str = cVar.a) == null) ? "VungleThreadPoolExecutor" : str;
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable, Object obj) {
        runnable.getClass();
        try {
            Future futureSubmit = super.submit(g.a(runnable, new Runnable() { // from class: ot3
                @Override // java.lang.Runnable
                public final void run() {
                    j.c(this.a);
                }
            }), obj);
            futureSubmit.getClass();
            return futureSubmit;
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "submit exception with result", e);
            return new b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("submit error with result in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            return new b(null);
        }
    }

    @Override // java.util.concurrent.AbstractExecutorService, java.util.concurrent.ExecutorService
    public final Future submit(Runnable runnable) {
        runnable.getClass();
        try {
            Future<?> futureSubmit = super.submit(g.a(runnable, new Runnable() { // from class: qt3
                @Override // java.lang.Runnable
                public final void run() {
                    j.b(this.a);
                }
            }));
            futureSubmit.getClass();
            return futureSubmit;
        } catch (Exception e) {
            boolean z = u.a;
            t.a("VungleThreadPool", "submit exception", e);
            return new b(null);
        } catch (OutOfMemoryError e2) {
            StringBuilder sbA = l.a("submit error in ");
            sbA.append(a());
            sbA.append(": ");
            sbA.append(e2.getLocalizedMessage());
            String string = sbA.toString();
            boolean z2 = u.a;
            t.a("VungleThreadPool", string, e2);
            new OutOfMemory(string).logErrorNoReturnValue$vungle_ads_release();
            return new b(null);
        }
    }
}
