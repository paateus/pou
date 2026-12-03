package defpackage;

import defpackage.t02;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.Iterator;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.SynchronousQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class a70 {
    public int a;
    public int b;
    public Runnable c;
    public ExecutorService d;
    public final ArrayDeque e;
    public final ArrayDeque f;
    public final ArrayDeque g;

    public a70() {
        this.a = 64;
        this.b = 5;
        this.e = new ArrayDeque();
        this.f = new ArrayDeque();
        this.g = new ArrayDeque();
    }

    public final void a(t02.a aVar) {
        t02.a aVarD;
        aVar.getClass();
        synchronized (this) {
            try {
                this.e.add(aVar);
                if (!aVar.b().q() && (aVarD = d(aVar.d())) != null) {
                    aVar.e(aVarD);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        k();
    }

    public final synchronized void b(t02 t02Var) {
        t02Var.getClass();
        this.g.add(t02Var);
    }

    public final synchronized ExecutorService c() {
        ExecutorService executorService;
        try {
            if (this.d == null) {
                this.d = new ThreadPoolExecutor(0, Integer.MAX_VALUE, 60L, TimeUnit.SECONDS, new SynchronousQueue(), l23.N(vz0.h(l23.i, " Dispatcher"), false));
            }
            executorService = this.d;
            executorService.getClass();
        } catch (Throwable th) {
            throw th;
        }
        return executorService;
    }

    public final t02.a d(String str) {
        Iterator it = this.f.iterator();
        while (it.hasNext()) {
            t02.a aVar = (t02.a) it.next();
            if (vz0.a(aVar.d(), str)) {
                return aVar;
            }
        }
        Iterator it2 = this.e.iterator();
        while (it2.hasNext()) {
            t02.a aVar2 = (t02.a) it2.next();
            if (vz0.a(aVar2.d(), str)) {
                return aVar2;
            }
        }
        return null;
    }

    public final void e(Deque deque, Object obj) {
        Runnable runnableH;
        synchronized (this) {
            if (!deque.remove(obj)) {
                throw new AssertionError("Call wasn't in-flight!");
            }
            runnableH = h();
            j03 j03Var = j03.a;
        }
        if (k() || runnableH == null) {
            return;
        }
        runnableH.run();
    }

    public final void f(t02.a aVar) {
        aVar.getClass();
        aVar.c().decrementAndGet();
        e(this.f, aVar);
    }

    public final void g(t02 t02Var) {
        t02Var.getClass();
        e(this.g, t02Var);
    }

    public final synchronized Runnable h() {
        return this.c;
    }

    public final synchronized int i() {
        return this.a;
    }

    public final synchronized int j() {
        return this.b;
    }

    public final boolean k() {
        boolean z;
        if (l23.h && Thread.holdsLock(this)) {
            z60.a(Thread.currentThread().getName(), " MUST NOT hold lock on ", this);
            return false;
        }
        ArrayList arrayList = new ArrayList();
        synchronized (this) {
            try {
                Iterator it = this.e.iterator();
                it.getClass();
                while (it.hasNext()) {
                    t02.a aVar = (t02.a) it.next();
                    if (this.f.size() >= i()) {
                        break;
                    }
                    if (aVar.c().get() < j()) {
                        it.remove();
                        aVar.c().incrementAndGet();
                        arrayList.add(aVar);
                        this.f.add(aVar);
                    }
                }
                z = l() > 0;
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((t02.a) arrayList.get(i)).a(c());
        }
        return z;
    }

    public final synchronized int l() {
        return this.f.size() + this.g.size();
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public a70(ExecutorService executorService) {
        this();
        executorService.getClass();
        this.d = executorService;
    }
}
