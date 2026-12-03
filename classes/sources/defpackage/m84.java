package defpackage;

import ads_mobile_sdk.pe2;
import android.os.Build;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class m84 {
    public static JSONObject a() {
        JSONObject jSONObject = new JSONObject();
        pe2.a(jSONObject, "deviceType", Build.MANUFACTURER + "; " + Build.MODEL);
        pe2.a(jSONObject, "osVersion", Integer.toString(Build.VERSION.SDK_INT));
        pe2.a(jSONObject, "os", "Android");
        return jSONObject;
    }
}
