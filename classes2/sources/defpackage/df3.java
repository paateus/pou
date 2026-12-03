package defpackage;

import android.os.Build;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public abstract class df3 {
    public static String a() {
        return Build.MANUFACTURER + "; " + Build.MODEL;
    }

    public static String b() {
        return "Android";
    }

    public static String c() {
        return Integer.toString(Build.VERSION.SDK_INT);
    }

    public static JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "deviceType", a());
        vh3.i(jSONObject, "osVersion", c());
        vh3.i(jSONObject, "os", b());
        return jSONObject;
    }
}
