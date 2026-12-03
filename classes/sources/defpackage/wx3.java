package defpackage;

import ads_mobile_sdk.hs3;
import ads_mobile_sdk.j21;
import ads_mobile_sdk.k21;
import ads_mobile_sdk.l21;
import ads_mobile_sdk.o21;
import ads_mobile_sdk.q01;
import ads_mobile_sdk.r01;
import ads_mobile_sdk.rr3;
import android.content.Context;
import android.net.Uri;
import android.os.SystemClock;
import android.provider.Settings;
import com.google.android.gms.ads.RequestConfiguration;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wx3 {
    public static long a(d94 d94Var, long j) {
        d94Var.getClass();
        d94Var.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        a aVar = s80.b;
        return u80.t(jElapsedRealtime - (jCurrentTimeMillis - j), w80.d);
    }

    public static Uri b(Uri uri, String str) {
        uri.getClass();
        str.getClass();
        String string = uri.toString();
        string.getClass();
        int iD0 = es2.d0(string, "&adurl", 0, false, 6, (Object) null);
        if (iD0 == -1) {
            iD0 = es2.d0(string, "?adurl=", 0, false, 6, (Object) null);
        }
        if (iD0 == -1) {
            Uri uriBuild = uri.buildUpon().appendQueryParameter("ms", str).build();
            uriBuild.getClass();
            return uriBuild;
        }
        StringBuilder sb = new StringBuilder(str.length() + string.length() + 2 + 2);
        int i = iD0 + 1;
        sb.append(string.substring(0, i));
        sb.append("ms=");
        sb.append(str);
        sb.append("&");
        sb.append(string.substring(i));
        return Uri.parse(sb.toString());
    }

    public static String d(Context context) throws NoSuchAlgorithmException {
        String string;
        context.getClass();
        AtomicReference atomicReference = o21.g;
        String str = (String) atomicReference.get();
        if (str != null) {
            return str;
        }
        String strM = "B3EEABB8EE11C2BE770B684D95219ECB";
        if (!mu3.a() && (string = Settings.Secure.getString(context.getContentResolver(), "android_id")) != null && string.length() != 0) {
            strM = m(string);
        }
        atomicReference.set(strM);
        return (String) atomicReference.get();
    }

    public static String e(String str) {
        vc1 vc1VarC;
        uc1 uc1Var;
        str.getClass();
        wc1 wc1VarC = i12.c(o21.h, str, 0, 2, (Object) null);
        if (wc1VarC == null || (vc1VarC = wc1VarC.c()) == null || (uc1Var = vc1VarC.get(1)) == null) {
            return null;
        }
        return uc1Var.a();
    }

    public static String f(String str, String str2) {
        if (str == null) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        if (str2 == null) {
            str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String upperCase = str2.toUpperCase(locale);
        upperCase.getClass();
        if (vz0.a(str, "zh")) {
            if (vz0.a(upperCase, "CN") || vz0.a(upperCase, "TW")) {
                return str + "-" + upperCase;
            }
            String string = Locale.getDefault().toString();
            string.getClass();
            if (es2.P(string, "CN", true) || es2.P(string, "Hans", true)) {
                return "zh-CN";
            }
            if (es2.P(string, "TW", true) || es2.P(string, "Hant", true)) {
                return "zh-TW";
            }
        }
        return (as2.z(str, "zh-hans", true) || as2.z(str, "zh-cn", true)) ? "zh-CN" : (as2.z(str, "zh-hant", true) || as2.z(str, "zh_hant", true)) ? "zh-TW" : vz0.a(str, "he") ? "iw" : as2.z(str, "pt-pt", true) ? "pt" : as2.z(str, "en-gb", true) ? "en" : l(str, upperCase);
    }

    public static Map g(Uri uri) {
        uri.getClass();
        if (uri.isOpaque()) {
            return dc1.i();
        }
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        queryParameterNames.getClass();
        p82 p82VarK = x82.k(bw.M(queryParameterNames), l21.a);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj : p82VarK) {
            linkedHashMap.put(obj, uri.getQueryParameter((String) obj));
        }
        return linkedHashMap;
    }

    public static boolean h(Context context, String str) {
        context.getClass();
        str.getClass();
        return context.checkSelfPermission(str) == 0;
    }

    public static String i(String str) {
        vc1 vc1VarC;
        uc1 uc1Var;
        str.getClass();
        wc1 wc1VarC = i12.c(o21.h, str, 0, 2, (Object) null);
        if (wc1VarC == null || (vc1VarC = wc1VarC.c()) == null || (uc1Var = vc1VarC.get(2)) == null) {
            return null;
        }
        return uc1Var.a();
    }

    public static String j(String str, String str2) {
        List listB;
        str.getClass();
        str2.getClass();
        wc1 wc1VarC = i12.c(new i12(str), str2, 0, 2, (Object) null);
        if (wc1VarC != null && (listB = wc1VarC.b()) != null && listB.size() >= 2) {
            int size = listB.size();
            for (int i = 1; i < size; i++) {
                if (!es2.f0((CharSequence) listB.get(i))) {
                    return (String) listB.get(i);
                }
            }
        }
        return null;
    }

    public static String k(String str) {
        vc1 vc1VarC;
        uc1 uc1Var;
        str.getClass();
        wc1 wc1VarC = i12.c(o21.i, str, 0, 2, (Object) null);
        if (wc1VarC == null || (vc1VarC = wc1VarC.c()) == null || (uc1Var = vc1VarC.get(1)) == null) {
            return null;
        }
        return uc1Var.a();
    }

    public static String l(String str, String str2) {
        boolean z = (vz0.a(str, "zh") && vz0.a(str2, "HK")) || (vz0.a(str, "en") && (vz0.a(str2, "AU") || vz0.a(str2, "IN"))) || ((vz0.a(str, "es") && vz0.a(str2, "MX")) || (vz0.a(str, "fr") && vz0.a(str2, "CA")));
        if (str2.length() <= 0 || !z) {
            return str;
        }
        Locale locale = Locale.US;
        locale.getClass();
        String lowerCase = str2.toLowerCase(locale);
        lowerCase.getClass();
        return str + "-" + lowerCase;
    }

    public static String m(String str) throws NoSuchAlgorithmException {
        str.getClass();
        for (int i = 0; i < 2; i++) {
            try {
                MessageDigest messageDigest = MessageDigest.getInstance("MD5");
                byte[] bytes = str.getBytes(zs.b);
                bytes.getClass();
                messageDigest.update(bytes);
                jr2 jr2Var = jr2.a;
                return String.format(Locale.US, "%032X", Arrays.copyOf(new Object[]{new BigInteger(1, messageDigest.digest())}, 1));
            } catch (NoSuchAlgorithmException unused) {
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(long j, nm0 nm0Var, r10 r10Var) {
        j21 j21Var;
        if (r10Var instanceof j21) {
            j21Var = (j21) r10Var;
            int i = j21Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                j21Var.c = i - Integer.MIN_VALUE;
            } else {
                j21Var = new j21(this, r10Var);
            }
        }
        Object objD = j21Var.a;
        Object objF = xz0.f();
        int i2 = j21Var.c;
        int i3 = 1;
        try {
            if (i2 == 0) {
                n32.b(objD);
                k21 k21Var = new k21(nm0Var, null);
                j21Var.c = 1;
                objD = fw2.d(j, k21Var, j21Var);
                if (objD == objF) {
                    return objF;
                }
            } else {
                if (i2 != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objD);
            }
            return new q01(objD);
        } catch (dw2 e) {
            r01 r01Var = new r01((dw2) e, i3);
            rr3 rr3VarA = hs3.a();
            rr3VarA.e().m = false;
            rr3VarA.a(e);
            return r01Var;
        }
    }
}
