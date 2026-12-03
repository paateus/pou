package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class xx0 {
    public final WorkDatabase a;

    public xx0(WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void a(Context context, gt2 gt2Var) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.id", 0);
        if (sharedPreferences.contains("next_job_scheduler_id") || sharedPreferences.contains("next_job_scheduler_id")) {
            int i = sharedPreferences.getInt("next_job_scheduler_id", 0);
            int i2 = sharedPreferences.getInt("next_alarm_manager_id", 0);
            gt2Var.q();
            try {
                gt2Var.Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_job_scheduler_id", Integer.valueOf(i)});
                gt2Var.Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"next_alarm_manager_id", Integer.valueOf(i2)});
                sharedPreferences.edit().clear().apply();
                gt2Var.X();
            } finally {
                gt2Var.l0();
            }
        }
    }

    public int b() {
        int iC;
        synchronized (xx0.class) {
            iC = c("next_alarm_manager_id");
        }
        return iC;
    }

    public final int c(String str) {
        this.a.beginTransaction();
        try {
            Long lA = this.a.preferenceDao().a(str);
            int i = 0;
            int iIntValue = lA != null ? lA.intValue() : 0;
            if (iIntValue != Integer.MAX_VALUE) {
                i = iIntValue + 1;
            }
            e(str, i);
            this.a.setTransactionSuccessful();
            this.a.endTransaction();
            return iIntValue;
        } catch (Throwable th) {
            this.a.endTransaction();
            throw th;
        }
    }

    public int d(int i, int i2) {
        synchronized (xx0.class) {
            int iC = c("next_job_scheduler_id");
            if (iC < i || iC > i2) {
                e("next_job_scheduler_id", i + 1);
            } else {
                i = iC;
            }
        }
        return i;
    }

    public final void e(String str, int i) {
        this.a.preferenceDao().b(new lw1(str, i));
    }
}
