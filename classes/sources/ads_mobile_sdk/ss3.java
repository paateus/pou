package ads_mobile_sdk;

import com.google.common.util.concurrent.FutureCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ss3 implements FutureCallback {
    public final /* synthetic */ qr3 a;

    public ss3(qr3 qr3Var) {
        this.a = qr3Var;
    }

    public final void onFailure(Throwable th) {
        this.a.a(th);
        this.a.a();
    }

    public final void onSuccess(Object obj) {
        this.a.a();
    }
}
