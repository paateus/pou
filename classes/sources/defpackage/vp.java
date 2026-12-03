package defpackage;

import androidx.work.impl.WorkDatabase;
import defpackage.zm1;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class vp implements Runnable {
    public final an1 a = new an1();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends vp {
        public final /* synthetic */ z93 b;
        public final /* synthetic */ UUID c;

        public a(z93 z93Var, UUID uuid) {
            this.b = z93Var;
            this.c = uuid;
        }

        @Override // defpackage.vp
        public void h() {
            WorkDatabase workDatabaseO = this.b.o();
            workDatabaseO.beginTransaction();
            try {
                a(this.b, this.c.toString());
                workDatabaseO.setTransactionSuccessful();
                workDatabaseO.endTransaction();
                g(this.b);
            } catch (Throwable th) {
                workDatabaseO.endTransaction();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends vp {
        public final /* synthetic */ z93 b;
        public final /* synthetic */ String c;

        public b(z93 z93Var, String str) {
            this.b = z93Var;
            this.c = str;
        }

        @Override // defpackage.vp
        public void h() {
            WorkDatabase workDatabaseO = this.b.o();
            workDatabaseO.beginTransaction();
            try {
                Iterator it = workDatabaseO.workSpecDao().o(this.c).iterator();
                while (it.hasNext()) {
                    a(this.b, (String) it.next());
                }
                workDatabaseO.setTransactionSuccessful();
                workDatabaseO.endTransaction();
                g(this.b);
            } catch (Throwable th) {
                workDatabaseO.endTransaction();
                throw th;
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends vp {
        public final /* synthetic */ z93 b;
        public final /* synthetic */ String c;
        public final /* synthetic */ boolean d;

        public c(z93 z93Var, String str, boolean z) {
            this.b = z93Var;
            this.c = str;
            this.d = z;
        }

        @Override // defpackage.vp
        public void h() {
            WorkDatabase workDatabaseO = this.b.o();
            workDatabaseO.beginTransaction();
            try {
                Iterator it = workDatabaseO.workSpecDao().j(this.c).iterator();
                while (it.hasNext()) {
                    a(this.b, (String) it.next());
                }
                workDatabaseO.setTransactionSuccessful();
                workDatabaseO.endTransaction();
                if (this.d) {
                    g(this.b);
                }
            } catch (Throwable th) {
                workDatabaseO.endTransaction();
                throw th;
            }
        }
    }

    public static vp b(UUID uuid, z93 z93Var) {
        return new a(z93Var, uuid);
    }

    public static vp c(String str, z93 z93Var, boolean z) {
        return new c(z93Var, str, z);
    }

    public static vp d(String str, z93 z93Var) {
        return new b(z93Var, str);
    }

    public void a(z93 z93Var, String str) {
        f(z93Var.o(), str);
        z93Var.m().l(str);
        Iterator it = z93Var.n().iterator();
        while (it.hasNext()) {
            ((w62) it.next()).d(str);
        }
    }

    public zm1 e() {
        return this.a;
    }

    public final void f(WorkDatabase workDatabase, String str) {
        la3 la3VarWorkSpecDao = workDatabase.workSpecDao();
        y50 y50VarDependencyDao = workDatabase.dependencyDao();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            v93 v93VarK = la3VarWorkSpecDao.k(str2);
            if (v93VarK != v93.SUCCEEDED && v93VarK != v93.FAILED) {
                la3VarWorkSpecDao.s(v93.CANCELLED, str2);
            }
            linkedList.addAll(y50VarDependencyDao.b(str2));
        }
    }

    public void g(z93 z93Var) {
        z62.b(z93Var.i(), z93Var.o(), z93Var.n());
    }

    public abstract void h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            h();
            this.a.a(zm1.a);
        } catch (Throwable th) {
            this.a.a(new zm1.b.a(th));
        }
    }
}
