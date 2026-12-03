package ads_mobile_sdk;

import android.os.Build;
import com.google.gson.JsonObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ww0 {
    public static final /* synthetic */ ww0 a;
    public static final JsonObject b;

    static {
        Double dValueOf = Double.valueOf(0.5d);
        a = new ww0();
        JsonObject jsonObject = new JsonObject();
        int i = Build.VERSION.SDK_INT;
        if (i >= 30) {
            jsonObject.z("4", 1);
            jsonObject.z("5", 1);
            jsonObject.z("6", dValueOf);
            jsonObject.z("9", dValueOf);
            jsonObject.z("0", 0);
            jsonObject.z("2", 0);
            jsonObject.z("3", 0);
            jsonObject.z("7", 0);
            jsonObject.z("12", -1);
            jsonObject.z("1", -1);
            if (i >= 33) {
                jsonObject.z("14", -1);
            }
            jsonObject.z("13", -1);
            if (i >= 35) {
                jsonObject.z("15", -1);
                jsonObject.z("16", -1);
            }
            jsonObject.z("8", -1);
            jsonObject.z("10", -1);
            jsonObject.z("11", -1);
        }
        b = jsonObject;
    }
}
