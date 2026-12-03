package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class oo0 extends jl2 {
    public oo0(int i) {
        super((il2) null, i);
    }

    public int j() {
        return 32;
    }

    public int k(j2 j2Var) {
        if (j2Var.b.b.e() != 21) {
            return 0;
        }
        int iF = f();
        if (iF != 2) {
            return iF != 3 ? 0 : 199;
        }
        return 99;
    }

    public int l(j2 j2Var) {
        if (j2Var.b.b.e() != 21) {
            return 0;
        }
        return zp2.w0.d() + 1;
    }

    public float n() {
        return f() != 2 ? 1.0f : 0.4f;
    }

    public float o() {
        int iF = f();
        if (iF == 1) {
            return 0.03f;
        }
        if (iF == 2) {
            return 0.06f;
        }
        if (iF != 3) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return 0.003f;
    }

    public float p() {
        return f() != 3 ? 1.0f : 0.5f;
    }

    public float q() {
        int iF = f();
        if (iF != 1) {
            return iF != 2 ? 1.0f : 5.0f;
        }
        return 7.0f;
    }

    public String r() {
        int iF = f();
        return App.Y1("terrain_".concat(iF != 1 ? iF != 2 ? iF != 3 ? "" : "mud" : "snow" : "grass"));
    }

    public int s() {
        int iF = f();
        if (iF == 1) {
            return 10;
        }
        if (iF != 2) {
            return iF != 3 ? 1 : 16;
        }
        return 7;
    }

    public int t() {
        int iF = f();
        if (iF == 1 || iF == 2) {
            return 2;
        }
        return iF != 3 ? 1 : 5;
    }

    public Bitmap u() {
        return n23.t("games/terrains/options/" + f() + ".png");
    }

    public Bitmap v() {
        return n23.t("games/terrains/patterns/" + f() + ".png");
    }

    public float w() {
        int iF = f();
        if (iF != 2) {
            return iF != 3 ? 1.0f : 3.0f;
        }
        return 1.5f;
    }

    public float x() {
        int iF = f();
        if (iF != 1) {
            return iF != 2 ? 1.0f : 5.0f;
        }
        return 8.0f;
    }
}
