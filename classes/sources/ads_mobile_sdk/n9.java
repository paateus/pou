package ads_mobile_sdk;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class n9 {
    public final bj2 a;
    public final WebView b;
    public final ArrayList c = new ArrayList();
    public final HashMap d = new HashMap();
    public final String e = null;
    public final String f;
    public final String g;
    public final o9 h;

    public n9(bj2 bj2Var, WebView webView, String str, String str2, o9 o9Var) {
        this.a = bj2Var;
        this.b = webView;
        this.h = o9Var;
        this.g = str;
        this.f = str2;
    }

    public static n9 a(bj2 bj2Var, WebView webView, String str, String str2) {
        if (bj2Var == null) {
            kn.a("Partner is null");
            return null;
        }
        if (webView == null) {
            kn.a("WebView is null");
            return null;
        }
        if (str2 == null || str2.length() <= 256) {
            return new n9(bj2Var, webView, str, str2, o9.b);
        }
        kn.a("CustomReferenceData is greater than 256 characters");
        return null;
    }

    public static n9 b(bj2 bj2Var, WebView webView, String str, String str2) {
        if (bj2Var == null) {
            kn.a("Partner is null");
            return null;
        }
        if (webView == null) {
            kn.a("WebView is null");
            return null;
        }
        if (str2 == null || str2.length() <= 256) {
            return new n9(bj2Var, webView, str, str2, o9.c);
        }
        kn.a("CustomReferenceData is greater than 256 characters");
        return null;
    }

    public final String c() {
        return this.e;
    }

    public final WebView d() {
        return this.b;
    }

    public final o9 a() {
        return this.h;
    }

    public final Map b() {
        return Collections.unmodifiableMap(this.d);
    }
}
