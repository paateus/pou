package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.pu3;
import defpackage.z94;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h12 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;
    public final defpackage.vl3 g;

    public h12(vh1 vh1Var, ol0 ol0Var, defpackage.vl3 vl3Var, h52 h52Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3, ol0 ol0Var2) {
        this.a = vh1Var;
        this.b = ol0Var;
        this.c = vl3Var;
        this.d = h52Var;
        this.e = vl3Var2;
        this.f = vl3Var3;
        this.g = ol0Var2;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new g12((Context) this.a.get(), (a20) this.b.get(), (v42) this.c.get(), (g52) this.d.get(), (NativeRequest) this.e.get(), (ex0) this.f.get(), (z94) this.g.get());
    }
}
