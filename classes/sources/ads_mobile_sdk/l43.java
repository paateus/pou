package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l43 {
    public static final /* synthetic */ v61[] b = {sv3.a(l43.class, "requestConfiguration", "getRequestConfiguration()Lcom/google/android/libraries/ads/mobile/sdk/common/RequestConfiguration;", 0)};
    public final tn3 a = new tn3(new RequestConfiguration.Builder().b());

    public final RequestConfiguration a() {
        return (RequestConfiguration) this.a.getValue(this, b[0]);
    }

    public final void a(RequestConfiguration requestConfiguration) {
        requestConfiguration.getClass();
        this.a.setValue(this, b[0], requestConfiguration);
    }
}
