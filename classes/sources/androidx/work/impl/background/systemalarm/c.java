package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.impl.background.systemalarm.d;
import defpackage.bd0;
import defpackage.ka3;
import defpackage.o93;
import defpackage.p93;
import defpackage.qa3;
import defpackage.r43;
import defpackage.wa1;
import java.util.Collections;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class c implements o93, bd0, qa3.b {
    public static final String j = wa1.f("DelayMetCommandHandler");
    public final Context a;
    public final int b;
    public final String c;
    public final d d;
    public final p93 e;
    public PowerManager.WakeLock h;
    public boolean i = false;
    public int g = 0;
    public final Object f = new Object();

    public c(Context context, int i, String str, d dVar) {
        this.a = context;
        this.b = i;
        this.d = dVar;
        this.c = str;
        this.e = new p93(context, dVar.f(), this);
    }

    @Override // qa3.b
    public void a(String str) {
        wa1.c().a(j, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        g();
    }

    @Override // defpackage.o93
    public void b(List list) {
        g();
    }

    @Override // defpackage.bd0
    public void c(String str, boolean z) {
        wa1.c().a(j, String.format("onExecuted %s, %s", str, Boolean.valueOf(z)), new Throwable[0]);
        d();
        if (z) {
            Intent intentE = a.e(this.a, this.c);
            d dVar = this.d;
            dVar.k(new d.b(dVar, intentE, this.b));
        }
        if (this.i) {
            Intent intentA = a.a(this.a);
            d dVar2 = this.d;
            dVar2.k(new d.b(dVar2, intentA, this.b));
        }
    }

    public final void d() {
        synchronized (this.f) {
            try {
                this.e.e();
                this.d.h().c(this.c);
                PowerManager.WakeLock wakeLock = this.h;
                if (wakeLock != null && wakeLock.isHeld()) {
                    wa1.c().a(j, String.format("Releasing wakelock %s for WorkSpec %s", this.h, this.c), new Throwable[0]);
                    this.h.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void e() {
        this.h = r43.b(this.a, String.format("%s (%s)", this.c, Integer.valueOf(this.b)));
        wa1 wa1VarC = wa1.c();
        String str = j;
        wa1VarC.a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.h, this.c), new Throwable[0]);
        this.h.acquire();
        ka3 ka3VarL = this.d.g().o().workSpecDao().l(this.c);
        if (ka3VarL == null) {
            g();
            return;
        }
        boolean zB = ka3VarL.b();
        this.i = zB;
        if (zB) {
            this.e.d(Collections.singletonList(ka3VarL));
        } else {
            wa1.c().a(str, String.format("No constraints for %s", this.c), new Throwable[0]);
            f(Collections.singletonList(this.c));
        }
    }

    @Override // defpackage.o93
    public void f(List list) {
        if (list.contains(this.c)) {
            synchronized (this.f) {
                try {
                    if (this.g == 0) {
                        this.g = 1;
                        wa1.c().a(j, String.format("onAllConstraintsMet for %s", this.c), new Throwable[0]);
                        if (this.d.e().j(this.c)) {
                            this.d.h().b(this.c, 600000L, this);
                        } else {
                            d();
                        }
                    } else {
                        wa1.c().a(j, String.format("Already started work for %s", this.c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public final void g() {
        synchronized (this.f) {
            try {
                if (this.g < 2) {
                    this.g = 2;
                    wa1 wa1VarC = wa1.c();
                    String str = j;
                    wa1VarC.a(str, String.format("Stopping work for WorkSpec %s", this.c), new Throwable[0]);
                    Intent intentF = a.f(this.a, this.c);
                    d dVar = this.d;
                    dVar.k(new d.b(dVar, intentF, this.b));
                    if (this.d.e().g(this.c)) {
                        wa1.c().a(str, String.format("WorkSpec %s needs to be rescheduled", this.c), new Throwable[0]);
                        Intent intentE = a.e(this.a, this.c);
                        d dVar2 = this.d;
                        dVar2.k(new d.b(dVar2, intentE, this.b));
                    } else {
                        wa1.c().a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.c), new Throwable[0]);
                    }
                } else {
                    wa1.c().a(j, String.format("Already stopped work for %s", this.c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
