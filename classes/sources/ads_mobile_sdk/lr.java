package ads_mobile_sdk;

import com.google.gson.JsonElement;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class lr extends t71 implements nm0 {
    public static final lr a = new lr();

    public lr() {
        super(1);
    }

    public final Object invoke(Object obj) {
        JsonElement jsonElement = (JsonElement) obj;
        jsonElement.getClass();
        Map mapC = jsonElement.i().C();
        mapC.getClass();
        LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(mapC.size()));
        for (Map.Entry entry : mapC.entrySet()) {
            linkedHashMap.put(entry.getKey(), Double.valueOf(((JsonElement) entry.getValue()).e()));
        }
        return linkedHashMap;
    }
}
