package ads_mobile_sdk;

import com.google.gson.Gson;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w61 {
    public static final Pattern c;
    public static final Pattern d;
    public static final Pattern e;
    public static final Pattern f;
    public final ex0 a;
    public final String b;

    static {
        Pattern patternCompile = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE[^>]*>", 2);
        patternCompile.getClass();
        c = patternCompile;
        Pattern patternCompile2 = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>", 2);
        patternCompile2.getClass();
        d = patternCompile2;
        Pattern patternCompile3 = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>[.\\s]*<\\s*html[^>]*>", 2);
        patternCompile3.getClass();
        e = patternCompile3;
        Pattern patternCompile4 = Pattern.compile("^\\uFEFF?\\s*(\\s*<!--([^-]|(?!-->))*-->)*?\\s*<!DOCTYPE(\\s)+html(|(\\s)+[^>]*)>[.\\s]*<\\s*html[^>]*>[.\\s]*<\\s*head[^>]*>", 2);
        patternCompile4.getClass();
        f = patternCompile4;
    }

    public w61(ex0 ex0Var, String str) {
        ex0Var.getClass();
        str.getClass();
        this.a = ex0Var;
        this.b = str;
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0063 A[PHI: r0
      0x0063: PHI (r0v4 java.lang.Integer) = (r0v3 java.lang.Integer), (r0v10 java.lang.Integer), (r0v17 java.lang.Integer) binds: [B:7:0x0024, B:13:0x0043, B:19:0x0062] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static String a(String str, List list) {
        int iIntValue;
        str.getClass();
        list.getClass();
        Matcher matcher = f.matcher(str);
        matcher.getClass();
        matcher.getClass();
        Integer numValueOf = matcher.find() ? Integer.valueOf(matcher.end()) : null;
        if (numValueOf != null) {
            iIntValue = numValueOf.intValue();
        } else {
            Matcher matcher2 = e.matcher(str);
            matcher2.getClass();
            matcher2.getClass();
            numValueOf = matcher2.find() ? Integer.valueOf(matcher2.end()) : null;
            if (numValueOf == null) {
                Matcher matcher3 = d.matcher(str);
                matcher3.getClass();
                matcher3.getClass();
                Integer numValueOf2 = matcher3.find() ? Integer.valueOf(matcher3.end()) : null;
                if (numValueOf2 != null) {
                    numValueOf = numValueOf2;
                    iIntValue = numValueOf.intValue();
                } else {
                    if (c.matcher(str).find()) {
                        return str;
                    }
                    iIntValue = 0;
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        sb.append(str.substring(0, iIntValue));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            sb.append((String) it.next());
        }
        sb.append(str.substring(iIntValue));
        return sb.toString();
    }

    public final String a() {
        return a("MRAID_ENV", es2.a1("\n      {\"version\": \"" + this.a.f0() + "\", \"sdk\": \"Google Mobile Ads\", \"sdkVersion\": \"" + this.b + "\"}\n    ").toString());
    }

    public final String a(i2 i2Var) {
        l40 l40Var;
        i2Var.getClass();
        ex0 ex0Var = this.a;
        ex0Var.getClass();
        if (!((Boolean) ex0Var.a("gads:omid_javascript_session_service:enabled", Boolean.FALSE, yr.b)).booleanValue() || !i2Var.P) {
            return null;
        }
        dg2 dg2Var = i2Var.T;
        if (!dg2Var.c) {
            return null;
        }
        if (dg2Var.a == cg2.a) {
            l40Var = l40.e;
        } else {
            l40Var = l40.c;
        }
        String json = new Gson().toJson(dc1.l(new defpackage.lo1[]{xx2.a("creativeType", l40Var.a), xx2.a("contentUrl", i2Var.x)}));
        json.getClass();
        return a("GOOG_OMID_JAVASCRIPT_SESSION_SERVICE_ENV", json);
    }

    public static String a(String str, String str2) {
        return es2.a1("\n      <script>Object.defineProperty(window,'" + str + "',{get:function(){return " + str2 + "}});</script>\n    ").toString();
    }
}
