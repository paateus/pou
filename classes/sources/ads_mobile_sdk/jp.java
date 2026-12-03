package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class jp implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;
    public final defpackage.vl3 h;

    public jp(vh1 vh1Var, vh1 vh1Var2, defpackage.vl3 vl3Var, vh1 vh1Var3, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, df0 df0Var, vh1 vh1Var4) {
        this.a = vh1Var;
        this.b = vh1Var2;
        this.c = vl3Var;
        this.d = vh1Var3;
        this.e = vl3Var2;
        this.f = vl3Var3;
        this.g = df0Var;
        this.h = vh1Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new ip((BaseRequest) this.a.get(), (BannerRequest) this.b.get(), (l43) this.c.get(), (Context) this.d.get(), (f0) this.e.get(), (hm0) this.f.get(), this.g, (defpackage.xo3) this.h.get());
    }
}
