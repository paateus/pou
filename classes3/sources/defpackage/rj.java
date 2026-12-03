package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class rj extends cw2 {
    public static final a i = new a(null);
    public static final long j = 60000;
    public static final long k = TimeUnit.MILLISECONDS.toNanos(60000);
    public static rj l;
    public boolean f;
    public rj g;
    public long h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends Thread {
        public b() {
            super("Okio Watchdog");
            setDaemon(true);
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            rj rjVarC;
            while (true) {
                try {
                    synchronized (rj.class) {
                        rjVarC = rj.i.c();
                        if (rjVarC == rj.l) {
                            rj.l = null;
                            return;
                        }
                        j03 j03Var = j03.a;
                    }
                    if (rjVarC != null) {
                        rjVarC.z();
                    }
                } catch (InterruptedException unused) {
                    continue;
                }
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c implements jm2 {
        public final /* synthetic */ jm2 b;

        public c(jm2 jm2Var) {
            this.b = jm2Var;
        }

        @Override // defpackage.jm2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public rj timeout() {
            return rj.this;
        }

        @Override // defpackage.jm2, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            rj rjVar = rj.this;
            jm2 jm2Var = this.b;
            rjVar.t();
            try {
                jm2Var.close();
                j03 j03Var = j03.a;
                if (rjVar.u()) {
                    throw rjVar.n(null);
                }
            } catch (IOException e) {
                if (!rjVar.u()) {
                    throw e;
                }
                throw rjVar.n(e);
            } finally {
                rjVar.u();
            }
        }

        @Override // defpackage.jm2, java.io.Flushable
        public void flush() throws IOException {
            rj rjVar = rj.this;
            jm2 jm2Var = this.b;
            rjVar.t();
            try {
                jm2Var.flush();
                j03 j03Var = j03.a;
                if (rjVar.u()) {
                    throw rjVar.n(null);
                }
            } catch (IOException e) {
                if (!rjVar.u()) {
                    throw e;
                }
                throw rjVar.n(e);
            } finally {
                rjVar.u();
            }
        }

        @Override // defpackage.jm2
        public void m0(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            dc3.b(pnVar.size(), 0L, j);
            while (true) {
                long j2 = 0;
                if (j <= 0) {
                    return;
                }
                u72 u72Var = pnVar.a;
                u72Var.getClass();
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += u72Var.c - u72Var.b;
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        u72Var = u72Var.f;
                        u72Var.getClass();
                    }
                }
                rj rjVar = rj.this;
                jm2 jm2Var = this.b;
                rjVar.t();
                try {
                    try {
                        jm2Var.m0(pnVar, j2);
                        j03 j03Var = j03.a;
                        if (rjVar.u()) {
                            throw rjVar.n(null);
                        }
                        j -= j2;
                    } catch (IOException e) {
                        if (!rjVar.u()) {
                            throw e;
                        }
                        throw rjVar.n(e);
                    }
                } catch (Throwable th) {
                    rjVar.u();
                    throw th;
                }
            }
        }

        public String toString() {
            return "AsyncTimeout.sink(" + this.b + ')';
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d implements cp2 {
        public final /* synthetic */ cp2 b;

        public d(cp2 cp2Var) {
            this.b = cp2Var;
        }

        @Override // defpackage.cp2
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public rj timeout() {
            return rj.this;
        }

        @Override // defpackage.cp2, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
            rj rjVar = rj.this;
            cp2 cp2Var = this.b;
            rjVar.t();
            try {
                cp2Var.close();
                j03 j03Var = j03.a;
                if (rjVar.u()) {
                    throw rjVar.n(null);
                }
            } catch (IOException e) {
                if (!rjVar.u()) {
                    throw e;
                }
                throw rjVar.n(e);
            } finally {
                rjVar.u();
            }
        }

        @Override // defpackage.cp2
        public long read(pn pnVar, long j) throws IOException {
            pnVar.getClass();
            rj rjVar = rj.this;
            cp2 cp2Var = this.b;
            rjVar.t();
            try {
                long j2 = cp2Var.read(pnVar, j);
                if (rjVar.u()) {
                    throw rjVar.n(null);
                }
                return j2;
            } catch (IOException e) {
                if (rjVar.u()) {
                    throw rjVar.n(e);
                }
                throw e;
            } finally {
                rjVar.u();
            }
        }

        public String toString() {
            return "AsyncTimeout.source(" + this.b + ')';
        }
    }

    public final IOException n(IOException iOException) {
        return v(iOException);
    }

    public final void t() {
        long jH = h();
        boolean zE = e();
        if (jH != 0 || zE) {
            i.e(this, jH, zE);
        }
    }

    public final boolean u() {
        return i.d(this);
    }

    public IOException v(IOException iOException) {
        InterruptedIOException interruptedIOException = new InterruptedIOException("timeout");
        if (iOException != null) {
            interruptedIOException.initCause(iOException);
        }
        return interruptedIOException;
    }

    public final long w(long j2) {
        return this.h - j2;
    }

    public final jm2 x(jm2 jm2Var) {
        jm2Var.getClass();
        return new c(jm2Var);
    }

    public final cp2 y(cp2 cp2Var) {
        cp2Var.getClass();
        return new d(cp2Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final rj c() throws InterruptedException {
            rj rjVar = rj.l;
            rjVar.getClass();
            rj rjVar2 = rjVar.g;
            if (rjVar2 == null) {
                long jNanoTime = System.nanoTime();
                rj.class.wait(rj.j);
                rj rjVar3 = rj.l;
                rjVar3.getClass();
                if (rjVar3.g != null || System.nanoTime() - jNanoTime < rj.k) {
                    return null;
                }
                return rj.l;
            }
            long jW = rjVar2.w(System.nanoTime());
            if (jW > 0) {
                long j = jW / 1000000;
                rj.class.wait(j, (int) (jW - (1000000 * j)));
                return null;
            }
            rj rjVar4 = rj.l;
            rjVar4.getClass();
            rjVar4.g = rjVar2.g;
            rjVar2.g = null;
            return rjVar2;
        }

        public final boolean d(rj rjVar) {
            synchronized (rj.class) {
                if (!rjVar.f) {
                    return false;
                }
                rjVar.f = false;
                for (rj rjVar2 = rj.l; rjVar2 != null; rjVar2 = rjVar2.g) {
                    if (rjVar2.g == rjVar) {
                        rjVar2.g = rjVar.g;
                        rjVar.g = null;
                        return false;
                    }
                }
                return true;
            }
        }

        public final void e(rj rjVar, long j, boolean z) {
            synchronized (rj.class) {
                try {
                    if (rjVar.f) {
                        throw new IllegalStateException("Unbalanced enter/exit");
                    }
                    rjVar.f = true;
                    if (rj.l == null) {
                        rj.l = new rj();
                        new b().start();
                    }
                    long jNanoTime = System.nanoTime();
                    if (j != 0 && z) {
                        rjVar.h = Math.min(j, rjVar.c() - jNanoTime) + jNanoTime;
                    } else if (j != 0) {
                        rjVar.h = j + jNanoTime;
                    } else {
                        if (!z) {
                            throw new AssertionError();
                        }
                        rjVar.h = rjVar.c();
                    }
                    long jW = rjVar.w(jNanoTime);
                    rj rjVar2 = rj.l;
                    rjVar2.getClass();
                    while (rjVar2.g != null) {
                        rj rjVar3 = rjVar2.g;
                        rjVar3.getClass();
                        if (jW < rjVar3.w(jNanoTime)) {
                            break;
                        }
                        rjVar2 = rjVar2.g;
                        rjVar2.getClass();
                    }
                    rjVar.g = rjVar2.g;
                    rjVar2.g = rjVar;
                    if (rjVar2 == rj.l) {
                        rj.class.notify();
                    }
                    j03 j03Var = j03.a;
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        public a() {
        }
    }

    public void z() {
    }
}
