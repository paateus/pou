package ads_mobile_sdk;

import androidx.webkit.WebViewCompat;
import defpackage.ig4;
import java.util.Timer;
import java.util.TimerTask;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yp1 extends TimerTask {
    public final /* synthetic */ ig4 a;
    public final /* synthetic */ Timer b;
    public final /* synthetic */ aq1 c;

    public yp1(aq1 aq1Var, ig4 ig4Var, Timer timer) {
        this.c = aq1Var;
        this.a = ig4Var;
        this.b = timer;
    }

    @Override // java.util.TimerTask, java.lang.Runnable
    public final void run() {
        g04 g04Var = this.c.g;
        WebViewCompat.removeWebMessageListener(g04Var.a, g04Var.b.a());
        this.a.a(true);
        this.b.cancel();
    }
}
