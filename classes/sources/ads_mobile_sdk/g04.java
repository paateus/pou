package ads_mobile_sdk;

import android.util.Log;
import android.webkit.WebView;
import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewFeature;
import java.util.Arrays;
import java.util.HashSet;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class g04 {
    public final WebView a;
    public final defpackage.up3 b;

    public g04(WebView webView, defpackage.up3 up3Var) {
        defpackage.rs3.b(webView, "WebView is null");
        this.a = webView;
        this.b = up3Var;
    }

    public final void a() {
        try {
            if (!WebViewFeature.a(WebViewFeature.WEB_MESSAGE_LISTENER)) {
                this.b.b();
                return;
            }
            try {
                WebViewCompat.removeWebMessageListener(this.a, this.b.a());
                WebViewCompat.addWebMessageListener(this.a, this.b.a(), new HashSet(Arrays.asList("*")), new f04(this));
            } catch (Exception e) {
                Log.e("OMIDLIB", "Error adding WebView listener", e);
                this.b.b();
            }
        } catch (NoClassDefFoundError unused) {
            this.b.b();
        }
    }
}
