package defpackage;

import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class lf1 extends Thread {
    public if1 a;
    public String b;

    public lf1(if1 if1Var, String str) {
        this.a = if1Var;
        this.b = str;
    }

    @Override // java.lang.Thread, java.lang.Runnable
    public void run() {
        try {
            String[] strArrSplit = this.b.split("\\|");
            kf1 kf1Var = (kf1) this.a.d.get(Integer.parseInt(strArrSplit[0]));
            if (kf1Var != null) {
                kf1Var.a(this.a.b, new JSONObject(strArrSplit[1]));
            }
        } catch (Exception unused) {
        }
    }
}
