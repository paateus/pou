package defpackage;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.work.impl.WorkDatabase;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class ow1 {
    public final WorkDatabase a;

    public ow1(WorkDatabase workDatabase) {
        this.a = workDatabase;
    }

    public static void b(Context context, gt2 gt2Var) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("androidx.work.util.preferences", 0);
        if (sharedPreferences.contains("reschedule_needed") || sharedPreferences.contains("last_cancel_all_time_ms")) {
            long j = sharedPreferences.getLong("last_cancel_all_time_ms", 0L);
            long j2 = sharedPreferences.getBoolean("reschedule_needed", false) ? 1L : 0L;
            gt2Var.q();
            try {
                gt2Var.Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"last_cancel_all_time_ms", Long.valueOf(j)});
                gt2Var.Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", Long.valueOf(j2)});
                sharedPreferences.edit().clear().apply();
                gt2Var.X();
            } finally {
                gt2Var.l0();
            }
        }
    }

    public boolean a() {
        Long lA = this.a.preferenceDao().a("reschedule_needed");
        return lA != null && lA.longValue() == 1;
    }

    public void c(boolean z) {
        this.a.preferenceDao().b(new lw1("reschedule_needed", z));
    }
}
