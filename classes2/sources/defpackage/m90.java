package defpackage;

import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class m90 extends t1 {
    public c62 e;

    public m90(int i, int i2, int i3) {
        super(i, 190, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 191;
        String strReplace = App.X1(z ? xz1.C0 : xz1.D0).replace("@", App.X1(xz1.T5));
        if (z) {
            return strReplace;
        }
        return strReplace.replace("#", this.e.d() + "");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListB = new aj0(Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE).b();
        int size = arrayListB.size();
        int iMin = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            iMin += Math.min(((i2) zp2Var.F.h((jl2) obj)).h.d(), iD);
        }
        return iMin / (iD * arrayListB.size());
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        return null;
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListB = new aj0(Sdk.SDKError.Reason.DNS_OVER_HTTP_FAILED_VALUE).b();
        int size = arrayListB.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListB.get(i);
            i++;
            if (((i2) zp2Var.F.h((jl2) obj)).h.d() < iD) {
                return false;
            }
        }
        return true;
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
    }
}
