package defpackage;

import defpackage.pf3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class qm3 extends gd3 {
    public qm3(pf3.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    @Override // defpackage.pf3, android.os.AsyncTask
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
        zh3 zh3VarE = zh3.e();
        if (zh3VarE != null) {
            for (yc3 yc3Var : zh3VarE.c()) {
                if (this.c.contains(yc3Var.o())) {
                    yc3Var.p().h(str, this.e);
                }
            }
        }
    }
}
