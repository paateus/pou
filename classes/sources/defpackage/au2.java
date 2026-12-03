package defpackage;

import android.app.job.JobInfo;
import android.app.job.JobScheduler;
import android.content.ComponentName;
import android.content.Context;
import android.os.PersistableBundle;
import android.text.TextUtils;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class au2 implements w62 {
    public static final String e = wa1.f("SystemJobScheduler");
    public final Context a;
    public final JobScheduler b;
    public final z93 c;
    public final zt2 d;

    public au2(Context context, z93 z93Var) {
        this(context, z93Var, (JobScheduler) context.getSystemService("jobscheduler"), new zt2(context));
    }

    public static void b(Context context) {
        List listG;
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        if (jobScheduler == null || (listG = g(context, jobScheduler)) == null || listG.isEmpty()) {
            return;
        }
        Iterator it = listG.iterator();
        while (it.hasNext()) {
            c(jobScheduler, ((JobInfo) it.next()).getId());
        }
    }

    public static void c(JobScheduler jobScheduler, int i) {
        try {
            jobScheduler.cancel(i);
        } catch (Throwable th) {
            wa1.c().b(e, String.format(Locale.getDefault(), "Exception while trying to cancel job (%d)", Integer.valueOf(i)), th);
        }
    }

    public static List f(Context context, JobScheduler jobScheduler, String str) {
        List<JobInfo> listG = g(context, jobScheduler);
        if (listG == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(2);
        for (JobInfo jobInfo : listG) {
            if (str.equals(h(jobInfo))) {
                arrayList.add(Integer.valueOf(jobInfo.getId()));
            }
        }
        return arrayList;
    }

    public static List g(Context context, JobScheduler jobScheduler) {
        List<JobInfo> allPendingJobs;
        try {
            allPendingJobs = jobScheduler.getAllPendingJobs();
        } catch (Throwable th) {
            wa1.c().b(e, "getAllPendingJobs() is not reliable on this device.", th);
            allPendingJobs = null;
        }
        if (allPendingJobs == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(allPendingJobs.size());
        ComponentName componentName = new ComponentName(context, (Class<?>) SystemJobService.class);
        for (JobInfo jobInfo : allPendingJobs) {
            if (componentName.equals(jobInfo.getService())) {
                arrayList.add(jobInfo);
            }
        }
        return arrayList;
    }

    public static String h(JobInfo jobInfo) {
        PersistableBundle extras = jobInfo.getExtras();
        if (extras == null) {
            return null;
        }
        try {
            if (extras.containsKey("EXTRA_WORK_SPEC_ID")) {
                return extras.getString("EXTRA_WORK_SPEC_ID");
            }
            return null;
        } catch (NullPointerException unused) {
            return null;
        }
    }

    public static boolean i(Context context, z93 z93Var) {
        JobScheduler jobScheduler = (JobScheduler) context.getSystemService("jobscheduler");
        List<JobInfo> listG = g(context, jobScheduler);
        List listA = z93Var.o().systemIdInfoDao().a();
        boolean z = false;
        HashSet hashSet = new HashSet(listG != null ? listG.size() : 0);
        if (listG != null && !listG.isEmpty()) {
            for (JobInfo jobInfo : listG) {
                String strH = h(jobInfo);
                if (TextUtils.isEmpty(strH)) {
                    c(jobScheduler, jobInfo.getId());
                } else {
                    hashSet.add(strH);
                }
            }
        }
        Iterator it = listA.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            if (!hashSet.contains((String) it.next())) {
                wa1.c().a(e, "Reconciling jobs", new Throwable[0]);
                z = true;
                break;
            }
        }
        if (!z) {
            return z;
        }
        WorkDatabase workDatabaseO = z93Var.o();
        workDatabaseO.beginTransaction();
        try {
            la3 la3VarWorkSpecDao = workDatabaseO.workSpecDao();
            Iterator it2 = listA.iterator();
            while (it2.hasNext()) {
                la3VarWorkSpecDao.b((String) it2.next(), -1L);
            }
            workDatabaseO.setTransactionSuccessful();
            workDatabaseO.endTransaction();
            return z;
        } catch (Throwable th) {
            workDatabaseO.endTransaction();
            throw th;
        }
    }

    @Override // defpackage.w62
    public boolean a() {
        return true;
    }

    @Override // defpackage.w62
    public void d(String str) {
        List listF = f(this.a, this.b, str);
        if (listF == null || listF.isEmpty()) {
            return;
        }
        Iterator it = listF.iterator();
        while (it.hasNext()) {
            c(this.b, ((Integer) it.next()).intValue());
        }
        this.c.o().systemIdInfoDao().d(str);
    }

    @Override // defpackage.w62
    public void e(ka3... ka3VarArr) {
        WorkDatabase workDatabaseO = this.c.o();
        xx0 xx0Var = new xx0(workDatabaseO);
        for (ka3 ka3Var : ka3VarArr) {
            workDatabaseO.beginTransaction();
            try {
                ka3 ka3VarL = workDatabaseO.workSpecDao().l(ka3Var.a);
                if (ka3VarL == null) {
                    wa1.c().h(e, "Skipping scheduling " + ka3Var.a + " because it's no longer in the DB", new Throwable[0]);
                    workDatabaseO.setTransactionSuccessful();
                } else if (ka3VarL.b != v93.ENQUEUED) {
                    wa1.c().h(e, "Skipping scheduling " + ka3Var.a + " because it is no longer enqueued", new Throwable[0]);
                    workDatabaseO.setTransactionSuccessful();
                } else {
                    rt2 rt2VarC = workDatabaseO.systemIdInfoDao().c(ka3Var.a);
                    int iD = rt2VarC != null ? rt2VarC.b : xx0Var.d(this.c.i().i(), this.c.i().g());
                    if (rt2VarC == null) {
                        this.c.o().systemIdInfoDao().b(new rt2(ka3Var.a, iD));
                    }
                    j(ka3Var, iD);
                    workDatabaseO.setTransactionSuccessful();
                }
            } finally {
                workDatabaseO.endTransaction();
            }
        }
    }

    public void j(ka3 ka3Var, int i) {
        JobInfo jobInfoA = this.d.a(ka3Var, i);
        wa1 wa1VarC = wa1.c();
        String str = e;
        wa1VarC.a(str, String.format("Scheduling work ID %s Job ID %s", ka3Var.a, Integer.valueOf(i)), new Throwable[0]);
        try {
            if (this.b.schedule(jobInfoA) == 0) {
                wa1.c().h(str, String.format("Unable to schedule work ID %s", ka3Var.a), new Throwable[0]);
                if (ka3Var.q && ka3Var.r == hn1.RUN_AS_NON_EXPEDITED_WORK_REQUEST) {
                    ka3Var.q = false;
                    wa1.c().a(str, String.format("Scheduling a non-expedited job (work ID %s)", ka3Var.a), new Throwable[0]);
                    j(ka3Var, i);
                }
            }
        } catch (IllegalStateException e2) {
            List listG = g(this.a, this.b);
            String str2 = String.format(Locale.getDefault(), "JobScheduler 100 job limit exceeded.  We count %d WorkManager jobs in JobScheduler; we have %d tracked jobs in our DB; our Configuration limit is %d.", Integer.valueOf(listG != null ? listG.size() : 0), Integer.valueOf(this.c.o().workSpecDao().f().size()), Integer.valueOf(this.c.i().h()));
            wa1.c().b(e, str2, new Throwable[0]);
            throw new IllegalStateException(str2, e2);
        } catch (Throwable th) {
            wa1.c().b(e, String.format("Unable to schedule %s", ka3Var), th);
        }
    }

    public au2(Context context, z93 z93Var, JobScheduler jobScheduler, zt2 zt2Var) {
        this.a = context;
        this.c = z93Var;
        this.b = jobScheduler;
        this.d = zt2Var;
    }
}
