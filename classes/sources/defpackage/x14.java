package defpackage;

import ads_mobile_sdk.j01;
import ads_mobile_sdk.ng3;
import ads_mobile_sdk.q01;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class x14 {
    public static ja4 a(JsonObject jsonObject) {
        jsonObject.getClass();
        try {
            return new q01(new ng3(jsonObject).invoke());
        } catch (Exception e) {
            return new j01(e, null, null, 6);
        }
    }
}
