package defpackage;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class op {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public Object a;
        public d b;
        public z22 c = z22.q();
        public boolean d;

        public void a(Runnable runnable, Executor executor) {
            z22 z22Var = this.c;
            if (z22Var != null) {
                z22Var.W(runnable, executor);
            }
        }

        public void b() {
            this.a = null;
            this.b = null;
            this.c.n(null);
        }

        public boolean c(Object obj) {
            this.d = true;
            d dVar = this.b;
            boolean z = dVar != null && dVar.a(obj);
            if (z) {
                d();
            }
            return z;
        }

        public final void d() {
            this.a = null;
            this.b = null;
            this.c = null;
        }

        public boolean e(Throwable th) {
            this.d = true;
            d dVar = this.b;
            boolean z = dVar != null && dVar.b(th);
            if (z) {
                d();
            }
            return z;
        }

        public void finalize() {
            z22 z22Var;
            d dVar = this.b;
            if (dVar != null && !dVar.isDone()) {
                dVar.b(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.a));
            }
            if (this.d || (z22Var = this.c) == null) {
                return;
            }
            z22Var.n(null);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends Throwable {
        public b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface c {
        Object a(a aVar);
    }

    public static ListenableFuture a(c cVar) {
        a aVar = new a();
        d dVar = new d(aVar);
        aVar.b = dVar;
        aVar.a = cVar.getClass();
        try {
            Object objA = cVar.a(aVar);
            if (objA == null) {
                return dVar;
            }
            aVar.a = objA;
            return dVar;
        } catch (Exception e) {
            dVar.b(e);
            return dVar;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class d implements ListenableFuture {
        public final WeakReference a;
        public final h0 b = new a();

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public class a extends h0 {
            public a() {
            }

            @Override // defpackage.h0
            public String k() {
                a aVar = (a) d.this.a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.a + "]";
            }
        }

        public d(a aVar) {
            this.a = new WeakReference(aVar);
        }

        public void W(Runnable runnable, Executor executor) {
            this.b.W(runnable, executor);
        }

        public boolean a(Object obj) {
            return this.b.n(obj);
        }

        public boolean b(Throwable th) {
            return this.b.o(th);
        }

        public boolean cancel(boolean z) {
            a aVar = (a) this.a.get();
            boolean zCancel = this.b.cancel(z);
            if (zCancel && aVar != null) {
                aVar.b();
            }
            return zCancel;
        }

        public Object get() {
            return this.b.get();
        }

        public boolean isCancelled() {
            return this.b.isCancelled();
        }

        public boolean isDone() {
            return this.b.isDone();
        }

        public String toString() {
            return this.b.toString();
        }

        public Object get(long j, TimeUnit timeUnit) {
            return this.b.get(j, timeUnit);
        }
    }
}
