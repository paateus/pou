package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class wt extends t1 {
    public c62 e;

    public wt(int i, int i2, int i3) {
        super(i, Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 703) {
            zp2Var.c0.f(705).k = false;
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.S4).replace("#", "" + this.e.d()).replace("@", "Cliff Dash");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(22).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 703) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.g5) + " > " + App.X1(xz1.I2) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(22).l.d() >= this.e.d();
    }
}
