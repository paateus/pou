package defpackage;

import android.content.Context;
import androidx.work.b;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ha3 implements fy1 {
    public static final String c = wa1.f("WorkProgressUpdater");
    public final WorkDatabase a;
    public final ou2 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Runnable {
        public final /* synthetic */ UUID a;
        public final /* synthetic */ b b;
        public final /* synthetic */ xj2 c;

        public a(UUID uuid, b bVar, xj2 xj2Var) {
            this.a = uuid;
            this.b = bVar;
            this.c = xj2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            ka3 ka3VarL;
            String string = this.a.toString();
            wa1 wa1VarC = wa1.c();
            String str = ha3.c;
            wa1VarC.a(str, String.format("Updating progress for %s (%s)", this.a, this.b), new Throwable[0]);
            ha3.this.a.beginTransaction();
            try {
                ka3VarL = ha3.this.a.workSpecDao().l(string);
            } finally {
                try {
                } finally {
                }
            }
            if (ka3VarL == null) {
                throw new IllegalStateException("Calls to setProgressAsync() must complete before a ListenableWorker signals completion of work by returning an instance of Result.");
            }
            if (ka3VarL.b == v93.RUNNING) {
                ha3.this.a.workProgressDao().b(new ea3(string, this.b));
            } else {
                wa1.c().h(str, String.format("Ignoring setProgressAsync(...). WorkSpec (%s) is not in a RUNNING state.", string), new Throwable[0]);
            }
            this.c.o(null);
            ha3.this.a.setTransactionSuccessful();
        }
    }

    public ha3(WorkDatabase workDatabase, ou2 ou2Var) {
        this.a = workDatabase;
        this.b = ou2Var;
    }

    @Override // defpackage.fy1
    public ListenableFuture a(Context context, UUID uuid, b bVar) {
        xj2 xj2VarS = xj2.s();
        this.b.b(new a(uuid, bVar, xj2VarS));
        return xj2VarS;
    }
}
