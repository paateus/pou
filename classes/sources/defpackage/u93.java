package defpackage;

import android.content.Context;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class u93 implements xj0 {
    public static final String d = wa1.f("WMFgUpdater");
    public final ou2 a;
    public final wj0 b;
    public final la3 c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ xj2 a;
        public final /* synthetic */ UUID b;
        public final /* synthetic */ vj0 c;
        public final /* synthetic */ Context d;

        public a(xj2 xj2Var, UUID uuid, vj0 vj0Var, Context context) {
            this.a = xj2Var;
            this.b = uuid;
            this.c = vj0Var;
            this.d = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                if (!this.a.isCancelled()) {
                    String string = this.b.toString();
                    v93 v93VarK = u93.this.c.k(string);
                    if (v93VarK == null || v93VarK.d()) {
                        throw new IllegalStateException("Calls to setForegroundAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
                    }
                    u93.this.b.a(string, this.c);
                    this.d.startService(androidx.work.impl.foreground.a.a(this.d, string, this.c));
                }
                this.a.o(null);
            } catch (Throwable th) {
                this.a.p(th);
            }
        }
    }

    public u93(WorkDatabase workDatabase, wj0 wj0Var, ou2 ou2Var) {
        this.b = wj0Var;
        this.a = ou2Var;
        this.c = workDatabase.workSpecDao();
    }

    @Override // defpackage.xj0
    public ListenableFuture a(Context context, UUID uuid, vj0 vj0Var) {
        xj2 xj2VarS = xj2.s();
        this.a.b(new a(xj2VarS, uuid, vj0Var, context));
        return xj2VarS;
    }
}
