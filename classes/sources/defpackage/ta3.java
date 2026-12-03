package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ta3 implements Runnable {
    public static final String t = wa1.f("WorkerWrapper");
    public Context a;
    public String b;
    public List c;
    public WorkerParameters.a d;
    public ka3 e;
    public ListenableWorker f;
    public ou2 g;
    public androidx.work.a i;
    public wj0 j;
    public WorkDatabase k;
    public la3 l;
    public y50 m;
    public oa3 n;
    public List o;
    public String p;
    public volatile boolean s;
    public ListenableWorker.a h = ListenableWorker.a.a();
    public xj2 q = xj2.s();
    public ListenableFuture r = null;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ ListenableFuture a;
        public final /* synthetic */ xj2 b;

        public a(ListenableFuture listenableFuture, xj2 xj2Var) {
            this.a = listenableFuture;
            this.b = xj2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.get();
                wa1.c().a(ta3.t, String.format("Starting work for %s", ta3.this.e.c), new Throwable[0]);
                ta3 ta3Var = ta3.this;
                ta3Var.r = ta3Var.f.startWork();
                this.b.q(ta3.this.r);
            } catch (Throwable th) {
                this.b.p(th);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements Runnable {
        public final /* synthetic */ xj2 a;
        public final /* synthetic */ String b;

        public b(xj2 xj2Var, String str) {
            this.a = xj2Var;
            this.b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                try {
                    ListenableWorker.a aVar = (ListenableWorker.a) this.a.get();
                    if (aVar == null) {
                        wa1.c().b(ta3.t, String.format("%s returned a null result. Treating it as a failure.", ta3.this.e.c), new Throwable[0]);
                    } else {
                        wa1.c().a(ta3.t, String.format("%s returned a %s result.", ta3.this.e.c, aVar), new Throwable[0]);
                        ta3.this.h = aVar;
                    }
                    ta3.this.f();
                } catch (InterruptedException e) {
                    e = e;
                    wa1.c().b(ta3.t, String.format("%s failed because it threw an exception/error", this.b), e);
                    ta3.this.f();
                } catch (CancellationException e2) {
                    wa1.c().d(ta3.t, String.format("%s was cancelled", this.b), e2);
                    ta3.this.f();
                } catch (ExecutionException e3) {
                    e = e3;
                    wa1.c().b(ta3.t, String.format("%s failed because it threw an exception/error", this.b), e);
                    ta3.this.f();
                }
            } catch (Throwable th) {
                ta3.this.f();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class c {
        public Context a;
        public ListenableWorker b;
        public wj0 c;
        public ou2 d;
        public androidx.work.a e;
        public WorkDatabase f;
        public String g;
        public List h;
        public WorkerParameters.a i = new WorkerParameters.a();

        public c(Context context, androidx.work.a aVar, ou2 ou2Var, wj0 wj0Var, WorkDatabase workDatabase, String str) {
            this.a = context.getApplicationContext();
            this.d = ou2Var;
            this.c = wj0Var;
            this.e = aVar;
            this.f = workDatabase;
            this.g = str;
        }

        public ta3 a() {
            return new ta3(this);
        }

        public c b(WorkerParameters.a aVar) {
            if (aVar != null) {
                this.i = aVar;
            }
            return this;
        }

        public c c(List list) {
            this.h = list;
            return this;
        }
    }

    public ta3(c cVar) {
        this.a = cVar.a;
        this.g = cVar.d;
        this.j = cVar.c;
        this.b = cVar.g;
        this.c = cVar.h;
        this.d = cVar.i;
        this.f = cVar.b;
        this.i = cVar.e;
        WorkDatabase workDatabase = cVar.f;
        this.k = workDatabase;
        this.l = workDatabase.workSpecDao();
        this.m = this.k.dependencyDao();
        this.n = this.k.workTagDao();
    }

    public final String a(List list) {
        StringBuilder sb = new StringBuilder("Work [ id=");
        sb.append(this.b);
        sb.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z) {
                z = false;
            } else {
                sb.append(", ");
            }
            sb.append(str);
        }
        sb.append(" } ]");
        return sb.toString();
    }

    public ListenableFuture b() {
        return this.q;
    }

    public final void c(ListenableWorker.a aVar) {
        if (aVar instanceof ListenableWorker.a.c) {
            wa1.c().d(t, String.format("Worker result SUCCESS for %s", this.p), new Throwable[0]);
            if (this.e.d()) {
                h();
                return;
            } else {
                m();
                return;
            }
        }
        if (aVar instanceof ListenableWorker.a.b) {
            wa1.c().d(t, String.format("Worker result RETRY for %s", this.p), new Throwable[0]);
            g();
            return;
        }
        wa1.c().d(t, String.format("Worker result FAILURE for %s", this.p), new Throwable[0]);
        if (this.e.d()) {
            h();
        } else {
            l();
        }
    }

    public void d() {
        boolean zIsDone;
        this.s = true;
        n();
        ListenableFuture listenableFuture = this.r;
        if (listenableFuture != null) {
            zIsDone = listenableFuture.isDone();
            this.r.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f;
        if (listenableWorker != null && !zIsDone) {
            listenableWorker.stop();
        } else {
            wa1.c().a(t, String.format("WorkSpec %s is already done. Not interrupting.", this.e), new Throwable[0]);
        }
    }

    public final void e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.l.k(str2) != v93.CANCELLED) {
                this.l.s(v93.FAILED, str2);
            }
            linkedList.addAll(this.m.b(str2));
        }
    }

    public void f() {
        if (!n()) {
            this.k.beginTransaction();
            try {
                v93 v93VarK = this.l.k(this.b);
                this.k.workProgressDao().a(this.b);
                if (v93VarK == null) {
                    i(false);
                } else if (v93VarK == v93.RUNNING) {
                    c(this.h);
                } else if (!v93VarK.d()) {
                    g();
                }
                this.k.setTransactionSuccessful();
                this.k.endTransaction();
            } catch (Throwable th) {
                this.k.endTransaction();
                throw th;
            }
        }
        List list = this.c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((w62) it.next()).d(this.b);
            }
            z62.b(this.i, this.k, this.c);
        }
    }

    public final void g() {
        this.k.beginTransaction();
        try {
            this.l.s(v93.ENQUEUED, this.b);
            this.l.r(this.b, System.currentTimeMillis());
            this.l.b(this.b, -1L);
            this.k.setTransactionSuccessful();
        } finally {
            this.k.endTransaction();
            i(true);
        }
    }

    public final void h() {
        this.k.beginTransaction();
        try {
            this.l.r(this.b, System.currentTimeMillis());
            this.l.s(v93.ENQUEUED, this.b);
            this.l.m(this.b);
            this.l.b(this.b, -1L);
            this.k.setTransactionSuccessful();
        } finally {
            this.k.endTransaction();
            i(false);
        }
    }

    public final void i(boolean z) {
        ListenableWorker listenableWorker;
        this.k.beginTransaction();
        try {
            if (!this.k.workSpecDao().i()) {
                do1.a(this.a, RescheduleReceiver.class, false);
            }
            if (z) {
                this.l.s(v93.ENQUEUED, this.b);
                this.l.b(this.b, -1L);
            }
            if (this.e != null && (listenableWorker = this.f) != null && listenableWorker.isRunInForeground()) {
                this.j.b(this.b);
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            this.q.o(Boolean.valueOf(z));
        } catch (Throwable th) {
            this.k.endTransaction();
            throw th;
        }
    }

    public final void j() {
        v93 v93VarK = this.l.k(this.b);
        if (v93VarK == v93.RUNNING) {
            wa1.c().a(t, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.b), new Throwable[0]);
            i(true);
        } else {
            wa1.c().a(t, String.format("Status for %s is %s; not doing any work", this.b, v93VarK), new Throwable[0]);
            i(false);
        }
    }

    public final void k() {
        androidx.work.b bVarB;
        if (n()) {
            return;
        }
        this.k.beginTransaction();
        try {
            ka3 ka3VarL = this.l.l(this.b);
            this.e = ka3VarL;
            if (ka3VarL == null) {
                wa1.c().b(t, String.format("Didn't find WorkSpec for id %s", this.b), new Throwable[0]);
                i(false);
                this.k.setTransactionSuccessful();
                return;
            }
            if (ka3VarL.b != v93.ENQUEUED) {
                j();
                this.k.setTransactionSuccessful();
                wa1.c().a(t, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.e.c), new Throwable[0]);
                return;
            }
            if (ka3VarL.d() || this.e.c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                ka3 ka3Var = this.e;
                if (ka3Var.n != 0 && jCurrentTimeMillis < ka3Var.a()) {
                    wa1.c().a(t, String.format("Delaying execution for %s because it is being executed before schedule.", this.e.c), new Throwable[0]);
                    i(true);
                    this.k.setTransactionSuccessful();
                    return;
                }
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            if (this.e.d()) {
                bVarB = this.e.e;
            } else {
                dz0 dz0VarB = this.i.f().b(this.e.d);
                if (dz0VarB == null) {
                    wa1.c().b(t, String.format("Could not create Input Merger %s", this.e.d), new Throwable[0]);
                    l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.e.e);
                    arrayList.addAll(this.l.p(this.b));
                    bVarB = dz0VarB.b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.b), bVarB, this.o, this.d, this.e.k, this.i.e(), this.g, this.i.m(), new ha3(this.k, this.g), new u93(this.k, this.j, this.g));
            if (this.f == null) {
                this.f = this.i.m().b(this.a, this.e.c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f;
            if (listenableWorker == null) {
                wa1.c().b(t, String.format("Could not create Worker %s", this.e.c), new Throwable[0]);
                l();
                return;
            }
            if (listenableWorker.isUsed()) {
                wa1.c().b(t, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.e.c), new Throwable[0]);
                l();
                return;
            }
            this.f.setUsed();
            if (!o()) {
                j();
                return;
            }
            if (n()) {
                return;
            }
            xj2 xj2VarS = xj2.s();
            t93 t93Var = new t93(this.a, this.e, this.f, workerParameters.b(), this.g);
            this.g.a().execute(t93Var);
            ListenableFuture listenableFutureA = t93Var.a();
            listenableFutureA.W(new a(listenableFutureA, xj2VarS), this.g.a());
            xj2VarS.W(new b(xj2VarS, this.p), this.g.getBackgroundExecutor());
        } finally {
            this.k.endTransaction();
        }
    }

    public void l() {
        this.k.beginTransaction();
        try {
            e(this.b);
            this.l.g(this.b, ((ListenableWorker.a.C0030a) this.h).e());
            this.k.setTransactionSuccessful();
        } finally {
            this.k.endTransaction();
            i(false);
        }
    }

    public final void m() {
        this.k.beginTransaction();
        try {
            this.l.s(v93.SUCCEEDED, this.b);
            this.l.g(this.b, ((ListenableWorker.a.c) this.h).e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.m.b(this.b)) {
                if (this.l.k(str) == v93.BLOCKED && this.m.c(str)) {
                    wa1.c().d(t, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.l.s(v93.ENQUEUED, str);
                    this.l.r(str, jCurrentTimeMillis);
                }
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            i(false);
        } catch (Throwable th) {
            this.k.endTransaction();
            i(false);
            throw th;
        }
    }

    public final boolean n() {
        if (!this.s) {
            return false;
        }
        wa1.c().a(t, String.format("Work interrupted for %s", this.p), new Throwable[0]);
        if (this.l.k(this.b) == null) {
            i(false);
        } else {
            i(!r0.d());
        }
        return true;
    }

    public final boolean o() {
        boolean z;
        this.k.beginTransaction();
        try {
            if (this.l.k(this.b) == v93.ENQUEUED) {
                this.l.s(v93.RUNNING, this.b);
                this.l.q(this.b);
                z = true;
            } else {
                z = false;
            }
            this.k.setTransactionSuccessful();
            this.k.endTransaction();
            return z;
        } catch (Throwable th) {
            this.k.endTransaction();
            throw th;
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List listB = this.n.b(this.b);
        this.o = listB;
        this.p = a(listB);
        k();
    }
}
