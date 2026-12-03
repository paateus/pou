package androidx.work.impl;

import android.content.Context;
import defpackage.gt2;
import defpackage.he1;
import defpackage.ow1;
import defpackage.xx0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class a {
    public static he1 a = new C0032a(1, 2);
    public static he1 b = new b(3, 4);
    public static he1 c = new c(4, 5);
    public static he1 d = new d(6, 7);
    public static he1 e = new e(7, 8);
    public static he1 f = new f(8, 9);
    public static he1 g = new g(11, 12);

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.work.impl.a$a, reason: collision with other inner class name */
    public class C0032a extends he1 {
        public C0032a(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gt2Var.y("INSERT INTO SystemIdInfo(work_spec_id, system_id) SELECT work_spec_id, alarm_id AS system_id FROM alarmInfo");
            gt2Var.y("DROP TABLE IF EXISTS alarmInfo");
            gt2Var.y("INSERT OR IGNORE INTO worktag(tag, work_spec_id) SELECT worker_class_name AS tag, id AS work_spec_id FROM workspec");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends he1 {
        public b(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("UPDATE workspec SET schedule_requested_at=0 WHERE state NOT IN (2, 3, 5) AND schedule_requested_at=-1 AND interval_duration<>0");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends he1 {
        public c(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("ALTER TABLE workspec ADD COLUMN `trigger_content_update_delay` INTEGER NOT NULL DEFAULT -1");
            gt2Var.y("ALTER TABLE workspec ADD COLUMN `trigger_max_content_delay` INTEGER NOT NULL DEFAULT -1");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends he1 {
        public d(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends he1 {
        public e(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `workspec` (`period_start_time`)");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f extends he1 {
        public f(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("ALTER TABLE workspec ADD COLUMN `run_in_foreground` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g extends he1 {
        public g(int i, int i2) {
            super(i, i2);
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("ALTER TABLE workspec ADD COLUMN `out_of_quota_policy` INTEGER NOT NULL DEFAULT 0");
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class h extends he1 {
        public final Context c;

        public h(Context context, int i, int i2) {
            super(i, i2);
            this.c = context;
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            if (this.b >= 10) {
                gt2Var.Z("INSERT OR REPLACE INTO `Preference` (`key`, `long_value`) VALUES (@key, @long_value)", new Object[]{"reschedule_needed", 1});
            } else {
                this.c.getSharedPreferences("androidx.work.util.preferences", 0).edit().putBoolean("reschedule_needed", true).apply();
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class i extends he1 {
        public final Context c;

        public i(Context context) {
            super(9, 10);
            this.c = context;
        }

        @Override // defpackage.he1
        public void a(gt2 gt2Var) {
            gt2Var.y("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            ow1.b(this.c, gt2Var);
            xx0.a(this.c, gt2Var);
        }
    }
}
