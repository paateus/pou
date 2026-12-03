package defpackage;

import android.graphics.Bitmap;
import me.pou.app.App;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class y13 {
    public int a;
    public int b;
    public int c;
    public int d;
    public int e;
    public boolean f;
    public boolean g;
    public boolean h;
    public String i;
    public String j;

    public y13(boolean z, int i, String str, String str2) {
        this.f = z;
        this.a = i;
        this.i = str;
        this.j = str2;
    }

    public Bitmap a(float f) {
        String str = this.j;
        if (str != null && !str.equals("")) {
            try {
                JSONObject jSONObject = new JSONObject(this.j);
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
                ut1Var.W();
                ut1Var.w0(jSONObject);
                int i = (int) f;
                return n23.l(ut1Var, i, i);
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
