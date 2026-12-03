package ads_mobile_sdk;

import android.content.Context;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import defpackage.b94;
import defpackage.o54;
import defpackage.z94;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class av implements o54 {
    public final Context a;
    public final z94 b;

    public av(Context context, z94 z94Var) {
        context.getClass();
        z94Var.getClass();
        this.a = context;
        this.b = z94Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        ResolveInfo resolveInfoResolveActivity;
        String str = (String) map.get("data");
        if (str == null) {
            xs3.a("Missing data argument for canOpenIntents gmsg", null, 6);
            Object objA = r31Var.a(new JsonObject(), "openableIntents", r10Var);
            return objA == xz0.f() ? objA : j03.a;
        }
        try {
            JsonArray jsonArrayE = ds1.e((JsonObject) new Gson().fromJson(str, JsonObject.class), "intents");
            if (jsonArrayE == null) {
                xs3.a("Missing intents parameter for canOpenIntents gmsg", null, 6);
                Object objA2 = r31Var.a(new JsonObject(), "openableIntents", r10Var);
                return objA2 == xz0.f() ? objA2 : j03.a;
            }
            JsonObject jsonObject = new JsonObject();
            int size = jsonArrayE.size();
            for (int i = 0; i < size; i++) {
                JsonObject jsonObjectA = ds1.a(jsonArrayE, i);
                if (jsonObjectA != null) {
                    String strA = ds1.a(jsonObjectA, "id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                    Intent intent = (Intent) b94.a(ds1.a(jsonObjectA, "intent_url", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), new zu(this));
                    if (intent == null) {
                        intent = new Intent();
                        b94.a(ds1.a(jsonObjectA, "u", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), new uu(intent));
                        b94.a(ds1.a(jsonObjectA, "i", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), new vu(intent));
                        b94.a(ds1.a(jsonObjectA, "m", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), new wu(intent));
                        b94.a(ds1.a(jsonObjectA, "p", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), new xu(intent));
                        b94.a(ds1.a(jsonObjectA, "c", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), new yu(intent));
                    }
                    try {
                        resolveInfoResolveActivity = this.a.getPackageManager().resolveActivity(intent, 65536);
                    } catch (Exception e) {
                        ((as3) this.b).a("Failed resolving intent: " + intent, (Throwable) e);
                        resolveInfoResolveActivity = j03.a;
                    }
                    jsonObject.y(strA, fn.a(resolveInfoResolveActivity != null));
                }
            }
            String str2 = (String) map.get("ad_mid");
            if (str2 != null && !es2.f0(str2)) {
                jsonObject.B("ad_mid", str2);
            }
            Object objA3 = r31Var.a(jsonObject, "openableIntents", r10Var);
            return objA3 == xz0.f() ? objA3 : j03.a;
        } catch (Exception e2) {
            xs3.a("Invalid JSON data for canOpenIntents gmsg", e2, 4);
            ((as3) this.b).a("Invalid JSON data for canOpenIntents gmsg", (Throwable) e2);
            Object objA4 = r31Var.a(new JsonObject(), "openableIntents", r10Var);
            return objA4 == xz0.f() ? objA4 : j03.a;
        }
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_CAN_OPEN_INTENTS;
    }
}
