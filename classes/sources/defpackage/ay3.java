package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.l63;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ay3 {
    public static final l63 a(JsonElement jsonElement) {
        jsonElement.getClass();
        if (!jsonElement.s()) {
            return null;
        }
        JsonArray jsonArrayH = jsonElement.h();
        if (jsonArrayH.isEmpty()) {
            return null;
        }
        JsonElement jsonElementB = jsonArrayH.B(0);
        if (!jsonElementB.v()) {
            return null;
        }
        JsonObject jsonObjectI = jsonElementB.i();
        ds1 ds1Var = ds1.a;
        RewardItem.c.getClass();
        return new l63(ds1.a(jsonObjectI, "rb_amount", 1), ds1.a(jsonObjectI, "rb_type", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED));
    }
}
