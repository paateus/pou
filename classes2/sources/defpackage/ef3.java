package defpackage;

import defpackage.ff3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class ef3 implements ff3.b {
    public JSONObject a;
    public final xh3 b;

    public ef3(xh3 xh3Var) {
        this.b = xh3Var;
    }

    @Override // ff3.b
    public JSONObject a() {
        return this.a;
    }

    public void b(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new lm3(this, hashSet, jSONObject, j));
    }

    public void c() {
        this.b.c(new lk3(this));
    }

    public void d(JSONObject jSONObject, HashSet hashSet, long j) {
        this.b.c(new mn3(this, hashSet, jSONObject, j));
    }

    @Override // ff3.b
    public void a(JSONObject jSONObject) {
        this.a = jSONObject;
    }
}
