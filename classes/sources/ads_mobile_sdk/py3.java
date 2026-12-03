package ads_mobile_sdk;

import android.app.AppOpsManager$OnOpActiveChangedListener;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class py3 implements AppOpsManager$OnOpActiveChangedListener {
    public final /* synthetic */ qy3 a;

    public py3(qy3 qy3Var) {
        this.a = qy3Var;
    }

    public final void onOpActiveChanged(String str, int i, String str2, boolean z) {
        synchronized (this.a) {
            qy3 qy3Var = this.a;
            try {
                if (z) {
                    qy3Var.a.getClass();
                    qy3Var.d = System.currentTimeMillis();
                    this.a.g = true;
                } else {
                    qy3Var.a.getClass();
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    qy3 qy3Var2 = this.a;
                    long j = qy3Var2.e;
                    if (j > 0 && jCurrentTimeMillis >= j) {
                        qy3Var2.f = jCurrentTimeMillis - j;
                    }
                    qy3Var2.g = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
