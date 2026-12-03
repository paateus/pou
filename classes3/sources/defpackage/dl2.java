package defpackage;

import android.graphics.Bitmap;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class dl2 extends ArrayList {
    private static final long serialVersionUID = 2309316845936412826L;
    public zp2 a;

    public dl2(zp2 zp2Var) {
        this.a = zp2Var;
    }

    public static Bitmap c() {
        return n23.t("cash/cash_sm.png");
    }

    public static Bitmap d() {
        return n23.t("coin/coin_sm.png");
    }

    public static Bitmap h() {
        return n23.t("lock/lock_sm.png");
    }

    public static Bitmap q() {
        return n23.t("dialog/owned_sm.png");
    }

    public void a(gl2 gl2Var) {
        if (gl2Var != null) {
            gl2Var.a = this;
            add(gl2Var);
        }
    }

    public gl2 f(int i) {
        int size = size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = get(i2);
            i2++;
            gl2 gl2Var = (gl2) obj;
            if (gl2Var.c == i) {
                return gl2Var;
            }
        }
        return null;
    }

    public ArrayList g(int i) {
        ArrayList arrayList = new ArrayList();
        int size = size();
        int i2 = 0;
        while (i2 < size) {
            Object obj = get(i2);
            i2++;
            gl2 gl2Var = (gl2) obj;
            if (gl2Var.d == i) {
                arrayList.add(gl2Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gl2 i(gl2 gl2Var) {
        int iIndexOf = indexOf(gl2Var);
        int size = size();
        while (true) {
            iIndexOf++;
            if (iIndexOf >= size) {
                return null;
            }
            gl2 gl2Var2 = (gl2) get(iIndexOf);
            if (gl2Var2.d == gl2Var.d && !gl2Var2.k) {
                return gl2Var2;
            }
        }
    }

    public ArrayList r() {
        ArrayList arrayList = new ArrayList();
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            gl2 gl2Var = (gl2) obj;
            if (gl2Var.i() > 0) {
                arrayList.add(gl2Var);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public gl2 s(gl2 gl2Var) {
        int iIndexOf = indexOf(gl2Var);
        while (true) {
            iIndexOf--;
            if (iIndexOf < 0) {
                return null;
            }
            gl2 gl2Var2 = (gl2) get(iIndexOf);
            if (gl2Var2.d == gl2Var.d && !gl2Var2.k) {
                return gl2Var2;
            }
        }
    }

    public void v(JSONObject jSONObject, int i, int i2) throws JSONException {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray("i");
            int length = jSONArray.length();
            for (int i3 = 0; i3 < length; i3++) {
                JSONObject jSONObjectOptJSONObject = jSONArray.optJSONObject(i3);
                gl2 gl2VarF = f(jSONObjectOptJSONObject.optInt("i"));
                if (gl2VarF != null) {
                    gl2VarF.g(jSONObjectOptJSONObject, i, i2);
                }
            }
        } catch (Exception unused) {
        }
    }

    public abstract void w(String str, int i, int i2);

    public JSONArray x() {
        JSONArray jSONArray = new JSONArray();
        int size = size();
        int i = 0;
        while (i < size) {
            Object obj = get(i);
            i++;
            JSONObject jSONObjectJ = ((gl2) obj).j();
            if (jSONObjectJ != null) {
                jSONArray.put(jSONObjectJ);
            }
        }
        return jSONArray;
    }

    public abstract String y();
}
