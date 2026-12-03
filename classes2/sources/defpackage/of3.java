package defpackage;

import defpackage.pf3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class of3 implements pf3.b {
    public JSONObject a;
    public final di3 b;

    public of3(di3 di3Var) {
        this.b = di3Var;
    }

    @Override // pf3.b
    public JSONObject a() {
        return this.a;
    }

    public void b(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new qm3(this, hashSet, jSONObject, j));
    }

    public void c() {
        this.b.c(new yj3(this));
    }

    public void d(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new qn3(this, hashSet, jSONObject, j));
    }

    @Override // pf3.b
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }
}
