package defpackage;

import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class h13 {
    public ArrayList a = new ArrayList();

    public void a(do0 do0Var, int i) {
        g13 g13Var;
        synchronized (this.a) {
            try {
                if (i >= do0Var.v().t()) {
                    int iE = do0Var.e();
                    ArrayList arrayList = this.a;
                    int size = arrayList.size();
                    int i2 = 0;
                    while (true) {
                        if (i2 >= size) {
                            g13Var = null;
                            break;
                        }
                        Object obj = arrayList.get(i2);
                        i2++;
                        g13Var = (g13) obj;
                        if (g13Var.a == iE) {
                            break;
                        }
                    }
                    if (g13Var == null) {
                        this.a.add(new g13(iE, i));
                    } else if (i > g13Var.b.d()) {
                        g13Var.b.g(i);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean b() {
        boolean z;
        synchronized (this.a) {
            z = this.a.size() == 0;
        }
        return z;
    }

    public void c() {
        synchronized (this.a) {
            this.a.clear();
        }
    }

    public JSONArray d() {
        JSONArray jSONArray;
        synchronized (this.a) {
            jSONArray = new JSONArray();
            try {
                ArrayList arrayList = this.a;
                int size = arrayList.size();
                int i = 0;
                while (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    g13 g13Var = (g13) obj;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("gI", g13Var.a);
                    jSONObject.put("s", g13Var.b.d());
                    jSONArray.put(jSONObject);
                }
            } catch (Exception unused) {
            }
        }
        return jSONArray;
    }
}
