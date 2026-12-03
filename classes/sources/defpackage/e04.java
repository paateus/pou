package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.o93;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class e04 {
    public static o93 a(JsonObject jsonObject) {
        o93 o93Var;
        jsonObject.getClass();
        try {
            String strA = ds1.a(jsonObject, "click_string", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            String strA2 = ds1.a(jsonObject, "report_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            int i = 0;
            boolean zA = ds1.a(jsonObject, "non_malicious_reporting_enabled", false);
            boolean zA2 = ds1.a(jsonObject, "protection_enabled", false);
            JsonArray jsonArrayE = ds1.e(jsonObject, "allowed_headers");
            ArrayList arrayList = new ArrayList();
            if (jsonArrayE != null) {
                Iterator<JsonElement> it = jsonArrayE.iterator();
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement = next;
                    jsonElement.getClass();
                    String strR = jsonElement.r();
                    if (strR != null) {
                        arrayList.add(strR);
                    }
                    i = i2;
                }
            }
            o93Var = new o93(strA, strA2, zA, zA2, arrayList);
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            o93Var = null;
        }
        return o93Var == null ? new o93() : o93Var;
    }
}
