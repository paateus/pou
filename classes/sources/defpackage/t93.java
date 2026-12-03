package defpackage;

import android.content.Context;
import androidx.work.ListenableWorker;
import com.google.common.util.concurrent.ListenableFuture;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class t93 implements Runnable {
    public static final String g = wa1.f("WorkForegroundRunnable");
    public final xj2 a = xj2.s();
    public final Context b;
    public final ka3 c;
    public final ListenableWorker d;
    public final xj0 e;
    public final ou2 f;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ xj2 a;

        public a(xj2 xj2Var) {
            this.a = xj2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.q(t93.this.d.getForegroundInfoAsync());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b implements Runnable {
        public final /* synthetic */ xj2 a;

        public b(xj2 xj2Var) {
            this.a = xj2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                vj0 vj0Var = (vj0) this.a.get();
                if (vj0Var == null) {
                    throw new IllegalStateException(String.format("Worker was marked important (%s) but did not provide ForegroundInfo", t93.this.c.c));
                }
                wa1.c().a(t93.g, String.format("Updating notification for %s", t93.this.c.c), new Throwable[0]);
                t93.this.d.setRunInForeground(true);
                t93 t93Var = t93.this;
                t93Var.a.q(t93Var.e.a(t93Var.b, t93Var.d.getId(), vj0Var));
            } catch (Throwable th) {
                t93.this.a.p(th);
            }
        }
    }

    public t93(Context context, ka3 ka3Var, ListenableWorker listenableWorker, xj0 xj0Var, ou2 ou2Var) {
        this.b = context;
        this.c = ka3Var;
        this.d = listenableWorker;
        this.e = xj0Var;
        this.f = ou2Var;
    }

    public ListenableFuture a() {
        return this.a;
    }

    @Override // java.lang.Runnable
    public void run() {
        if (!this.c.q || yn.b()) {
            this.a.o(null);
            return;
        }
        xj2 xj2VarS = xj2.s();
        this.f.a().execute(new a(xj2VarS));
        xj2VarS.W(new b(xj2VarS), this.f.a());
    }
}
