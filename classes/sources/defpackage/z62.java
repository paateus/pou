package defpackage;

import android.content.Context;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class z62 {
    public static final String a = wa1.f("Schedulers");

    public static w62 a(Context context, z93 z93Var) {
        au2 au2Var = new au2(context, z93Var);
        do1.a(context, SystemJobService.class, true);
        wa1.c().a(a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return au2Var;
    }

    public static void b(a aVar, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        la3 la3VarWorkSpecDao = workDatabase.workSpecDao();
        workDatabase.beginTransaction();
        try {
            List listE = la3VarWorkSpecDao.e(aVar.h());
            List listT = la3VarWorkSpecDao.t(200);
            if (listE != null && listE.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listE.iterator();
                while (it.hasNext()) {
                    la3VarWorkSpecDao.b(((ka3) it.next()).a, jCurrentTimeMillis);
                }
            }
            workDatabase.setTransactionSuccessful();
            workDatabase.endTransaction();
            if (listE != null && listE.size() > 0) {
                ka3[] ka3VarArr = (ka3[]) listE.toArray(new ka3[listE.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    w62 w62Var = (w62) it2.next();
                    if (w62Var.a()) {
                        w62Var.e(ka3VarArr);
                    }
                }
            }
            if (listT == null || listT.size() <= 0) {
                return;
            }
            ka3[] ka3VarArr2 = (ka3[]) listT.toArray(new ka3[listT.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                w62 w62Var2 = (w62) it3.next();
                if (!w62Var2.a()) {
                    w62Var2.e(ka3VarArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.endTransaction();
            throw th;
        }
    }
}
