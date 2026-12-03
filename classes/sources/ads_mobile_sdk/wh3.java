package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.pu3;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wh3 implements pu3 {
    public final defpackage.vl3 a;

    public wh3(vh1 vh1Var) {
        this.a = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Object obj = (BaseRequest) this.a.get();
        obj.getClass();
        NativeRequest nativeRequest = obj instanceof NativeRequest ? (NativeRequest) obj : null;
        return (Set) defpackage.xv3.c((nativeRequest != null ? nativeRequest.getAdSize() : null) != null ? uj2.d(j53.f) : vj2.e());
    }
}
