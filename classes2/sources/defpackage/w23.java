package defpackage;

import java.net.URL;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: /content/classes2.dex */
public final class w23 {
    public final String a;
    public final URL b;
    public final String c;

    public w23(String str, URL url, String str2) {
        this.a = str;
        this.b = url;
        this.c = str2;
    }

    public static w23 a(String str, URL url, String str2) {
        zo3.f(str, "VendorKey is null or empty");
        zo3.d(url, "ResourceURL is null");
        zo3.f(str2, "VerificationParameters is null or empty");
        return new w23(str, url, str2);
    }

    public static w23 b(URL url) {
        zo3.d(url, "ResourceURL is null");
        return new w23(null, url, null);
    }

    public URL c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public JSONObject f() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        vh3.i(jSONObject, "vendorKey", this.a);
        vh3.i(jSONObject, "resourceUrl", this.b.toString());
        vh3.i(jSONObject, "verificationParameters", this.c);
        return jSONObject;
    }
}
