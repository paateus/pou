package ads_mobile_sdk;

import com.google.common.util.concurrent.ListenableFuture;
import java.util.Map;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f1 implements defpackage.zi3 {
    public final Map a;
    public final zs b;
    public final ts3 c;
    public final qr3 d;
    public final long e;

    public f1(zs zsVar, Map map, na naVar, ts3 ts3Var) {
        this.a = map;
        this.b = zsVar;
        this.c = ts3Var;
        this.d = ts3Var.a(lq0.EVENT_ID_AD_ATTEST_SIGNALS_TASK);
        this.e = naVar.K();
    }

    @Override // java.util.concurrent.Callable
    public final Object call() {
        fh fhVar;
        try {
            try {
                try {
                    this.d.b();
                    ListenableFuture listenableFuture = (ListenableFuture) this.a.get("gs");
                    if (listenableFuture != null && (fhVar = (fh) listenableFuture.get(this.e, TimeUnit.MILLISECONDS)) != null) {
                        synchronized (this.b) {
                            this.b.C(fhVar.y());
                            this.b.d0(fhVar.v());
                        }
                    }
                    return null;
                } catch (ExecutionException e) {
                    e = e;
                    Throwable cause = e.getCause();
                    qr3 qr3Var = this.d;
                    if (cause != null) {
                        e = cause;
                    }
                    qr3Var.a(e);
                    return null;
                } catch (TimeoutException unused) {
                    this.c.b(lq0.EVENT_ID_AD_ATTEST_SIGNALS_TASK_TIMEOUT);
                    return null;
                }
            } catch (ClassCastException e2) {
                this.d.a(e2);
                return null;
            } catch (InterruptedException unused2) {
                Thread.currentThread().interrupt();
                return null;
            }
        } finally {
            this.d.a();
        }
    }
}
