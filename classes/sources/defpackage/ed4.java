package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.yb3;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ed4 {
    public static yb3 a(JsonObject jsonObject) {
        jsonObject.getClass();
        try {
            String strA = ds1.a(jsonObject, "name");
            JsonElement jsonElementE = jsonObject.E("info");
            return new yb3(jsonElementE != null ? jsonElementE.i() : null, strA);
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }
}
