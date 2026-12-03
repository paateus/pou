package ads_mobile_sdk;

import android.net.Uri;
import defpackage.om3;
import java.net.URL;
import java.util.ArrayList;
import java.util.LinkedHashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e81 {
    public URL a;
    public String b;
    public final LinkedHashMap c;
    public byte[] d;
    public final ss0 e;
    public defpackage.ep3 f;
    public final ArrayList g;

    public e81(f81 f81Var) {
        f81Var.getClass();
        this.b = "GET";
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.c = linkedHashMap;
        this.g = new ArrayList();
        this.a = f81Var.f();
        this.b = f81Var.e();
        linkedHashMap.putAll(f81Var.c());
        this.d = f81Var.a();
        this.e = f81Var.b();
        this.f = f81Var.d();
    }

    public final f81 a() {
        URL url;
        URL url2 = this.a;
        if (url2 == null) {
            t72.a("HttpRequest.Builder: URL must be set before calling build()");
            return null;
        }
        if (this.g.isEmpty()) {
            url = url2;
        } else {
            String string = url2.toString();
            string.getClass();
            Uri.Builder builderBuildUpon = Uri.parse(string).buildUpon();
            ArrayList arrayList = this.g;
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj = arrayList.get(i);
                i++;
                defpackage.lo1 lo1Var = (defpackage.lo1) obj;
                builderBuildUpon.appendQueryParameter((String) lo1Var.a(), (String) lo1Var.b());
            }
            url = new URL(builderBuildUpon.build().toString());
        }
        return new f81(url, this.b, dc1.v(this.c), this.d, this.e, this.f);
    }

    public final e81 b(String str, byte[] bArr) {
        bArr.getClass();
        str.getClass();
        e81 e81VarA = a("POST", bArr);
        str.getClass();
        e81VarA.c.put("Content-Type", str);
        return e81VarA;
    }

    public final e81 c(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.c.put(str, str2);
        return this;
    }

    public final e81 b() {
        return a("GET", (byte[]) null);
    }

    public final e81 b(String str, String str2) {
        str.getClass();
        str2.getClass();
        this.g.add(xx2.a(str, str2));
        return this;
    }

    public final e81 b(String str) {
        str.getClass();
        this.a = new URL(str);
        return this;
    }

    public e81() {
        this.b = "GET";
        this.c = new LinkedHashMap();
        this.g = new ArrayList();
    }

    public final e81 a(String str, String str2) {
        str.getClass();
        str2.getClass();
        String str3 = (String) this.c.get(str);
        LinkedHashMap linkedHashMap = this.c;
        if (str3 != null) {
            str2 = str3 + ", " + str2;
        }
        linkedHashMap.put(str, str2);
        return this;
    }

    public final e81 a(String str, byte[] bArr) {
        str.getClass();
        if (str.length() > 0) {
            if (bArr == null && (vz0.a(str, "POST") || vz0.a(str, "PUT") || vz0.a(str, "PATCH"))) {
                om3.a("Method ", str, " must have a request body.");
                return null;
            }
            this.b = str;
            this.d = bArr;
            return this;
        }
        kn.a("HTTP method must not be empty");
        return null;
    }

    public final void a(String str) {
        str.getClass();
        this.c.remove(str);
    }

    public final void a(URL url) {
        url.getClass();
        this.a = url;
    }
}
