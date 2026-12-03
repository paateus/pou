package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class a53 extends t1 {
    public c62 e;

    public a53(int i, int i2, int i3) {
        super(i, 670, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a == 673) {
            zp2Var.c0.f(Sdk.SDKError.Reason.DOH_FETCH_FAILED_VALUE).k = false;
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.S4).replace("#", "" + this.e.d()).replace("@", "Water Hop");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(19).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a != 673) {
            return null;
        }
        return App.X1(xz1.m6) + ": " + App.X1(xz1.g5) + " > " + App.X1(xz1.F2) + " !";
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(19).l.d() >= this.e.d();
    }
}
