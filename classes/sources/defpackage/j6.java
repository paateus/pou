package defpackage;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.a;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class j6 {
    public static final String a = wa1.f("Alarms");

    public static void a(Context context, z93 z93Var, String str) {
        st2 st2VarSystemIdInfoDao = z93Var.o().systemIdInfoDao();
        rt2 rt2VarC = st2VarSystemIdInfoDao.c(str);
        if (rt2VarC != null) {
            b(context, str, rt2VarC.b);
            wa1.c().a(a, String.format("Removing SystemIdInfo for workSpecId (%s)", str), new Throwable[0]);
            st2VarSystemIdInfoDao.d(str);
        }
    }

    public static void b(Context context, String str, int i) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, a.b(context, str), 603979776);
        if (service == null || alarmManager == null) {
            return;
        }
        wa1.c().a(a, String.format("Cancelling existing alarm with (workSpecId, systemId) (%s, %s)", str, Integer.valueOf(i)), new Throwable[0]);
        alarmManager.cancel(service);
    }

    public static void c(Context context, z93 z93Var, String str, long j) {
        WorkDatabase workDatabaseO = z93Var.o();
        st2 st2VarSystemIdInfoDao = workDatabaseO.systemIdInfoDao();
        rt2 rt2VarC = st2VarSystemIdInfoDao.c(str);
        if (rt2VarC != null) {
            b(context, str, rt2VarC.b);
            d(context, str, rt2VarC.b, j);
        } else {
            int iB = new xx0(workDatabaseO).b();
            st2VarSystemIdInfoDao.b(new rt2(str, iB));
            d(context, str, iB, j);
        }
    }

    public static void d(Context context, String str, int i, long j) {
        AlarmManager alarmManager = (AlarmManager) context.getSystemService("alarm");
        PendingIntent service = PendingIntent.getService(context, i, a.b(context, str), 201326592);
        if (alarmManager != null) {
            alarmManager.setExact(0, j, service);
        }
    }
}
