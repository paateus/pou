package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdEventCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class am0 extends lt2 implements bn0 {
    public final /* synthetic */ fm0 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public am0(fm0 fm0Var, r10 r10Var) {
        super(2, r10Var);
        this.a = fm0Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new am0(this.a, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new am0(this.a, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        NativeAdEventCallback nativeAdEventCallback;
        xz0.f();
        n32.b(obj);
        fm0 fm0Var = this.a;
        synchronized (fm0Var) {
            nativeAdEventCallback = fm0Var.l;
        }
        if (nativeAdEventCallback != null) {
            nativeAdEventCallback.i();
        }
        return j03.a;
    }
}
