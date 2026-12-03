package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l91 implements z54 {
    public final IconRequest a;

    public l91(IconRequest iconRequest) {
        iconRequest.getClass();
        this.a = iconRequest;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.ICON_AD;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        return new q01(new k91(this.a));
    }
}
