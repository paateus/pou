package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import defpackage.ja4;
import defpackage.z54;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fg3 implements z54 {
    public final p70 a;
    public final SignalRequest b;
    public final List c;
    public final boolean d;
    public final List e;

    public fg3(ex0 ex0Var, p70 p70Var, SignalRequest signalRequest) {
        ex0Var.getClass();
        p70Var.getClass();
        signalRequest.getClass();
        this.a = p70Var;
        this.b = signalRequest;
        this.c = ex0Var.U();
        this.d = ex0Var.D0();
        this.e = ex0Var.P();
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.AD_RESPONSE_ENCRYPTION_KEY;
    }

    @Override // defpackage.z54
    public final Object s(r10 r10Var) {
        if (!(this.d ? this.e : this.c).contains(String.valueOf(this.b.D().getNumber()))) {
            return new q01(new eg3(null));
        }
        ja4 ja4VarG = this.a.g();
        if (ja4VarG instanceof i01) {
            return (i01) ja4VarG;
        }
        ja4VarG.getClass();
        return new q01(new eg3((String) ((q01) ja4VarG).b));
    }
}
