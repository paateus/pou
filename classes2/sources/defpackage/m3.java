package defpackage;

import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class m3 {
    public final bo1 a;
    public final bo1 b;
    public final boolean c;
    public final d30 d;
    public final cy0 e;

    public m3(d30 d30Var, cy0 cy0Var, bo1 bo1Var, bo1 bo1Var2, boolean z) {
        this.d = d30Var;
        this.e = cy0Var;
        this.a = bo1Var;
        if (bo1Var2 == null) {
            this.b = bo1.d;
        } else {
            this.b = bo1Var2;
        }
        this.c = z;
    }

    public static m3 a(d30 d30Var, cy0 cy0Var, bo1 bo1Var, bo1 bo1Var2, boolean z) {
        zo3.d(d30Var, "CreativeType is null");
        zo3.d(cy0Var, "ImpressionType is null");
        zo3.d(bo1Var, "Impression owner is null");
        zo3.b(bo1Var, d30Var, cy0Var);
        return new m3(d30Var, cy0Var, bo1Var, bo1Var2, z);
    }

    public boolean b() {
        return bo1.b == this.a;
    }

    public boolean c() {
        return bo1.b == this.b;
    }

    public JSONObject d() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "impressionOwner", this.a);
        vh3.i(jSONObject, "mediaEventsOwner", this.b);
        vh3.i(jSONObject, "creativeType", this.d);
        vh3.i(jSONObject, "impressionType", this.e);
        vh3.i(jSONObject, "isolateVerificationScripts", Boolean.valueOf(this.c));
        return jSONObject;
    }
}
