package androidx.work.impl;

import android.content.Context;
import androidx.room.f;
import androidx.room.g;
import androidx.work.impl.a;
import defpackage.ca3;
import defpackage.fa3;
import defpackage.gt2;
import defpackage.hl0;
import defpackage.ht2;
import defpackage.la3;
import defpackage.mw1;
import defpackage.oa3;
import defpackage.s93;
import defpackage.st2;
import defpackage.y50;
import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class WorkDatabase extends g {
    private static final String PRUNE_SQL_FORMAT_PREFIX = "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < ";
    private static final String PRUNE_SQL_FORMAT_SUFFIX = " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    private static final long PRUNE_THRESHOLD_MILLIS = 86400000;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements ht2.c {
        public final /* synthetic */ Context a;

        public a(Context context) {
            this.a = context;
        }

        @Override // ht2.c
        public ht2 a(ht2.b bVar) {
            ht2.b.a aVarA = ht2.b.a(this.a);
            aVarA.c(bVar.b).b(bVar.c).d(true);
            return new hl0().a(aVarA.a());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class b extends g.b {
        @Override // androidx.room.g.b
        public void c(gt2 gt2Var) {
            super.c(gt2Var);
            gt2Var.q();
            try {
                gt2Var.y(WorkDatabase.getPruneSQL());
                gt2Var.X();
            } finally {
                gt2Var.l0();
            }
        }
    }

    public static WorkDatabase create(Context context, Executor executor, boolean z) {
        g.a aVarA;
        if (z) {
            aVarA = f.c(context, WorkDatabase.class).c();
        } else {
            aVarA = f.a(context, WorkDatabase.class, s93.d());
            aVarA.f(new a(context));
        }
        return (WorkDatabase) aVarA.g(executor).a(generateCleanupCallback()).b(androidx.work.impl.a.a).b(new a.h(context, 2, 3)).b(androidx.work.impl.a.b).b(androidx.work.impl.a.c).b(new a.h(context, 5, 6)).b(androidx.work.impl.a.d).b(androidx.work.impl.a.e).b(androidx.work.impl.a.f).b(new a.i(context)).b(new a.h(context, 10, 11)).b(androidx.work.impl.a.g).e().d();
    }

    public static g.b generateCleanupCallback() {
        return new b();
    }

    public static long getPruneDate() {
        return System.currentTimeMillis() - PRUNE_THRESHOLD_MILLIS;
    }

    public static String getPruneSQL() {
        return PRUNE_SQL_FORMAT_PREFIX + getPruneDate() + PRUNE_SQL_FORMAT_SUFFIX;
    }

    public abstract y50 dependencyDao();

    public abstract mw1 preferenceDao();

    public abstract st2 systemIdInfoDao();

    public abstract ca3 workNameDao();

    public abstract fa3 workProgressDao();

    public abstract la3 workSpecDao();

    public abstract oa3 workTagDao();
}
