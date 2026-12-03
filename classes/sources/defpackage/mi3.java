package defpackage;

import ads_mobile_sdk.ia1;
import ads_mobile_sdk.qu1;
import ads_mobile_sdk.so;
import ads_mobile_sdk.vt;
import ads_mobile_sdk.vz0;
import ads_mobile_sdk.yh1;
import android.net.Uri;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class mi3 {
    public static final vt a(String str) {
        List listL;
        so soVarV = vt.v();
        soVarV.getClass();
        soVarV.getClass();
        if (str == null || (listL = es2.F0(str, new String[]{"."}, false, 0, 6, (Object) null)) == null) {
            listL = tv.l();
        }
        if (listL.size() == 3) {
            Long lS = zr2.s((String) listL.get(0));
            soVarV.h(lS != null ? lS.longValue() : 0L);
            Long lS2 = zr2.s((String) listL.get(1));
            soVarV.j(lS2 != null ? lS2.longValue() : 0L);
            Long lS3 = zr2.s((String) listL.get(2));
            soVarV.i(lS3 != null ? lS3.longValue() : 0L);
        }
        vz0 vz0VarB = soVarV.b();
        vz0VarB.getClass();
        return (vt) vz0VarB;
    }

    public static Boolean c(JsonElement jsonElement, boolean z) {
        boolean z2;
        if (jsonElement.w() && jsonElement.k().B()) {
            return Boolean.valueOf(jsonElement.d() == z);
        }
        if (jsonElement.w() && jsonElement.k().D()) {
            return Boolean.valueOf(z == ((jsonElement.k().q().longValue() > 0L ? 1 : (jsonElement.k().q().longValue() == 0L ? 0 : -1)) > 0));
        }
        String strR = (jsonElement.w() && jsonElement.k().E()) ? jsonElement.r() : jsonElement.toString();
        strR.getClass();
        String lowerCase = strR.toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        if (tv.o(new String[]{"1", "t", "true"}).contains(lowerCase)) {
            z2 = true;
        } else {
            if (!tv.o(new String[]{"0", "f", "false"}).contains(lowerCase)) {
                return null;
            }
            z2 = false;
        }
        return Boolean.valueOf(z == z2);
    }

    public static String d(double d, ia1 ia1Var) {
        Object objValueOf;
        String str;
        double dF = d * (ia1Var.O() ? ia1Var.F() : 1.0d);
        if (ia1Var.P()) {
            iH = ia1Var.H() >= 0 ? ia1Var.H() : 5;
            objValueOf = Double.valueOf(((long) (dF * r2)) / Math.pow(10.0d, ia1Var.H()));
        } else {
            objValueOf = ia1Var.K() ? Long.valueOf(((long) (dF / ia1Var.w())) * ia1Var.w()) : dF == Math.floor(dF) ? Long.valueOf(dd1.e(dF)) : Double.valueOf(dF);
        }
        if (objValueOf instanceof Double) {
            jr2 jr2Var = jr2.a;
            str = String.format(Locale.US, "%." + iH + "f", Arrays.copyOf(new Object[]{objValueOf}, 1));
        } else if (objValueOf instanceof Float) {
            jr2 jr2Var2 = jr2.a;
            str = String.format(Locale.US, "%." + iH + "f", Arrays.copyOf(new Object[]{objValueOf}, 1));
        } else {
            jr2 jr2Var3 = jr2.a;
            str = String.format(Locale.US, "%d", Arrays.copyOf(new Object[]{objValueOf}, 1));
        }
        if (es2.R(str, ".", false, 2, (Object) null)) {
            return new i12("\\.$").g(new i12("0*$").g(str, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        }
        return str;
    }

    public static final String e(JsonElement jsonElement, ia1 ia1Var) {
        Boolean boolC = c(jsonElement, true);
        if (boolC == null) {
            return null;
        }
        boolean zBooleanValue = boolC.booleanValue();
        if (zBooleanValue && ia1Var.A()) {
            return null;
        }
        if (zBooleanValue || !ia1Var.z()) {
            return zBooleanValue ? "1" : "0";
        }
        return null;
    }

    public static String f(JsonObject jsonObject, ia1 ia1Var) {
        CharSequence charSequenceSubSequence;
        int iE = ia1Var.N() ? ia1Var.E() : -1;
        Set<String> setJ = jsonObject.J();
        setJ.getClass();
        ArrayList arrayList = new ArrayList();
        for (String str : setJ) {
            JsonElement jsonElementE = jsonObject.E(str);
            jsonElementE.getClass();
            String strN = n(jsonElementE, ia1Var);
            String str2 = (ia1Var.y() <= 0 || strN.length() <= ia1Var.y()) ? str + ia1Var.C() + strN : null;
            if (str2 != null) {
                arrayList.add(str2);
            }
        }
        String strB = ia1Var.B();
        strB.getClass();
        String strC0 = bw.c0(arrayList, strB, (CharSequence) null, (CharSequence) null, iE, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, (nm0) null, 38, (Object) null);
        int length = strC0.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (strC0.charAt(length) != ia1Var.v().charAt(0)) {
                    charSequenceSubSequence = strC0.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } else {
            charSequenceSubSequence = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        return charSequenceSubSequence.toString();
    }

    public static final void g(Uri.Builder builder, String str, String str2) {
        if (str2 != null) {
            if ((str2.length() > 0 ? str2 : null) != null) {
                builder.appendQueryParameter(str, str2);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x002a, code lost:
    
        return true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x0019, code lost:
    
        return true;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static boolean h(qu1 qu1Var, double d) {
        boolean zY = qu1Var.y();
        double dZ = qu1Var.z();
        if (qu1Var.F()) {
            return zY ? false : false;
        }
        if (qu1Var.G()) {
            return zY ? false : false;
        }
        if (qu1Var.D()) {
            return (((long) d) & ((long) dZ)) > 0;
        }
        return dZ == d;
    }

    public static boolean i(JsonElement jsonElement, qu1 qu1Var) {
        if (qu1Var.I()) {
            String strB = qu1Var.B();
            strB.getClass();
            String strR = (jsonElement.w() && jsonElement.k().E()) ? jsonElement.r() : (jsonElement.w() && jsonElement.k().B()) ? jsonElement.d() ? "1" : "0" : jsonElement.toString();
            i12 i12Var = new i12(strB);
            strR.getClass();
            return i12Var.e(strR);
        }
        if (qu1Var.E()) {
            Boolean boolC = c(jsonElement, qu1Var.w());
            if (boolC != null) {
                return boolC.booleanValue();
            }
            return false;
        }
        if (qu1Var.H()) {
            if (jsonElement.w() && jsonElement.k().D()) {
                return h(qu1Var, jsonElement.q().doubleValue());
            }
            if (jsonElement.w() && jsonElement.k().D()) {
                return h(qu1Var, jsonElement.d() ? 1.0d : 0.0d);
            }
            String strR2 = (jsonElement.w() && jsonElement.k().E()) ? jsonElement.r() : jsonElement.toString();
            strR2.getClass();
            String lowerCase = strR2.toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            Double dO = yr2.o(lowerCase);
            if (dO != null) {
                return h(qu1Var, dO.doubleValue());
            }
            return false;
        }
        if (!qu1Var.C()) {
            return true;
        }
        qu1 qu1VarV = qu1Var.v();
        qu1VarV.getClass();
        if (!jsonElement.s()) {
            return false;
        }
        JsonElement jsonElementH = jsonElement.h();
        jsonElementH.getClass();
        if ((jsonElementH instanceof Collection) && ((Collection) jsonElementH).isEmpty()) {
            return false;
        }
        Iterator<JsonElement> it = jsonElementH.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            if (qu1VarV.A().isEmpty()) {
                next.getClass();
                if (i(next, qu1VarV)) {
                    return true;
                }
            } else if (next.v()) {
                JsonObject jsonObjectI = next.i();
                jsonObjectI.getClass();
                if (j(jsonObjectI, qu1VarV)) {
                    return true;
                }
            } else {
                continue;
            }
        }
        return false;
    }

    public static boolean j(JsonObject jsonObject, qu1 qu1Var) {
        if (qu1Var.A().isEmpty()) {
            return false;
        }
        yh1.f fVarA = qu1Var.A();
        fVarA.getClass();
        JsonElement jsonElementK = k(jsonObject, fVarA);
        if (jsonElementK == null) {
            return false;
        }
        return i(jsonElementK, qu1Var);
    }

    public static JsonElement k(JsonObject jsonObject, yh1.f fVar) {
        JsonObject jsonObjectI;
        Iterator it = fVar.iterator();
        JsonElement jsonElementE = null;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (jsonElementE != null && !jsonElementE.v()) {
                return null;
            }
            if (jsonElementE == null || (jsonObjectI = jsonElementE.i()) == null || (jsonElementE = jsonObjectI.E(str)) == null) {
                jsonElementE = jsonObject.E(str);
            }
        }
        return jsonElementE;
    }

    public static final String l(JsonElement jsonElement, ia1 ia1Var) {
        if (jsonElement.w() && jsonElement.k().D()) {
            return d(jsonElement.k().q().doubleValue(), ia1Var);
        }
        if (!jsonElement.w() || !jsonElement.k().E()) {
            if (jsonElement.w() && jsonElement.k().B()) {
                return jsonElement.k().d() ? "1" : "0";
            }
            return null;
        }
        String strR = jsonElement.k().r();
        strR.getClass();
        Double dO = yr2.o(strR);
        if (dO != null) {
            return d(dO.doubleValue(), ia1Var);
        }
        return null;
    }

    public static String n(JsonElement jsonElement, ia1 ia1Var) {
        CharSequence charSequenceSubSequence;
        if (jsonElement.v()) {
            JsonObject jsonObjectI = jsonElement.i();
            jsonObjectI.getClass();
            return f(jsonObjectI, ia1Var);
        }
        if (!jsonElement.s()) {
            if (jsonElement.w() && jsonElement.k().E()) {
                String strR = jsonElement.r();
                strR.getClass();
                return strR;
            }
            if (jsonElement.w() && jsonElement.k().B()) {
                return jsonElement.k().d() ? "1" : "0";
            }
            String string = jsonElement.toString();
            string.getClass();
            return string;
        }
        JsonArray jsonArrayH = jsonElement.h();
        jsonArrayH.getClass();
        int iE = ia1Var.N() ? ia1Var.E() : -1;
        ArrayList arrayList = new ArrayList();
        Iterator<JsonElement> it = jsonArrayH.iterator();
        while (it.hasNext()) {
            JsonElement next = it.next();
            next.getClass();
            String strN = n(next, ia1Var);
            if (ia1Var.y() > 0 && strN.length() > ia1Var.y()) {
                strN = null;
            }
            if (strN != null) {
                arrayList.add(strN);
            }
        }
        String strV = ia1Var.v();
        strV.getClass();
        String strC0 = bw.c0(arrayList, strV, (CharSequence) null, (CharSequence) null, iE, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, (nm0) null, 38, (Object) null);
        int length = strC0.length() - 1;
        if (length >= 0) {
            while (true) {
                int i = length - 1;
                if (strC0.charAt(length) != ia1Var.v().charAt(0)) {
                    charSequenceSubSequence = strC0.subSequence(0, length + 1);
                    break;
                }
                if (i < 0) {
                    break;
                }
                length = i;
            }
            charSequenceSubSequence = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        } else {
            charSequenceSubSequence = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        return charSequenceSubSequence.toString();
    }
}
