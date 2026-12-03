package defpackage;

import ads_mobile_sdk.h81;
import ads_mobile_sdk.p53;
import android.webkit.WebResourceResponse;
import java.io.ByteArrayInputStream;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class xr3 {
    /* JADX WARN: Removed duplicated region for block: B:40:0x00ba A[PHI: r0
      0x00ba: PHI (r0v4 java.lang.String) = 
      (r0v3 java.lang.String)
      (r0v10 java.lang.String)
      (r0v10 java.lang.String)
      (r0v10 java.lang.String)
      (r0v10 java.lang.String)
      (r0v10 java.lang.String)
     binds: [B:14:0x003d, B:31:0x0095, B:33:0x009d, B:35:0x00a7, B:37:0x00b2, B:39:0x00b8] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final WebResourceResponse a(h81 h81Var) {
        Object next;
        String str;
        String str2;
        Object next2;
        String strM0;
        String string;
        h81Var.getClass();
        Iterator it = h81Var.c.entrySet().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (as2.z((String) ((Map.Entry) next).getKey(), "Content-Type", true)) {
                break;
            }
        }
        Map.Entry entry = (Map.Entry) next;
        String str3 = entry != null ? (String) entry.getValue() : null;
        String str4 = "text/html";
        if (str3 != null) {
            List listF0 = es2.F0(str3, new String[]{";"}, false, 0, 6, (Object) null);
            String str5 = (String) bw.W(listF0);
            String string2 = str5 != null ? es2.a1(str5).toString() : null;
            if (string2 != null && es2.R(string2, "/", false, 2, (Object) null)) {
                str4 = string2;
            }
            Iterator it2 = bw.R(listF0, 1).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    next2 = null;
                    break;
                }
                next2 = it2.next();
                if (as2.J(es2.a1((String) next2).toString(), "charset=", true)) {
                    break;
                }
            }
            String str6 = (String) next2;
            if (str6 == null || (strM0 = es2.M0(str6, "=", str6)) == null || (string = es2.a1(strM0).toString()) == null) {
                str = str4;
                str2 = "UTF-8";
            } else {
                String upperCase = string.toUpperCase(Locale.ROOT);
                upperCase.getClass();
                if (upperCase != null && upperCase.length() != 0) {
                    str = str4;
                    str2 = upperCase;
                }
            }
        }
        String str7 = h81Var.b;
        String str8 = (str7 == null || es2.f0(str7)) ? "OK" : h81Var.b;
        int i = h81Var.a;
        Map map = h81Var.c;
        p53 p53Var = h81Var.d;
        return new WebResourceResponse(str, str2, i, str8, map, p53Var != null ? new ByteArrayInputStream(p53Var.a) : null);
    }
}
