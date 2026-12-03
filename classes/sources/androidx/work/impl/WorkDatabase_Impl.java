package androidx.work.impl;

import androidx.room.d;
import androidx.room.g;
import androidx.room.h;
import defpackage.ca3;
import defpackage.da3;
import defpackage.fa3;
import defpackage.ga3;
import defpackage.gt2;
import defpackage.ht2;
import defpackage.hu2;
import defpackage.i40;
import defpackage.j02;
import defpackage.k02;
import defpackage.la3;
import defpackage.ma3;
import defpackage.mw1;
import defpackage.nw1;
import defpackage.oa3;
import defpackage.pa3;
import defpackage.st2;
import defpackage.tt2;
import defpackage.y50;
import defpackage.z50;
import java.util.Arrays;
import java.util.HashMap;
import java.util.HashSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class WorkDatabase_Impl extends WorkDatabase {
    private volatile y50 _dependencyDao;
    private volatile mw1 _preferenceDao;
    private volatile j02 _rawWorkInfoDao;
    private volatile st2 _systemIdInfoDao;
    private volatile ca3 _workNameDao;
    private volatile fa3 _workProgressDao;
    private volatile la3 _workSpecDao;
    private volatile oa3 _workTagDao;

    public void clearAllTables() {
        super.assertNotMainThread();
        gt2 gt2VarF0 = super.getOpenHelper().f0();
        try {
            super.beginTransaction();
            gt2VarF0.y("PRAGMA defer_foreign_keys = TRUE");
            gt2VarF0.y("DELETE FROM `Dependency`");
            gt2VarF0.y("DELETE FROM `WorkSpec`");
            gt2VarF0.y("DELETE FROM `WorkTag`");
            gt2VarF0.y("DELETE FROM `SystemIdInfo`");
            gt2VarF0.y("DELETE FROM `WorkName`");
            gt2VarF0.y("DELETE FROM `WorkProgress`");
            gt2VarF0.y("DELETE FROM `Preference`");
            super.setTransactionSuccessful();
        } finally {
            super.endTransaction();
            gt2VarF0.g0("PRAGMA wal_checkpoint(FULL)").close();
            if (!gt2VarF0.v0()) {
                gt2VarF0.y("VACUUM");
            }
        }
    }

    @Override // androidx.room.g
    public d createInvalidationTracker() {
        return new d(this, new HashMap(0), new HashMap(0), "Dependency", "WorkSpec", "WorkTag", "SystemIdInfo", "WorkName", "WorkProgress", "Preference");
    }

    @Override // androidx.room.g
    public ht2 createOpenHelper(androidx.room.a aVar) {
        return aVar.a.a(ht2.b.a(aVar.b).c(aVar.c).b(new h(aVar, new a(12), "c103703e120ae8cc73c9248622f3cd1e", "49f946663a8deb7054212b8adda248c6")).a());
    }

    @Override // androidx.work.impl.WorkDatabase
    public y50 dependencyDao() {
        y50 y50Var;
        if (this._dependencyDao != null) {
            return this._dependencyDao;
        }
        synchronized (this) {
            try {
                if (this._dependencyDao == null) {
                    this._dependencyDao = new z50(this);
                }
                y50Var = this._dependencyDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return y50Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public mw1 preferenceDao() {
        mw1 mw1Var;
        if (this._preferenceDao != null) {
            return this._preferenceDao;
        }
        synchronized (this) {
            try {
                if (this._preferenceDao == null) {
                    this._preferenceDao = new nw1(this);
                }
                mw1Var = this._preferenceDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return mw1Var;
    }

    public j02 rawWorkInfoDao() {
        j02 j02Var;
        if (this._rawWorkInfoDao != null) {
            return this._rawWorkInfoDao;
        }
        synchronized (this) {
            try {
                if (this._rawWorkInfoDao == null) {
                    this._rawWorkInfoDao = new k02(this);
                }
                j02Var = this._rawWorkInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return j02Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public st2 systemIdInfoDao() {
        st2 st2Var;
        if (this._systemIdInfoDao != null) {
            return this._systemIdInfoDao;
        }
        synchronized (this) {
            try {
                if (this._systemIdInfoDao == null) {
                    this._systemIdInfoDao = new tt2(this);
                }
                st2Var = this._systemIdInfoDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return st2Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public ca3 workNameDao() {
        ca3 ca3Var;
        if (this._workNameDao != null) {
            return this._workNameDao;
        }
        synchronized (this) {
            try {
                if (this._workNameDao == null) {
                    this._workNameDao = new da3(this);
                }
                ca3Var = this._workNameDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return ca3Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public fa3 workProgressDao() {
        fa3 fa3Var;
        if (this._workProgressDao != null) {
            return this._workProgressDao;
        }
        synchronized (this) {
            try {
                if (this._workProgressDao == null) {
                    this._workProgressDao = new ga3(this);
                }
                fa3Var = this._workProgressDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return fa3Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public la3 workSpecDao() {
        la3 la3Var;
        if (this._workSpecDao != null) {
            return this._workSpecDao;
        }
        synchronized (this) {
            try {
                if (this._workSpecDao == null) {
                    this._workSpecDao = new ma3(this);
                }
                la3Var = this._workSpecDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return la3Var;
    }

    @Override // androidx.work.impl.WorkDatabase
    public oa3 workTagDao() {
        oa3 oa3Var;
        if (this._workTagDao != null) {
            return this._workTagDao;
        }
        synchronized (this) {
            try {
                if (this._workTagDao == null) {
                    this._workTagDao = new pa3(this);
                }
                oa3Var = this._workTagDao;
            } catch (Throwable th) {
                throw th;
            }
        }
        return oa3Var;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends h.a {
        public a(int i) {
            super(i);
        }

        @Override // androidx.room.h.a
        public void a(gt2 gt2Var) {
            gt2Var.y("CREATE TABLE IF NOT EXISTS `Dependency` (`work_spec_id` TEXT NOT NULL, `prerequisite_id` TEXT NOT NULL, PRIMARY KEY(`work_spec_id`, `prerequisite_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE , FOREIGN KEY(`prerequisite_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_Dependency_work_spec_id` ON `Dependency` (`work_spec_id`)");
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_Dependency_prerequisite_id` ON `Dependency` (`prerequisite_id`)");
            gt2Var.y("CREATE TABLE IF NOT EXISTS `WorkSpec` (`id` TEXT NOT NULL, `state` INTEGER NOT NULL, `worker_class_name` TEXT NOT NULL, `input_merger_class_name` TEXT, `input` BLOB NOT NULL, `output` BLOB NOT NULL, `initial_delay` INTEGER NOT NULL, `interval_duration` INTEGER NOT NULL, `flex_duration` INTEGER NOT NULL, `run_attempt_count` INTEGER NOT NULL, `backoff_policy` INTEGER NOT NULL, `backoff_delay_duration` INTEGER NOT NULL, `period_start_time` INTEGER NOT NULL, `minimum_retention_duration` INTEGER NOT NULL, `schedule_requested_at` INTEGER NOT NULL, `run_in_foreground` INTEGER NOT NULL, `out_of_quota_policy` INTEGER NOT NULL, `required_network_type` INTEGER, `requires_charging` INTEGER NOT NULL, `requires_device_idle` INTEGER NOT NULL, `requires_battery_not_low` INTEGER NOT NULL, `requires_storage_not_low` INTEGER NOT NULL, `trigger_content_update_delay` INTEGER NOT NULL, `trigger_max_content_delay` INTEGER NOT NULL, `content_uri_triggers` BLOB, PRIMARY KEY(`id`))");
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_WorkSpec_schedule_requested_at` ON `WorkSpec` (`schedule_requested_at`)");
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_WorkSpec_period_start_time` ON `WorkSpec` (`period_start_time`)");
            gt2Var.y("CREATE TABLE IF NOT EXISTS `WorkTag` (`tag` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`tag`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_WorkTag_work_spec_id` ON `WorkTag` (`work_spec_id`)");
            gt2Var.y("CREATE TABLE IF NOT EXISTS `SystemIdInfo` (`work_spec_id` TEXT NOT NULL, `system_id` INTEGER NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gt2Var.y("CREATE TABLE IF NOT EXISTS `WorkName` (`name` TEXT NOT NULL, `work_spec_id` TEXT NOT NULL, PRIMARY KEY(`name`, `work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gt2Var.y("CREATE INDEX IF NOT EXISTS `index_WorkName_work_spec_id` ON `WorkName` (`work_spec_id`)");
            gt2Var.y("CREATE TABLE IF NOT EXISTS `WorkProgress` (`work_spec_id` TEXT NOT NULL, `progress` BLOB NOT NULL, PRIMARY KEY(`work_spec_id`), FOREIGN KEY(`work_spec_id`) REFERENCES `WorkSpec`(`id`) ON UPDATE CASCADE ON DELETE CASCADE )");
            gt2Var.y("CREATE TABLE IF NOT EXISTS `Preference` (`key` TEXT NOT NULL, `long_value` INTEGER, PRIMARY KEY(`key`))");
            gt2Var.y("CREATE TABLE IF NOT EXISTS room_master_table (id INTEGER PRIMARY KEY,identity_hash TEXT)");
            gt2Var.y("INSERT OR REPLACE INTO room_master_table (id,identity_hash) VALUES(42, 'c103703e120ae8cc73c9248622f3cd1e')");
        }

        @Override // androidx.room.h.a
        public void b(gt2 gt2Var) {
            gt2Var.y("DROP TABLE IF EXISTS `Dependency`");
            gt2Var.y("DROP TABLE IF EXISTS `WorkSpec`");
            gt2Var.y("DROP TABLE IF EXISTS `WorkTag`");
            gt2Var.y("DROP TABLE IF EXISTS `SystemIdInfo`");
            gt2Var.y("DROP TABLE IF EXISTS `WorkName`");
            gt2Var.y("DROP TABLE IF EXISTS `WorkProgress`");
            gt2Var.y("DROP TABLE IF EXISTS `Preference`");
            if (((g) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((g) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((g.b) ((g) WorkDatabase_Impl.this).mCallbacks.get(i)).b(gt2Var);
                }
            }
        }

        @Override // androidx.room.h.a
        public void c(gt2 gt2Var) {
            if (((g) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((g) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((g.b) ((g) WorkDatabase_Impl.this).mCallbacks.get(i)).a(gt2Var);
                }
            }
        }

        @Override // androidx.room.h.a
        public void d(gt2 gt2Var) {
            ((g) WorkDatabase_Impl.this).mDatabase = gt2Var;
            gt2Var.y("PRAGMA foreign_keys = ON");
            WorkDatabase_Impl.this.internalInitInvalidationTracker(gt2Var);
            if (((g) WorkDatabase_Impl.this).mCallbacks != null) {
                int size = ((g) WorkDatabase_Impl.this).mCallbacks.size();
                for (int i = 0; i < size; i++) {
                    ((g.b) ((g) WorkDatabase_Impl.this).mCallbacks.get(i)).c(gt2Var);
                }
            }
        }

        @Override // androidx.room.h.a
        public void f(gt2 gt2Var) {
            i40.a(gt2Var);
        }

        @Override // androidx.room.h.a
        public h.b g(gt2 gt2Var) {
            HashMap map = new HashMap(2);
            map.put("work_spec_id", new hu2.a("work_spec_id", "TEXT", true, 1, null, 1));
            map.put("prerequisite_id", new hu2.a("prerequisite_id", "TEXT", true, 2, null, 1));
            HashSet hashSet = new HashSet(2);
            hashSet.add(new hu2.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hashSet.add(new hu2.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("prerequisite_id"), Arrays.asList("id")));
            HashSet hashSet2 = new HashSet(2);
            hashSet2.add(new hu2.d("index_Dependency_work_spec_id", false, Arrays.asList("work_spec_id")));
            hashSet2.add(new hu2.d("index_Dependency_prerequisite_id", false, Arrays.asList("prerequisite_id")));
            hu2 hu2Var = new hu2("Dependency", map, hashSet, hashSet2);
            hu2 hu2VarA = hu2.a(gt2Var, "Dependency");
            if (!hu2Var.equals(hu2VarA)) {
                return new h.b(false, "Dependency(androidx.work.impl.model.Dependency).\n Expected:\n" + hu2Var + "\n Found:\n" + hu2VarA);
            }
            HashMap map2 = new HashMap(25);
            map2.put("id", new hu2.a("id", "TEXT", true, 1, null, 1));
            map2.put("state", new hu2.a("state", "INTEGER", true, 0, null, 1));
            map2.put("worker_class_name", new hu2.a("worker_class_name", "TEXT", true, 0, null, 1));
            map2.put("input_merger_class_name", new hu2.a("input_merger_class_name", "TEXT", false, 0, null, 1));
            map2.put("input", new hu2.a("input", "BLOB", true, 0, null, 1));
            map2.put("output", new hu2.a("output", "BLOB", true, 0, null, 1));
            map2.put("initial_delay", new hu2.a("initial_delay", "INTEGER", true, 0, null, 1));
            map2.put("interval_duration", new hu2.a("interval_duration", "INTEGER", true, 0, null, 1));
            map2.put("flex_duration", new hu2.a("flex_duration", "INTEGER", true, 0, null, 1));
            map2.put("run_attempt_count", new hu2.a("run_attempt_count", "INTEGER", true, 0, null, 1));
            map2.put("backoff_policy", new hu2.a("backoff_policy", "INTEGER", true, 0, null, 1));
            map2.put("backoff_delay_duration", new hu2.a("backoff_delay_duration", "INTEGER", true, 0, null, 1));
            map2.put("period_start_time", new hu2.a("period_start_time", "INTEGER", true, 0, null, 1));
            map2.put("minimum_retention_duration", new hu2.a("minimum_retention_duration", "INTEGER", true, 0, null, 1));
            map2.put("schedule_requested_at", new hu2.a("schedule_requested_at", "INTEGER", true, 0, null, 1));
            map2.put("run_in_foreground", new hu2.a("run_in_foreground", "INTEGER", true, 0, null, 1));
            map2.put("out_of_quota_policy", new hu2.a("out_of_quota_policy", "INTEGER", true, 0, null, 1));
            map2.put("required_network_type", new hu2.a("required_network_type", "INTEGER", false, 0, null, 1));
            map2.put("requires_charging", new hu2.a("requires_charging", "INTEGER", true, 0, null, 1));
            map2.put("requires_device_idle", new hu2.a("requires_device_idle", "INTEGER", true, 0, null, 1));
            map2.put("requires_battery_not_low", new hu2.a("requires_battery_not_low", "INTEGER", true, 0, null, 1));
            map2.put("requires_storage_not_low", new hu2.a("requires_storage_not_low", "INTEGER", true, 0, null, 1));
            map2.put("trigger_content_update_delay", new hu2.a("trigger_content_update_delay", "INTEGER", true, 0, null, 1));
            map2.put("trigger_max_content_delay", new hu2.a("trigger_max_content_delay", "INTEGER", true, 0, null, 1));
            map2.put("content_uri_triggers", new hu2.a("content_uri_triggers", "BLOB", false, 0, null, 1));
            HashSet hashSet3 = new HashSet(0);
            HashSet hashSet4 = new HashSet(2);
            hashSet4.add(new hu2.d("index_WorkSpec_schedule_requested_at", false, Arrays.asList("schedule_requested_at")));
            hashSet4.add(new hu2.d("index_WorkSpec_period_start_time", false, Arrays.asList("period_start_time")));
            hu2 hu2Var2 = new hu2("WorkSpec", map2, hashSet3, hashSet4);
            hu2 hu2VarA2 = hu2.a(gt2Var, "WorkSpec");
            if (!hu2Var2.equals(hu2VarA2)) {
                return new h.b(false, "WorkSpec(androidx.work.impl.model.WorkSpec).\n Expected:\n" + hu2Var2 + "\n Found:\n" + hu2VarA2);
            }
            HashMap map3 = new HashMap(2);
            map3.put("tag", new hu2.a("tag", "TEXT", true, 1, null, 1));
            map3.put("work_spec_id", new hu2.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet5 = new HashSet(1);
            hashSet5.add(new hu2.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet6 = new HashSet(1);
            hashSet6.add(new hu2.d("index_WorkTag_work_spec_id", false, Arrays.asList("work_spec_id")));
            hu2 hu2Var3 = new hu2("WorkTag", map3, hashSet5, hashSet6);
            hu2 hu2VarA3 = hu2.a(gt2Var, "WorkTag");
            if (!hu2Var3.equals(hu2VarA3)) {
                return new h.b(false, "WorkTag(androidx.work.impl.model.WorkTag).\n Expected:\n" + hu2Var3 + "\n Found:\n" + hu2VarA3);
            }
            HashMap map4 = new HashMap(2);
            map4.put("work_spec_id", new hu2.a("work_spec_id", "TEXT", true, 1, null, 1));
            map4.put("system_id", new hu2.a("system_id", "INTEGER", true, 0, null, 1));
            HashSet hashSet7 = new HashSet(1);
            hashSet7.add(new hu2.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hu2 hu2Var4 = new hu2("SystemIdInfo", map4, hashSet7, new HashSet(0));
            hu2 hu2VarA4 = hu2.a(gt2Var, "SystemIdInfo");
            if (!hu2Var4.equals(hu2VarA4)) {
                return new h.b(false, "SystemIdInfo(androidx.work.impl.model.SystemIdInfo).\n Expected:\n" + hu2Var4 + "\n Found:\n" + hu2VarA4);
            }
            HashMap map5 = new HashMap(2);
            map5.put("name", new hu2.a("name", "TEXT", true, 1, null, 1));
            map5.put("work_spec_id", new hu2.a("work_spec_id", "TEXT", true, 2, null, 1));
            HashSet hashSet8 = new HashSet(1);
            hashSet8.add(new hu2.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            HashSet hashSet9 = new HashSet(1);
            hashSet9.add(new hu2.d("index_WorkName_work_spec_id", false, Arrays.asList("work_spec_id")));
            hu2 hu2Var5 = new hu2("WorkName", map5, hashSet8, hashSet9);
            hu2 hu2VarA5 = hu2.a(gt2Var, "WorkName");
            if (!hu2Var5.equals(hu2VarA5)) {
                return new h.b(false, "WorkName(androidx.work.impl.model.WorkName).\n Expected:\n" + hu2Var5 + "\n Found:\n" + hu2VarA5);
            }
            HashMap map6 = new HashMap(2);
            map6.put("work_spec_id", new hu2.a("work_spec_id", "TEXT", true, 1, null, 1));
            map6.put("progress", new hu2.a("progress", "BLOB", true, 0, null, 1));
            HashSet hashSet10 = new HashSet(1);
            hashSet10.add(new hu2.b("WorkSpec", "CASCADE", "CASCADE", Arrays.asList("work_spec_id"), Arrays.asList("id")));
            hu2 hu2Var6 = new hu2("WorkProgress", map6, hashSet10, new HashSet(0));
            hu2 hu2VarA6 = hu2.a(gt2Var, "WorkProgress");
            if (!hu2Var6.equals(hu2VarA6)) {
                return new h.b(false, "WorkProgress(androidx.work.impl.model.WorkProgress).\n Expected:\n" + hu2Var6 + "\n Found:\n" + hu2VarA6);
            }
            HashMap map7 = new HashMap(2);
            map7.put("key", new hu2.a("key", "TEXT", true, 1, null, 1));
            map7.put("long_value", new hu2.a("long_value", "INTEGER", false, 0, null, 1));
            hu2 hu2Var7 = new hu2("Preference", map7, new HashSet(0), new HashSet(0));
            hu2 hu2VarA7 = hu2.a(gt2Var, "Preference");
            if (hu2Var7.equals(hu2VarA7)) {
                return new h.b(true, null);
            }
            return new h.b(false, "Preference(androidx.work.impl.model.Preference).\n Expected:\n" + hu2Var7 + "\n Found:\n" + hu2VarA7);
        }

        @Override // androidx.room.h.a
        public void e(gt2 gt2Var) {
        }
    }
}
