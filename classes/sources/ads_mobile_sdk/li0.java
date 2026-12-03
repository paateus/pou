package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.e74;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class li0 implements e74 {
    public final vf0 a;
    public AdRequest b;
    public BaseRequest c;
    public j53 d;
    public Boolean e;
    public Boolean f;

    public li0(vf0 vf0Var) {
        this.a = vf0Var;
    }

    @Override // defpackage.gn3
    public final Object a(boolean z) {
        this.f = Boolean.valueOf(z);
        return this;
    }

    public final mi0 b() {
        defpackage.xv3.b(this.b, AdRequest.class);
        defpackage.xv3.b(this.c, BaseRequest.class);
        defpackage.xv3.b(this.d, j53.class);
        defpackage.xv3.b(this.e, Boolean.class);
        defpackage.xv3.b(this.f, Boolean.class);
        return new mi0(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    @Override // defpackage.gn3
    public final Object a(BaseRequest baseRequest) {
        baseRequest.getClass();
        this.c = baseRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(AdRequest adRequest) {
        adRequest.getClass();
        this.b = adRequest;
        return this;
    }

    @Override // defpackage.gn3
    public final Object a(j53 j53Var) {
        j53Var.getClass();
        this.d = j53Var;
        return this;
    }

    @Override // defpackage.gn3
    public final Object b(boolean z) {
        this.e = Boolean.valueOf(z);
        return this;
    }
}
