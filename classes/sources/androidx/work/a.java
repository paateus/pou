package androidx.work;

import defpackage.ez0;
import defpackage.i50;
import defpackage.n52;
import defpackage.qy0;
import defpackage.sa3;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a {
    public final Executor a;
    public final Executor b;
    public final sa3 c;
    public final ez0 d;
    public final n52 e;
    public final String f;
    public final int g;
    public final int h;
    public final int i;
    public final int j;
    public final boolean k;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: androidx.work.a$a, reason: collision with other inner class name */
    public class ThreadFactoryC0031a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(0);
        public final /* synthetic */ boolean b;

        public ThreadFactoryC0031a(boolean z) {
            this.b = z;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.b ? "WM.task-" : "androidx.work-") + this.a.incrementAndGet());
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public Executor a;
        public sa3 b;
        public ez0 c;
        public Executor d;
        public n52 e;
        public String f;
        public int g = 4;
        public int h = 0;
        public int i = Integer.MAX_VALUE;
        public int j = 20;

        public a a() {
            return new a(this);
        }
    }

    public a(b bVar) {
        Executor executor = bVar.a;
        if (executor == null) {
            this.a = a(false);
        } else {
            this.a = executor;
        }
        Executor executor2 = bVar.d;
        if (executor2 == null) {
            this.k = true;
            this.b = a(true);
        } else {
            this.k = false;
            this.b = executor2;
        }
        sa3 sa3Var = bVar.b;
        if (sa3Var == null) {
            this.c = sa3.c();
        } else {
            this.c = sa3Var;
        }
        ez0 ez0Var = bVar.c;
        if (ez0Var == null) {
            this.d = ez0.c();
        } else {
            this.d = ez0Var;
        }
        n52 n52Var = bVar.e;
        if (n52Var == null) {
            this.e = new i50();
        } else {
            this.e = n52Var;
        }
        this.g = bVar.g;
        this.h = bVar.h;
        this.i = bVar.i;
        this.j = bVar.j;
        this.f = bVar.f;
    }

    public final Executor a(boolean z) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), b(z));
    }

    public final ThreadFactory b(boolean z) {
        return new ThreadFactoryC0031a(z);
    }

    public String c() {
        return this.f;
    }

    public qy0 d() {
        return null;
    }

    public Executor e() {
        return this.a;
    }

    public ez0 f() {
        return this.d;
    }

    public int g() {
        return this.i;
    }

    public int h() {
        return this.j;
    }

    public int i() {
        return this.h;
    }

    public int j() {
        return this.g;
    }

    public n52 k() {
        return this.e;
    }

    public Executor l() {
        return this.b;
    }

    public sa3 m() {
        return this.c;
    }
}
