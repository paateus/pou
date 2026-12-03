package ads_mobile_sdk;

import android.webkit.WebView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g22 implements Runnable {
    public final WebView a;

    public g22(h22 h22Var) {
        this.a = h22Var.e;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.a.destroy();
    }
}
