package defpackage;

import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class o90 extends t1 {
    public c62 e;

    public o90(int i, int i2, int i3) {
        super(i, Sdk.SDKError.Reason.INVALID_CTA_URL_VALUE, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        switch (this.a) {
            case INVALID_ASSET_URL_VALUE:
                zp2Var.W.i(Sdk.SDKError.Reason.NATIVE_VIDEO_PLAYBACK_ERROR_VALUE).p(zp2Var, g33Var);
                break;
            case ASSET_REQUEST_ERROR_VALUE:
                SparseArray sparseArray = new SparseArray();
                SparseArray sparseArray2 = new SparseArray();
                zp2Var.W.j(602, sparseArray, sparseArray2).p(zp2Var, g33Var);
                zp2Var.W.j(603, sparseArray, sparseArray2).p(zp2Var, g33Var);
                break;
            case ASSET_RESPONSE_DATA_ERROR_VALUE:
                zp2Var.W.i(604).p(zp2Var, g33Var);
                break;
        }
    }

    @Override // defpackage.t1
    public String d() {
        boolean z = this.a == 111;
        String strX1 = App.X1(z ? xz1.A0 : xz1.B0);
        if (z) {
            return strX1;
        }
        return strX1.replace("#", this.e.d() + "");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListD = new gj0().d();
        int size = arrayListD.size();
        int iMin = 0;
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            iMin += Math.min(((i2) zp2Var.F.h((jl2) obj)).h.d(), iD);
        }
        return iMin / (iD * arrayListD.size());
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        switch (this.a) {
            case INVALID_ASSET_URL_VALUE:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.V3) + " > " + App.X1(xz1.k0) + " (" + App.X1(xz1.E6) + ")!";
            case ASSET_REQUEST_ERROR_VALUE:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.V3) + " > " + App.X1(xz1.k0) + " (" + App.X1(xz1.y) + " & " + App.X1(xz1.U6) + ")!";
            case ASSET_RESPONSE_DATA_ERROR_VALUE:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.V3) + " > " + App.X1(xz1.k0) + " (" + App.X1(xz1.o4) + ")!";
            default:
                return null;
        }
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        int iD = this.e.d();
        ArrayList arrayListD = new gj0().d();
        int size = arrayListD.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayListD.get(i);
            i++;
            if (((i2) zp2Var.F.h((jl2) obj)).h.d() < iD) {
                return false;
            }
        }
        return true;
    }
}
