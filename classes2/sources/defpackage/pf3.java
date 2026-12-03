package defpackage;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public abstract class pf3 extends AsyncTask {
    public a a;
    public final b b;

    public interface a {
        void a(pf3 pf3Var);
    }

    public interface b {
        JSONObject a();

        void a(JSONObject jSONObject);
    }

    public pf3(b bVar) {
        this.b = bVar;
    }

    public void a(a aVar) {
        this.a = aVar;
    }

    @Override // android.os.AsyncTask
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void onPostExecute(String str) {
        a aVar = this.a;
        if (aVar != null) {
            aVar.a(this);
        }
    }

    public void c(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }
}
