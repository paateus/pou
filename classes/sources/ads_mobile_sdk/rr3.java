package ads_mobile_sdk;

import java.io.Closeable;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class rr3 implements Closeable {
    public ks3 a;
    public final rr3 b;
    public final long c;
    public final AtomicBoolean d;
    public final AtomicLong e;
    public final AtomicLong f;

    public rr3(s11 s11Var, ks3 ks3Var, UUID uuid, rr3 rr3Var, long j, boolean z) {
        s11Var.getClass();
        ks3Var.getClass();
        uuid.getClass();
        this.a = ks3Var;
        this.b = rr3Var;
        this.c = j;
        this.d = new AtomicBoolean(false);
        this.e = new AtomicLong();
        this.f = new AtomicLong();
        defpackage.bj3.b(s11Var, uuid);
    }

    public abstract rr3 a(s11 s11Var, List list, boolean z);

    public void a() {
        if (this.d.getAndSet(true)) {
            sr3.a("This trace " + e().c.name() + " has already finished, can't finish again");
            return;
        }
        uj2 uj2VarE = e();
        a aVar = s80.b;
        long j = this.e.get();
        defpackage.w80 w80Var = defpackage.w80.d;
        uj2VarE.b(u80.t(j, w80Var));
        e().a(u80.t(this.f.get(), w80Var));
        rr3 rr3Var = this.b;
        if (rr3Var != null) {
            rr3Var.f.addAndGet(s80.y(s80.O(e().b(), e().a())));
        }
        h();
        defpackage.bj3.c(e(), this.a);
    }

    public final void b(Throwable th) {
        th.getClass();
        if (!this.d.get()) {
            e().m = false;
            e().n = th;
            return;
        }
        sr3.a("This trace " + e().c.name() + " has already finished, can't set exception");
    }

    public final int c() {
        return e().a;
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        hs3.a(this);
    }

    public final rr3 d() {
        return this.b;
    }

    public abstract uj2 e();

    public final long f() {
        return this.c;
    }

    public final ks3 g() {
        return this.a;
    }

    public abstract void h();

    public final AtomicBoolean b() {
        return this.d;
    }

    public final void a(Throwable th) {
        th.getClass();
        if (this.d.get()) {
            sr3.a("This trace " + e().c.name() + " has already finished, can't set causing exception");
            return;
        }
        e().m = false;
        e().o = th;
    }

    public final void a(ks3 ks3Var) {
        ks3Var.getClass();
        this.a = ks3Var;
    }
}
