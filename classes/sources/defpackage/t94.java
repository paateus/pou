package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.vc1;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class t94 {
    public static vc1 a(JsonObject jsonObject, o50 o50Var) {
        JsonObject jsonObjectA;
        JsonObject jsonObjectA2;
        JsonObject jsonObjectA3;
        jsonObject.getClass();
        JsonElement jsonElementE = jsonObject.E("ad_json");
        JsonObject jsonObjectI = jsonElementE != null ? jsonElementE.i() : null;
        JsonArray jsonArrayE = jsonObjectI != null ? ds1.e(jsonObjectI, "slots") : null;
        JsonArray jsonArrayE2 = (jsonArrayE == null || (jsonObjectA3 = ds1.a(jsonArrayE, 0)) == null) ? null : ds1.e(jsonObjectA3, "ads");
        JsonArray jsonArrayE3 = ds1.e(jsonObjectI, "ads");
        String strA = (jsonArrayE3 == null || (jsonObjectA2 = ds1.a(jsonArrayE3, 0)) == null) ? null : ds1.a(jsonObjectA2, "ad_mid", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        boolean z = jsonArrayE != null && jsonArrayE.size() == 1;
        String strA2 = (jsonArrayE2 == null || (jsonObjectA = ds1.a(jsonArrayE2, 0)) == null) ? null : ds1.a(jsonObjectA, "ad_mid", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        boolean z2 = strA2 != null && (es2.f0(strA2) ^ true);
        String str = (strA == null && z && z2) ? strA2 : strA;
        JsonElement jsonElementE2 = jsonObject.E("ad_html");
        String strR = jsonElementE2 != null ? jsonElementE2.r() : null;
        JsonElement jsonElementE3 = jsonObject.E("ad_base_url");
        return new vc1(strR, o50Var, jsonElementE3 != null ? jsonElementE3.r() : null, jsonObjectI, str, z2);
    }
}
