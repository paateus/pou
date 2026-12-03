package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;
import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import defpackage.bg4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class eq implements Ad {
    public final bg4 a;

    public eq(bg4 bg4Var) {
        bg4Var.getClass();
        this.a = bg4Var;
    }

    public bg4 a() {
        return this.a;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.Ad
    public void destroy() {
        a().destroy();
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.Ad
    public final ResponseInfo getResponseInfo() {
        return a().getResponseInfo();
    }
}
