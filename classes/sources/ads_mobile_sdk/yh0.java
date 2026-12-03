package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yh0 implements defpackage.lj3 {
    public final vf0 a;
    public defpackage.vl3 b;
    public vh1 c;
    public defpackage.vl3 d;
    public defpackage.vl3 e;
    public vh1 f;
    public vh1 g;
    public sh0 h;
    public defpackage.vl3 i;
    public defpackage.vl3 j;
    public defpackage.vl3 k;

    public yh0(vf0 vf0Var, BaseRequest baseRequest, j53 j53Var, Boolean bool, Boolean bool2, BannerAdRequest bannerAdRequest) {
        this.a = vf0Var;
        a(baseRequest, j53Var, bool, bool2, bannerAdRequest);
    }

    public final void a(BaseRequest baseRequest, j53 j53Var, Boolean bool, Boolean bool2, BannerAdRequest bannerAdRequest) {
        vf0 vf0Var = this.a;
        f33 f33Var = new f33(vf0Var.u, vf0Var.h, vf0Var.t);
        Object obj = do0.c;
        this.b = new do0(f33Var);
        this.c = vh1.a(bannerAdRequest);
        vh1 vh1Var = defpackage.cz3.a;
        this.d = new do0(new m03(vh1Var, vh1Var, vh1Var));
        this.e = new do0(new l03(this.a.w0));
        this.f = vh1.a(j53Var);
        this.g = vh1.a(bool2);
        this.h = new sh0(vh1.a(baseRequest));
        vh1 vh1VarA = vh1.a(bool);
        vf0 vf0Var2 = this.a;
        this.i = new do0(new pd1(vf0Var2.P0, this.f, this.h, this.e, vh1VarA, vf0Var2.h, vf0Var2.t, vh1Var));
        do0 do0Var = new do0(defpackage.rr3.a);
        this.j = do0Var;
        do0 do0Var2 = new do0(new k03(this.a.u, do0Var));
        vf0 vf0Var3 = this.a;
        this.k = new do0(new gl0(vf0Var3.f, vf0Var3.w, vf0Var3.b4, vf0Var3.c4, vf0Var3.u, vf0Var3.X3, this.b, vf0Var3.u2, this.c, this.d, vf0Var3.t, vf0Var3.G, this.e, this.f, vf0Var3.d, this.g, this.i, do0Var2, vf0Var3.e0));
    }

    @Override // defpackage.to3
    public final md1 b() {
        return (md1) this.i.get();
    }

    @Override // defpackage.to3
    public final zr c() {
        return (zr) this.j.get();
    }

    @Override // defpackage.lj3, defpackage.to3
    public final wy2 a() {
        return (wy2) this.k.get();
    }

    @Override // defpackage.to3
    public final px2 a() {
        return (wy2) this.k.get();
    }
}
