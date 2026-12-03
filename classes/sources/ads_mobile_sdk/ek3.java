package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;
import defpackage.xm3;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ek3 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;
    public final defpackage.vl3 f;

    public ek3(defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, ol0 ol0Var, defpackage.vl3 vl3Var3, vh1 vh1Var, defpackage.vl3 vl3Var4) {
        this.a = vl3Var;
        this.b = vl3Var2;
        this.c = ol0Var;
        this.d = vl3Var3;
        this.e = vh1Var;
        this.f = vl3Var4;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new com.google.android.libraries.ads.mobile.sdk.internal.signals.a((Set) this.a.get(), (o20) this.b.get(), (o20) this.c.get(), (ex0) this.d.get(), (BaseRequest) this.e.get(), (xm3) this.f.get());
    }
}
