package defpackage;

import android.webkit.WebView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;

/* loaded from: /content/classes2.dex */
public final class n3 {
    public final so1 a;
    public final WebView b;
    public final List c;
    public final Map d;
    public final String e;
    public final String f;
    public final String g;
    public final p3 h;

    public n3(so1 so1Var, WebView webView, String str, List list, String str2, String str3, p3 p3Var) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new HashMap();
        this.a = so1Var;
        this.b = webView;
        this.e = str;
        this.h = p3Var;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ae3.a(it.next());
                this.d.put(UUID.randomUUID().toString(), null);
            }
        }
        this.g = str2;
        this.f = str3;
    }

    public static n3 a(so1 so1Var, WebView webView, String str, String str2) {
        cp3.d(so1Var, "Partner is null");
        cp3.d(webView, "WebView is null");
        if (str2 != null) {
            cp3.e(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new n3(so1Var, webView, null, null, str, str2, p3.HTML);
    }

    public static n3 b(so1 so1Var, WebView webView, String str, String str2) {
        cp3.d(so1Var, "Partner is null");
        cp3.d(webView, "WebView is null");
        if (str2 != null) {
            cp3.e(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new n3(so1Var, webView, null, null, str, str2, p3.JAVASCRIPT);
    }

    public p3 c() {
        return this.h;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.f;
    }

    public Map f() {
        return Collections.unmodifiableMap(this.d);
    }

    public String g() {
        return this.e;
    }

    public so1 h() {
        return this.a;
    }

    public List i() {
        return Collections.unmodifiableList(this.c);
    }

    public WebView j() {
        return this.b;
    }
}
