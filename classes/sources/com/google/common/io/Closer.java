package com.google.common.io;

import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import java.io.Closeable;
import java.io.IOException;
import java.lang.reflect.Method;
import java.util.ArrayDeque;
import java.util.Deque;
import java.util.logging.Level;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@ElementTypesAreNonnullByDefault
/* loaded from: /content/classes.dex */
public final class Closer implements Closeable {
    public static final Suppressor d;
    public final Suppressor a;
    public final Deque b = new ArrayDeque(4);
    public Throwable c;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class LoggingSuppressor implements Suppressor {
        public static final LoggingSuppressor a = new LoggingSuppressor();

        @Override // com.google.common.io.Closer.Suppressor
        public void a(Closeable closeable, Throwable th, Throwable th2) {
            Closeables.a.log(Level.WARNING, "Suppressing exception thrown when closing " + closeable, th2);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SuppressingSuppressor implements Suppressor {
        public final Method a;

        public SuppressingSuppressor(Method method) {
            this.a = method;
        }

        public static SuppressingSuppressor b() {
            try {
                return new SuppressingSuppressor(Throwable.class.getMethod("addSuppressed", Throwable.class));
            } catch (Throwable unused) {
                return null;
            }
        }

        @Override // com.google.common.io.Closer.Suppressor
        public void a(Closeable closeable, Throwable th, Throwable th2) {
            if (th == th2) {
                return;
            }
            try {
                this.a.invoke(th, th2);
            } catch (Throwable unused) {
                LoggingSuppressor.a.a(closeable, th, th2);
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface Suppressor {
        void a(Closeable closeable, Throwable th, Throwable th2);
    }

    static {
        Suppressor suppressorB = SuppressingSuppressor.b();
        if (suppressorB == null) {
            suppressorB = LoggingSuppressor.a;
        }
        d = suppressorB;
    }

    public Closer(Suppressor suppressor) {
        this.a = (Suppressor) Preconditions.r(suppressor);
    }

    public static Closer a() {
        return new Closer(d);
    }

    public Closeable b(Closeable closeable) {
        if (closeable != null) {
            this.b.addFirst(closeable);
        }
        return closeable;
    }

    public RuntimeException c(Throwable th) throws Throwable {
        Preconditions.r(th);
        this.c = th;
        Throwables.m(th, IOException.class);
        throw new RuntimeException(th);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        Throwable th = this.c;
        while (!this.b.isEmpty()) {
            Closeable closeable = (Closeable) this.b.removeFirst();
            try {
                closeable.close();
            } catch (Throwable th2) {
                if (th == null) {
                    th = th2;
                } else {
                    this.a.a(closeable, th, th2);
                }
            }
        }
        if (this.c != null || th == null) {
            return;
        }
        Throwables.m(th, IOException.class);
        mn.a(th);
    }
}
