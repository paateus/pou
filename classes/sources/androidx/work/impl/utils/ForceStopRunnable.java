package androidx.work.impl.utils;

import android.app.ActivityManager;
import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.database.sqlite.SQLiteAccessPermException;
import android.database.sqlite.SQLiteCantOpenDatabaseException;
import android.database.sqlite.SQLiteConstraintException;
import android.database.sqlite.SQLiteDatabaseCorruptException;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.database.sqlite.SQLiteTableLockedException;
import android.os.Build;
import android.text.TextUtils;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import defpackage.au2;
import defpackage.br3;
import defpackage.fa3;
import defpackage.ka3;
import defpackage.la3;
import defpackage.px1;
import defpackage.s93;
import defpackage.v93;
import defpackage.wa1;
import defpackage.yn;
import defpackage.z62;
import defpackage.z93;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ForceStopRunnable implements Runnable {
    public static final String d = wa1.f("ForceStopRunnable");
    public static final long e = 315360000000L;
    public final Context a;
    public final z93 b;
    public int c = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class BroadcastReceiver extends android.content.BroadcastReceiver {
        public static final String a = wa1.f("ForceStopRunnable$Rcvr");

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent == null || !"ACTION_FORCE_STOP_RESCHEDULE".equals(intent.getAction())) {
                return;
            }
            wa1.c().g(a, "Rescheduling alarm that keeps track of force-stops.", new Throwable[0]);
            ForceStopRunnable.g(context);
        }
    }

    public ForceStopRunnable(Context context, z93 z93Var) {
        this.a = context.getApplicationContext();
        this.b = z93Var;
    }

    public static Intent c(Context context) {
        Intent intent = new Intent();
        intent.setComponent(new ComponentName(context, (Class<?>) BroadcastReceiver.class));
        intent.setAction("ACTION_FORCE_STOP_RESCHEDULE");
        return intent;
    }

    public static PendingIntent d(Context context, int i) {
        return PendingIntent.getBroadcast(context, -1, c(context), i);
    }

    public static void g(Context context) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent pendingIntentD = d(context, yn.b() ? 167772160 : 134217728);
        long jCurrentTimeMillis = System.currentTimeMillis() + e;
        if (alarmManager != null) {
            alarmManager.setExact(0, jCurrentTimeMillis, pendingIntentD);
        }
    }

    public boolean a() {
        boolean zI = au2.i(this.a, this.b);
        WorkDatabase workDatabaseO = this.b.o();
        la3 la3VarWorkSpecDao = workDatabaseO.workSpecDao();
        fa3 fa3VarWorkProgressDao = workDatabaseO.workProgressDao();
        workDatabaseO.beginTransaction();
        try {
            List<ka3> listH = la3VarWorkSpecDao.h();
            boolean z = (listH == null || listH.isEmpty()) ? false : true;
            if (z) {
                for (ka3 ka3Var : listH) {
                    la3VarWorkSpecDao.s(v93.ENQUEUED, ka3Var.a);
                    la3VarWorkSpecDao.b(ka3Var.a, -1L);
                }
            }
            fa3VarWorkProgressDao.c();
            workDatabaseO.setTransactionSuccessful();
            workDatabaseO.endTransaction();
            return z || zI;
        } catch (Throwable th) {
            workDatabaseO.endTransaction();
            throw th;
        }
    }

    public void b() {
        boolean zA = a();
        if (h()) {
            wa1.c().a(d, "Rescheduling Workers.", new Throwable[0]);
            this.b.s();
            this.b.l().c(false);
        } else if (e()) {
            wa1.c().a(d, "Application was force-stopped, rescheduling.", new Throwable[0]);
            this.b.s();
        } else if (zA) {
            wa1.c().a(d, "Found unfinished work, scheduling it.", new Throwable[0]);
            z62.b(this.b.i(), this.b.o(), this.b.n());
        }
    }

    public boolean e() {
        try {
            PendingIntent pendingIntentD = d(this.a, yn.b() ? 570425344 : 536870912);
            if (Build.VERSION.SDK_INT >= 30) {
                if (pendingIntentD != null) {
                    pendingIntentD.cancel();
                }
                List historicalProcessExitReasons = ((ActivityManager) this.a.getSystemService("activity")).getHistoricalProcessExitReasons(null, 0, 0);
                if (historicalProcessExitReasons != null && !historicalProcessExitReasons.isEmpty()) {
                    for (int i = 0; i < historicalProcessExitReasons.size(); i++) {
                        if (br3.a(historicalProcessExitReasons.get(i)).getReason() == 10) {
                            return true;
                        }
                    }
                }
            } else if (pendingIntentD == null) {
                g(this.a);
                return true;
            }
            return false;
        } catch (IllegalArgumentException e2) {
            e = e2;
            wa1.c().h(d, "Ignoring exception", e);
            return true;
        } catch (SecurityException e3) {
            e = e3;
            wa1.c().h(d, "Ignoring exception", e);
            return true;
        }
    }

    public boolean f() {
        a aVarI = this.b.i();
        if (TextUtils.isEmpty(aVarI.c())) {
            wa1.c().a(d, "The default process name was not specified.", new Throwable[0]);
            return true;
        }
        boolean zB = px1.b(this.a, aVarI);
        wa1.c().a(d, String.format("Is default app process = %s", Boolean.valueOf(zB)), new Throwable[0]);
        return zB;
    }

    public boolean h() {
        return this.b.l().a();
    }

    public void i(long j) throws InterruptedException {
        try {
            Thread.sleep(j);
        } catch (InterruptedException unused) {
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        int i;
        try {
            if (f()) {
                while (true) {
                    s93.e(this.a);
                    wa1.c().a(d, "Performing cleanup operations.", new Throwable[0]);
                    try {
                        b();
                        break;
                    } catch (SQLiteAccessPermException | SQLiteCantOpenDatabaseException | SQLiteConstraintException | SQLiteDatabaseCorruptException | SQLiteDatabaseLockedException | SQLiteTableLockedException e2) {
                        i = this.c + 1;
                        this.c = i;
                        if (i >= 3) {
                            wa1.c().b(d, "The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                            IllegalStateException illegalStateException = new IllegalStateException("The file system on the device is in a bad state. WorkManager cannot access the app's internal data store.", e2);
                            this.b.i().d();
                            throw illegalStateException;
                        }
                        wa1.c().a(d, String.format("Retrying after %s", Long.valueOf(i * 300)), e2);
                        i(this.c * 300);
                    }
                    wa1.c().a(d, String.format("Retrying after %s", Long.valueOf(i * 300)), e2);
                    i(this.c * 300);
                }
            }
        } finally {
            this.b.r();
        }
    }
}
