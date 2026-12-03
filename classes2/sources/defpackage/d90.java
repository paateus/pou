package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class d90 extends t1 {
    public c62 e;

    public d90(int i, int i2, int i3) {
        super(i, 100, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        if (this.a != 104) {
            return;
        }
        zp2Var.E.f(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE).k = false;
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 101;
        String strX1 = App.X1(z ? xz1.x0 : xz1.z0);
        if (z) {
            return strX1;
        }
        return strX1.replace("#", "" + this.e.d());
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.u0.b.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        if (this.a == 101 && z) {
            return App.X1(xz1.j6);
        }
        return null;
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.u0.b.d() >= this.e.d();
    }
}
