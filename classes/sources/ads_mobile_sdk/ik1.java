package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdRequest;
import defpackage.pu3;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ik1 implements pu3 {
    public final defpackage.vl3 a;
    public final defpackage.vl3 b;
    public final defpackage.vl3 c;

    public ik1(pn2 pn2Var, defpackage.vl3 vl3Var, vh1 vh1Var) {
        this.a = pn2Var;
        this.b = vl3Var;
        this.c = vh1Var;
    }

    @Override // defpackage.kj3
    public final Object get() {
        Set setE;
        on2 on2Var = (on2) this.a.get();
        ex0 ex0Var = (ex0) this.b.get();
        BaseRequest baseRequest = (BaseRequest) this.c.get();
        on2Var.getClass();
        ex0Var.getClass();
        baseRequest.getClass();
        if (baseRequest instanceof PictureInPictureAdRequest) {
            lg3 lg3Var = lg3.a;
            qf3 qf3Var = qf3.a;
            ph3 ph3Var = ph3.a;
            on2Var.getClass();
            setE = uj2.d(new jb2(on2Var, lg3Var, qf3Var, defpackage.xn3.a(ex0Var, y11.PICTURE_IN_PICTURE_AD_REQUEST)));
        } else {
            setE = vj2.e();
        }
        return (Set) defpackage.xv3.c(setE);
    }
}
