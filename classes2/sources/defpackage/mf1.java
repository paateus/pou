package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class mf1 {
    public if1 a;
    public boolean b;
    public int c;
    public String d;
    public JSONObject e;
    public ut1 f;
    public Bitmap g;
    public double h;
    public float i;

    public mf1(int i, String str, JSONObject jSONObject, boolean z) {
        this.c = i;
        this.d = str;
        this.b = z;
        e(jSONObject);
    }

    public static JSONObject b(zp2 zp2Var) {
        return ut1.n(zp2Var);
    }

    public JSONObject a() {
        return this.e;
    }

    public boolean c(JSONObject jSONObject) {
        return (jSONObject == null || jSONObject.optDouble("sz") == 0.0d) ? false : true;
    }

    public abstract void d();

    public void e(JSONObject jSONObject) {
        this.e = jSONObject;
        if (jSONObject != null) {
            zp2 zp2VarK = App.n2().j.K();
            double dOptDouble = jSONObject.optDouble("sz");
            double dOptDouble2 = jSONObject.optDouble("ob");
            if (dOptDouble < 0.5d || dOptDouble > 1.0d) {
                dOptDouble = 1.0d;
            }
            if (dOptDouble2 < 0.0d || dOptDouble2 > 100.0d) {
                dOptDouble2 = 100.0d;
            }
            zp2VarK.j = (float) dOptDouble;
            zp2VarK.l = dOptDouble2;
            zp2VarK.v = 80.0d;
            zp2VarK.y = false;
            zp2VarK.z = false;
            zp2VarK.q = false;
            zp2VarK.t = false;
            zp2VarK.m = false;
            zp2VarK.w = true;
            ut1 ut1Var = new ut1(App.n2(), zp2VarK);
            this.f = ut1Var;
            ut1Var.W();
            this.f.w0(jSONObject);
            this.g = n23.l(this.f, 180, 180);
        }
    }
}
