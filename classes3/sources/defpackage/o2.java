package defpackage;

import android.util.SparseArray;
import java.util.ArrayList;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class o2 {
    public fl2 a;
    public j2 b;
    public SparseArray c = new SparseArray();

    public o2(fl2 fl2Var, j2 j2Var) {
        this.a = fl2Var;
        this.b = j2Var;
    }

    public void a(j2 j2Var) {
        this.c.put(j2Var.e(), j2Var);
    }

    public void b(j2 j2Var) {
        int iE = j2Var.e();
        if (g(iE) == null) {
            this.c.put(iE, j2Var);
        }
    }

    public j2 c(jl2 jl2Var) {
        if (jl2Var == null) {
            return null;
        }
        j2 j2VarF = f(jl2Var);
        j2VarF.b();
        j2VarF.s();
        a(j2VarF);
        return j2VarF;
    }

    public j2 d(int i) {
        return c(this.a.b(i));
    }

    public j2 e(int i, SparseArray sparseArray, SparseArray sparseArray2) {
        return c(this.a.c(i, sparseArray, sparseArray2));
    }

    public abstract j2 f(jl2 jl2Var);

    public j2 g(int i) {
        return (j2) this.c.get(i);
    }

    public j2 h(jl2 jl2Var) {
        if (jl2Var == null) {
            return null;
        }
        j2 j2VarG = g(jl2Var.f());
        return j2VarG != null ? j2VarG : f(jl2Var);
    }

    public j2 i(int i) {
        return h(this.a.b(i));
    }

    public j2 j(int i, SparseArray sparseArray, SparseArray sparseArray2) {
        return h(this.a.c(i, sparseArray, sparseArray2));
    }

    public int k() {
        return this.c.size();
    }

    public ArrayList l() {
        ArrayList arrayList = new ArrayList();
        int size = this.c.size();
        for (int i = 0; i < size; i++) {
            j2 j2Var = (j2) this.c.valueAt(i);
            if (j2Var.m()) {
                arrayList.add(j2Var);
            }
        }
        return arrayList;
    }

    public void m(JSONObject jSONObject, int i, int i2) {
        try {
            SparseArray sparseArray = new SparseArray();
            SparseArray sparseArray2 = new SparseArray();
            int i3 = 0;
            if (!this.a.q(i, i2)) {
                JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("i");
                if (jSONArrayOptJSONArray != null) {
                    int length = jSONArrayOptJSONArray.length();
                    while (i3 < length) {
                        JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i3);
                        jl2 jl2VarC = this.a.c(this.a.a(jSONObjectOptJSONObject.optInt("i"), i, i2), sparseArray, sparseArray2);
                        if (jl2VarC != null) {
                            j2 j2VarF = f(jl2VarC);
                            j2VarF.n(jSONObjectOptJSONObject, i, i2);
                            a(j2VarF);
                        }
                        i3++;
                    }
                    return;
                }
                return;
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("b");
            if (jSONArrayOptJSONArray2 != null) {
                int length2 = jSONArrayOptJSONArray2.length();
                for (int i4 = 0; i4 < length2; i4++) {
                    jl2 jl2VarC2 = this.a.c(this.a.a(jSONArrayOptJSONArray2.optInt(i4), i, i2), sparseArray, sparseArray2);
                    if (jl2VarC2 != null) {
                        j2 j2VarF2 = f(jl2VarC2);
                        j2VarF2.a();
                        a(j2VarF2);
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray3 = jSONObject.optJSONArray("g");
            if (jSONArrayOptJSONArray3 != null) {
                int length3 = jSONArrayOptJSONArray3.length();
                for (int i5 = 0; i5 < length3; i5++) {
                    int iA = this.a.a(jSONArrayOptJSONArray3.optInt(i5), i, i2);
                    jl2 jl2VarC3 = this.a.c(iA, sparseArray, sparseArray2);
                    if (jl2VarC3 != null) {
                        j2 j2VarG = g(iA);
                        if (j2VarG == null) {
                            j2VarG = f(jl2VarC3);
                            a(j2VarG);
                        }
                        j2VarG.b();
                    }
                }
            }
            JSONArray jSONArrayOptJSONArray4 = jSONObject.optJSONArray("u");
            if (jSONArrayOptJSONArray4 != null) {
                int length4 = jSONArrayOptJSONArray4.length();
                while (i3 < length4) {
                    int iA2 = this.a.a(jSONArrayOptJSONArray4.optInt(i3), i, i2);
                    jl2 jl2VarC4 = this.a.c(iA2, sparseArray, sparseArray2);
                    if (jl2VarC4 != null) {
                        j2 j2VarG2 = g(iA2);
                        if (j2VarG2 == null) {
                            j2VarG2 = f(jl2VarC4);
                            a(j2VarG2);
                        }
                        j2VarG2.d = true;
                    }
                    i3++;
                }
            }
        } catch (Exception unused) {
        }
    }

    public abstract void n(String str, int i, int i2);

    public abstract void o();

    public JSONObject p() {
        try {
            if (this.c.size() > 0) {
                JSONObject jSONObject = new JSONObject();
                int i = 0;
                if (!this.a.r()) {
                    JSONArray jSONArray = new JSONArray();
                    int size = this.c.size();
                    while (i < size) {
                        JSONObject jSONObjectT = ((j2) this.c.valueAt(i)).t();
                        if (jSONObjectT != null) {
                            jSONArray.put(jSONObjectT);
                        }
                        i++;
                    }
                    jSONObject.put("i", jSONArray);
                    return jSONObject;
                }
                int size2 = this.c.size();
                JSONArray jSONArray2 = null;
                JSONArray jSONArray3 = null;
                JSONArray jSONArray4 = null;
                while (i < size2) {
                    j2 j2Var = (j2) this.c.valueAt(i);
                    if (j2Var.j()) {
                        if (jSONArray2 == null) {
                            jSONArray2 = new JSONArray();
                        }
                        jSONArray2.put(j2Var.e());
                    }
                    if (j2Var.k()) {
                        if (jSONArray3 == null) {
                            jSONArray3 = new JSONArray();
                        }
                        jSONArray3.put(j2Var.e());
                    }
                    if (j2Var.d) {
                        if (jSONArray4 == null) {
                            jSONArray4 = new JSONArray();
                        }
                        jSONArray4.put(j2Var.e());
                    }
                    i++;
                }
                if (jSONArray2 != null) {
                    jSONObject.put("b", jSONArray2);
                }
                if (jSONArray3 != null) {
                    jSONObject.put("g", jSONArray3);
                }
                if (jSONArray4 != null) {
                    jSONObject.put("u", jSONArray4);
                }
                return jSONObject;
            }
        } catch (Exception unused) {
        }
        return null;
    }
}
