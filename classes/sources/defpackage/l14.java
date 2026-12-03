package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.p2;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class l14 {
    public static p2 a(JsonObject jsonObject) {
        jsonObject.getClass();
        try {
            ds1 ds1Var = ds1.a;
            jsonObject.getClass();
            int iG = jsonObject.E("width").g();
            int iG2 = jsonObject.E("height").g();
            JsonElement jsonElementE = jsonObject.E("is_fluid_height");
            return new p2(iG, iG2, jsonElementE != null ? jsonElementE.d() : false);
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
