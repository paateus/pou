package defpackage;

import android.content.Context;
import android.os.PowerManager;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.ta3;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ExecutionException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class qx1 implements bd0, wj0 {
    public static final String l = wa1.f("Processor");
    public Context b;
    public androidx.work.a c;
    public ou2 d;
    public WorkDatabase e;
    public List h;
    public Map g = new HashMap();
    public Map f = new HashMap();
    public Set i = new HashSet();
    public final List j = new ArrayList();
    public PowerManager.WakeLock a = null;
    public final Object k = new Object();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a implements Runnable {
        public bd0 a;
        public String b;
        public ListenableFuture c;

        public a(bd0 bd0Var, String str, ListenableFuture listenableFuture) {
            this.a = bd0Var;
            this.b = str;
            this.c = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean zBooleanValue;
            try {
                zBooleanValue = ((Boolean) this.c.get()).booleanValue();
            } catch (InterruptedException | ExecutionException unused) {
                zBooleanValue = true;
            }
            this.a.c(this.b, zBooleanValue);
        }
    }

    public qx1(Context context, androidx.work.a aVar, ou2 ou2Var, WorkDatabase workDatabase, List list) {
        this.b = context;
        this.c = aVar;
        this.d = ou2Var;
        this.e = workDatabase;
        this.h = list;
    }

    public static boolean e(String str, ta3 ta3Var) {
        if (ta3Var == null) {
            wa1.c().a(l, String.format("WorkerWrapper could not be found for %s", str), new Throwable[0]);
            return false;
        }
        ta3Var.d();
        wa1.c().a(l, String.format("WorkerWrapper interrupted for %s", str), new Throwable[0]);
        return true;
    }

    @Override // defpackage.wj0
    public void a(String str, vj0 vj0Var) {
        synchronized (this.k) {
            try {
                wa1.c().d(l, String.format("Moving WorkSpec (%s) to the foreground", str), new Throwable[0]);
                ta3 ta3Var = (ta3) this.g.remove(str);
                if (ta3Var != null) {
                    if (this.a == null) {
                        PowerManager.WakeLock wakeLockB = r43.b(this.b, "ProcessorForegroundLck");
                        this.a = wakeLockB;
                        wakeLockB.acquire();
                    }
                    this.f.put(str, ta3Var);
                    m10.m(this.b, androidx.work.impl.foreground.a.d(this.b, str, vj0Var));
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.wj0
    public void b(String str) {
        synchronized (this.k) {
            this.f.remove(str);
            m();
        }
    }

    @Override // defpackage.bd0
    public void c(String str, boolean z) {
        synchronized (this.k) {
            try {
                this.g.remove(str);
                wa1.c().a(l, String.format("%s %s executed; reschedule = %s", getClass().getSimpleName(), str, Boolean.valueOf(z)), new Throwable[0]);
                Iterator it = this.j.iterator();
                while (it.hasNext()) {
                    ((bd0) it.next()).c(str, z);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void d(bd0 bd0Var) {
        synchronized (this.k) {
            this.j.add(bd0Var);
        }
    }

    public boolean f(String str) {
        boolean zContains;
        synchronized (this.k) {
            zContains = this.i.contains(str);
        }
        return zContains;
    }

    public boolean g(String str) {
        boolean z;
        synchronized (this.k) {
            try {
                z = this.g.containsKey(str) || this.f.containsKey(str);
            } finally {
            }
        }
        return z;
    }

    public boolean h(String str) {
        boolean zContainsKey;
        synchronized (this.k) {
            zContainsKey = this.f.containsKey(str);
        }
        return zContainsKey;
    }

    public void i(bd0 bd0Var) {
        synchronized (this.k) {
            this.j.remove(bd0Var);
        }
    }

    public boolean j(String str) {
        return k(str, null);
    }

    public boolean k(String str, WorkerParameters.a aVar) {
        synchronized (this.k) {
            try {
                if (g(str)) {
                    wa1.c().a(l, String.format("Work %s is already enqueued for processing", str), new Throwable[0]);
                    return false;
                }
                ta3 ta3VarA = new ta3.c(this.b, this.c, this.d, this, this.e, str).c(this.h).b(aVar).a();
                ListenableFuture listenableFutureB = ta3VarA.b();
                listenableFutureB.W(new a(this, str, listenableFutureB), this.d.a());
                this.g.put(str, ta3VarA);
                this.d.getBackgroundExecutor().execute(ta3VarA);
                wa1.c().a(l, String.format("%s: processing %s", getClass().getSimpleName(), str), new Throwable[0]);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean l(String str) {
        boolean zE;
        synchronized (this.k) {
            try {
                wa1.c().a(l, String.format("Processor cancelling %s", str), new Throwable[0]);
                this.i.add(str);
                ta3 ta3Var = (ta3) this.f.remove(str);
                boolean z = ta3Var != null;
                if (ta3Var == null) {
                    ta3Var = (ta3) this.g.remove(str);
                }
                zE = e(str, ta3Var);
                if (z) {
                    m();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return zE;
    }

    public final void m() {
        synchronized (this.k) {
            try {
                if (this.f.isEmpty()) {
                    try {
                        this.b.startService(androidx.work.impl.foreground.a.e(this.b));
                    } catch (Throwable th) {
                        wa1.c().b(l, "Unable to stop foreground service", th);
                    }
                    PowerManager.WakeLock wakeLock = this.a;
                    if (wakeLock != null) {
                        wakeLock.release();
                        this.a = null;
                    }
                }
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    public boolean n(String str) {
        boolean zE;
        synchronized (this.k) {
            wa1.c().a(l, String.format("Processor stopping foreground work %s", str), new Throwable[0]);
            zE = e(str, (ta3) this.f.remove(str));
        }
        return zE;
    }

    public boolean o(String str) {
        boolean zE;
        synchronized (this.k) {
            wa1.c().a(l, String.format("Processor stopping background work %s", str), new Throwable[0]);
            zE = e(str, (ta3) this.g.remove(str));
        }
        return zE;
    }
}
