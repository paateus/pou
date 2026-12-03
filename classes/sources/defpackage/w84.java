package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.uo2;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class w84 {
    public static uo2 a(JsonObject jsonObject) {
        Map mapI;
        jsonObject.getClass();
        String strA = ds1.a(jsonObject, "extra_query_params", "{}");
        try {
            strA.getClass();
            Object objFromJson = new Gson().fromJson(strA, JsonObject.class);
            objFromJson.getClass();
            JsonObject jsonObject2 = (JsonObject) objFromJson;
            jsonObject2.getClass();
            mapI = new LinkedHashMap();
            for (Map.Entry entry : jsonObject2.entrySet()) {
                entry.getClass();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                str.getClass();
                String strR = jsonElement.r();
                strR.getClass();
                mapI.put(str, strR);
            }
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            mapI = null;
        }
        if (mapI == null) {
            mapI = dc1.i();
        }
        return new uo2(ds1.a(jsonObject, "enable_prewarming", false), ds1.a(jsonObject, "prefetch_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), ds1.a(jsonObject, "skip_offline_notification_flow", false), ds1.a(jsonObject, "enable_hsdp_service", false), ds1.a(jsonObject, "target_package", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), ds1.a(jsonObject, "hsdp_invocation_callback_bitmask", 0), ds1.a(jsonObject, "referrer", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), mapI);
    }
}
