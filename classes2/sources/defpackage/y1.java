package defpackage;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import org.json.JSONArray;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class y1 extends ArrayList {
    private static final long serialVersionUID = -910143322725395487L;
    public zp2 a;

    public y1(zp2 zp2Var) {
        this.a = zp2Var;
        add(new d90(101, 1, 50));
        add(new d90(Sdk.SDKError.Reason.API_RESPONSE_DATA_ERROR_VALUE, 50, 100));
        add(new d90(Sdk.SDKError.Reason.API_RESPONSE_DECODE_ERROR_VALUE, 100, 150));
        add(new d90(Sdk.SDKError.Reason.API_FAILED_STATUS_CODE_VALUE, 250, 200));
        add(new d90(Sdk.SDKError.Reason.INVALID_TEMPLATE_URL_VALUE, 500, 250));
        add(new d90(Sdk.SDKError.Reason.INVALID_REQUEST_BUILDER_ERROR_VALUE, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 300));
        add(new d90(107, 5000, 350));
        add(new o90(Sdk.SDKError.Reason.INVALID_ASSET_URL_VALUE, 1, 100));
        add(new o90(Sdk.SDKError.Reason.ASSET_REQUEST_ERROR_VALUE, 3, 200));
        add(new o90(Sdk.SDKError.Reason.ASSET_RESPONSE_DATA_ERROR_VALUE, 9, 300));
        add(new j90(Sdk.SDKError.Reason.TPAT_ERROR_VALUE, 1, 100));
        add(new j90(Sdk.SDKError.Reason.INVALID_ADS_ENDPOINT_VALUE, 3, 200));
        add(new j90(Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE, 9, 300));
        add(new p90(Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE, 1, 100));
        add(new p90(Sdk.SDKError.Reason.ASSET_FAILED_MAX_SPACE_EXCEEDED_VALUE, 3, 200));
        add(new p90(Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE, 9, 300));
        add(new i90(Sdk.SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 1, 100));
        add(new i90(Sdk.SDKError.Reason.OMSDK_DOWNLOAD_JS_ERROR_VALUE, 3, 200));
        add(new i90(Sdk.SDKError.Reason.OMSDK_JS_WRITE_FAILED_VALUE, 9, 300));
        add(new n90(141, 1, 100));
        add(new n90(142, 3, 200));
        add(new n90(143, 9, 300));
        add(new h90(151, 1, 100));
        add(new h90(152, 3, 200));
        add(new h90(153, 9, 300));
        add(new e90(161, 1, 100));
        add(new e90(162, 3, 200));
        add(new e90(163, 9, 300));
        add(new f90(171, 1, 100));
        add(new f90(172, 3, 200));
        add(new f90(173, 9, 300));
        add(new l90(181, 1, 100));
        add(new l90(182, 3, 200));
        add(new l90(183, 9, 300));
        add(new g90(176, 1, 100));
        add(new g90(177, 3, 200));
        add(new g90(178, 9, 300));
        add(new k90(146, 1, 100));
        add(new k90(147, 3, 200));
        add(new k90(148, 9, 300));
        add(new m90(191, 1, 100));
        add(new m90(192, 3, 200));
        add(new m90(193, 9, 300));
        add(new tt(201, 1, 50));
        add(new tt(Sdk.SDKError.Reason.AD_CONSUMED_VALUE, 10, 100));
        add(new tt(Sdk.SDKError.Reason.AD_IS_LOADING_VALUE, 50, 150));
        add(new tt(Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE, 100, 200));
        add(new tt(Sdk.SDKError.Reason.AD_IS_PLAYING_VALUE, 500, 250));
        add(new tt(Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 300));
        add(new tt(Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE, 5000, 350));
        add(new ru0(Sdk.SDKError.Reason.MRAID_ERROR_VALUE, 1, 50));
        add(new ru0(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE, 10, 100));
        add(new ru0(303, 50, 150));
        add(new ru0(Sdk.SDKError.Reason.AD_EXPIRED_VALUE, 100, 200));
        add(new ru0(Sdk.SDKError.Reason.MRAID_BRIDGE_ERROR_VALUE, 500, 250));
        add(new ru0(306, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 300));
        add(new ru0(Sdk.SDKError.Reason.AD_EXPIRED_ON_PLAY_VALUE, 5000, 350));
        add(new ac0(401, 1, 50));
        add(new ac0(402, 10, 100));
        add(new ac0(403, 50, 150));
        add(new ac0(404, 100, 200));
        add(new ac0(405, 500, 250));
        add(new ac0(406, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 300));
        add(new ac0(407, 5000, 350));
        add(new ej0(511, 50, 50));
        add(new ej0(512, 100, 100));
        add(new ej0(513, 250, 150));
        add(new ej0(514, 500, 200));
        add(new ej0(515, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new tn2(521, 50, 50));
        add(new tn2(522, 100, 100));
        add(new tn2(523, 250, 150));
        add(new tn2(524, 500, 200));
        add(new tn2(525, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new tn2(526, 2000, 300));
        add(new ll0(541, 50, 50));
        add(new ll0(542, 100, 100));
        add(new ll0(543, 250, 150));
        add(new ll0(544, 500, 200));
        add(new ll0(545, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new fw(531, 150, 50));
        add(new fw(532, 450, 100));
        add(new fw(533, UnityAdsConstants.AdOperations.GET_TOKEN_TIMEOUT_MS, 150));
        add(new fw(534, 1500, 200));
        add(new fw(535, 3000, 250));
        add(new xc1(591, 500, 50));
        add(new xc1(592, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 100));
        add(new xc1(593, 1500, 150));
        add(new xc1(594, 2000, 200));
        add(new xc1(595, UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL, 250));
        add(new jw(Sdk.SDKError.Reason.NATIVE_VIDEO_PLAYBACK_ERROR_VALUE, 75, 50));
        add(new jw(602, 150, 100));
        add(new jw(603, 250, 150));
        add(new jw(604, 350, 200));
        add(new jw(605, 450, 250));
        add(new r52(551, 25, 50));
        add(new r52(552, 50, 100));
        add(new r52(553, 100, 150));
        add(new r52(554, 250, 200));
        add(new r52(555, 500, 250));
        add(new cu1(561, 10, 50));
        add(new cu1(562, 20, 100));
        add(new cu1(563, 30, 150));
        add(new cu1(564, 40, 200));
        add(new cu1(565, 50, 250));
        add(new yt1(571, 500, 50));
        add(new yt1(572, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 100));
        add(new yt1(573, 1500, 150));
        add(new yt1(574, UnityAdsConstants.RequestPolicy.RETRY_MAX_INTERVAL, 200));
        add(new yt1(575, 5000, 250));
        add(new sg0(581, 10, 50));
        add(new sg0(582, 20, 100));
        add(new sg0(583, 30, 150));
        add(new sg0(584, 40, 200));
        add(new sg0(585, 50, 250));
        add(new od1(611, 1500, 50));
        add(new od1(612, 3000, 100));
        add(new od1(613, 4500, 150));
        add(new od1(614, 6000, 200));
        add(new od1(615, 8000, 250));
        add(new ty(621, 20, 50));
        add(new ty(622, 40, 100));
        add(new ty(623, 60, 150));
        add(new ty(624, 80, 200));
        add(new ty(625, 100, 250));
        add(new up0(631, 10, 50));
        add(new up0(632, 20, 100));
        add(new up0(633, 30, 150));
        add(new up0(634, 40, 200));
        add(new up0(635, 50, 250));
        add(new qu(641, 100, 50));
        add(new qu(642, 200, 100));
        add(new qu(643, 300, 150));
        add(new qu(644, 500, 200));
        add(new qu(645, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new zt(651, 200, 50));
        add(new zt(652, 400, 100));
        add(new zt(653, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 150));
        add(new zt(654, 800, 200));
        add(new zt(655, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new ct1(661, 10, 50));
        add(new ct1(662, 20, 100));
        add(new ct1(663, 30, 150));
        add(new ct1(664, 40, 200));
        add(new ct1(665, 50, 250));
        add(new a53(671, 100, 50));
        add(new a53(672, 200, 100));
        add(new a53(673, 300, 150));
        add(new a53(674, 400, 200));
        add(new a53(675, 500, 250));
        add(new nn2(681, 100, 50));
        add(new nn2(682, 200, 100));
        add(new nn2(683, 300, 150));
        add(new nn2(684, 400, 200));
        add(new nn2(685, 500, 250));
        add(new vu0(691, 75, 50));
        add(new vu0(692, 150, 100));
        add(new vu0(693, 250, 150));
        add(new vu0(694, 350, 200));
        add(new vu0(695, 450, 250));
        add(new wt(Sdk.SDKError.Reason.DOH_FETCH_FAILED_VALUE, 200, 50));
        add(new wt(702, 400, 100));
        add(new wt(703, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 150));
        add(new wt(704, 800, 200));
        add(new wt(705, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new l93(711, 20, 50));
        add(new l93(712, 40, 100));
        add(new l93(713, 60, 150));
        add(new l93(714, 80, 200));
        add(new l93(715, 100, 250));
        add(new wq1(721, 100, 50));
        add(new wq1(722, 200, 100));
        add(new wq1(723, 300, 150));
        add(new wq1(724, 400, 200));
        add(new wq1(725, 500, 250));
        add(new y11(731, 30, 50));
        add(new y11(732, 60, 100));
        add(new y11(733, 90, 150));
        add(new y11(734, 120, 200));
        add(new y11(735, 150, 250));
        add(new yv0(741, 40, 50));
        add(new yv0(742, 80, 100));
        add(new yv0(743, 120, 150));
        add(new yv0(744, 160, 200));
        add(new yv0(745, 200, 250));
        add(new qx2(751, 50, 50));
        add(new qx2(752, 100, 100));
        add(new qx2(753, 150, 150));
        add(new qx2(754, 200, 200));
        add(new qx2(755, 250, 250));
        add(new sp2(761, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 50));
        add(new sp2(762, 1200, 100));
        add(new sp2(763, 2200, 150));
        add(new sp2(764, 3600, 200));
        add(new sp2(765, 7200, 250));
        add(new nj0(771, 25, 50));
        add(new nj0(772, 50, 100));
        add(new nj0(773, 75, 150));
        add(new nj0(774, 100, 200));
        add(new nj0(775, Sdk.SDKError.Reason.INVALID_METRICS_ENDPOINT_VALUE, 250));
        add(new qy(781, 200, 50));
        add(new qy(782, 400, 100));
        add(new qy(783, Sdk.SDKError.Reason.NATIVE_ASSET_ERROR_VALUE, 150));
        add(new qy(784, 800, 200));
        add(new qy(785, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 250));
        add(new ri0(801, 1, 50));
        add(new ri0(802, 10, 100));
        add(new ri0(803, 50, 150));
        add(new ri0(804, 100, 200));
        add(new ri0(805, 500, 250));
        add(new ri0(806, UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT, 300));
        add(new ri0(807, 5000, 350));
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0037  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void a(g33 g33Var) {
        g33 g33Var2;
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            t1 t1Var = (t1) obj;
            if (!t1Var.c) {
                if (t1Var.i(this.a)) {
                    t1Var.c = true;
                    t1Var.h(this.a, g33Var);
                    if (g33Var != null) {
                        g33Var2 = g33Var;
                        try {
                            g33Var2.I(new x1(g33Var.a, this.a, g33Var2, g33Var.b0, t1Var, true));
                        } catch (Exception unused) {
                        }
                    } else {
                        g33Var2 = g33Var;
                    }
                }
            }
            g33Var = g33Var2;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public void c(int i, g33 g33Var) {
        g33 g33Var2;
        int size = size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = get(i2);
            i2++;
            t1 t1Var = (t1) obj;
            if (t1Var.c || t1Var.b != i) {
                g33Var2 = g33Var;
            } else {
                try {
                    if (t1Var.i(this.a)) {
                        t1Var.c = true;
                        t1Var.h(this.a, g33Var);
                        if (g33Var != null) {
                            g33Var2 = g33Var;
                            try {
                                g33Var2.I(new x1(g33Var.a, this.a, g33Var2, g33Var.b0, t1Var, true));
                            } catch (Exception unused) {
                            }
                        }
                    }
                } catch (Exception unused2) {
                }
            }
            g33Var = g33Var2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public t1 d(int i) {
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            t1 t1Var = (t1) get(i2);
            if (t1Var.a == i) {
                return t1Var;
            }
        }
        return null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ArrayList f(int i) {
        ArrayList arrayList = new ArrayList();
        int size = size();
        for (int i2 = 0; i2 < size; i2++) {
            t1 t1Var = (t1) get(i2);
            if (t1Var.b == i) {
                arrayList.add(t1Var);
            }
        }
        return arrayList;
    }

    public void g(String str, int i) {
        try {
            JSONArray jSONArray = new JSONArray(str);
            int length = jSONArray.length();
            for (int i2 = 0; i2 < length; i2++) {
                t1 t1VarD = d(jSONArray.optInt(i2));
                if (t1VarD != null) {
                    t1VarD.c = true;
                    try {
                        t1VarD.a(this.a, null);
                    } catch (Exception unused) {
                    }
                }
            }
        } catch (Exception unused2) {
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONArray h() {
        JSONArray jSONArray = new JSONArray();
        int size = size();
        for (int i = 0; i < size; i++) {
            t1 t1Var = (t1) get(i);
            if (t1Var.c) {
                jSONArray.put(t1Var.a);
            }
        }
        return jSONArray;
    }
}
