package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import defpackage.ca3;
import defpackage.ka3;
import defpackage.la3;
import defpackage.oa3;
import defpackage.rt2;
import defpackage.st2;
import defpackage.wa1;
import defpackage.z93;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class DiagnosticsWorker extends Worker {
    public static final String b = wa1.f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    public static String c(ka3 ka3Var, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", ka3Var.a, ka3Var.c, num, ka3Var.b.name(), str, str2);
    }

    public static String d(ca3 ca3Var, oa3 oa3Var, st2 st2Var, List list) {
        StringBuilder sb = new StringBuilder();
        sb.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ka3 ka3Var = (ka3) it.next();
            rt2 rt2VarC = st2Var.c(ka3Var.a);
            sb.append(c(ka3Var, TextUtils.join(",", ca3Var.b(ka3Var.a)), rt2VarC != null ? Integer.valueOf(rt2VarC.b) : null, TextUtils.join(",", oa3Var.b(ka3Var.a))));
        }
        return sb.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.a a() {
        WorkDatabase workDatabaseO = z93.k(getApplicationContext()).o();
        la3 la3VarWorkSpecDao = workDatabaseO.workSpecDao();
        ca3 ca3VarWorkNameDao = workDatabaseO.workNameDao();
        oa3 oa3VarWorkTagDao = workDatabaseO.workTagDao();
        st2 st2VarSystemIdInfoDao = workDatabaseO.systemIdInfoDao();
        List listD = la3VarWorkSpecDao.d(System.currentTimeMillis() - 86400000);
        List listH = la3VarWorkSpecDao.h();
        List listT = la3VarWorkSpecDao.t(200);
        if (listD != null && !listD.isEmpty()) {
            wa1 wa1VarC = wa1.c();
            String str = b;
            wa1VarC.d(str, "Recently completed work:\n\n", new Throwable[0]);
            wa1.c().d(str, d(ca3VarWorkNameDao, oa3VarWorkTagDao, st2VarSystemIdInfoDao, listD), new Throwable[0]);
        }
        if (listH != null && !listH.isEmpty()) {
            wa1 wa1VarC2 = wa1.c();
            String str2 = b;
            wa1VarC2.d(str2, "Running work:\n\n", new Throwable[0]);
            wa1.c().d(str2, d(ca3VarWorkNameDao, oa3VarWorkTagDao, st2VarSystemIdInfoDao, listH), new Throwable[0]);
        }
        if (listT != null && !listT.isEmpty()) {
            wa1 wa1VarC3 = wa1.c();
            String str3 = b;
            wa1VarC3.d(str3, "Enqueued work:\n\n", new Throwable[0]);
            wa1.c().d(str3, d(ca3VarWorkNameDao, oa3VarWorkTagDao, st2VarSystemIdInfoDao, listT), new Throwable[0]);
        }
        return ListenableWorker.a.c();
    }
}
