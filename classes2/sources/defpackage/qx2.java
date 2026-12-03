package defpackage;

import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class qx2 extends t1 {
    public c62 e;

    public qx2(int i, int i2, int i3) {
        super(i, UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.j5).replace("#", "" + this.e.d()).replace("@", "Tumble");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(27).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        return null;
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(27).l.d() >= this.e.d();
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
    }
}
