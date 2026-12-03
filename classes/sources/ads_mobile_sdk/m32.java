package ads_mobile_sdk;

import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class m32 implements defpackage.ke3 {
    public final /* synthetic */ NativeAdView a;

    public m32(NativeAdView nativeAdView) {
        this.a = nativeAdView;
    }

    public final void a(ImageView.ScaleType scaleType) {
        scaleType.getClass();
        p32 nativeAdViewContainer = this.a.getNativeAdViewContainer();
        nativeAdViewContainer.getClass();
        scaleType.getClass();
        synchronized (nativeAdViewContainer) {
            if (nativeAdViewContainer.d.get()) {
                return;
            }
            nativeAdViewContainer.f = scaleType;
            j03 j03Var = j03.a;
        }
    }
}
