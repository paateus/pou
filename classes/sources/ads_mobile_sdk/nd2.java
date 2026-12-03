package ads_mobile_sdk;

import android.os.AsyncTask;
import java.util.concurrent.ThreadPoolExecutor;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class nd2 extends AsyncTask {
    public defpackage.tw3 a;
    public final defpackage.ly3 b;

    public nd2(gl3 gl3Var) {
        this.b = gl3Var;
    }

    public final void a(ThreadPoolExecutor threadPoolExecutor) {
        executeOnExecutor(threadPoolExecutor, new Object[0]);
    }

    @Override // android.os.AsyncTask
    public void onPostExecute(String str) {
        defpackage.tw3 tw3Var = this.a;
        if (tw3Var != null) {
            od2 od2Var = (od2) tw3Var;
            od2Var.c = null;
            od2Var.a();
        }
    }
}
