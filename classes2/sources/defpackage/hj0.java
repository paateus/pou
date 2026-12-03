package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class hj0 extends i2 {
    public hj0(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
    }

    public void n(JSONObject jSONObject, int i, int i2) {
        super.n(jSONObject, i, i2);
        if (i2 < 74) {
            ((i2) this).h.g(jSONObject.optInt("nE"));
        }
    }

    public void o(App app, zp2 zp2Var, g33 g33Var, boolean z) {
        super/*j2*/.o(app, zp2Var, g33Var, z);
        zp2Var.s0.w();
        zp2Var.s0.d(e());
        if (g33Var instanceof m42) {
            ((m42) g33Var).g0();
        }
    }

    public dj0 w() {
        return (dj0) ((j2) this).a;
    }

    public void x(zp2 zp2Var, g33 g33Var) {
        dj0 dj0Var = (dj0) ((j2) this).a;
        ((i2) this).h.e();
        zp2Var.u0.b.e();
        zp2Var.a(dj0Var.p(), g33Var);
        zp2Var.v0.c(100, g33Var);
        zp2Var.v0.c(Sdk.SDKError.Reason.INVALID_CTA_URL_VALUE, g33Var);
        zp2Var.v0.c(dj0Var.n(), g33Var);
    }
}
