package defpackage;

import android.util.SparseArray;
import com.vungle.ads.internal.protos.Sdk;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class jw extends t1 {
    public c62 e;

    public jw(int i, int i2, int i3) {
        super(i, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, i3);
        this.e = new c62(i2);
    }

    @Override // defpackage.t1
    public void a(zp2 zp2Var, g33 g33Var) {
        switch (this.a) {
            case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                zp2Var.Z.i(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE).p(zp2Var, g33Var);
                break;
            case 602:
                zp2Var.Z.i(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE).p(zp2Var, g33Var);
                break;
            case 603:
                zp2Var.Z.i(Sdk.SDKError.Reason.ASSET_WRITE_ERROR_VALUE).p(zp2Var, g33Var);
                break;
            case 604:
                zp2Var.Z.i(Sdk.SDKError.Reason.INVALID_INDEX_URL_VALUE).p(zp2Var, g33Var);
                break;
            case 605:
                SparseArray sparseArray = new SparseArray();
                SparseArray sparseArray2 = new SparseArray();
                zp2Var.Z.j(Sdk.SDKError.Reason.INVALID_TEMPLATE_URL_VALUE, sparseArray, sparseArray2).p(zp2Var, g33Var);
                zp2Var.Z.j(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE, sparseArray, sparseArray2).p(zp2Var, g33Var);
                break;
        }
    }

    @Override // defpackage.t1
    public String d() {
        return App.X1(xz1.j5).replace("#", "" + this.e.d()).replace("@", "Color Tap");
    }

    @Override // defpackage.t1
    public float e(zp2 zp2Var) {
        return zp2Var.K.g(12).l.d() / this.e.d();
    }

    @Override // defpackage.t1
    public String f(boolean z) {
        switch (this.a) {
            case NATIVE_VIDEO_PLAYBACK_ERROR_VALUE:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.v2) + " > Mafia (" + App.X1(xz1.r2) + ")!";
            case 602:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.v2) + " > Mafia (" + App.X1(xz1.y) + ")!";
            case 603:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.v2) + " > Mafia (" + App.X1(xz1.U3) + ")!";
            case 604:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.v2) + " > Mafia (" + App.X1(xz1.a5) + ")!";
            case 605:
                return App.X1(xz1.m6) + ": " + App.X1(xz1.v2) + " > Mafia (" + App.X1(xz1.P4) + ")!";
            default:
                return null;
        }
    }

    @Override // defpackage.t1
    public boolean i(zp2 zp2Var) {
        return zp2Var.K.g(12).l.d() >= this.e.d();
    }
}
