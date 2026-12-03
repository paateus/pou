package defpackage;

import android.util.Base64;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;
import java.util.Iterator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class ae4 {
    public static final JsonObject a(t22 t22Var) {
        JsonObject jsonObject = new JsonObject();
        JsonObject jsonObject2 = new JsonObject();
        jsonObject2.B("uri", t22Var.j().toString());
        jsonObject2.B("verb", t22Var.h());
        j03 j03Var = j03.a;
        jsonObject.x("firstline", jsonObject2);
        pu0 pu0VarE = t22Var.e();
        if (pu0VarE.size() > 0) {
            JsonArray jsonArray = new JsonArray();
            Iterator it = pu0VarE.iterator();
            while (it.hasNext()) {
                lo1 lo1Var = (lo1) it.next();
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.B("name", (String) lo1Var.c());
                jsonObject3.B("value", (String) lo1Var.d());
                jsonArray.x(jsonObject3);
            }
            j03 j03Var2 = j03.a;
            jsonObject.x("headers", jsonArray);
        }
        u22 u22VarA = t22Var.a();
        if (u22VarA != null) {
            byte[] bytes = u22VarA.toString().getBytes(zs.b);
            bytes.getClass();
            jsonObject.B("body", Base64.encodeToString(bytes, 0));
        }
        return jsonObject;
    }
}
