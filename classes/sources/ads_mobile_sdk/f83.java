package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class f83 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public f83(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, vh1 vh1Var, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5, nf0 nf0Var) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = vl3Var3;
        this.d = vh1Var;
        this.e = vl3Var4;
        this.f = vl3Var5;
        this.g = nf0Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new e83((j53) this.a.get(), (BaseRequest) this.b.get(), (l43) this.c.get(), (Context) this.d.get(), (f0) this.e.get(), (hm0) this.f.get(), this.g);
    }
}
