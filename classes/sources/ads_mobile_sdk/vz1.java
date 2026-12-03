package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.gson.JsonObject;
import defpackage.bg4;
import defpackage.sd4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vz1 implements sd4, bg4 {
    public final ck1 a;

    public vz1(ck1 ck1Var) {
        ck1Var.getClass();
        this.a = ck1Var;
    }

    @Override // defpackage.bg4
    public final void a(ResponseInfo responseInfo) {
        responseInfo.getClass();
        ck1 ck1Var = this.a;
        ck1Var.getClass();
        responseInfo.getClass();
        ck1Var.k = responseInfo;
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
        this.a.getClass();
        return null;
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
        ck1 ck1Var = this.a;
        ck1Var.getClass();
        return ci1.a(ck1Var, r10Var);
    }

    @Override // defpackage.bg4
    public final ks3 a() {
        return this.a.a();
    }
}
