package ads_mobile_sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import defpackage.o54;
import defpackage.z94;
import java.util.Iterator;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class aw implements o54 {
    public final Context a;
    public final z94 b;

    public aw(Context context, z94 z94Var) {
        context.getClass();
        z94Var.getClass();
        this.a = context;
        this.b = z94Var;
    }

    @Override // defpackage.o54
    public final Object a(r31 r31Var, Map map, r10 r10Var) {
        String str = (String) map.get("args");
        if (str == null) {
            xs3.a("Missing args parameter for clearLocalStorageKeys gmsg", null, 6);
            return j03.a;
        }
        try {
            JsonArray jsonArray = (JsonArray) new Gson().fromJson(str, JsonArray.class);
            SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(this.a);
            defaultSharedPreferences.getClass();
            SharedPreferences.Editor editorEdit = defaultSharedPreferences.edit();
            Iterator<JsonElement> it = jsonArray.iterator();
            while (it.hasNext()) {
                JsonElement next = it.next();
                if (next.w()) {
                    editorEdit.remove(next.r());
                }
            }
            editorEdit.apply();
        } catch (JsonParseException e) {
            xs3.a("Invalid JSON data for clearLocalStorageKeys gmsg", e, 4);
            ((as3) this.b).a("GMSG clear local storage keys handler", e);
        }
        return j03.a;
    }

    @Override // defpackage.o54
    public final u11 g() {
        return u11.GMSG_CLEAR_LOCAL_STORAGE;
    }
}
