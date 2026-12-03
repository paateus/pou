package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AppStats;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e13 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;

    public e13(defpackage.vl3 vl3Var, vh1 vh1Var, defpackage.vl3 vl3Var2, defpackage.vl3 vl3Var3) {
        this.a = vl3Var;
        this.b = vh1Var;
        this.c = vl3Var2;
        this.d = vl3Var3;
    }

    @Override // defpackage.kj3
    public final Object get() {
        return new d13((pc) this.a.get(), (BaseRequest) this.b.get(), (qn) this.c.get(), (AppStats) this.d.get());
    }
}
