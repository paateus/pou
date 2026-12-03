package defpackage;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.a;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class hq0 implements w62, o93, bd0 {
    public static final String i = wa1.f("GreedyScheduler");
    public final Context a;
    public final z93 b;
    public final p93 c;
    public u50 e;
    public boolean f;
    public Boolean h;
    public final Set d = new HashSet();
    public final Object g = new Object();

    public hq0(Context context, a aVar, ou2 ou2Var, z93 z93Var) {
        this.a = context;
        this.b = z93Var;
        this.c = new p93(context, ou2Var, this);
        this.e = new u50(this, aVar.k());
    }

    @Override // defpackage.w62
    public boolean a() {
        return false;
    }

    @Override // defpackage.o93
    public void b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            wa1.c().a(i, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.b.x(str);
        }
    }

    @Override // defpackage.bd0
    public void c(String str, boolean z) {
        i(str);
    }

    @Override // defpackage.w62
    public void d(String str) {
        if (this.h == null) {
            g();
        }
        if (!this.h.booleanValue()) {
            wa1.c().d(i, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        h();
        wa1.c().a(i, String.format("Cancelling work ID %s", str), new Throwable[0]);
        u50 u50Var = this.e;
        if (u50Var != null) {
            u50Var.b(str);
        }
        this.b.x(str);
    }

    @Override // defpackage.w62
    public void e(ka3... ka3VarArr) {
        if (this.h == null) {
            g();
        }
        if (!this.h.booleanValue()) {
            wa1.c().d(i, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (ka3 ka3Var : ka3VarArr) {
            long jA = ka3Var.a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (ka3Var.b == v93.ENQUEUED) {
                if (jCurrentTimeMillis < jA) {
                    u50 u50Var = this.e;
                    if (u50Var != null) {
                        u50Var.a(ka3Var);
                    }
                } else if (!ka3Var.b()) {
                    wa1.c().a(i, String.format("Starting work for %s", ka3Var.a), new Throwable[0]);
                    this.b.u(ka3Var.a);
                } else if (ka3Var.j.h()) {
                    wa1.c().a(i, String.format("Ignoring WorkSpec %s, Requires device idle.", ka3Var), new Throwable[0]);
                } else if (ka3Var.j.e()) {
                    wa1.c().a(i, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", ka3Var), new Throwable[0]);
                } else {
                    hashSet.add(ka3Var);
                    hashSet2.add(ka3Var.a);
                }
            }
        }
        synchronized (this.g) {
            try {
                if (!hashSet.isEmpty()) {
                    wa1.c().a(i, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.d.addAll(hashSet);
                    this.c.d(this.d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // defpackage.o93
    public void f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            wa1.c().a(i, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.b.u(str);
        }
    }

    public final void g() {
        this.h = Boolean.valueOf(px1.b(this.a, this.b.i()));
    }

    public final void h() {
        if (this.f) {
            return;
        }
        this.b.m().d(this);
        this.f = true;
    }

    public final void i(String str) {
        synchronized (this.g) {
            try {
                Iterator it = this.d.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    ka3 ka3Var = (ka3) it.next();
                    if (ka3Var.a.equals(str)) {
                        wa1.c().a(i, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.d.remove(ka3Var);
                        this.c.d(this.d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
