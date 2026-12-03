package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ka3;
import defpackage.o93;
import defpackage.ou2;
import defpackage.p93;
import defpackage.wa1;
import defpackage.xj2;
import defpackage.z93;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements o93 {
    public static final String f = wa1.f("ConstraintTrkngWrkr");
    public WorkerParameters a;
    public final Object b;
    public volatile boolean c;
    public xj2 d;
    public ListenableWorker e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.e();
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements Runnable {
        public final /* synthetic */ ListenableFuture a;

        public b(ListenableFuture listenableFuture) {
            this.a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.b) {
                try {
                    boolean z = ConstraintTrackingWorker.this.c;
                    ConstraintTrackingWorker constraintTrackingWorker = ConstraintTrackingWorker.this;
                    if (z) {
                        constraintTrackingWorker.d();
                    } else {
                        constraintTrackingWorker.d.q(this.a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.a = workerParameters;
        this.b = new Object();
        this.c = false;
        this.d = xj2.s();
    }

    public WorkDatabase a() {
        return z93.k(getApplicationContext()).o();
    }

    @Override // defpackage.o93
    public void b(List list) {
        wa1.c().a(f, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.b) {
            this.c = true;
        }
    }

    public void c() {
        this.d.o(ListenableWorker.a.a());
    }

    public void d() {
        this.d.o(ListenableWorker.a.b());
    }

    public void e() {
        String strK = getInputData().k("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strK)) {
            wa1.c().b(f, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        ListenableWorker listenableWorkerB = getWorkerFactory().b(getApplicationContext(), strK, this.a);
        this.e = listenableWorkerB;
        if (listenableWorkerB == null) {
            wa1.c().a(f, "No worker to delegate to.", new Throwable[0]);
            c();
            return;
        }
        ka3 ka3VarL = a().workSpecDao().l(getId().toString());
        if (ka3VarL == null) {
            c();
            return;
        }
        p93 p93Var = new p93(getApplicationContext(), getTaskExecutor(), this);
        p93Var.d(Collections.singletonList(ka3VarL));
        if (!p93Var.c(getId().toString())) {
            wa1.c().a(f, String.format("Constraints not met for delegate %s. Requesting retry.", strK), new Throwable[0]);
            d();
            return;
        }
        wa1.c().a(f, String.format("Constraints met for delegate %s", strK), new Throwable[0]);
        try {
            ListenableFuture listenableFutureStartWork = this.e.startWork();
            listenableFutureStartWork.W(new b(listenableFutureStartWork), getBackgroundExecutor());
        } catch (Throwable th) {
            wa1 wa1VarC = wa1.c();
            String str = f;
            wa1VarC.a(str, String.format("Delegated worker %s threw exception in startWork.", strK), th);
            synchronized (this.b) {
                try {
                    if (this.c) {
                        wa1.c().a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        d();
                    } else {
                        c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.work.ListenableWorker
    public ou2 getTaskExecutor() {
        return z93.k(getApplicationContext()).p();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.e;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.e;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.e.stop();
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture startWork() {
        getBackgroundExecutor().execute(new a());
        return this.d;
    }

    @Override // defpackage.o93
    public void f(List list) {
    }
}
