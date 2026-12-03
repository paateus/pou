package defpackage;

import ads_mobile_sdk.f81;
import android.util.Base64;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class zz3 {
    public static final JsonObject a(f81 f81Var) {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.B("uri", f81Var.a.toString());
        jsonObject2.B("verb", f81Var.b);
        j03 j03Var = j03.a;
        jsonObject.x("firstline", jsonObject2);
        Map map = f81Var.c;
        if (map != null && !map.isEmpty()) {
            JsonArray jsonArray = new JsonArray();
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.B("name", str);
                jsonObject3.B("value", str2);
                jsonArray.x(jsonObject3);
            }
            j03 j03Var2 = j03.a;
            jsonObject.x("headers", jsonArray);
        }
        byte[] bArr = f81Var.d;
        if (bArr != null) {
            byte[] bytes = bArr.toString().getBytes(zs.b);
            bytes.getClass();
            jsonObject.B("body", Base64.encodeToString(bytes, 0));
        }
        return jsonObject;
    }
}
