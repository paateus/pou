package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public final class p23 {
    public final boolean a;
    public final Float b;
    public final boolean c;
    public final lt1 d;

    public p23(boolean z, Float f, boolean z2, lt1 lt1Var) {
        this.a = z;
        this.b = f;
        this.c = z2;
        this.d = lt1Var;
    }

    public static p23 b(boolean z, lt1 lt1Var) {
        zo3.d(lt1Var, "Position is null");
        return new p23(false, null, z, lt1Var);
    }

    public static p23 c(float f, boolean z, lt1 lt1Var) {
        zo3.d(lt1Var, "Position is null");
        return new p23(true, Float.valueOf(f), z, lt1Var);
    }

    public JSONObject a() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("skippable", this.a);
            if (this.a) {
                jSONObject.put("skipOffset", this.b);
            }
            jSONObject.put("autoPlay", this.c);
            jSONObject.put("position", this.d);
            return jSONObject;
        } catch (JSONException e) {
            jk3.b("VastProperties: JSON error", e);
            return jSONObject;
        }
    }
}
