package defpackage;

import android.graphics.Bitmap;
import com.unity3d.services.UnityAdsConstants;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class t1 {
    public int a;
    public int b;
    public boolean c;
    public c62 d;

    public t1(int i, int i2, int i3) {
        this.a = i;
        this.b = i2;
        this.d = new c62(i3);
    }

    public static Bitmap b() {
        return n23.t("achievements/Level.png");
    }

    public static String g(int i) {
        switch (i) {
            case 100:
                return "eat";
            case INVALID_CTA_URL_VALUE:
                return "eat_all";
            case 120:
                return "fruits";
            case INVALID_METRICS_ENDPOINT_VALUE:
                return "vegetables";
            case MRAID_DOWNLOAD_JS_ERROR_VALUE:
                return "fast_food";
            case 140:
                return "sushi";
            case 145:
                return "sea_food";
            case 150:
                return "drinks";
            case 160:
                return "breakfast";
            case 170:
                return "candy";
            case 175:
                return "desserts";
            case 180:
                return "snacks";
            case 190:
                return "soups";
            case 200:
                return "clean";
            case 300:
                return "heal";
            case 400:
                return "energize";
            case 510:
                return "Food Drop";
            case 520:
                return "Sky Jump";
            case 530:
                return "Color Match";
            case 540:
                return "Free Fall";
            case 550:
                return "Sad Tap";
            case 560:
                return "Pou Sounds";
            case 570:
                return "Pou Popper";
            case 580:
                return "Find Pou";
            case 590:
                return "Match Tap";
            case NATIVE_ASSET_ERROR_VALUE:
                return "Color Tap";
            case 610:
                return "Memory";
            case 620:
                return "Connect";
            case 630:
                return "Goal";
            case 640:
                return "Cloud Pass";
            case 650:
                return "Cliff Jump";
            case 660:
                return "Pool";
            case 670:
                return "Water Hop";
            case 680:
                return "Sky Hop";
            case 690:
                return "Hill Drive";
            case DNS_OVER_HTTP_FAILED_VALUE:
                return "Cliff Dash";
            case 710:
                return "Word Find";
            case 720:
                return "Pet Walk";
            case 730:
                return "Jet Pou";
            case 740:
                return "Hoops";
            case UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS /* 750 */:
                return "Tumble";
            case 760:
                return "Star Popper";
            case 770:
                return "Food Swap";
            case 780:
                return "Connect 2";
            case 800:
                return "flowers";
            case UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT /* 1000 */:
                return "food";
            case 5000:
                return "games";
            default:
                return "achievements";
        }
    }

    public abstract void a(zp2 zp2Var, g33 g33Var);

    public Bitmap c() {
        Bitmap bitmapT = n23.t("achievements/" + this.a + ".png");
        return bitmapT == null ? b() : bitmapT;
    }

    public abstract String d();

    public abstract float e(zp2 zp2Var);

    public abstract String f(boolean z);

    public final void h(zp2 zp2Var, g33 g33Var) {
        if (this.d.d() > 0) {
            zp2Var.D.h.a(this.d.d());
            if (g33Var != null) {
                g33Var.P();
            }
        }
        a(zp2Var, g33Var);
    }

    public abstract boolean i(zp2 zp2Var);
}
