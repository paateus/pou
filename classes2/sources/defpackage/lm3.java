package defpackage;

import defpackage.ff3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class lm3 extends vc3 {
    public lm3(ff3.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    @Override // defpackage.ff3, android.os.AsyncTask
    /* renamed from: b */
    public void onPostExecute(String str) {
        e(str);
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        return this.d.toString();
    }

    public final void e(String str) {
        ti3 ti3VarE = ti3.e();
        if (ti3VarE != null) {
            for (nc3 nc3Var : ti3VarE.c()) {
                if (this.c.contains(nc3Var.m())) {
                    nc3Var.n().j(str, this.e);
                }
            }
        }
    }
}
