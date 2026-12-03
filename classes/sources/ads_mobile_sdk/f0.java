package ads_mobile_sdk;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import com.google.common.base.Splitter;
import defpackage.d94;
import defpackage.l74;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f0 extends nc1 implements Application.ActivityLifecycleCallbacks {
    public final Application c;
    public final WeakReference d;
    public final o20 e;
    public final ex0 f;
    public final d94 g;
    public final LinkedHashSet h;
    public final LinkedHashSet i;
    public r j;
    public Activity k;
    public boolean l;
    public b21 m;
    public boolean n;
    public boolean o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(Context context, Application application, WeakReference weakReference, o20 o20Var, ex0 ex0Var, d94 d94Var) {
        super(s11.CUI_NAME_SDKINIT_ACTIVITY_TRACKER, 2);
        context.getClass();
        application.getClass();
        weakReference.getClass();
        o20Var.getClass();
        ex0Var.getClass();
        d94Var.getClass();
        this.c = application;
        this.d = weakReference;
        this.e = o20Var;
        this.f = ex0Var;
        this.g = d94Var;
        this.h = new LinkedHashSet();
        this.i = new LinkedHashSet();
        this.j = r.b;
        this.o = l74.a(context);
    }

    public final void a(Activity activity, r rVar) {
        activity.getClass();
        rVar.getClass();
        synchronized (this) {
            try {
                if (vz0.a(activity, this.k)) {
                    this.j = rVar;
                } else {
                    if (rVar.a < this.j.a) {
                        return;
                    }
                    this.k = activity;
                    this.j = rVar;
                }
                if (rVar == r.h) {
                    this.l = false;
                    if (i()) {
                        f01.b("App is now foregrounded", null);
                        this.o = false;
                        b21 b21Var = this.m;
                        if (b21Var != null) {
                            a.a(b21Var, (CancellationException) null, 1, (Object) null);
                        }
                        this.m = null;
                        this.n = true;
                        a aVar = s80.b;
                        this.g.getClass();
                        long jT = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                        for (defpackage.u24 u24Var : this.h) {
                            o20 o20Var = this.e;
                            u uVar = new u(u24Var, jT, null);
                            sb0 sb0Var = sb0.a;
                            o20Var.getClass();
                            sb0Var.getClass();
                            zn.d(o20Var, sb0Var, (s20) null, new ws3(uVar, null), 2, (Object) null);
                        }
                    }
                } else if (rVar == r.c) {
                    this.l = true;
                    o20 o20Var2 = this.e;
                    w wVar = new w(this, null);
                    sb0 sb0Var2 = sb0.a;
                    o20Var2.getClass();
                    sb0Var2.getClass();
                    this.m = zn.d(o20Var2, sb0Var2, (s20) null, new ws3(wVar, null), 2, (Object) null);
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void b(defpackage.f04 f04Var) {
        f04Var.getClass();
        synchronized (this) {
            try {
                Iterator it = this.i.iterator();
                while (it.hasNext()) {
                    WeakReference weakReference = (WeakReference) it.next();
                    if (weakReference.get() == null || vz0.a(weakReference.get(), f04Var)) {
                        it.remove();
                    }
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final Activity g() {
        Activity activity;
        synchronized (this) {
            activity = this.k;
        }
        return activity;
    }

    public final boolean i() {
        boolean z;
        synchronized (this) {
            z = this.o;
        }
        return z;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityCreated(Activity activity, Bundle bundle) {
        activity.getClass();
        a(activity, r.e);
        a(new x(activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityDestroyed(Activity activity) {
        activity.getClass();
        synchronized (this) {
            try {
                if (vz0.a(activity, this.k)) {
                    this.k = null;
                    this.j = r.b;
                }
                j03 j03Var = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        a(new y(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityPaused(Activity activity) {
        activity.getClass();
        a(activity, r.d);
        a(new z(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityResumed(Activity activity) {
        activity.getClass();
        a(activity, r.h);
        a(new a0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        activity.getClass();
        bundle.getClass();
        a(new b0(activity, bundle));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStarted(Activity activity) {
        activity.getClass();
        a(activity, r.g);
        a(new c0(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public final void onActivityStopped(Activity activity) {
        activity.getClass();
        a(activity, r.c);
        a(new d0(activity));
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        return a(this);
    }

    public final void a(nm0 nm0Var) {
        synchronized (this) {
            Iterator it = bw.v0(this.i).iterator();
            while (it.hasNext()) {
                defpackage.f04 f04Var = (defpackage.f04) ((WeakReference) it.next()).get();
                if (f04Var != null) {
                    try {
                        nm0Var.invoke(f04Var);
                    } catch (Exception e) {
                        Splitter splitter = f01.a;
                        f01.c("Failed to dispatch Activity lifecycle event", e);
                    }
                }
            }
            yv.G(this.i, t.a);
        }
    }

    public final void a(defpackage.f04 f04Var) {
        f04Var.getClass();
        synchronized (this) {
            this.i.add(new WeakReference(f04Var));
        }
    }

    public final void a(defpackage.u24 u24Var) {
        u24Var.getClass();
        synchronized (this) {
            this.h.remove(u24Var);
        }
    }

    public static /* synthetic */ q01 a(f0 f0Var) {
        j03 j03Var;
        synchronized (f0Var) {
            try {
                Context context = (Context) f0Var.d.get();
                if (context != null && (context instanceof Activity)) {
                    f0Var.k = (Activity) context;
                    f0Var.j = r.f;
                }
                j03 j03Var2 = j03.a;
            } catch (Throwable th) {
                throw th;
            }
        }
        f0Var.c.registerActivityLifecycleCallbacks(f0Var);
        boolean zI = f0Var.i();
        Splitter splitter = f01.a;
        f01.b("App is initially ".concat(zI ? "backgrounded" : "foregrounded"), null);
        a aVar = s80.b;
        f0Var.g.getClass();
        long jT = u80.t(d94.b(), defpackage.w80.d);
        synchronized (f0Var) {
            try {
                Iterator it = f0Var.h.iterator();
                while (it.hasNext()) {
                    xs3.a(f0Var.e, new e0(zI, (defpackage.u24) it.next(), jT, null));
                }
                j03Var = j03.a;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        return new q01(j03Var);
    }
}
