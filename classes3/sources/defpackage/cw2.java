package defpackage;

import java.io.InterruptedIOException;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class cw2 {
    public static final b d = new b(null);
    public static final cw2 e = new a();
    public boolean a;
    public long b;
    public long c;

    public cw2 a() {
        this.a = false;
        return this;
    }

    public cw2 b() {
        this.c = 0L;
        return this;
    }

    public long c() {
        if (this.a) {
            return this.b;
        }
        t72.a("No deadline");
        return 0L;
    }

    public cw2 d(long j) {
        this.a = true;
        this.b = j;
        return this;
    }

    public boolean e() {
        return this.a;
    }

    public void f() throws InterruptedIOException {
        if (Thread.currentThread().isInterrupted()) {
            throw new InterruptedIOException("interrupted");
        }
        if (this.a && this.b - System.nanoTime() <= 0) {
            throw new InterruptedIOException("deadline reached");
        }
    }

    public cw2 g(long j, TimeUnit timeUnit) {
        timeUnit.getClass();
        if (j >= 0) {
            this.c = timeUnit.toNanos(j);
            return this;
        }
        nn.a("timeout < 0: ", j);
        return null;
    }

    public long h() {
        return this.c;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a extends cw2 {
        @Override // defpackage.cw2
        public cw2 g(long j, TimeUnit timeUnit) {
            timeUnit.getClass();
            return this;
        }

        @Override // defpackage.cw2
        public void f() {
        }

        @Override // defpackage.cw2
        public cw2 d(long j) {
            return this;
        }
    }
}
