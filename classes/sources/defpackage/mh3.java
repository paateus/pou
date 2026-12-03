package defpackage;

import ads_mobile_sdk.Cdo;
import ads_mobile_sdk.cz3;
import ads_mobile_sdk.wh1;
import android.net.Uri;
import android.os.Build;
import android.webkit.WebView;
import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class mh3 {
    public static void a(WebView webView) {
        if (Build.VERSION.SDK_INT < 26 || ((ArrayList) Cdo.a(wh1.b.a).a()).size() <= 0) {
            return;
        }
        webView.setWebViewClient(new cz3(webView.getWebViewClient()));
    }

    public static boolean b(String str) {
        if (str != null && str.startsWith("omid-native")) {
            try {
                Uri uri = Uri.parse(str);
                if ("omid-native".equals(uri.getScheme())) {
                    gd4.a(uri);
                    return true;
                }
            } catch (Exception unused) {
            }
        }
        return false;
    }
}
