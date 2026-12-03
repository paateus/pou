package defpackage;

import com.google.android.gms.ads.RequestConfiguration;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class gc3 {
    public static md3 a(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject;
        JSONArray jSONArrayOptJSONArray;
        String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        boolean z = false;
        try {
            if (jSONObject.has("data") && (jSONObjectOptJSONObject = jSONObject.optJSONObject("data")) != null) {
                String strOptString = jSONObjectOptJSONObject.optString("igniteVersion", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                try {
                    if (!jSONObjectOptJSONObject.has("features") || (jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("features")) == null) {
                        str = strOptString;
                    } else {
                        for (int length = jSONArrayOptJSONArray.length() - 1; length >= 0; length--) {
                            JSONObject jSONObjectOptJSONObject2 = jSONArrayOptJSONArray.optJSONObject(length);
                            if (jSONObjectOptJSONObject2.has("type") && "GET_PROPERTY".equalsIgnoreCase(jSONObjectOptJSONObject2.optString("type", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED))) {
                                str = strOptString;
                                z = true;
                                break;
                            }
                        }
                        str = strOptString;
                    }
                } catch (Exception e) {
                    e = e;
                    str = strOptString;
                    sd3.b("IgniteVersionParser: exception on parse: %s", e.getMessage());
                    return new md3(z, str);
                }
            }
        } catch (Exception e2) {
            e = e2;
        }
        return new md3(z, str);
    }
}
