package ads_mobile_sdk;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.common.base.Splitter;
import defpackage.o54;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class h63 implements o54 {
    public final defpackage.rn3 a;
    public final i2 b;

    public h63(defpackage.rn3 rn3Var, i2 i2Var) {
        rn3Var.getClass();
        i2Var.getClass();
        this.a = rn3Var;
        this.b = i2Var;
    }

    public final j03 a(Map map, r10 r10Var) throws NumberFormatException {
        RewardItem rewardItem = this.b.l0;
        if (rewardItem != null) {
            Object objA = this.a.a(rewardItem, r10Var);
            return objA == xz0.f() ? (j03) objA : j03.a;
        }
        int i = 1;
        try {
            String str = (String) map.get("amount");
            if (str != null) {
                i = Integer.parseInt(str);
            } else {
                RewardItem.c.getClass();
            }
        } catch (NumberFormatException e) {
            Splitter splitter = f01.a;
            f01.c("Unable to parse reward amount: " + e, null);
            RewardItem.c.getClass();
        }
        String str2 = (String) map.get("type");
        if (str2 == null) {
            RewardItem.c.getClass();
            str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        Object objA2 = this.a.a(new g63(i, str2), r10Var);
        return objA2 == xz0.f() ? (j03) objA2 : j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_REWARD;
    }

    @Override // defpackage.o54
    public final boolean i() {
        return true;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) throws NumberFormatException {
        String str = (String) map.get("action");
        if (str != null) {
            int iHashCode = str.hashCode();
            if (iHashCode != 98615580) {
                if (iHashCode != 1385608094) {
                    if (iHashCode == 2098866301 && str.equals("video_complete")) {
                        Object objG = this.a.g(r10Var);
                        return objG == xz0.f() ? objG : j03.a;
                    }
                } else if (str.equals("video_start")) {
                    Object objL = this.a.l(r10Var);
                    return objL == xz0.f() ? objL : j03.a;
                }
            } else if (str.equals("grant")) {
                j03 j03VarA = a(map, r10Var);
                return j03VarA == xz0.f() ? j03VarA : j03.a;
            }
        }
        return j03.a;
    }
}
