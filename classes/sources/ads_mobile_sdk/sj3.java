package ads_mobile_sdk;

import com.google.common.util.concurrent.AsyncFunction;
import com.google.common.util.concurrent.Futures;
import com.google.common.util.concurrent.ListenableFuture;
import defpackage.o44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class sj3 implements AsyncFunction {
    public final /* synthetic */ tj3 a;

    public sj3(tj3 tj3Var) {
        this.a = tj3Var;
    }

    public final ListenableFuture apply(Object obj) {
        o44 o44Var = (o44) obj;
        if (o44Var != null) {
            return Futures.i(o44Var);
        }
        this.a.f.b(lq0.EVENT_ID_INIT_FALLBACK_TO_DEFAULT_COLLECTOR);
        tj3 tj3Var = this.a;
        return tj3Var.a(tj3Var.g);
    }
}
