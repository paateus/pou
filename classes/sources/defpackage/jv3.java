package defpackage;

import ads_mobile_sdk.j53;
import ads_mobile_sdk.nt1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class jv3 {
    public static final nt1 a(j53 j53Var) throws ok1 {
        j53Var.getClass();
        switch (j53Var.ordinal()) {
            case 0:
                return nt1.FORMAT_UNKNOWN;
            case 1:
                return nt1.FORMAT_APP_OPEN;
            case 2:
                return nt1.FORMAT_BANNER;
            case 3:
                return nt1.FORMAT_ICON;
            case 4:
                return nt1.FORMAT_INTERSTITIAL;
            case 5:
                return nt1.FORMAT_NATIVE;
            case 6:
                return nt1.FORMAT_REWARDED;
            case 7:
                return nt1.FORMAT_REWARDED_INTERSTITIAL;
            case 8:
                return nt1.FORMAT_SWIPEABLE_INTERSTITIAL;
            default:
                iq3.a();
                return null;
        }
    }
}
