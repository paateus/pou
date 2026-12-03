package ads_mobile_sdk;

import androidx.webkit.WebViewCompat;
import defpackage.qd4;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class el1 extends lt2 implements bn0 {
    public final /* synthetic */ r31 a;
    public final /* synthetic */ Executor b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public el1(r31 r31Var, Executor executor, r10 r10Var) {
        super(2, r10Var);
        this.a = r31Var;
        this.b = executor;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new el1(this.a, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new el1(this.a, this.b, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        AtomicBoolean atomicBoolean = az3.a;
        r31 r31Var = this.a;
        Executor executor = this.b;
        r31Var.getClass();
        executor.getClass();
        boolean z = false;
        if (az3.e.get()) {
            try {
                WebViewCompat.prerenderUrlAsync(r31Var, "https://googlemobileads.com/warmup", null, executor, new qd4());
                z = true;
            } catch (Exception unused) {
                az3.e.set(false);
            }
        }
        return fn.a(z);
    }
}
