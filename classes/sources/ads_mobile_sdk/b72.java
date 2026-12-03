package ads_mobile_sdk;

import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.c34;
import defpackage.k54;
import defpackage.rb4;
import defpackage.s34;
import defpackage.y54;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b72 implements y54 {
    public final BaseRequest a;
    public final NativeRequest b;
    public final l43 c;
    public final Context d;
    public final f0 e;
    public final hm0 f;
    public final defpackage.kj3 g;

    public b72(BaseRequest baseRequest, NativeRequest nativeRequest, l43 l43Var, Context context, f0 f0Var, hm0 hm0Var, defpackage.vl3 vl3Var) {
        baseRequest.getClass();
        nativeRequest.getClass();
        l43Var.getClass();
        context.getClass();
        f0Var.getClass();
        hm0Var.getClass();
        vl3Var.getClass();
        this.a = baseRequest;
        this.b = nativeRequest;
        this.c = l43Var;
        this.d = context;
        this.e = f0Var;
        this.f = hm0Var;
        this.g = vl3Var;
    }

    @Override // defpackage.y54
    public final rb4 a(ec3 ec3Var, i2 i2Var, Object obj) {
        rc2 rc2Var = (rc2) obj;
        ec3Var.getClass();
        i2Var.getClass();
        rc2Var.getClass();
        s34 s34Var = (s34) this.g.get();
        c34 c34Var = rc2Var.c;
        c34 c34Var2 = null;
        if (c34Var == null) {
            vz0.l("nativeAdMapper");
            c34Var = null;
        }
        ij0 ij0Var = (ij0) s34Var;
        ij0Var.getClass();
        c34Var.getClass();
        ij0Var.p = c34Var;
        c34 c34Var3 = rc2Var.c;
        if (c34Var3 != null) {
            c34Var2 = c34Var3;
        } else {
            vz0.l("nativeAdMapper");
        }
        ij0Var.q = k54.a(c34Var2, this.b.i());
        return ij0Var;
    }

    @Override // defpackage.y54
    public final void a(ec3 ec3Var, i2 i2Var, defpackage.du3 du3Var, do3 do3Var) {
        rc2 rc2Var = (rc2) du3Var;
        ec3Var.getClass();
        i2Var.getClass();
        rc2Var.getClass();
        do3Var.getClass();
        Context contextG = this.e.g();
        if (contextG == null) {
            contextG = this.d;
        }
        rc2Var.a(contextG, this.a, this.b, this.c.a(), i2Var.c, do3Var, this.f);
    }
}
