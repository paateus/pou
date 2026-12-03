package defpackage;

import com.unity3d.services.UnityAdsConstants;
import me.pou.app.App;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class dl extends do0 {
    public c62 p;

    public dl(jl2 jl2Var, o2 o2Var) {
        super(jl2Var, o2Var);
        this.p = new c62(1);
    }

    public String A() {
        int i = xz1.A1;
        int iD = this.p.d();
        if (iD == 2) {
            i = xz1.O1;
        } else if (iD == 3) {
            i = xz1.I1;
        }
        return App.X1(i);
    }

    public void n(JSONObject jSONObject, int i, int i2) {
        super.n(jSONObject, i, i2);
        int iOptInt = jSONObject.optInt("dfc");
        if (iOptInt > 0) {
            this.p.g(iOptInt);
        }
    }

    public JSONObject t() throws JSONException {
        JSONObject jSONObjectT = super.t();
        if (jSONObjectT != null) {
            try {
                int iD = this.p.d();
                if (iD > 1) {
                    jSONObjectT.put("dfc", iD);
                }
            } catch (JSONException unused) {
            }
        }
        return jSONObjectT;
    }

    public int x() {
        int iD = this.p.d() + 1;
        int i = iD <= 3 ? iD : 1;
        this.p.g(i);
        return i;
    }

    public float y() {
        int iD = this.p.d();
        if (iD == 1) {
            return 1.0f;
        }
        if (iD == 2) {
            return 1.8f;
        }
        if (iD != 3) {
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
        return 2.6f;
    }

    public int z() {
        return this.p.d();
    }
}
