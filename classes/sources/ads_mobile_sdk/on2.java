package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdRequest;
import defpackage.z54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class on2 implements z54 {
    public final BaseRequest a;

    public on2(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.a = baseRequest;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.PICTURE_IN_PICTURE_AD_REQUEST;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        return new q01(new nn2(this.a instanceof PictureInPictureAdRequest));
    }
}
