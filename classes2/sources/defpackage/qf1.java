package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class qf1 extends q71 {
    public qf1(fn1 fn1Var) {
        super(fn1Var, 440, 100, App.X1(xz1.h3), (Bitmap) null, true);
        h();
    }

    private void h() {
        StringBuilder sb = new StringBuilder("icons/dialog/o");
        sb.append(((l60) this).b.n.c == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? "ff" : "n");
        sb.append(".png");
        f(n23.t(sb.toString()));
    }

    public void c(float f, float f2) {
        pf1 pf1Var = ((l60) this).b.n;
        if (pf1Var.c == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
            pf1Var.e(pf1.d);
            App app = ((l60) this).b;
            app.p = false;
            app.m.d(ap2.A);
        } else {
            pf1Var.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
            ((l60) this).b.p = true;
        }
        h();
    }
}
