package ads_mobile_sdk;

import com.google.gson.Gson;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xq extends t71 implements nm0 {
    public static final xq a = new xq();

    public xq() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonElement jsonElement = (JsonElement) obj;
        jsonElement.getClass();
        return (JsonObject) new Gson().fromJson(jsonElement.r(), JsonObject.class);
    }
}
