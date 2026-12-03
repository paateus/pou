package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class l3 {
    public final ao1 a;
    public final ao1 b;
    public final boolean c;
    public final c30 d;
    public final by0 e;

    public l3(c30 c30Var, by0 by0Var, ao1 ao1Var, ao1 ao1Var2, boolean z) {
        this.d = c30Var;
        this.e = by0Var;
        this.a = ao1Var;
        if (ao1Var2 == null) {
            this.b = ao1.NONE;
        } else {
            this.b = ao1Var2;
        }
        this.c = z;
    }

    public static l3 a(c30 c30Var, by0 by0Var, ao1 ao1Var, ao1 ao1Var2, boolean z) {
        cp3.d(c30Var, "CreativeType is null");
        cp3.d(by0Var, "ImpressionType is null");
        cp3.d(ao1Var, "Impression owner is null");
        cp3.b(ao1Var, c30Var, by0Var);
        return new l3(c30Var, by0Var, ao1Var, ao1Var2, z);
    }

    public boolean b() {
        return ao1.NATIVE == this.a;
    }

    public JSONObject c() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        bi3.i(jSONObject, "impressionOwner", this.a);
        bi3.i(jSONObject, "mediaEventsOwner", this.b);
        bi3.i(jSONObject, "creativeType", this.d);
        bi3.i(jSONObject, "impressionType", this.e);
        bi3.i(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.c));
        return jSONObject;
    }
}
