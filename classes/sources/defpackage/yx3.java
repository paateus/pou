package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.v42;
import android.graphics.Color;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class yx3 {
    public static final Integer a(JsonObject jsonObject, String str) {
        JsonObject jsonObjectA;
        int i = v42.h;
        try {
            jsonObjectA = ds1.a(jsonObject, str, (JsonObject) null);
        } catch (Exception unused) {
        }
        if (jsonObjectA == null) {
            return null;
        }
        return Integer.valueOf(Color.rgb(jsonObjectA.E("r").g(), jsonObjectA.E("g").g(), jsonObjectA.E("b").g()));
    }
}
