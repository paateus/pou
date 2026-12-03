package ads_mobile_sdk;

import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.d94;
import defpackage.y44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ts3 {
    public final y44 a;
    public final d94 b;

    public ts3(d94 d94Var, y44 y44Var) {
        this.a = y44Var;
        this.b = d94Var;
    }

    public final void a(lq0 lq0Var, Runnable runnable) {
        try {
            new qr3(lq0Var, this.b, this.a).b();
            runnable.run();
        } finally {
        }
    }

    public final void b(lq0 lq0Var) {
        ((st1) this.a).a(lq0Var.a, -1L, null, null);
    }

    public final qr3 a(lq0 lq0Var) {
        return new qr3(lq0Var, this.b, this.a);
    }

    public final ListenableFuture a(lq0 lq0Var, ListenableFuture listenableFuture) {
        qr3 qr3Var = new qr3(lq0Var, this.b, this.a);
        qr3Var.b();
        Futures.a(listenableFuture, new ss3(qr3Var), MoreExecutors.a());
        return listenableFuture;
    }
}
