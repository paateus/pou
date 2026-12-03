package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.pu3;
import java.util.Optional;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class v12 implements pu3 {
    public final defpackage.vl3 a;

    public v12(defpackage.vl3 vl3Var) {
        this.a = vl3Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Optional optional = (Optional) this.a.get();
        optional.getClass();
        return (Set) defpackage.xv3.c((!optional.isPresent() || ((NativeRequest) optional.get()).getAdSize() == null) ? vj2.e() : uj2.d(j53.f));
    }
}
