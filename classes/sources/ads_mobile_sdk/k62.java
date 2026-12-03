package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.a04;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class k62 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public k62(vh1 vh1Var, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, z62 z62Var, defpackage.vl3 vl3Var3, defpackage.vl3 vl3Var4) {
        this.a = vh1Var;
        this.b = vl3Var;
        this.c = vl3Var2;
        this.d = z62Var;
        this.e = vl3Var3;
        this.f = vl3Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new j62((Context) this.a.get(), (o20) this.b.get(), (iz3) this.c.get(), (a04) this.d.get(), (ex0) this.e.get(), (NativeRequest) this.f.get());
    }
}
