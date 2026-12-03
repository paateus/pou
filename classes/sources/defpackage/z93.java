package defpackage;

import android.content.BroadcastReceiver;
import android.content.Context;
import androidx.work.WorkerParameters;
import androidx.work.a;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.ForceStopRunnable;
import defpackage.wa1;
import java.util.Arrays;
import java.util.List;
import java.util.UUID;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class z93 extends y93 {
    public static final String j = wa1.f("WorkManagerImpl");
    public static z93 k = null;
    public static z93 l = null;
    public static final Object m = new Object();
    public Context a;
    public a b;
    public WorkDatabase c;
    public ou2 d;
    public List e;
    public qx1 f;
    public ow1 g;
    public boolean h;
    public BroadcastReceiver.PendingResult i;

    public z93(Context context, a aVar, ou2 ou2Var, WorkDatabase workDatabase) {
        Context applicationContext = context.getApplicationContext();
        wa1.e(new wa1.a(aVar.j()));
        List listG = g(applicationContext, aVar, ou2Var);
        q(context, aVar, ou2Var, workDatabase, listG, new qx1(context, aVar, ou2Var, workDatabase, listG));
    }

    public static void e(Context context, a aVar) {
        synchronized (m) {
            try {
                z93 z93Var = k;
                if (z93Var != null && l != null) {
                    throw new IllegalStateException("WorkManager is already initialized.  Did you try to initialize it manually without disabling WorkManagerInitializer? See WorkManager#initialize(Context, Configuration) or the class level Javadoc for more information.");
                }
                if (z93Var == null) {
                    Context applicationContext = context.getApplicationContext();
                    if (l == null) {
                        l = new z93(applicationContext, aVar, new aa3(aVar.l()));
                    }
                    k = l;
                }
            } finally {
            }
        }
    }

    public static z93 j() {
        synchronized (m) {
            try {
                z93 z93Var = k;
                if (z93Var != null) {
                    return z93Var;
                }
                return l;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public static z93 k(Context context) {
        z93 z93VarJ;
        synchronized (m) {
            try {
                z93VarJ = j();
                if (z93VarJ == null) {
                    context.getApplicationContext();
                    throw new IllegalStateException("WorkManager is not initialized properly.  You have explicitly disabled WorkManagerInitializer in your manifest, have not manually called WorkManager#initialize at this point, and your Application does not implement Configuration.Provider.");
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z93VarJ;
    }

    @Override // defpackage.y93
    public zm1 a(String str) {
        vp vpVarD = vp.d(str, this);
        this.d.b(vpVarD);
        return vpVarD.e();
    }

    @Override // defpackage.y93
    public zm1 c(List list) {
        if (!list.isEmpty()) {
            return new r93(this, list).a();
        }
        kn.a("enqueue needs at least one WorkRequest.");
        return null;
    }

    public zm1 f(UUID uuid) {
        vp vpVarB = vp.b(uuid, this);
        this.d.b(vpVarB);
        return vpVarB.e();
    }

    public List g(Context context, a aVar, ou2 ou2Var) {
        return Arrays.asList(z62.a(context, this), new hq0(context, aVar, ou2Var, this));
    }

    public Context h() {
        return this.a;
    }

    public a i() {
        return this.b;
    }

    public ow1 l() {
        return this.g;
    }

    public qx1 m() {
        return this.f;
    }

    public List n() {
        return this.e;
    }

    public WorkDatabase o() {
        return this.c;
    }

    public ou2 p() {
        return this.d;
    }

    public final void q(Context context, a aVar, ou2 ou2Var, WorkDatabase workDatabase, List list, qx1 qx1Var) {
        Context applicationContext = context.getApplicationContext();
        this.a = applicationContext;
        this.b = aVar;
        this.d = ou2Var;
        this.c = workDatabase;
        this.e = list;
        this.f = qx1Var;
        this.g = new ow1(workDatabase);
        this.h = false;
        if (applicationContext.isDeviceProtectedStorage()) {
            t72.a("Cannot initialize WorkManager in direct boot mode");
        } else {
            this.d.b(new ForceStopRunnable(applicationContext, this));
        }
    }

    public void r() {
        synchronized (m) {
            try {
                this.h = true;
                BroadcastReceiver.PendingResult pendingResult = this.i;
                if (pendingResult != null) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void s() {
        au2.b(h());
        o().workSpecDao().u();
        z62.b(i(), o(), n());
    }

    public void t(BroadcastReceiver.PendingResult pendingResult) {
        synchronized (m) {
            try {
                this.i = pendingResult;
                if (this.h) {
                    pendingResult.finish();
                    this.i = null;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void u(String str) {
        v(str, null);
    }

    public void v(String str, WorkerParameters.a aVar) {
        this.d.b(new up2(this, str, aVar));
    }

    public void w(String str) {
        this.d.b(new wq2(this, str, true));
    }

    public void x(String str) {
        this.d.b(new wq2(this, str, false));
    }

    public z93(Context context, a aVar, ou2 ou2Var, boolean z) {
        this(context, aVar, ou2Var, WorkDatabase.create(context.getApplicationContext(), ou2Var.getBackgroundExecutor(), z));
    }

    public z93(Context context, a aVar, ou2 ou2Var) {
        this(context, aVar, ou2Var, context.getResources().getBoolean(dz1.a));
    }
}
