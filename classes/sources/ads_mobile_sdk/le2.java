package ads_mobile_sdk;

import android.content.Context;
import android.webkit.WebSettings;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class le2 implements Runnable {
    public final /* synthetic */ Context a;

    public le2(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public final void run() {
        try {
            WebSettings.getDefaultUserAgent(this.a);
        } catch (Throwable unused) {
        }
    }
}
