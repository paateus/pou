package defpackage;

import android.text.TextUtils;
import com.google.android.gms.ads.RequestConfiguration;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xf3 {
    public static cg3 a(String str) {
        if (TextUtils.isEmpty(str)) {
            sd3.b("%s : empty one dt", "OneDTParser");
            return new cg3(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, -1L);
        }
        try {
            JSONObject jSONObjectOptJSONObject = new JSONObject(str).optJSONObject("data");
            if (jSONObjectOptJSONObject != null && "onedtid".equalsIgnoreCase(jSONObjectOptJSONObject.optString("propertyName", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED))) {
                return new cg3(jSONObjectOptJSONObject.optString("propertyValue", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), jSONObjectOptJSONObject.optLong("refreshTime", -1L));
            }
        } catch (Exception e) {
            tf3.a(zj3.ONE_DT_PARSE_ERROR, e);
            sd3.b("%s : failed parse one dt", "OneDTParser");
        }
        return new cg3(RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, -1L);
    }
}
