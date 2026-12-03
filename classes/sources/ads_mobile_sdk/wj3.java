package ads_mobile_sdk;

import com.google.common.base.Function;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.a64;
import defpackage.o44;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wj3 implements defpackage.k34 {
    public final na a;
    public final tj3 b;
    public final a64 c;
    public final ExecutorService d;
    public final ts3 e;
    public final AtomicReference f = new AtomicReference();

    public wj3(na naVar, tj3 tj3Var, a64 a64Var, ExecutorService executorService, ts3 ts3Var) {
        this.a = naVar;
        this.b = tj3Var;
        this.c = a64Var;
        this.d = executorService;
        this.e = ts3Var;
    }

    @Override // defpackage.k34
    public final ListenableFuture a() {
        FluentFuture fluentFutureI = FluentFuture.H(this.b.a(this.a.T(), this.a.v())).I(new Function() { // from class: dc4
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return this.a.a((o44) obj);
            }
        }, MoreExecutors.a());
        Futures.a(fluentFutureI, new vj3(this), this.d);
        return fluentFutureI;
    }

    public final /* synthetic */ o44 a(o44 o44Var) {
        this.f.set(o44Var);
        return o44Var;
    }
}
