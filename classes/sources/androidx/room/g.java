package androidx.room;

import android.app.ActivityManager;
import android.content.Context;
import android.database.Cursor;
import android.os.CancellationSignal;
import android.os.Looper;
import android.util.Log;
import defpackage.cx2;
import defpackage.gt2;
import defpackage.he1;
import defpackage.hl0;
import defpackage.hm2;
import defpackage.ho2;
import defpackage.ht2;
import defpackage.jt2;
import defpackage.kt2;
import defpackage.p52;
import defpackage.q52;
import defpackage.wi;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.Executor;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class g {
    private static final String DB_IMPL_SUFFIX = "_Impl";
    public static final int MAX_BIND_PARAMETER_CNT = 999;
    private boolean mAllowMainThreadQueries;

    @Deprecated
    protected List<b> mCallbacks;

    @Deprecated
    protected volatile gt2 mDatabase;
    private ht2 mOpenHelper;
    private Executor mQueryExecutor;
    private Executor mTransactionExecutor;
    boolean mWriteAheadLoggingEnabled;
    private final ReentrantReadWriteLock mCloseLock = new ReentrantReadWriteLock();
    private final ThreadLocal<Integer> mSuspendingTransactionId = new ThreadLocal<>();
    private final Map<String, Object> mBackingFieldMap = new ConcurrentHashMap();
    private final androidx.room.d mInvalidationTracker = createInvalidationTracker();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public final Class a;
        public final String b;
        public final Context c;
        public ArrayList d;
        public Executor e;
        public Executor f;
        public ht2.c g;
        public boolean h;
        public boolean j;
        public boolean l;
        public Set n;
        public Set o;
        public String p;
        public File q;
        public c i = c.AUTOMATIC;
        public boolean k = true;
        public final d m = new d();

        public a(Context context, Class cls, String str) {
            this.c = context;
            this.a = cls;
            this.b = str;
        }

        public a a(b bVar) {
            if (this.d == null) {
                this.d = new ArrayList();
            }
            this.d.add(bVar);
            return this;
        }

        public a b(he1... he1VarArr) {
            if (this.o == null) {
                this.o = new HashSet();
            }
            for (he1 he1Var : he1VarArr) {
                this.o.add(Integer.valueOf(he1Var.a));
                this.o.add(Integer.valueOf(he1Var.b));
            }
            this.m.b(he1VarArr);
            return this;
        }

        public a c() {
            this.h = true;
            return this;
        }

        public g d() {
            Executor executor;
            if (this.c == null) {
                kn.a("Cannot provide null context for the database.");
                return null;
            }
            if (this.a == null) {
                kn.a("Must provide an abstract class that extends RoomDatabase");
                return null;
            }
            Executor executor2 = this.e;
            if (executor2 == null && this.f == null) {
                Executor executorF = wi.f();
                this.f = executorF;
                this.e = executorF;
            } else if (executor2 != null && this.f == null) {
                this.f = executor2;
            } else if (executor2 == null && (executor = this.f) != null) {
                this.e = executor;
            }
            Set<Integer> set = this.o;
            if (set != null && this.n != null) {
                for (Integer num : set) {
                    if (this.n.contains(num)) {
                        jq0.a("Inconsistency detected. A Migration was supplied to addMigration(Migration... migrations) that has a start or end version equal to a start version supplied to fallbackToDestructiveMigrationFrom(int... startVersions). Start version: ", num);
                        return null;
                    }
                }
            }
            if (this.g == null) {
                this.g = new hl0();
            }
            String str = this.p;
            if (str != null || this.q != null) {
                if (this.b == null) {
                    kn.a("Cannot create from asset or file for an in-memory database.");
                    return null;
                }
                if (str != null && this.q != null) {
                    kn.a("Both createFromAsset() and createFromFile() was called on this Builder but the database can only be created using one of the two configurations.");
                    return null;
                }
                this.g = new q52(str, this.q, this.g);
            }
            Context context = this.c;
            androidx.room.a aVar = new androidx.room.a(context, this.b, this.g, this.m, this.d, this.h, this.i.c(context), this.e, this.f, this.j, this.k, this.l, this.n, this.p, this.q);
            g gVar = (g) f.b(this.a, g.DB_IMPL_SUFFIX);
            gVar.init(aVar);
            return gVar;
        }

        public a e() {
            this.k = false;
            this.l = true;
            return this;
        }

        public a f(ht2.c cVar) {
            this.g = cVar;
            return this;
        }

        public a g(Executor executor) {
            this.e = executor;
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public enum c {
        AUTOMATIC,
        TRUNCATE,
        WRITE_AHEAD_LOGGING;

        public static boolean a(ActivityManager activityManager) {
            return activityManager.isLowRamDevice();
        }

        public c c(Context context) {
            if (this != AUTOMATIC) {
                return this;
            }
            ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
            return (activityManager == null || a(activityManager)) ? TRUNCATE : WRITE_AHEAD_LOGGING;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class d {
        public HashMap a = new HashMap();

        public final void a(he1 he1Var) {
            int i = he1Var.a;
            int i2 = he1Var.b;
            TreeMap treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
            if (treeMap == null) {
                treeMap = new TreeMap();
                this.a.put(Integer.valueOf(i), treeMap);
            }
            he1 he1Var2 = (he1) treeMap.get(Integer.valueOf(i2));
            if (he1Var2 != null) {
                Log.w("ROOM", "Overriding migration " + he1Var2 + " with " + he1Var);
            }
            treeMap.put(Integer.valueOf(i2), he1Var);
        }

        public void b(he1... he1VarArr) {
            for (he1 he1Var : he1VarArr) {
                a(he1Var);
            }
        }

        public List c(int i, int i2) {
            if (i == i2) {
                return Collections.EMPTY_LIST;
            }
            return d(new ArrayList(), i2 > i, i, i2);
        }

        /* JADX WARN: Code restructure failed: missing block: B:27:0x0052, code lost:
        
            return r6;
         */
        /* JADX WARN: Removed duplicated region for block: B:30:0x0016 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:9:0x0017  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final List d(List list, boolean z, int i, int i2) {
            TreeMap treeMap;
            int iIntValue;
            boolean z2;
            while (true) {
                if (z) {
                    if (i >= i2) {
                        break;
                    }
                    treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
                    if (treeMap != null) {
                        return null;
                    }
                    for (Integer num : z ? treeMap.descendingKeySet() : treeMap.keySet()) {
                        iIntValue = num.intValue();
                        if (z) {
                            if (iIntValue <= i2 && iIntValue > i) {
                                list.add(treeMap.get(num));
                                z2 = true;
                                break;
                            }
                        } else {
                            if (iIntValue >= i2 && iIntValue < i) {
                                list.add(treeMap.get(num));
                                z2 = true;
                                break;
                            }
                        }
                    }
                    iIntValue = i;
                    z2 = false;
                    if (!z2) {
                        return null;
                    }
                    i = iIntValue;
                } else {
                    if (i <= i2) {
                        break;
                    }
                    treeMap = (TreeMap) this.a.get(Integer.valueOf(i));
                    if (treeMap != null) {
                    }
                }
            }
        }
    }

    public static boolean a() {
        return Looper.getMainLooper().getThread() == Thread.currentThread();
    }

    public void assertNotMainThread() {
        if (!this.mAllowMainThreadQueries && a()) {
            t72.a("Cannot access database on the main thread since it may potentially lock the UI for a long period of time.");
        }
    }

    public void assertNotSuspendingTransaction() {
        if (inTransaction() || this.mSuspendingTransactionId.get() == null) {
            return;
        }
        t72.a("Cannot access database on a different coroutine context inherited from a suspending transaction.");
    }

    @Deprecated
    public void beginTransaction() {
        assertNotMainThread();
        gt2 gt2VarF0 = this.mOpenHelper.f0();
        this.mInvalidationTracker.n(gt2VarF0);
        gt2VarF0.q();
    }

    public void close() {
        if (isOpen()) {
            ReentrantReadWriteLock.WriteLock writeLock = this.mCloseLock.writeLock();
            try {
                writeLock.lock();
                this.mInvalidationTracker.k();
                this.mOpenHelper.close();
            } finally {
                writeLock.unlock();
            }
        }
    }

    public kt2 compileStatement(String str) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        return this.mOpenHelper.f0().D(str);
    }

    public abstract androidx.room.d createInvalidationTracker();

    public abstract ht2 createOpenHelper(androidx.room.a aVar);

    @Deprecated
    public void endTransaction() {
        this.mOpenHelper.f0().l0();
        if (inTransaction()) {
            return;
        }
        this.mInvalidationTracker.f();
    }

    public Map<String, Object> getBackingFieldMap() {
        return this.mBackingFieldMap;
    }

    public Lock getCloseLock() {
        return this.mCloseLock.readLock();
    }

    public androidx.room.d getInvalidationTracker() {
        return this.mInvalidationTracker;
    }

    public ht2 getOpenHelper() {
        return this.mOpenHelper;
    }

    public Executor getQueryExecutor() {
        return this.mQueryExecutor;
    }

    public ThreadLocal<Integer> getSuspendingTransactionId() {
        return this.mSuspendingTransactionId;
    }

    public Executor getTransactionExecutor() {
        return this.mTransactionExecutor;
    }

    public boolean inTransaction() {
        return this.mOpenHelper.f0().v0();
    }

    public void init(androidx.room.a aVar) {
        ht2 ht2VarCreateOpenHelper = createOpenHelper(aVar);
        this.mOpenHelper = ht2VarCreateOpenHelper;
        if (ht2VarCreateOpenHelper instanceof p52) {
            ((p52) ht2VarCreateOpenHelper).b(aVar);
        }
        boolean z = aVar.g == c.WRITE_AHEAD_LOGGING;
        this.mOpenHelper.setWriteAheadLoggingEnabled(z);
        this.mCallbacks = aVar.e;
        this.mQueryExecutor = aVar.h;
        this.mTransactionExecutor = new cx2(aVar.i);
        this.mAllowMainThreadQueries = aVar.f;
        this.mWriteAheadLoggingEnabled = z;
        if (aVar.j) {
            this.mInvalidationTracker.i(aVar.b, aVar.c);
        }
    }

    public void internalInitInvalidationTracker(gt2 gt2Var) {
        this.mInvalidationTracker.d(gt2Var);
    }

    public boolean isOpen() {
        gt2 gt2Var = this.mDatabase;
        return gt2Var != null && gt2Var.isOpen();
    }

    public Cursor query(jt2 jt2Var, CancellationSignal cancellationSignal) {
        assertNotMainThread();
        assertNotSuspendingTransaction();
        ht2 ht2Var = this.mOpenHelper;
        return cancellationSignal != null ? ht2Var.f0().Y(jt2Var, cancellationSignal) : ht2Var.f0().s(jt2Var);
    }

    public <V> V runInTransaction(Callable<V> callable) {
        beginTransaction();
        try {
            try {
                V vCall = callable.call();
                setTransactionSuccessful();
                return vCall;
            } catch (RuntimeException e) {
                throw e;
            } catch (Exception e2) {
                ho2.a(e2);
                endTransaction();
                return null;
            }
        } finally {
            endTransaction();
        }
    }

    @Deprecated
    public void setTransactionSuccessful() {
        this.mOpenHelper.f0().X();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class b {
        public void a(gt2 gt2Var) {
        }

        public void b(gt2 gt2Var) {
        }

        public void c(gt2 gt2Var) {
        }
    }

    public Cursor query(jt2 jt2Var) {
        return query(jt2Var, (CancellationSignal) null);
    }

    public Cursor query(String str, Object[] objArr) {
        return this.mOpenHelper.f0().s(new hm2(str, objArr));
    }

    public void runInTransaction(Runnable runnable) {
        beginTransaction();
        try {
            runnable.run();
            setTransactionSuccessful();
        } finally {
            endTransaction();
        }
    }
}
