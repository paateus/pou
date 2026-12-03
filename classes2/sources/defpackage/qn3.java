package defpackage;

import android.text.TextUtils;
import defpackage.pf3;
import java.util.HashSet;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public class qn3 extends gd3 {
    public qn3(pf3.b bVar, HashSet hashSet, JSONObject jSONObject, long j) {
        super(bVar, hashSet, jSONObject, j);
    }

    private void e(String str) {
        zh3 zh3VarE = zh3.e();
        if (zh3VarE != null) {
            for (yc3 yc3Var : zh3VarE.c()) {
                if (this.c.contains(yc3Var.o())) {
                    yc3Var.p().m(str, this.e);
                }
            }
        }
    }

    @Override // defpackage.pf3, android.os.AsyncTask
    /* renamed from: b */
    public void onPostExecute(String str) {
        if (!TextUtils.isEmpty(str)) {
            e(str);
        }
        super.onPostExecute(str);
    }

    @Override // android.os.AsyncTask
    /* renamed from: d, reason: merged with bridge method [inline-methods] */
    public String doInBackground(Object... objArr) {
        if (bi3.u(this.d, this.b.a())) {
            return null;
        }
        this.b.a(this.d);
        return this.d.toString();
    }
}
