package defpackage;

import android.database.Cursor;
import defpackage.ka3;
import java.util.ArrayList;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ma3 implements la3 {
    public final androidx.room.g a;
    public final gc0 b;
    public final jk2 c;
    public final jk2 d;
    public final jk2 e;
    public final jk2 f;
    public final jk2 g;
    public final jk2 h;
    public final jk2 i;
    public final jk2 j;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a extends gc0 {
        public a(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "INSERT OR IGNORE INTO `WorkSpec` (`id`,`state`,`worker_class_name`,`input_merger_class_name`,`input`,`output`,`initial_delay`,`interval_duration`,`flex_duration`,`run_attempt_count`,`backoff_policy`,`backoff_delay_duration`,`period_start_time`,`minimum_retention_duration`,`schedule_requested_at`,`run_in_foreground`,`out_of_quota_policy`,`required_network_type`,`requires_charging`,`requires_device_idle`,`requires_battery_not_low`,`requires_storage_not_low`,`trigger_content_update_delay`,`trigger_max_content_delay`,`content_uri_triggers`) VALUES (?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
        }

        @Override // defpackage.gc0
        /* renamed from: i, reason: merged with bridge method [inline-methods] */
        public void g(kt2 kt2Var, ka3 ka3Var) throws Throwable {
            String str = ka3Var.a;
            if (str == null) {
                kt2Var.s0(1);
            } else {
                kt2Var.z(1, str);
            }
            kt2Var.V(2, ra3.j(ka3Var.b));
            String str2 = ka3Var.c;
            if (str2 == null) {
                kt2Var.s0(3);
            } else {
                kt2Var.z(3, str2);
            }
            String str3 = ka3Var.d;
            if (str3 == null) {
                kt2Var.s0(4);
            } else {
                kt2Var.z(4, str3);
            }
            byte[] bArrM = androidx.work.b.m(ka3Var.e);
            if (bArrM == null) {
                kt2Var.s0(5);
            } else {
                kt2Var.b0(5, bArrM);
            }
            byte[] bArrM2 = androidx.work.b.m(ka3Var.f);
            if (bArrM2 == null) {
                kt2Var.s0(6);
            } else {
                kt2Var.b0(6, bArrM2);
            }
            kt2Var.V(7, ka3Var.g);
            kt2Var.V(8, ka3Var.h);
            kt2Var.V(9, ka3Var.i);
            kt2Var.V(10, ka3Var.k);
            kt2Var.V(11, ra3.a(ka3Var.l));
            kt2Var.V(12, ka3Var.m);
            kt2Var.V(13, ka3Var.n);
            kt2Var.V(14, ka3Var.o);
            kt2Var.V(15, ka3Var.p);
            kt2Var.V(16, ka3Var.q ? 1L : 0L);
            kt2Var.V(17, ra3.i(ka3Var.r));
            nz nzVar = ka3Var.j;
            if (nzVar == null) {
                kt2Var.s0(18);
                kt2Var.s0(19);
                kt2Var.s0(20);
                kt2Var.s0(21);
                kt2Var.s0(22);
                kt2Var.s0(23);
                kt2Var.s0(24);
                kt2Var.s0(25);
                return;
            }
            kt2Var.V(18, ra3.h(nzVar.b()));
            kt2Var.V(19, nzVar.g() ? 1L : 0L);
            kt2Var.V(20, nzVar.h() ? 1L : 0L);
            kt2Var.V(21, nzVar.f() ? 1L : 0L);
            kt2Var.V(22, nzVar.i() ? 1L : 0L);
            kt2Var.V(23, nzVar.c());
            kt2Var.V(24, nzVar.d());
            byte[] bArrC = ra3.c(nzVar.a());
            if (bArrC == null) {
                kt2Var.s0(25);
            } else {
                kt2Var.b0(25, bArrC);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends jk2 {
        public b(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "DELETE FROM workspec WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class c extends jk2 {
        public c(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "UPDATE workspec SET output=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class d extends jk2 {
        public d(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "UPDATE workspec SET period_start_time=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class e extends jk2 {
        public e(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "UPDATE workspec SET run_attempt_count=run_attempt_count+1 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class f extends jk2 {
        public f(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "UPDATE workspec SET run_attempt_count=0 WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class g extends jk2 {
        public g(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=? WHERE id=?";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class h extends jk2 {
        public h(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "UPDATE workspec SET schedule_requested_at=-1 WHERE state NOT IN (2, 3, 5)";
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class i extends jk2 {
        public i(androidx.room.g gVar) {
            super(gVar);
        }

        @Override // defpackage.jk2
        public String d() {
            return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
        }
    }

    public ma3(androidx.room.g gVar) {
        this.a = gVar;
        this.b = new a(gVar);
        this.c = new b(gVar);
        this.d = new c(gVar);
        this.e = new d(gVar);
        this.f = new e(gVar);
        this.g = new f(gVar);
        this.h = new g(gVar);
        this.i = new h(gVar);
        this.j = new i(gVar);
    }

    @Override // defpackage.la3
    public void a(String str) {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.c.a();
        if (str == null) {
            kt2VarA.s0(1);
        } else {
            kt2VarA.z(1, str);
        }
        this.a.beginTransaction();
        try {
            kt2VarA.C();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.c.f(kt2VarA);
        }
    }

    @Override // defpackage.la3
    public int b(String str, long j) {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.h.a();
        kt2VarA.V(1, j);
        if (str == null) {
            kt2VarA.s0(2);
        } else {
            kt2VarA.z(2, str);
        }
        this.a.beginTransaction();
        try {
            int iC = kt2VarA.C();
            this.a.setTransactionSuccessful();
            return iC;
        } finally {
            this.a.endTransaction();
            this.h.f(kt2VarA);
        }
    }

    @Override // defpackage.la3
    public List c(String str) {
        j42 j42VarC = j42.c("SELECT id, state FROM workspec WHERE id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            int iB = y30.b(cursorB, "id");
            int iB2 = y30.b(cursorB, "state");
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                ka3.b bVar = new ka3.b();
                bVar.a = cursorB.getString(iB);
                bVar.b = ra3.g(cursorB.getInt(iB2));
                arrayList.add(bVar);
            }
            return arrayList;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.la3
    public List d(long j) throws Throwable {
        j42 j42Var;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int iB8;
        int iB9;
        int iB10;
        int iB11;
        int iB12;
        int iB13;
        int iB14;
        j42 j42VarC = j42.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE period_start_time >= ? AND state IN (2, 3, 5) ORDER BY period_start_time DESC", 1);
        j42VarC.V(1, j);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            iB = y30.b(cursorB, "required_network_type");
            iB2 = y30.b(cursorB, "requires_charging");
            iB3 = y30.b(cursorB, "requires_device_idle");
            iB4 = y30.b(cursorB, "requires_battery_not_low");
            iB5 = y30.b(cursorB, "requires_storage_not_low");
            iB6 = y30.b(cursorB, "trigger_content_update_delay");
            iB7 = y30.b(cursorB, "trigger_max_content_delay");
            iB8 = y30.b(cursorB, "content_uri_triggers");
            iB9 = y30.b(cursorB, "id");
            iB10 = y30.b(cursorB, "state");
            iB11 = y30.b(cursorB, "worker_class_name");
            iB12 = y30.b(cursorB, "input_merger_class_name");
            iB13 = y30.b(cursorB, "input");
            iB14 = y30.b(cursorB, "output");
            j42Var = j42VarC;
        } catch (Throwable th) {
            th = th;
            j42Var = j42VarC;
        }
        try {
            int iB15 = y30.b(cursorB, "initial_delay");
            int iB16 = y30.b(cursorB, "interval_duration");
            int iB17 = y30.b(cursorB, "flex_duration");
            int iB18 = y30.b(cursorB, "run_attempt_count");
            int iB19 = y30.b(cursorB, "backoff_policy");
            int iB20 = y30.b(cursorB, "backoff_delay_duration");
            int iB21 = y30.b(cursorB, "period_start_time");
            int iB22 = y30.b(cursorB, "minimum_retention_duration");
            int iB23 = y30.b(cursorB, "schedule_requested_at");
            int iB24 = y30.b(cursorB, "run_in_foreground");
            int iB25 = y30.b(cursorB, "out_of_quota_policy");
            int i2 = iB14;
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.getString(iB9);
                int i3 = iB9;
                String string2 = cursorB.getString(iB11);
                int i4 = iB11;
                nz nzVar = new nz();
                int i5 = iB;
                nzVar.k(ra3.e(cursorB.getInt(iB)));
                nzVar.m(cursorB.getInt(iB2) != 0);
                nzVar.n(cursorB.getInt(iB3) != 0);
                nzVar.l(cursorB.getInt(iB4) != 0);
                nzVar.o(cursorB.getInt(iB5) != 0);
                int i6 = iB2;
                int i7 = iB3;
                nzVar.p(cursorB.getLong(iB6));
                nzVar.q(cursorB.getLong(iB7));
                nzVar.j(ra3.b(cursorB.getBlob(iB8)));
                ka3 ka3Var = new ka3(string, string2);
                ka3Var.b = ra3.g(cursorB.getInt(iB10));
                ka3Var.d = cursorB.getString(iB12);
                ka3Var.e = androidx.work.b.g(cursorB.getBlob(iB13));
                int i8 = i2;
                ka3Var.f = androidx.work.b.g(cursorB.getBlob(i8));
                int i9 = iB15;
                int i10 = iB4;
                int i11 = iB5;
                ka3Var.g = cursorB.getLong(i9);
                int i12 = iB16;
                int i13 = iB6;
                ka3Var.h = cursorB.getLong(i12);
                int i14 = iB17;
                ka3Var.i = cursorB.getLong(i14);
                int i15 = iB18;
                ka3Var.k = cursorB.getInt(i15);
                int i16 = iB19;
                ka3Var.l = ra3.d(cursorB.getInt(i16));
                iB18 = i15;
                int i17 = iB20;
                ka3Var.m = cursorB.getLong(i17);
                int i18 = iB21;
                ka3Var.n = cursorB.getLong(i18);
                int i19 = iB22;
                ka3Var.o = cursorB.getLong(i19);
                int i20 = iB23;
                ka3Var.p = cursorB.getLong(i20);
                int i21 = iB24;
                ka3Var.q = cursorB.getInt(i21) != 0;
                int i22 = iB25;
                ka3Var.r = ra3.f(cursorB.getInt(i22));
                ka3Var.j = nzVar;
                arrayList.add(ka3Var);
                iB6 = i13;
                iB16 = i12;
                iB17 = i14;
                iB21 = i18;
                i2 = i8;
                iB24 = i21;
                iB2 = i6;
                iB19 = i16;
                iB20 = i17;
                iB11 = i4;
                iB3 = i7;
                iB = i5;
                iB25 = i22;
                iB4 = i10;
                iB15 = i9;
                iB22 = i19;
                iB23 = i20;
                iB5 = i11;
                iB9 = i3;
            }
            cursorB.close();
            j42Var.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorB.close();
            j42Var.f();
            throw th;
        }
    }

    @Override // defpackage.la3
    public List e(int i2) throws Throwable {
        j42 j42Var;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int iB8;
        int iB9;
        int iB10;
        int iB11;
        int iB12;
        int iB13;
        int iB14;
        j42 j42VarC = j42.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at=-1 ORDER BY period_start_time LIMIT (SELECT MAX(?-COUNT(*), 0) FROM workspec WHERE schedule_requested_at<>-1 AND state NOT IN (2, 3, 5))", 1);
        j42VarC.V(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            iB = y30.b(cursorB, "required_network_type");
            iB2 = y30.b(cursorB, "requires_charging");
            iB3 = y30.b(cursorB, "requires_device_idle");
            iB4 = y30.b(cursorB, "requires_battery_not_low");
            iB5 = y30.b(cursorB, "requires_storage_not_low");
            iB6 = y30.b(cursorB, "trigger_content_update_delay");
            iB7 = y30.b(cursorB, "trigger_max_content_delay");
            iB8 = y30.b(cursorB, "content_uri_triggers");
            iB9 = y30.b(cursorB, "id");
            iB10 = y30.b(cursorB, "state");
            iB11 = y30.b(cursorB, "worker_class_name");
            iB12 = y30.b(cursorB, "input_merger_class_name");
            iB13 = y30.b(cursorB, "input");
            iB14 = y30.b(cursorB, "output");
            j42Var = j42VarC;
        } catch (Throwable th) {
            th = th;
            j42Var = j42VarC;
        }
        try {
            int iB15 = y30.b(cursorB, "initial_delay");
            int iB16 = y30.b(cursorB, "interval_duration");
            int iB17 = y30.b(cursorB, "flex_duration");
            int iB18 = y30.b(cursorB, "run_attempt_count");
            int iB19 = y30.b(cursorB, "backoff_policy");
            int iB20 = y30.b(cursorB, "backoff_delay_duration");
            int iB21 = y30.b(cursorB, "period_start_time");
            int iB22 = y30.b(cursorB, "minimum_retention_duration");
            int iB23 = y30.b(cursorB, "schedule_requested_at");
            int iB24 = y30.b(cursorB, "run_in_foreground");
            int iB25 = y30.b(cursorB, "out_of_quota_policy");
            int i3 = iB14;
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.getString(iB9);
                int i4 = iB9;
                String string2 = cursorB.getString(iB11);
                int i5 = iB11;
                nz nzVar = new nz();
                int i6 = iB;
                nzVar.k(ra3.e(cursorB.getInt(iB)));
                nzVar.m(cursorB.getInt(iB2) != 0);
                nzVar.n(cursorB.getInt(iB3) != 0);
                nzVar.l(cursorB.getInt(iB4) != 0);
                nzVar.o(cursorB.getInt(iB5) != 0);
                int i7 = iB2;
                int i8 = iB3;
                nzVar.p(cursorB.getLong(iB6));
                nzVar.q(cursorB.getLong(iB7));
                nzVar.j(ra3.b(cursorB.getBlob(iB8)));
                ka3 ka3Var = new ka3(string, string2);
                ka3Var.b = ra3.g(cursorB.getInt(iB10));
                ka3Var.d = cursorB.getString(iB12);
                ka3Var.e = androidx.work.b.g(cursorB.getBlob(iB13));
                int i9 = i3;
                ka3Var.f = androidx.work.b.g(cursorB.getBlob(i9));
                int i10 = iB15;
                int i11 = iB4;
                int i12 = iB5;
                ka3Var.g = cursorB.getLong(i10);
                int i13 = iB16;
                int i14 = iB6;
                ka3Var.h = cursorB.getLong(i13);
                int i15 = iB17;
                ka3Var.i = cursorB.getLong(i15);
                int i16 = iB18;
                ka3Var.k = cursorB.getInt(i16);
                int i17 = iB19;
                ka3Var.l = ra3.d(cursorB.getInt(i17));
                iB18 = i16;
                int i18 = iB20;
                ka3Var.m = cursorB.getLong(i18);
                int i19 = iB21;
                ka3Var.n = cursorB.getLong(i19);
                int i20 = iB22;
                ka3Var.o = cursorB.getLong(i20);
                int i21 = iB23;
                ka3Var.p = cursorB.getLong(i21);
                int i22 = iB24;
                ka3Var.q = cursorB.getInt(i22) != 0;
                int i23 = iB25;
                ka3Var.r = ra3.f(cursorB.getInt(i23));
                ka3Var.j = nzVar;
                arrayList.add(ka3Var);
                iB21 = i19;
                iB6 = i14;
                iB16 = i13;
                iB17 = i15;
                i3 = i9;
                iB24 = i22;
                iB2 = i7;
                iB19 = i17;
                iB20 = i18;
                iB11 = i5;
                iB3 = i8;
                iB = i6;
                iB25 = i23;
                iB4 = i11;
                iB15 = i10;
                iB22 = i20;
                iB23 = i21;
                iB5 = i12;
                iB9 = i4;
            }
            cursorB.close();
            j42Var.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorB.close();
            j42Var.f();
            throw th;
        }
    }

    @Override // defpackage.la3
    public List f() throws Throwable {
        j42 j42Var;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int iB8;
        int iB9;
        int iB10;
        int iB11;
        int iB12;
        int iB13;
        int iB14;
        j42 j42VarC = j42.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 AND schedule_requested_at<>-1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            iB = y30.b(cursorB, "required_network_type");
            iB2 = y30.b(cursorB, "requires_charging");
            iB3 = y30.b(cursorB, "requires_device_idle");
            iB4 = y30.b(cursorB, "requires_battery_not_low");
            iB5 = y30.b(cursorB, "requires_storage_not_low");
            iB6 = y30.b(cursorB, "trigger_content_update_delay");
            iB7 = y30.b(cursorB, "trigger_max_content_delay");
            iB8 = y30.b(cursorB, "content_uri_triggers");
            iB9 = y30.b(cursorB, "id");
            iB10 = y30.b(cursorB, "state");
            iB11 = y30.b(cursorB, "worker_class_name");
            iB12 = y30.b(cursorB, "input_merger_class_name");
            iB13 = y30.b(cursorB, "input");
            iB14 = y30.b(cursorB, "output");
            j42Var = j42VarC;
        } catch (Throwable th) {
            th = th;
            j42Var = j42VarC;
        }
        try {
            int iB15 = y30.b(cursorB, "initial_delay");
            int iB16 = y30.b(cursorB, "interval_duration");
            int iB17 = y30.b(cursorB, "flex_duration");
            int iB18 = y30.b(cursorB, "run_attempt_count");
            int iB19 = y30.b(cursorB, "backoff_policy");
            int iB20 = y30.b(cursorB, "backoff_delay_duration");
            int iB21 = y30.b(cursorB, "period_start_time");
            int iB22 = y30.b(cursorB, "minimum_retention_duration");
            int iB23 = y30.b(cursorB, "schedule_requested_at");
            int iB24 = y30.b(cursorB, "run_in_foreground");
            int iB25 = y30.b(cursorB, "out_of_quota_policy");
            int i2 = iB14;
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.getString(iB9);
                int i3 = iB9;
                String string2 = cursorB.getString(iB11);
                int i4 = iB11;
                nz nzVar = new nz();
                int i5 = iB;
                nzVar.k(ra3.e(cursorB.getInt(iB)));
                nzVar.m(cursorB.getInt(iB2) != 0);
                nzVar.n(cursorB.getInt(iB3) != 0);
                nzVar.l(cursorB.getInt(iB4) != 0);
                nzVar.o(cursorB.getInt(iB5) != 0);
                int i6 = iB2;
                int i7 = iB3;
                nzVar.p(cursorB.getLong(iB6));
                nzVar.q(cursorB.getLong(iB7));
                nzVar.j(ra3.b(cursorB.getBlob(iB8)));
                ka3 ka3Var = new ka3(string, string2);
                ka3Var.b = ra3.g(cursorB.getInt(iB10));
                ka3Var.d = cursorB.getString(iB12);
                ka3Var.e = androidx.work.b.g(cursorB.getBlob(iB13));
                int i8 = i2;
                ka3Var.f = androidx.work.b.g(cursorB.getBlob(i8));
                int i9 = iB15;
                int i10 = iB4;
                int i11 = iB5;
                ka3Var.g = cursorB.getLong(i9);
                int i12 = iB16;
                int i13 = iB6;
                ka3Var.h = cursorB.getLong(i12);
                int i14 = iB17;
                ka3Var.i = cursorB.getLong(i14);
                int i15 = iB18;
                ka3Var.k = cursorB.getInt(i15);
                int i16 = iB19;
                ka3Var.l = ra3.d(cursorB.getInt(i16));
                iB18 = i15;
                int i17 = iB20;
                ka3Var.m = cursorB.getLong(i17);
                int i18 = iB21;
                ka3Var.n = cursorB.getLong(i18);
                int i19 = iB22;
                ka3Var.o = cursorB.getLong(i19);
                int i20 = iB23;
                ka3Var.p = cursorB.getLong(i20);
                int i21 = iB24;
                ka3Var.q = cursorB.getInt(i21) != 0;
                int i22 = iB25;
                ka3Var.r = ra3.f(cursorB.getInt(i22));
                ka3Var.j = nzVar;
                arrayList.add(ka3Var);
                iB21 = i18;
                iB6 = i13;
                iB16 = i12;
                iB17 = i14;
                i2 = i8;
                iB24 = i21;
                iB2 = i6;
                iB19 = i16;
                iB20 = i17;
                iB11 = i4;
                iB = i5;
                iB3 = i7;
                iB25 = i22;
                iB4 = i10;
                iB15 = i9;
                iB22 = i19;
                iB23 = i20;
                iB5 = i11;
                iB9 = i3;
            }
            cursorB.close();
            j42Var.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorB.close();
            j42Var.f();
            throw th;
        }
    }

    @Override // defpackage.la3
    public void g(String str, androidx.work.b bVar) throws Throwable {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.d.a();
        byte[] bArrM = androidx.work.b.m(bVar);
        if (bArrM == null) {
            kt2VarA.s0(1);
        } else {
            kt2VarA.b0(1, bArrM);
        }
        if (str == null) {
            kt2VarA.s0(2);
        } else {
            kt2VarA.z(2, str);
        }
        this.a.beginTransaction();
        try {
            kt2VarA.C();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.d.f(kt2VarA);
        }
    }

    @Override // defpackage.la3
    public List h() throws Throwable {
        j42 j42Var;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int iB8;
        int iB9;
        int iB10;
        int iB11;
        int iB12;
        int iB13;
        int iB14;
        j42 j42VarC = j42.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            iB = y30.b(cursorB, "required_network_type");
            iB2 = y30.b(cursorB, "requires_charging");
            iB3 = y30.b(cursorB, "requires_device_idle");
            iB4 = y30.b(cursorB, "requires_battery_not_low");
            iB5 = y30.b(cursorB, "requires_storage_not_low");
            iB6 = y30.b(cursorB, "trigger_content_update_delay");
            iB7 = y30.b(cursorB, "trigger_max_content_delay");
            iB8 = y30.b(cursorB, "content_uri_triggers");
            iB9 = y30.b(cursorB, "id");
            iB10 = y30.b(cursorB, "state");
            iB11 = y30.b(cursorB, "worker_class_name");
            iB12 = y30.b(cursorB, "input_merger_class_name");
            iB13 = y30.b(cursorB, "input");
            iB14 = y30.b(cursorB, "output");
            j42Var = j42VarC;
        } catch (Throwable th) {
            th = th;
            j42Var = j42VarC;
        }
        try {
            int iB15 = y30.b(cursorB, "initial_delay");
            int iB16 = y30.b(cursorB, "interval_duration");
            int iB17 = y30.b(cursorB, "flex_duration");
            int iB18 = y30.b(cursorB, "run_attempt_count");
            int iB19 = y30.b(cursorB, "backoff_policy");
            int iB20 = y30.b(cursorB, "backoff_delay_duration");
            int iB21 = y30.b(cursorB, "period_start_time");
            int iB22 = y30.b(cursorB, "minimum_retention_duration");
            int iB23 = y30.b(cursorB, "schedule_requested_at");
            int iB24 = y30.b(cursorB, "run_in_foreground");
            int iB25 = y30.b(cursorB, "out_of_quota_policy");
            int i2 = iB14;
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.getString(iB9);
                int i3 = iB9;
                String string2 = cursorB.getString(iB11);
                int i4 = iB11;
                nz nzVar = new nz();
                int i5 = iB;
                nzVar.k(ra3.e(cursorB.getInt(iB)));
                nzVar.m(cursorB.getInt(iB2) != 0);
                nzVar.n(cursorB.getInt(iB3) != 0);
                nzVar.l(cursorB.getInt(iB4) != 0);
                nzVar.o(cursorB.getInt(iB5) != 0);
                int i6 = iB2;
                int i7 = iB3;
                nzVar.p(cursorB.getLong(iB6));
                nzVar.q(cursorB.getLong(iB7));
                nzVar.j(ra3.b(cursorB.getBlob(iB8)));
                ka3 ka3Var = new ka3(string, string2);
                ka3Var.b = ra3.g(cursorB.getInt(iB10));
                ka3Var.d = cursorB.getString(iB12);
                ka3Var.e = androidx.work.b.g(cursorB.getBlob(iB13));
                int i8 = i2;
                ka3Var.f = androidx.work.b.g(cursorB.getBlob(i8));
                int i9 = iB15;
                int i10 = iB4;
                int i11 = iB5;
                ka3Var.g = cursorB.getLong(i9);
                int i12 = iB16;
                int i13 = iB6;
                ka3Var.h = cursorB.getLong(i12);
                int i14 = iB17;
                ka3Var.i = cursorB.getLong(i14);
                int i15 = iB18;
                ka3Var.k = cursorB.getInt(i15);
                int i16 = iB19;
                ka3Var.l = ra3.d(cursorB.getInt(i16));
                iB18 = i15;
                int i17 = iB20;
                ka3Var.m = cursorB.getLong(i17);
                int i18 = iB21;
                ka3Var.n = cursorB.getLong(i18);
                int i19 = iB22;
                ka3Var.o = cursorB.getLong(i19);
                int i20 = iB23;
                ka3Var.p = cursorB.getLong(i20);
                int i21 = iB24;
                ka3Var.q = cursorB.getInt(i21) != 0;
                int i22 = iB25;
                ka3Var.r = ra3.f(cursorB.getInt(i22));
                ka3Var.j = nzVar;
                arrayList.add(ka3Var);
                iB21 = i18;
                iB6 = i13;
                iB16 = i12;
                iB17 = i14;
                i2 = i8;
                iB24 = i21;
                iB2 = i6;
                iB19 = i16;
                iB20 = i17;
                iB11 = i4;
                iB = i5;
                iB3 = i7;
                iB25 = i22;
                iB4 = i10;
                iB15 = i9;
                iB22 = i19;
                iB23 = i20;
                iB5 = i11;
                iB9 = i3;
            }
            cursorB.close();
            j42Var.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorB.close();
            j42Var.f();
            throw th;
        }
    }

    @Override // defpackage.la3
    public boolean i() {
        boolean z = false;
        j42 j42VarC = j42.c("SELECT COUNT(*) > 0 FROM workspec WHERE state NOT IN (2, 3, 5) LIMIT 1", 0);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            if (cursorB.moveToFirst()) {
                if (cursorB.getInt(0) != 0) {
                    z = true;
                }
            }
            return z;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.la3
    public List j(String str) {
        j42 j42VarC = j42.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM workname WHERE name=?)", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.la3
    public v93 k(String str) {
        j42 j42VarC = j42.c("SELECT state FROM workspec WHERE id=?", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            return cursorB.moveToFirst() ? ra3.g(cursorB.getInt(0)) : null;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.la3
    public ka3 l(String str) throws Throwable {
        j42 j42Var;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int iB8;
        int iB9;
        int iB10;
        int iB11;
        int iB12;
        int iB13;
        int iB14;
        ka3 ka3Var;
        j42 j42VarC = j42.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE id=?", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            iB = y30.b(cursorB, "required_network_type");
            iB2 = y30.b(cursorB, "requires_charging");
            iB3 = y30.b(cursorB, "requires_device_idle");
            iB4 = y30.b(cursorB, "requires_battery_not_low");
            iB5 = y30.b(cursorB, "requires_storage_not_low");
            iB6 = y30.b(cursorB, "trigger_content_update_delay");
            iB7 = y30.b(cursorB, "trigger_max_content_delay");
            iB8 = y30.b(cursorB, "content_uri_triggers");
            iB9 = y30.b(cursorB, "id");
            iB10 = y30.b(cursorB, "state");
            iB11 = y30.b(cursorB, "worker_class_name");
            iB12 = y30.b(cursorB, "input_merger_class_name");
            iB13 = y30.b(cursorB, "input");
            iB14 = y30.b(cursorB, "output");
            j42Var = j42VarC;
        } catch (Throwable th) {
            th = th;
            j42Var = j42VarC;
        }
        try {
            int iB15 = y30.b(cursorB, "initial_delay");
            int iB16 = y30.b(cursorB, "interval_duration");
            int iB17 = y30.b(cursorB, "flex_duration");
            int iB18 = y30.b(cursorB, "run_attempt_count");
            int iB19 = y30.b(cursorB, "backoff_policy");
            int iB20 = y30.b(cursorB, "backoff_delay_duration");
            int iB21 = y30.b(cursorB, "period_start_time");
            int iB22 = y30.b(cursorB, "minimum_retention_duration");
            int iB23 = y30.b(cursorB, "schedule_requested_at");
            int iB24 = y30.b(cursorB, "run_in_foreground");
            int iB25 = y30.b(cursorB, "out_of_quota_policy");
            if (cursorB.moveToFirst()) {
                String string = cursorB.getString(iB9);
                String string2 = cursorB.getString(iB11);
                nz nzVar = new nz();
                nzVar.k(ra3.e(cursorB.getInt(iB)));
                nzVar.m(cursorB.getInt(iB2) != 0);
                nzVar.n(cursorB.getInt(iB3) != 0);
                nzVar.l(cursorB.getInt(iB4) != 0);
                nzVar.o(cursorB.getInt(iB5) != 0);
                nzVar.p(cursorB.getLong(iB6));
                nzVar.q(cursorB.getLong(iB7));
                nzVar.j(ra3.b(cursorB.getBlob(iB8)));
                ka3 ka3Var2 = new ka3(string, string2);
                ka3Var2.b = ra3.g(cursorB.getInt(iB10));
                ka3Var2.d = cursorB.getString(iB12);
                ka3Var2.e = androidx.work.b.g(cursorB.getBlob(iB13));
                ka3Var2.f = androidx.work.b.g(cursorB.getBlob(iB14));
                ka3Var2.g = cursorB.getLong(iB15);
                ka3Var2.h = cursorB.getLong(iB16);
                ka3Var2.i = cursorB.getLong(iB17);
                ka3Var2.k = cursorB.getInt(iB18);
                ka3Var2.l = ra3.d(cursorB.getInt(iB19));
                ka3Var2.m = cursorB.getLong(iB20);
                ka3Var2.n = cursorB.getLong(iB21);
                ka3Var2.o = cursorB.getLong(iB22);
                ka3Var2.p = cursorB.getLong(iB23);
                ka3Var2.q = cursorB.getInt(iB24) != 0;
                ka3Var2.r = ra3.f(cursorB.getInt(iB25));
                ka3Var2.j = nzVar;
                ka3Var = ka3Var2;
            } else {
                ka3Var = null;
            }
            cursorB.close();
            j42Var.f();
            return ka3Var;
        } catch (Throwable th2) {
            th = th2;
            cursorB.close();
            j42Var.f();
            throw th;
        }
    }

    @Override // defpackage.la3
    public int m(String str) {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.g.a();
        if (str == null) {
            kt2VarA.s0(1);
        } else {
            kt2VarA.z(1, str);
        }
        this.a.beginTransaction();
        try {
            int iC = kt2VarA.C();
            this.a.setTransactionSuccessful();
            return iC;
        } finally {
            this.a.endTransaction();
            this.g.f(kt2VarA);
        }
    }

    @Override // defpackage.la3
    public void n(ka3 ka3Var) {
        this.a.assertNotSuspendingTransaction();
        this.a.beginTransaction();
        try {
            this.b.h(ka3Var);
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.la3
    public List o(String str) {
        j42 j42VarC = j42.c("SELECT id FROM workspec WHERE state NOT IN (2, 3, 5) AND id IN (SELECT work_spec_id FROM worktag WHERE tag=?)", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(cursorB.getString(0));
            }
            return arrayList;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.la3
    public List p(String str) {
        j42 j42VarC = j42.c("SELECT output FROM workspec WHERE id IN (SELECT prerequisite_id FROM dependency WHERE work_spec_id=?)", 1);
        if (str == null) {
            j42VarC.s0(1);
        } else {
            j42VarC.z(1, str);
        }
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                arrayList.add(androidx.work.b.g(cursorB.getBlob(0)));
            }
            return arrayList;
        } finally {
            cursorB.close();
            j42VarC.f();
        }
    }

    @Override // defpackage.la3
    public int q(String str) {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.f.a();
        if (str == null) {
            kt2VarA.s0(1);
        } else {
            kt2VarA.z(1, str);
        }
        this.a.beginTransaction();
        try {
            int iC = kt2VarA.C();
            this.a.setTransactionSuccessful();
            return iC;
        } finally {
            this.a.endTransaction();
            this.f.f(kt2VarA);
        }
    }

    @Override // defpackage.la3
    public void r(String str, long j) {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.e.a();
        kt2VarA.V(1, j);
        if (str == null) {
            kt2VarA.s0(2);
        } else {
            kt2VarA.z(2, str);
        }
        this.a.beginTransaction();
        try {
            kt2VarA.C();
            this.a.setTransactionSuccessful();
        } finally {
            this.a.endTransaction();
            this.e.f(kt2VarA);
        }
    }

    @Override // defpackage.la3
    public int s(v93 v93Var, String... strArr) {
        this.a.assertNotSuspendingTransaction();
        StringBuilder sbB = or2.b();
        sbB.append("UPDATE workspec SET state=");
        sbB.append("?");
        sbB.append(" WHERE id IN (");
        or2.a(sbB, strArr.length);
        sbB.append(")");
        kt2 kt2VarCompileStatement = this.a.compileStatement(sbB.toString());
        kt2VarCompileStatement.V(1, ra3.j(v93Var));
        int i2 = 2;
        for (String str : strArr) {
            if (str == null) {
                kt2VarCompileStatement.s0(i2);
            } else {
                kt2VarCompileStatement.z(i2, str);
            }
            i2++;
        }
        this.a.beginTransaction();
        try {
            int iC = kt2VarCompileStatement.C();
            this.a.setTransactionSuccessful();
            return iC;
        } finally {
            this.a.endTransaction();
        }
    }

    @Override // defpackage.la3
    public List t(int i2) throws Throwable {
        j42 j42Var;
        int iB;
        int iB2;
        int iB3;
        int iB4;
        int iB5;
        int iB6;
        int iB7;
        int iB8;
        int iB9;
        int iB10;
        int iB11;
        int iB12;
        int iB13;
        int iB14;
        j42 j42VarC = j42.c("SELECT `required_network_type`, `requires_charging`, `requires_device_idle`, `requires_battery_not_low`, `requires_storage_not_low`, `trigger_content_update_delay`, `trigger_max_content_delay`, `content_uri_triggers`, `WorkSpec`.`id` AS `id`, `WorkSpec`.`state` AS `state`, `WorkSpec`.`worker_class_name` AS `worker_class_name`, `WorkSpec`.`input_merger_class_name` AS `input_merger_class_name`, `WorkSpec`.`input` AS `input`, `WorkSpec`.`output` AS `output`, `WorkSpec`.`initial_delay` AS `initial_delay`, `WorkSpec`.`interval_duration` AS `interval_duration`, `WorkSpec`.`flex_duration` AS `flex_duration`, `WorkSpec`.`run_attempt_count` AS `run_attempt_count`, `WorkSpec`.`backoff_policy` AS `backoff_policy`, `WorkSpec`.`backoff_delay_duration` AS `backoff_delay_duration`, `WorkSpec`.`period_start_time` AS `period_start_time`, `WorkSpec`.`minimum_retention_duration` AS `minimum_retention_duration`, `WorkSpec`.`schedule_requested_at` AS `schedule_requested_at`, `WorkSpec`.`run_in_foreground` AS `run_in_foreground`, `WorkSpec`.`out_of_quota_policy` AS `out_of_quota_policy` FROM workspec WHERE state=0 ORDER BY period_start_time LIMIT ?", 1);
        j42VarC.V(1, i2);
        this.a.assertNotSuspendingTransaction();
        Cursor cursorB = i40.b(this.a, j42VarC, false, null);
        try {
            iB = y30.b(cursorB, "required_network_type");
            iB2 = y30.b(cursorB, "requires_charging");
            iB3 = y30.b(cursorB, "requires_device_idle");
            iB4 = y30.b(cursorB, "requires_battery_not_low");
            iB5 = y30.b(cursorB, "requires_storage_not_low");
            iB6 = y30.b(cursorB, "trigger_content_update_delay");
            iB7 = y30.b(cursorB, "trigger_max_content_delay");
            iB8 = y30.b(cursorB, "content_uri_triggers");
            iB9 = y30.b(cursorB, "id");
            iB10 = y30.b(cursorB, "state");
            iB11 = y30.b(cursorB, "worker_class_name");
            iB12 = y30.b(cursorB, "input_merger_class_name");
            iB13 = y30.b(cursorB, "input");
            iB14 = y30.b(cursorB, "output");
            j42Var = j42VarC;
        } catch (Throwable th) {
            th = th;
            j42Var = j42VarC;
        }
        try {
            int iB15 = y30.b(cursorB, "initial_delay");
            int iB16 = y30.b(cursorB, "interval_duration");
            int iB17 = y30.b(cursorB, "flex_duration");
            int iB18 = y30.b(cursorB, "run_attempt_count");
            int iB19 = y30.b(cursorB, "backoff_policy");
            int iB20 = y30.b(cursorB, "backoff_delay_duration");
            int iB21 = y30.b(cursorB, "period_start_time");
            int iB22 = y30.b(cursorB, "minimum_retention_duration");
            int iB23 = y30.b(cursorB, "schedule_requested_at");
            int iB24 = y30.b(cursorB, "run_in_foreground");
            int iB25 = y30.b(cursorB, "out_of_quota_policy");
            int i3 = iB14;
            ArrayList arrayList = new ArrayList(cursorB.getCount());
            while (cursorB.moveToNext()) {
                String string = cursorB.getString(iB9);
                int i4 = iB9;
                String string2 = cursorB.getString(iB11);
                int i5 = iB11;
                nz nzVar = new nz();
                int i6 = iB;
                nzVar.k(ra3.e(cursorB.getInt(iB)));
                nzVar.m(cursorB.getInt(iB2) != 0);
                nzVar.n(cursorB.getInt(iB3) != 0);
                nzVar.l(cursorB.getInt(iB4) != 0);
                nzVar.o(cursorB.getInt(iB5) != 0);
                int i7 = iB2;
                int i8 = iB3;
                nzVar.p(cursorB.getLong(iB6));
                nzVar.q(cursorB.getLong(iB7));
                nzVar.j(ra3.b(cursorB.getBlob(iB8)));
                ka3 ka3Var = new ka3(string, string2);
                ka3Var.b = ra3.g(cursorB.getInt(iB10));
                ka3Var.d = cursorB.getString(iB12);
                ka3Var.e = androidx.work.b.g(cursorB.getBlob(iB13));
                int i9 = i3;
                ka3Var.f = androidx.work.b.g(cursorB.getBlob(i9));
                int i10 = iB15;
                int i11 = iB4;
                int i12 = iB5;
                ka3Var.g = cursorB.getLong(i10);
                int i13 = iB16;
                int i14 = iB6;
                ka3Var.h = cursorB.getLong(i13);
                int i15 = iB17;
                ka3Var.i = cursorB.getLong(i15);
                int i16 = iB18;
                ka3Var.k = cursorB.getInt(i16);
                int i17 = iB19;
                ka3Var.l = ra3.d(cursorB.getInt(i17));
                iB18 = i16;
                int i18 = iB20;
                ka3Var.m = cursorB.getLong(i18);
                int i19 = iB21;
                ka3Var.n = cursorB.getLong(i19);
                int i20 = iB22;
                ka3Var.o = cursorB.getLong(i20);
                int i21 = iB23;
                ka3Var.p = cursorB.getLong(i21);
                int i22 = iB24;
                ka3Var.q = cursorB.getInt(i22) != 0;
                int i23 = iB25;
                ka3Var.r = ra3.f(cursorB.getInt(i23));
                ka3Var.j = nzVar;
                arrayList.add(ka3Var);
                iB21 = i19;
                iB6 = i14;
                iB16 = i13;
                iB17 = i15;
                i3 = i9;
                iB24 = i22;
                iB2 = i7;
                iB19 = i17;
                iB20 = i18;
                iB11 = i5;
                iB3 = i8;
                iB = i6;
                iB25 = i23;
                iB4 = i11;
                iB15 = i10;
                iB22 = i20;
                iB23 = i21;
                iB5 = i12;
                iB9 = i4;
            }
            cursorB.close();
            j42Var.f();
            return arrayList;
        } catch (Throwable th2) {
            th = th2;
            cursorB.close();
            j42Var.f();
            throw th;
        }
    }

    @Override // defpackage.la3
    public int u() {
        this.a.assertNotSuspendingTransaction();
        kt2 kt2VarA = this.i.a();
        this.a.beginTransaction();
        try {
            int iC = kt2VarA.C();
            this.a.setTransactionSuccessful();
            return iC;
        } finally {
            this.a.endTransaction();
            this.i.f(kt2VarA);
        }
    }
}
