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
public final class o3 {
    public final to1 a;
    public final WebView b;
    public final List c;
    public final Map d;
    public final String e;
    public final String f;
    public final String g;
    public final q3 h;

    public o3(to1 to1Var, WebView webView, String str, List list, String str2, String str3, q3 q3Var) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new HashMap();
        this.a = to1Var;
        this.b = webView;
        this.e = str;
        this.h = q3Var;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it = list.iterator();
            while (it.hasNext()) {
                w23 w23Var = (w23) it.next();
                this.d.put(UUID.randomUUID().toString(), w23Var);
            }
        }
        this.g = str2;
        this.f = str3;
    }

    public static o3 a(to1 to1Var, WebView webView, String str, String str2) {
        zo3.d(to1Var, "Partner is null");
        zo3.d(webView, "WebView is null");
        if (str2 != null) {
            zo3.e(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new o3(to1Var, webView, null, null, str, str2, q3.HTML);
    }

    public static o3 b(to1 to1Var, String str, List list, String str2, String str3) {
        zo3.d(to1Var, "Partner is null");
        zo3.d(str, "OM SDK JS script content is null");
        zo3.d(list, "VerificationScriptResources is null");
        if (str3 != null) {
            zo3.e(str3, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new o3(to1Var, null, str, list, str2, str3, q3.NATIVE);
    }

    public q3 c() {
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

    public to1 h() {
        return this.a;
    }

    public List i() {
        return Collections.unmodifiableList(this.c);
    }

    public WebView j() {
        return this.b;
    }
}
