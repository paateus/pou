package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParseException;
import com.google.gson.JsonParser;
import com.google.gson.JsonPrimitive;
import defpackage.o54;
import defpackage.z94;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w24 implements o54 {
    public final Context a;
    public final z94 b;

    public w24(Context context, z94 z94Var) {
        context.getClass();
        z94Var.getClass();
        this.a = context;
        this.b = z94Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("args");
        if (str == null) {
            xs3.a("Missing args parameter for writeToLocalStorage gmsg", null, 6);
            return j03.a;
        }
        try {
            JsonObject jsonObjectI = JsonParser.c(str).i();
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
            defaultSharedPreferences.getClass();
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            for (Map.Entry entry : jsonObjectI.entrySet()) {
                entry.getClass();
                String str2 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (jsonElement.w()) {
                    JsonPrimitive jsonPrimitiveK = jsonElement.k();
                    if (jsonPrimitiveK.B()) {
                        editorEdit.putBoolean(str2, jsonPrimitiveK.d());
                    } else if (jsonPrimitiveK.E()) {
                        editorEdit.putString(str2, jsonPrimitiveK.r());
                    } else if (jsonPrimitiveK.D()) {
                        String strR = jsonPrimitiveK.r();
                        strR.getClass();
                        if (es2.R(strR, ".", false, 2, (Object) null) || es2.R(strR, "e", false, 2, (Object) null) || es2.R(strR, "E", false, 2, (Object) null)) {
                            editorEdit.putFloat(str2, jsonPrimitiveK.f());
                        } else {
                            long jO = jsonPrimitiveK.o();
                            if (-2147483648L > jO || jO > 2147483647L) {
                                editorEdit.putLong(str2, jO);
                            } else {
                                editorEdit.putInt(str2, (int) jO);
                            }
                        }
                    }
                }
            }
            editorEdit.apply();
        } catch (JsonParseException e) {
            xs3.a("Invalid JSON data for writeToLocalStorage gmsg", e, 4);
            ((as3) this.b).a("GMSG write local storage KV pairs handler", e);
        }
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_WRITE_LOCAL_STORAGE;
    }
}
