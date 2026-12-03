package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.ob4;
import defpackage.pc4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class gi0 implements ob4 {
    public final vf0 a;
    public AdRequest b;
    public BaseRequest c;
    public j53 d;
    public Boolean e;
    public Boolean f;
    public NativeAdRequest g;
    public NativeRequest h;
    public Integer i;

    public gi0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    @Override // defpackage.ob4
    public final pc4 a() {
        defpackage.xv3.b(this.b, AdRequest.class);
        defpackage.xv3.b(this.c, BaseRequest.class);
        defpackage.xv3.b(this.d, j53.class);
        defpackage.xv3.b(this.e, Boolean.class);
        defpackage.xv3.b(this.f, Boolean.class);
        defpackage.xv3.b(this.g, NativeAdRequest.class);
        defpackage.xv3.b(this.h, NativeRequest.class);
        defpackage.xv3.b(this.i, Integer.class);
        return new hi0(this.a, this.c, this.d, this.e, this.f, this.g, this.i);
    }

    @Override // defpackage.gn3
    public final Object b(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(AdRequest adRequest) {
        adRequest.getClass();
        this.b = adRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    @Override // defpackage.ob4
    public final ob4 a(NativeAdRequest nativeAdRequest) {
        nativeAdRequest.getClass();
        this.g = nativeAdRequest;
        return this;
    }

    @Override // defpackage.ob4
    public final ob4 a(NativeRequest nativeRequest) {
        nativeRequest.getClass();
        this.h = nativeRequest;
        return this;
    }

    @Override // defpackage.ob4
    public final ob4 a(int i) {
        this.i = Integer.valueOf(i);
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(j53 j53Var) {
        this.d = j53Var;
        return this;
    }
}
