package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.common.OnAppEventListener;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lo1 extends t71 implements nm0 {
    public final /* synthetic */ mo1 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lo1(mo1 mo1Var) {
        super(1);
        this.a = mo1Var;
    }

    public final Object invoke(Object obj) {
        j03 j03Var;
        InterstitialAdEventCallback interstitialAdEventCallback = (InterstitialAdEventCallback) obj;
        fm0 fm0VarJ = this.a.b.j();
        synchronized (fm0VarJ) {
            fm0VarJ.h = interstitialAdEventCallback;
            fm0VarJ.a((AdEventCallback) interstitialAdEventCallback);
            fm0VarJ.a((OnAppEventListener) interstitialAdEventCallback);
            j03Var = j03.a;
        }
        return j03Var;
    }
}
