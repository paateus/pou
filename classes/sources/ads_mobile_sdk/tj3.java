package ads_mobile_sdk;

import ads_mobile_sdk.tj3;
import com.google.common.base.Function;
import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.FluentFuture;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import com.google.common.util.concurrent.MoreExecutors;
import defpackage.aw3;
import defpackage.o44;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutorService;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class tj3 {
    public final aw3 a;
    public final aw3 b;
    public final aw3 c;
    public final aw3 d;
    public final ExecutorService e;
    public final ts3 f;
    public final kb g;

    public tj3(aw3 aw3Var, aw3 aw3Var2, aw3 aw3Var3, aw3 aw3Var4, na naVar, ExecutorService executorService, ts3 ts3Var) {
        this.a = aw3Var;
        this.b = aw3Var2;
        this.c = aw3Var3;
        this.d = aw3Var4;
        this.e = executorService;
        this.f = ts3Var;
        this.g = naVar.I();
    }

    public final FluentFuture a(kb kbVar, boolean z) {
        FluentFuture fluentFutureA = a(kbVar);
        return (!z || kbVar == this.g) ? fluentFutureA : FluentFuture.H(fluentFutureA).F(Throwable.class, new Function() { // from class: o84
            @Override // com.google.common.base.Function
            public final Object apply(Object obj) {
                return tj3.a((Throwable) obj);
            }
        }, MoreExecutors.a()).J(new sj3(this), MoreExecutors.a());
    }

    public final o44 b(kb kbVar) {
        int iOrdinal = kbVar.ordinal();
        if (iOrdinal == 1) {
            return (o44) this.a.get();
        }
        if (iOrdinal == 2) {
            return (o44) this.b.get();
        }
        if (iOrdinal == 3) {
            return (o44) this.c.get();
        }
        if (iOrdinal == 4) {
            return (o44) this.d.get();
        }
        defpackage.s72.a();
        return null;
    }

    public final FluentFuture a(final kb kbVar) {
        return FluentFuture.H(Futures.m(new Callable() { // from class: p84
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.b(kbVar);
            }
        }, this.e)).J(new AsyncFunction() { // from class: q84
            public final ListenableFuture apply(Object obj) {
                o44 o44Var = (o44) obj;
                return Futures.n(o44Var.a(), new Function() { // from class: r84
                    @Override // com.google.common.base.Function
                    public final Object apply(Object obj2) {
                        return tj3.a(o44Var, (Void) obj2);
                    }
                }, MoreExecutors.a());
            }
        }, MoreExecutors.a());
    }

    public static /* synthetic */ o44 a(Throwable th) {
        return null;
    }

    public static /* synthetic */ o44 a(o44 o44Var, Void r1) {
        return o44Var;
    }
}
