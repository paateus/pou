package defpackage;

import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class wq2 implements Runnable {
    public static final String d = wa1.f("StopWorkRunnable");
    public final z93 a;
    public final String b;
    public final boolean c;

    public wq2(z93 z93Var, String str, boolean z) {
        this.a = z93Var;
        this.b = str;
        this.c = z;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zO;
        WorkDatabase workDatabaseO = this.a.o();
        qx1 qx1VarM = this.a.m();
        la3 la3VarWorkSpecDao = workDatabaseO.workSpecDao();
        workDatabaseO.beginTransaction();
        try {
            boolean zH = qx1VarM.h(this.b);
            if (this.c) {
                zO = this.a.m().n(this.b);
            } else {
                if (!zH && la3VarWorkSpecDao.k(this.b) == v93.RUNNING) {
                    la3VarWorkSpecDao.s(v93.ENQUEUED, this.b);
                }
                zO = this.a.m().o(this.b);
            }
            wa1.c().a(d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.b, Boolean.valueOf(zO)), new Throwable[0]);
            workDatabaseO.setTransactionSuccessful();
            workDatabaseO.endTransaction();
        } catch (Throwable th) {
            workDatabaseO.endTransaction();
            throw th;
        }
    }
}
