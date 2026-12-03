package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e32 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public e32(ol0 ol0Var, vh1 vh1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4, defpackage.vl3 vl3Var5) {
        this.a = ol0Var;
        this.b = vh1Var;
        this.c = vl3Var;
        this.d = vl3Var2;
        this.e = vl3Var3;
        this.f = vl3Var4;
        this.g = vl3Var5;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new d32((o20) this.a.get(), (NativeRequest) this.b.get(), (ex0) this.c.get(), (t22) this.d.get(), (BaseRequest) this.e.get(), (o21) this.f.get(), ((Integer) this.g.get()).intValue());
    }
}
