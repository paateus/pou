package defpackage;

import java.util.concurrent.Executor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class wi extends pu2 {
    public static volatile wi c;
    public static final Executor d = new Executor() { // from class: ui
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            wi.g().c(runnable);
        }
    };
    public static final Executor e = new Executor() { // from class: vi
        @Override // java.util.concurrent.Executor
        public final void execute(Runnable runnable) {
            wi.g().a(runnable);
        }
    };
    public pu2 a;
    public final pu2 b;

    public wi() {
        m50 m50Var = new m50();
        this.b = m50Var;
        this.a = m50Var;
    }

    public static Executor f() {
        return e;
    }

    public static wi g() {
        if (c != null) {
            return c;
        }
        synchronized (wi.class) {
            try {
                if (c == null) {
                    c = new wi();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return c;
    }

    @Override // defpackage.pu2
    public void a(Runnable runnable) {
        this.a.a(runnable);
    }

    @Override // defpackage.pu2
    public boolean b() {
        return this.a.b();
    }

    @Override // defpackage.pu2
    public void c(Runnable runnable) {
        this.a.c(runnable);
    }
}
