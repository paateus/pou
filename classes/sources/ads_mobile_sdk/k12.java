package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdEventCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k12 extends t71 implements nm0 {
    public final /* synthetic */ l12 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k12(l12 l12Var) {
        super(1);
        this.a = l12Var;
    }

    public final Object invoke(Object obj) {
        j03 j03Var;
        NativeAdEventCallback nativeAdEventCallback = (NativeAdEventCallback) obj;
        fm0 fm0VarJ = this.a.b.j();
        synchronized (fm0VarJ) {
            fm0VarJ.l = nativeAdEventCallback;
            fm0VarJ.a(nativeAdEventCallback);
            j03Var = j03.a;
        }
        return j03Var;
    }
}
