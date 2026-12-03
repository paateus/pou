package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.qb3;
import ads_mobile_sdk.qm3;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class q34 {
    public static qm3 a(JsonObject jsonObject) throws Exception {
        qb3 qb3VarA;
        JsonArray jsonArrayE;
        jsonObject.getClass();
        if (jsonObject.I("video_auto_play_start_time")) {
            String strR = jsonObject.E("video_auto_play_start_time").r();
            try {
                strR.getClass();
                String upperCase = strR.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                qb3VarA = qb3.a(upperCase);
            } catch (IllegalArgumentException e) {
                throw new Exception("Invalid for value enum " + q34.class.getName() + ": " + strR, e);
            }
        } else {
            qb3VarA = null;
        }
        JsonObject jsonObjectA = ds1.a(jsonObject, "url_mapping", (JsonObject) null);
        String strA = jsonObjectA != null ? ds1.a(jsonObjectA, "click_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED) : null;
        ArrayList arrayList = new ArrayList();
        if (jsonObjectA != null && (jsonArrayE = ds1.e(jsonObjectA, "interaction_types")) != null) {
            Iterator<JsonElement> it = jsonArrayE.iterator();
            int i = 0;
            while (it.hasNext()) {
                JsonElement next = it.next();
                int i2 = i + 1;
                if (i < 0) {
                    tv.v();
                }
                JsonElement jsonElement = next;
                jsonElement.getClass();
                String strR2 = jsonElement.r();
                if (strR2 != null) {
                    arrayList.add(strR2);
                }
                i = i2;
            }
        }
        return new qm3(ds1.a(jsonObject, "required_screen_hold_sec", 0), qb3VarA, strA, arrayList);
    }
}
