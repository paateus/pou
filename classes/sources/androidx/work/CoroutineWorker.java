package androidx.work;

import android.content.Context;
import androidx.work.ListenableWorker;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.dx;
import defpackage.fa1;
import defpackage.l21;
import defpackage.r60;
import defpackage.vj0;
import defpackage.xj2;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class CoroutineWorker extends ListenableWorker {
    private final h20 coroutineContext;
    private final xj2 future;
    private final dx job;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public final void run() {
            if (CoroutineWorker.this.getFuture$work_runtime_ktx_release().isCancelled()) {
                a.a(CoroutineWorker.this.getJob$work_runtime_ktx_release(), (CancellationException) null, 1, (Object) null);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends lt2 implements bn0 {
        public Object t;
        public int u;
        public final /* synthetic */ l21 v;
        public final /* synthetic */ CoroutineWorker w;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(l21 l21Var, CoroutineWorker coroutineWorker, r10 r10Var) {
            super(2, r10Var);
            this.v = l21Var;
            this.w = coroutineWorker;
        }

        public final r10 create(Object obj, r10 r10Var) {
            return new b(this.v, this.w, r10Var);
        }

        public final Object invoke(o20 o20Var, r10 r10Var) {
            return create(o20Var, r10Var).invokeSuspend(j03.a);
        }

        public final Object invokeSuspend(Object obj) {
            l21 l21Var;
            Object objF = xz0.f();
            int i = this.u;
            if (i == 0) {
                n32.b(obj);
                l21 l21Var2 = this.v;
                CoroutineWorker coroutineWorker = this.w;
                this.t = l21Var2;
                this.u = 1;
                Object foregroundInfo = coroutineWorker.getForegroundInfo(this);
                if (foregroundInfo == objF) {
                    return objF;
                }
                obj = foregroundInfo;
                l21Var = l21Var2;
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                l21Var = (l21) this.t;
                n32.b(obj);
            }
            l21Var.b(obj);
            return j03.a;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends lt2 implements bn0 {
        public int t;

        public c(r10 r10Var) {
            super(2, r10Var);
        }

        public final r10 create(Object obj, r10 r10Var) {
            return CoroutineWorker.this.new c(r10Var);
        }

        public final Object invoke(o20 o20Var, r10 r10Var) {
            return create(o20Var, r10Var).invokeSuspend(j03.a);
        }

        public final Object invokeSuspend(Object obj) {
            Object objF = xz0.f();
            int i = this.t;
            try {
                if (i == 0) {
                    n32.b(obj);
                    CoroutineWorker coroutineWorker = CoroutineWorker.this;
                    this.t = 1;
                    obj = coroutineWorker.doWork(this);
                    if (obj == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().o((ListenableWorker.a) obj);
            } catch (Throwable th) {
                CoroutineWorker.this.getFuture$work_runtime_ktx_release().p(th);
            }
            return j03.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        context.getClass();
        workerParameters.getClass();
        this.job = j21.b((b21) null, 1, (Object) null);
        xj2 xj2VarS = xj2.s();
        xj2VarS.getClass();
        this.future = xj2VarS;
        xj2VarS.W(new a(), getTaskExecutor().getBackgroundExecutor());
        this.coroutineContext = c70.a();
    }

    public static /* synthetic */ Object getForegroundInfo$suspendImpl(CoroutineWorker coroutineWorker, r10 r10Var) {
        throw new IllegalStateException("Not implemented");
    }

    public abstract Object doWork(r10 r10Var);

    public h20 getCoroutineContext() {
        return this.coroutineContext;
    }

    public Object getForegroundInfo(r10 r10Var) {
        return getForegroundInfo$suspendImpl(this, r10Var);
    }

    @Override // androidx.work.ListenableWorker
    public final ListenableFuture<vj0> getForegroundInfoAsync() {
        dx dxVarB = j21.b((b21) null, 1, (Object) null);
        o20 o20VarA = p20.a(getCoroutineContext().plus(dxVarB));
        l21 l21Var = new l21(dxVarB, null, 2, null);
        zn.d(o20VarA, (a20) null, (s20) null, new b(l21Var, this, null), 3, (Object) null);
        return l21Var;
    }

    public final xj2 getFuture$work_runtime_ktx_release() {
        return this.future;
    }

    public final dx getJob$work_runtime_ktx_release() {
        return this.job;
    }

    @Override // androidx.work.ListenableWorker
    public final void onStopped() {
        super.onStopped();
        this.future.cancel(false);
    }

    public final Object setForeground(vj0 vj0Var, r10 r10Var) throws Throwable {
        Object objA;
        ListenableFuture<Void> foregroundAsync = setForegroundAsync(vj0Var);
        foregroundAsync.getClass();
        if (foregroundAsync.isDone()) {
            try {
                objA = foregroundAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            zp zpVar = new zp(wz0.c(r10Var), 1);
            zpVar.G();
            foregroundAsync.W(new fa1(zpVar, foregroundAsync), r60.INSTANCE);
            objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(r10Var);
            }
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    public final Object setProgress(androidx.work.b bVar, r10 r10Var) throws Throwable {
        Object objA;
        ListenableFuture<Void> progressAsync = setProgressAsync(bVar);
        progressAsync.getClass();
        if (progressAsync.isDone()) {
            try {
                objA = progressAsync.get();
            } catch (ExecutionException e) {
                Throwable cause = e.getCause();
                if (cause == null) {
                    throw e;
                }
                throw cause;
            }
        } else {
            zp zpVar = new zp(wz0.c(r10Var), 1);
            zpVar.G();
            progressAsync.W(new fa1(zpVar, progressAsync), r60.INSTANCE);
            objA = zpVar.A();
            if (objA == xz0.f()) {
                t40.c(r10Var);
            }
        }
        return objA == xz0.f() ? objA : j03.a;
    }

    @Override // androidx.work.ListenableWorker
    public final ListenableFuture<ListenableWorker.a> startWork() {
        zn.d(p20.a(getCoroutineContext().plus(this.job)), (a20) null, (s20) null, new c(null), 3, (Object) null);
        return this.future;
    }

    public static /* synthetic */ void getCoroutineContext$annotations() {
    }
}
