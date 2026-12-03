package org.chromium.net.impl;

import defpackage.z23;
import java.nio.ByteBuffer;
import java.util.Locale;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.atomic.AtomicInteger;
import org.chromium.net.UploadDataProvider;
import org.chromium.net.UploadDataSink;
import org.chromium.net.impl.h;
import org.chromium.net.impl.j;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class h extends UploadDataSink {
    public final AtomicInteger a = new AtomicInteger(3);
    public final Executor b;
    public final Executor c;
    public final z23 d;
    public ByteBuffer e;
    public long f;
    public long g;
    public int h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements Executor {
        public final /* synthetic */ Executor a;
        public final /* synthetic */ h b;

        public a(h hVar, Executor executor) {
            this.a = executor;
            this.b = hVar;
        }

        @Override // java.util.concurrent.Executor
        public void execute(Runnable runnable) {
            try {
                this.a.execute(runnable);
            } catch (RejectedExecutionException e) {
                this.b.w(e);
            }
        }
    }

    public h(Executor executor, Executor executor2, UploadDataProvider uploadDataProvider) {
        this.b = new a(this, executor);
        this.c = executor2;
        this.d = new z23(uploadDataProvider);
    }

    public static /* synthetic */ void c(String str, Runnable runnable) {
        b72 b72VarA = b72.a("JavaUploadDataSinkBase#executeOnExecutor " + str + " running callback");
        try {
            runnable.run();
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void h(final Runnable runnable, final String str) {
        b72 b72VarA = b72.a("JavaUploadDataSinkBase#executeOnExecutor " + str);
        try {
            this.c.execute(new Runnable() { // from class: o01
                @Override // java.lang.Runnable
                public final void run() {
                    h.c(str, runnable);
                }
            });
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final void i(final j.a aVar, final String str) {
        try {
            b72 b72VarA = b72.a("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + str);
            try {
                this.b.execute(new Runnable() { // from class: m01
                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.p(str, aVar);
                    }
                });
                if (b72VarA != null) {
                    b72VarA.close();
                }
            } finally {
            }
        } catch (RejectedExecutionException e) {
            w(e);
        }
    }

    public abstract void j();

    public abstract Runnable k(j.a aVar);

    public int l() {
        return this.h;
    }

    public abstract Runnable m(j.a aVar);

    public abstract void n();

    public abstract void o(long j);

    @Override // org.chromium.net.UploadDataSink
    public void onReadError(Exception exc) {
        w(exc);
    }

    @Override // org.chromium.net.UploadDataSink
    public void onReadSucceeded(final boolean z) {
        if (this.a.compareAndSet(0, 2)) {
            h(k(new j.a() { // from class: l01
                @Override // org.chromium.net.impl.j.a
                public final void run() {
                    this.a.q(z);
                }
            }), "onReadSucceeded");
        } else {
            zk0.a("onReadSucceeded() called when not awaiting a read result; in state: ", this.a.get());
        }
    }

    @Override // org.chromium.net.UploadDataSink
    public void onRewindError(Exception exc) {
        w(exc);
    }

    @Override // org.chromium.net.UploadDataSink
    public void onRewindSucceeded() {
        if (this.a.compareAndSet(1, 2)) {
            z();
        } else {
            zk0.a("onRewindSucceeded() called when not awaiting a rewind; in state: ", this.a.get());
        }
    }

    public final /* synthetic */ void p(String str, j.a aVar) {
        b72 b72VarA = b72.a("Cronet JavaUploadDataSinkBase#executeOnUploadExecutor " + str + " running callback");
        try {
            m(aVar).run();
            if (b72VarA != null) {
                b72VarA.close();
            }
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public final /* synthetic */ void q(boolean z) {
        long j = this.f;
        if (j != -1 && j - this.g < this.e.remaining()) {
            w(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(this.g + this.e.remaining()), Long.valueOf(this.f))));
            return;
        }
        if (this.e.remaining() == 0 && !z) {
            w(new IllegalStateException("Bytes read can't be zero except for last chunk!"));
            return;
        }
        long jV = this.g + v(this.e);
        this.g = jV;
        long j2 = this.f;
        if (jV < j2 || (j2 == -1 && !z)) {
            this.a.set(0);
            x();
        } else if (j2 == -1) {
            j();
        } else if (j2 == jV) {
            j();
        } else {
            w(new IllegalArgumentException(String.format(Locale.getDefault(), "Read upload data length %d exceeds expected length %d", Long.valueOf(this.g), Long.valueOf(this.f))));
        }
    }

    public final /* synthetic */ void r() {
        this.h++;
    }

    public final /* synthetic */ void s() {
        this.d.read(this, this.e);
        this.c.execute(new Runnable() { // from class: q01
            @Override // java.lang.Runnable
            public final void run() {
                this.a.r();
            }
        });
    }

    public final /* synthetic */ void t(boolean z) {
        long length = this.d.getLength();
        this.f = length;
        if (length == 0) {
            j();
            return;
        }
        if (length <= 0 || length >= 8192) {
            this.e = ByteBuffer.allocateDirect(8192);
        } else {
            this.e = ByteBuffer.allocateDirect(((int) length) + 1);
        }
        o(this.f);
        if (z) {
            z();
        } else {
            this.a.set(1);
            this.d.rewind(this);
        }
    }

    public final /* synthetic */ void u() {
        n();
        this.a.set(0);
        x();
    }

    public abstract int v(ByteBuffer byteBuffer);

    public abstract void w(Throwable th);

    public final void x() {
        i(new j.a() { // from class: p01
            @Override // org.chromium.net.impl.j.a
            public final void run() {
                this.a.s();
            }
        }, "readFromProvider");
    }

    public void y(final boolean z) {
        i(new j.a() { // from class: k01
            @Override // org.chromium.net.impl.j.a
            public final void run() {
                this.a.t(z);
            }
        }, "start");
    }

    public final void z() {
        h(k(new j.a() { // from class: n01
            @Override // org.chromium.net.impl.j.a
            public final void run() {
                this.a.u();
            }
        }), "startRead");
    }
}
