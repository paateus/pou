package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import defpackage.pu3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class an1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;
    public final defpackage.vl3 d;
    public final defpackage.vl3 e;

    public an1(vh1 vh1Var, vh1 vh1Var2, defpackage.vl3 vl3Var, defpackage.vl3 vl3Var2, ol0 ol0Var) {
        this.a = vh1Var;
        this.b = vh1Var2;
        this.c = vl3Var;
        this.d = vl3Var2;
        this.e = ol0Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    @Override // defpackage.kj3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object get() {
        defpackage.y04 y04Var;
        BaseRequest baseRequest = (BaseRequest) this.a.get();
        j53 j53Var = (j53) this.b.get();
        defpackage.vl3 vl3Var = this.c;
        defpackage.vl3 vl3Var2 = this.d;
        im2 im2Var = (im2) this.e.get();
        baseRequest.getClass();
        j53Var.getClass();
        vl3Var.getClass();
        vl3Var2.getClass();
        im2Var.getClass();
        AdRequest adRequest = baseRequest instanceof AdRequest ? (AdRequest) baseRequest : null;
        if (adRequest != null) {
            im2Var.getClass();
            j53Var.getClass();
            if (((im2Var.b(adRequest, j53Var) && im2Var.a(adRequest, j53Var) == null) ? new q01(j03.a) : new m01("Persistent cache is disabled.", kk1.a)) instanceof q01) {
                Object obj = vl3Var2.get();
                obj.getClass();
                y04Var = (defpackage.y04) obj;
            } else {
                Object obj2 = vl3Var.get();
                obj2.getClass();
                y04Var = (defpackage.y04) obj2;
            }
        }
        return (defpackage.y04) defpackage.xv3.c(y04Var);
    }
}
