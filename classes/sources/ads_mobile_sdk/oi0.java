package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.gn3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class oi0 implements gn3 {
    public final vf0 a;
    public AdRequest b;
    public BaseRequest c;
    public Boolean e;
    public Boolean f;

    public oi0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    @Override // defpackage.gn3
    public final Object a(AdRequest adRequest) {
        adRequest.getClass();
        this.b = adRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object b(boolean z) {
        this.e = Boolean.FALSE;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(j53 j53Var) {
        throw null;
    }

    @Override // defpackage.gn3
    public final Object a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(boolean z) {
        this.f = Boolean.TRUE;
        return this;
    }
}
