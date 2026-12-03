package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.gson.JsonObject;
import defpackage.bg4;
import defpackage.sd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wz1 implements sd4, bg4 {
    public final InternalNativeAd a;

    public wz1(InternalNativeAd internalNativeAd) {
        internalNativeAd.getClass();
        this.a = internalNativeAd;
    }

    @Override // defpackage.bg4
    public final void a(ResponseInfo responseInfo) {
        responseInfo.getClass();
        InternalNativeAd internalNativeAd = this.a;
        internalNativeAd.getClass();
        responseInfo.getClass();
        internalNativeAd.k = responseInfo;
    }

    @Override // defpackage.bg4
    public final i2 b() {
        return this.a.b();
    }

    @Override // defpackage.bg4
    public final void destroy() {
        this.a.destroy();
    }

    @Override // defpackage.bg4
    public final JsonObject g() {
        return this.a.g();
    }

    @Override // defpackage.bg4
    public final ResponseInfo getResponseInfo() {
        return this.a.getResponseInfo();
    }

    @Override // defpackage.bg4
    public final j03 a(s10 s10Var) {
        return this.a.a(s10Var);
    }

    @Override // defpackage.bg4
    public final Object a(r10 r10Var) {
        return this.a.a(r10Var);
    }

    @Override // defpackage.bg4
    public final ks3 a() {
        return this.a.a();
    }
}
