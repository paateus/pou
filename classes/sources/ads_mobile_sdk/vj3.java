package ads_mobile_sdk;

import com.google.common.util.concurrent.FutureCallback;
import defpackage.o44;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vj3 implements FutureCallback {
    public final /* synthetic */ wj3 a;

    public vj3(wj3 wj3Var) {
        this.a = wj3Var;
    }

    public final void onSuccess(Object obj) {
        o44 o44Var = (o44) obj;
        st1 st1Var = (st1) this.a.c;
        synchronized (st1Var.n) {
            st1Var.q.n(o44Var.b());
        }
    }

    public final void onFailure(Throwable th) {
    }
}
