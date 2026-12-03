package ads_mobile_sdk;

import android.util.Base64;
import android.util.Log;
import com.fyber.inneractive.sdk.external.InneractiveMediationNameConsts;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.io.BaseEncoding;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.ba4;
import defpackage.bd3;
import defpackage.d64;
import defpackage.h04;
import defpackage.ko3;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ma1 {
    public static final ma1 a = new ma1();

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v16, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r0v27 */
    /* JADX WARN: Type inference failed for: r0v5 */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v13, types: [ads_mobile_sdk.sm] */
    public static defpackage.lo1 a(JsonObject jsonObject, long j) {
        defpackage.lo1 lo1Var;
        Iterator it;
        defpackage.lo1 lo1Var2;
        JsonElement jsonElementE;
        jsonObject.getClass();
        ds1 ds1Var = ds1.a;
        defpackage.lo1 lo1Var3 = null;
        try {
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str : f01.a().l("AppSettings raw response: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            if (ds1.a(jsonObject)) {
                String strA = ds1.a(jsonObject, "appSettingsJson");
                JsonObject jsonObject2 = (JsonObject) new Gson().fromJson(strA, JsonObject.class);
                if (ds1.a(jsonObject2, "status", 0) == 1) {
                    long jG = ds1.g(jsonObject2, "cache_ttl_sec");
                    JsonObject jsonObjectH = jsonObject2.H("common_settings");
                    JsonArray jsonArrayF = jsonObjectH != null ? jsonObjectH.F("loeid") : null;
                    ArrayList arrayList = new ArrayList();
                    if (jsonArrayF != null) {
                        Iterator<JsonElement> it2 = jsonArrayF.iterator();
                        int i = 0;
                        while (it2.hasNext()) {
                            JsonElement next = it2.next();
                            int i2 = i + 1;
                            if (i < 0) {
                                tv.v();
                            }
                            JsonElement jsonElement = next;
                            jsonElement.getClass();
                            arrayList.add(Long.valueOf(jsonElement.o()));
                            j03 j03Var = j03.a;
                            i = i2;
                        }
                    }
                    ds1 ds1Var2 = ds1.a;
                    JsonObject jsonObjectH2 = jsonObject2.H("ad_unit_patterns");
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    if (jsonObjectH2 != null) {
                        for (Map.Entry entry : jsonObjectH2.entrySet()) {
                            entry.getClass();
                            String str2 = (String) entry.getKey();
                            JsonElement jsonElement2 = (JsonElement) entry.getValue();
                            str2.getClass();
                            jsonElement2.getClass();
                            JsonArray jsonArrayH = jsonElement2.h();
                            jsonArrayH.getClass();
                            mc mcVarA = a(jsonArrayH);
                            defpackage.lo1 lo1Var4 = mcVarA != null ? new defpackage.lo1(str2, mcVarA) : null;
                            if (lo1Var4 != null) {
                                linkedHashMap.put(lo1Var4.c(), lo1Var4.d());
                                j03 j03Var2 = j03.a;
                            }
                        }
                    }
                    ds1 ds1Var3 = ds1.a;
                    JsonArray jsonArrayF2 = jsonObject2.F("ad_unit_id_settings");
                    LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                    if (jsonArrayF2 != null) {
                        Iterator<JsonElement> it3 = jsonArrayF2.h().iterator();
                        while (it3.hasNext()) {
                            JsonElement next2 = it3.next();
                            next2.getClass();
                            JsonObject jsonObjectI = next2.i();
                            jsonObjectI.getClass();
                            defpackage.lo1 lo1VarB = b(jsonObjectI);
                            if (lo1VarB != null) {
                                linkedHashMap2.put(lo1VarB.c(), lo1VarB.d());
                                j03 j03Var3 = j03.a;
                            }
                        }
                    }
                    ds1 ds1Var4 = ds1.a;
                    JsonArray jsonArrayF3 = jsonObject2.F("ad_unit_id_settings");
                    LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                    if (jsonArrayF3 != null) {
                        Iterator<JsonElement> it4 = jsonArrayF3.h().iterator();
                        while (it4.hasNext()) {
                            JsonElement next3 = it4.next();
                            next3.getClass();
                            JsonObject jsonObjectI2 = next3.i();
                            jsonObjectI2.getClass();
                            defpackage.lo1 lo1VarA = a(jsonObjectI2);
                            if (lo1VarA != null) {
                                linkedHashMap3.put(lo1VarA.c(), lo1VarA.d());
                                j03 j03Var4 = j03.a;
                            }
                        }
                    }
                    ds1 ds1Var5 = ds1.a;
                    JsonArray jsonArrayF4 = jsonObject2.F("signal_adapters");
                    LinkedHashMap linkedHashMap4 = new LinkedHashMap();
                    if (jsonArrayF4 != null) {
                        Iterator<JsonElement> it5 = jsonArrayF4.h().iterator();
                        while (it5.hasNext()) {
                            JsonElement next4 = it5.next();
                            next4.getClass();
                            JsonObject jsonObjectI3 = next4.i();
                            jsonObjectI3.getClass();
                            defpackage.lo1 lo1VarI = i(jsonObjectI3);
                            if (lo1VarI != null) {
                                linkedHashMap4.put(lo1VarI.c(), lo1VarI.d());
                                j03 j03Var5 = j03.a;
                            }
                        }
                    }
                    ds1 ds1Var6 = ds1.a;
                    JsonArray jsonArrayF5 = jsonObject2.F("adapter_settings");
                    LinkedHashMap linkedHashMap5 = new LinkedHashMap();
                    if (jsonArrayF5 != null) {
                        Iterator<JsonElement> it6 = jsonArrayF5.h().iterator();
                        while (it6.hasNext()) {
                            JsonElement next5 = it6.next();
                            next5.getClass();
                            JsonObject jsonObjectI4 = next5.i();
                            jsonObjectI4.getClass();
                            defpackage.lo1 lo1VarA2 = a(jsonObjectI4, InneractiveMediationNameConsts.ADMOB);
                            if (lo1VarA2 != null) {
                                linkedHashMap5.put(lo1VarA2.c(), lo1VarA2.d());
                                j03 j03Var6 = j03.a;
                            }
                        }
                    }
                    ds1 ds1Var7 = ds1.a;
                    JsonArray jsonArrayF6 = jsonObject2.F("adapter_settings");
                    LinkedHashMap linkedHashMap6 = new LinkedHashMap();
                    if (jsonArrayF6 != null) {
                        Iterator<JsonElement> it7 = jsonArrayF6.h().iterator();
                        while (it7.hasNext()) {
                            JsonElement next6 = it7.next();
                            next6.getClass();
                            JsonObject jsonObjectI5 = next6.i();
                            jsonObjectI5.getClass();
                            defpackage.lo1 lo1VarA3 = a(jsonObjectI5, "ad_manager");
                            if (lo1VarA3 != null) {
                                linkedHashMap6.put(lo1VarA3.c(), lo1VarA3.d());
                                j03 j03Var7 = j03.a;
                            }
                        }
                    }
                    JsonElement jsonElementE2 = jsonObject2.E("initializer_settings");
                    JsonObject jsonObjectI6 = jsonElementE2 != null ? jsonElementE2.i() : null;
                    JsonObject jsonObjectI7 = (jsonObjectI6 == null || (jsonElementE = jsonObjectI6.E("config")) == null) ? null : jsonElementE.i();
                    if (jsonObjectI7 == null) {
                        jsonObjectI7 = new JsonObject();
                    }
                    ds1 ds1Var8 = ds1.a;
                    LinkedHashMap linkedHashMap7 = new LinkedHashMap();
                    Iterator it8 = jsonObjectI7.entrySet().iterator();
                    while (it8.hasNext()) {
                        Map.Entry entry2 = (Map.Entry) it8.next();
                        entry2.getClass();
                        lo1Var = lo1Var3;
                        try {
                            String str3 = (String) entry2.getKey();
                            JsonElement jsonElement3 = (JsonElement) entry2.getValue();
                            str3.getClass();
                            jsonElement3.getClass();
                            JsonObject jsonObjectI8 = jsonElement3.i();
                            jsonObjectI8.getClass();
                            be beVarF = f(jsonObjectI8);
                            if (beVarF != null) {
                                it = it8;
                                lo1Var2 = new defpackage.lo1(str3, beVarF);
                            } else {
                                it = it8;
                                lo1Var2 = lo1Var;
                            }
                            if (lo1Var2 != null) {
                                linkedHashMap7.put(lo1Var2.c(), lo1Var2.d());
                                j03 j03Var8 = j03.a;
                            }
                            it8 = it;
                            lo1Var3 = lo1Var;
                        } catch (Exception e) {
                            e = e;
                            xs3.a(e);
                            return lo1Var;
                        }
                    }
                    lo1Var = lo1Var3;
                    la laVarH = jm.H();
                    laVarH.getClass();
                    ?? A = d64.a(laVarH);
                    A.j();
                    A.a(j);
                    A.b(jG);
                    A.a(strA);
                    A.a(A.h(), arrayList);
                    ?? string = jsonObjectH != null ? jsonObjectH.toString() : lo1Var;
                    if (string == 0) {
                        string = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                    }
                    A.b(string);
                    A.d(A.e(), linkedHashMap);
                    A.g(A.i(), linkedHashMap4);
                    A.f(A.g(), linkedHashMap5);
                    A.a(A.b(), linkedHashMap6);
                    A.e(A.f(), linkedHashMap7);
                    A.c(A.d(), linkedHashMap2);
                    A.b(A.c(), linkedHashMap3);
                    return new defpackage.lo1(A.a(), jsonObject2);
                }
                JsonElement jsonElementE3 = jsonObject2.E("errorReason");
                String strR = jsonElementE3 != null ? jsonElementE3.r() : null;
                if (strR == null) {
                    strR = "status is not 1, was " + ds1.a(jsonObject2, "status", 0);
                }
                xs3.a(strR, null, 6);
            }
            return null;
        } catch (Exception e2) {
            e = e2;
            lo1Var = null;
        }
    }

    public static defpackage.lo1 b(JsonObject jsonObject) {
        ds1 ds1Var = ds1.a;
        try {
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str : f01.a().l("AppSettings MediationConfig for request signals: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            String strA = ds1.a(jsonObject, "format", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            Locale locale = Locale.ROOT;
            String lowerCase = strA.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = ds1.a(jsonObject, "ad_unit_id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).toLowerCase(locale);
            lowerCase2.getClass();
            JsonElement jsonElementE = jsonObject.E("request_signals");
            if (lowerCase.length() != 0 && lowerCase2.length() != 0 && jsonElementE != null) {
                return new defpackage.lo1(lowerCase2 + "," + lowerCase, jsonElementE.toString());
            }
            return null;
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }

    public static hc c(JsonObject jsonObject) {
        d6 d6VarY = hc.y();
        d6VarY.getClass();
        jc jcVarA = defpackage.gs3.a(d6VarY);
        if (f01.a(2, "GoogleMobileAds")) {
            for (String str : f01.a().l("AdUnitPatterns: " + jsonObject)) {
                Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
            }
        }
        lo0 lo0VarC = jcVarA.c();
        ds1 ds1Var = ds1.a;
        JsonArray jsonArrayF = jsonObject.F("including");
        ArrayList arrayList = new ArrayList();
        int i = 0;
        if (jsonArrayF != null) {
            Iterator<JsonElement> it = jsonArrayF.iterator();
            int i2 = 0;
            while (it.hasNext()) {
                JsonElement next = it.next();
                int i3 = i2 + 1;
                if (i2 < 0) {
                    tv.v();
                }
                JsonElement jsonElement = next;
                jsonElement.getClass();
                String strR = jsonElement.r();
                if (strR != null) {
                    arrayList.add(strR);
                }
                i2 = i3;
            }
        }
        jcVarA.b(lo0VarC, arrayList);
        lo0 lo0VarB = jcVarA.b();
        ds1 ds1Var2 = ds1.a;
        JsonArray jsonArrayF2 = jsonObject.F("excluding");
        ArrayList arrayList2 = new ArrayList();
        if (jsonArrayF2 != null) {
            Iterator<JsonElement> it2 = jsonArrayF2.iterator();
            while (it2.hasNext()) {
                JsonElement next2 = it2.next();
                int i4 = i + 1;
                if (i < 0) {
                    tv.v();
                }
                JsonElement jsonElement2 = next2;
                jsonElement2.getClass();
                String strR2 = jsonElement2.r();
                if (strR2 != null) {
                    arrayList2.add(strR2);
                }
                i = i4;
            }
        }
        jcVarA.a(lo0VarB, arrayList2);
        String lowerCase = ds1.a(jsonObject, "effective_ad_unit_id", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).toLowerCase(Locale.ROOT);
        lowerCase.getClass();
        jcVarA.a(lowerCase);
        return jcVarA.a();
    }

    public static qb0 d(JsonObject jsonObject) {
        jsonObject.getClass();
        ds1 ds1Var = ds1.a;
        try {
            yh yhVarZ = qb0.z();
            yhVarZ.getClass();
            yhVarZ.getClass();
            hj2 hj2VarA = hj2.a(Base64.decode(ds1.a(jsonObject, "client_pat"), 0));
            hj2VarA.getClass();
            hj2VarA.getClass();
            yhVarZ.h(hj2VarA);
            jsonObject.getClass();
            String strR = jsonObject.E("client_pre").r();
            strR.getClass();
            yp2 yp2VarA = yp2.a(Base64.decode(strR, 0));
            yp2VarA.getClass();
            yp2VarA.getClass();
            yhVarZ.i(yp2VarA);
            Map mapL = yhVarZ.l();
            mapL.getClass();
            new no0(mapL);
            Gson gson = new Gson();
            String strR2 = jsonObject.E("arr_params").r();
            strR2.getClass();
            Map mapC = ((JsonObject) gson.fromJson(strR2, JsonObject.class)).C();
            mapC.getClass();
            LinkedHashMap linkedHashMap = new LinkedHashMap(cc1.e(mapC.size()));
            for (Object obj : mapC.entrySet()) {
                linkedHashMap.put(((Map.Entry) obj).getKey(), ((JsonElement) ((Map.Entry) obj).getValue()).k().r());
            }
            yhVarZ.j(linkedHashMap);
            jsonObject.K("client_pat");
            jsonObject.K("client_pre");
            jsonObject.K("arr_params");
            vz0 vz0VarB = yhVarZ.b();
            vz0VarB.getClass();
            return (qb0) vz0VarB;
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static xp0 e(JsonObject jsonObject) {
        jsonObject.getClass();
        try {
            String strA = ds1.a(jsonObject, "eoid", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            long jG = ds1.g(jsonObject, "eoid_timestamp_ms");
            if (strA.length() != 0 && jG > 0) {
                kq kqVarY = xp0.y();
                kqVarY.getClass();
                kqVarY.getClass();
                kqVarY.i(strA);
                kqVarY.h(jG);
                vz0 vz0VarB = kqVarY.b();
                vz0VarB.getClass();
                return (xp0) vz0VarB;
            }
            return null;
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static be f(JsonObject jsonObject) {
        ds1 ds1Var = ds1.a;
        try {
            n nVarX = be.x();
            nVarX.getClass();
            nVarX.getClass();
            List listI = nVarX.i();
            listI.getClass();
            new lo0(listI);
            JsonElement jsonElementE = jsonObject.E("data");
            JsonArray jsonArrayH = jsonElementE != null ? jsonElementE.h() : null;
            ArrayList arrayList = new ArrayList();
            if (jsonArrayH != null) {
                Iterator<JsonElement> it = jsonArrayH.iterator();
                int i = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement = next;
                    jsonElement.getClass();
                    JsonObject jsonObjectI = jsonElement.i();
                    jsonObjectI.getClass();
                    ee eeVarG = g(jsonObjectI);
                    if (eeVarG != null) {
                        arrayList.add(eeVarG);
                    }
                    i = i2;
                }
            }
            nVarX.h(arrayList);
            vz0 vz0VarB = nVarX.b();
            vz0VarB.getClass();
            return (be) vz0VarB;
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static ee g(JsonObject jsonObject) {
        JsonObject jsonObjectI;
        y4 y4VarX = ee.x();
        y4VarX.getClass();
        y4VarX.getClass();
        JsonElement jsonElementE = jsonObject.E("format");
        String strR = jsonElementE != null ? jsonElementE.r() : null;
        if (strR == null) {
            strR = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        y4VarX.h(strR);
        JsonElement jsonElementE2 = jsonObject.E("data");
        if (jsonElementE2 != null && (jsonObjectI = jsonElementE2.i()) != null) {
            ds1 ds1Var = ds1.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (Map.Entry entry : jsonObjectI.entrySet()) {
                entry.getClass();
                String str = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                str.getClass();
                jsonElement.getClass();
                defpackage.lo1 lo1Var = new defpackage.lo1(str, jsonElement.r());
                linkedHashMap.put(lo1Var.c(), lo1Var.d());
            }
            for (Map.Entry entry2 : linkedHashMap.entrySet()) {
                String str2 = (String) entry2.getKey();
                String str3 = (String) entry2.getValue();
                Map mapJ = y4VarX.j();
                mapJ.getClass();
                new no0(mapJ);
                str3.getClass();
                str2.getClass();
                str3.getClass();
                y4VarX.i(str2, str3);
            }
        }
        vz0 vz0VarB = y4VarX.b();
        vz0VarB.getClass();
        return (ee) vz0VarB;
    }

    public static ev1 h(JsonObject jsonObject) {
        ds1 ds1Var = ds1.a;
        try {
            d5 d5VarY = ev1.y();
            d5VarY.getClass();
            gv1 gv1VarA = ko3.a(d5VarY);
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str : f01.a().l("AppSettings MediationAdNetworkInfo: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            JsonObject jsonObjectH = jsonObject.H("data");
            no0 no0VarC = gv1VarA.c();
            ds1 ds1Var2 = ds1.a;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jsonObjectH != null) {
                for (Map.Entry entry : jsonObjectH.entrySet()) {
                    entry.getClass();
                    String str2 = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    str2.getClass();
                    jsonElement.getClass();
                    defpackage.lo1 lo1Var = new defpackage.lo1(str2, jsonElement.r());
                    linkedHashMap.put(lo1Var.c(), lo1Var.d());
                }
            }
            gv1VarA.a(no0VarC, linkedHashMap);
            lo0 lo0VarB = gv1VarA.b();
            ds1 ds1Var3 = ds1.a;
            JsonArray jsonArrayF = jsonObject.F("rtb_adapters");
            ArrayList arrayList = new ArrayList();
            int i = 0;
            if (jsonArrayF != null) {
                Iterator<JsonElement> it = jsonArrayF.iterator();
                int i2 = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i3 = i2 + 1;
                    if (i2 < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement2 = next;
                    jsonElement2.getClass();
                    List list = i2.J0;
                    String strR = jsonElement2.r();
                    strR.getClass();
                    String strD = defpackage.hi3.d(jsonObjectH == null ? new JsonObject() : jsonObjectH, strR);
                    if (strD != null) {
                        arrayList.add(strD);
                    }
                    i2 = i3;
                }
            }
            gv1VarA.a(lo0VarB, arrayList);
            lo0 lo0VarD = gv1VarA.d();
            ds1 ds1Var4 = ds1.a;
            JsonArray jsonArrayF2 = jsonObject.F("adapters");
            ArrayList arrayList2 = new ArrayList();
            if (jsonArrayF2 != null) {
                Iterator<JsonElement> it2 = jsonArrayF2.iterator();
                while (it2.hasNext()) {
                    JsonElement next2 = it2.next();
                    int i4 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement3 = next2;
                    jsonElement3.getClass();
                    List list2 = i2.J0;
                    String strR2 = jsonElement3.r();
                    strR2.getClass();
                    String strD2 = defpackage.hi3.d(jsonObjectH == null ? new JsonObject() : jsonObjectH, strR2);
                    if (strD2 != null) {
                        arrayList2.add(strD2);
                    }
                    i = i4;
                }
            }
            gv1VarA.b(lo0VarD, arrayList2);
            return gv1VarA.a();
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }

    public static defpackage.lo1 i(JsonObject jsonObject) {
        ds1 ds1Var = ds1.a;
        try {
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str : f01.a().l("Signal adapters: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            String strA = ds1.a(jsonObject, "adapter_class_name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            if (strA.length() == 0) {
                return null;
            }
            tk tkVarY = ts.y();
            tkVarY.getClass();
            vs vsVarA = ba4.a(tkVarY);
            vsVarA.a(strA);
            vsVarA.b(ds1.a(jsonObject, "collect_signals", false));
            vsVarA.a(true);
            no0 no0VarB = vsVarA.b();
            JsonElement jsonElementE = jsonObject.E("data");
            JsonObject jsonObjectI = jsonElementE != null ? jsonElementE.i() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jsonObjectI != null) {
                for (Map.Entry entry : jsonObjectI.entrySet()) {
                    entry.getClass();
                    String str2 = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    str2.getClass();
                    jsonElement.getClass();
                    defpackage.lo1 lo1Var = new defpackage.lo1(str2, jsonElement.r());
                    linkedHashMap.put(lo1Var.c(), lo1Var.d());
                }
            }
            vsVarA.a(no0VarB, linkedHashMap);
            return new defpackage.lo1(strA, vsVarA.a());
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }

    public static ts a(JsonObject jsonObject, String str, String str2) {
        try {
            if (!as2.z(ds1.a(jsonObject, "platform", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED), str2, true)) {
                return null;
            }
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str3 : f01.a().l("Adapter settings from permission set: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str3);
                }
            }
            tk tkVarY = ts.y();
            tkVarY.getClass();
            vs vsVarA = ba4.a(tkVarY);
            vsVarA.a(str);
            String lowerCase = ds1.a(jsonObject, "platform", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED).toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            vsVarA.b(lowerCase);
            vsVarA.b(ds1.a(jsonObject, "collect_secure_signals", false));
            vsVarA.a(ds1.a(jsonObject, "collect_secure_signals_on_full_app", false));
            no0 no0VarB = vsVarA.b();
            JsonElement jsonElementE = jsonObject.E("data");
            JsonObject jsonObjectI = jsonElementE != null ? jsonElementE.i() : null;
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            if (jsonObjectI != null) {
                for (Map.Entry entry : jsonObjectI.entrySet()) {
                    entry.getClass();
                    String str4 = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    str4.getClass();
                    jsonElement.getClass();
                    defpackage.lo1 lo1Var = new defpackage.lo1(str4, jsonElement.r());
                    linkedHashMap.put(lo1Var.c(), lo1Var.d());
                }
            }
            vsVarA.a(no0VarB, linkedHashMap);
            return vsVarA.a();
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }

    public static k30 a(JsonObject jsonObject, JsonObject jsonObject2) {
        jsonObject.getClass();
        jsonObject2.getClass();
        ds1 ds1Var = ds1.a;
        try {
            va vaVarD = k30.D();
            vaVarD.getClass();
            vaVarD.getClass();
            String json = new Gson().toJson(jsonObject2);
            json.getClass();
            json.getClass();
            vaVarD.j(json);
            String strA = ds1.a(jsonObject, "consent_state");
            strA.getClass();
            vaVarD.i(strA);
            BaseEncoding baseEncodingC = BaseEncoding.c();
            jsonObject.getClass();
            String strR = jsonObject.E("allowlist").r();
            strR.getClass();
            u00 u00VarA = u00.a(baseEncodingC.d(strR));
            u00VarA.getClass();
            u00VarA.getClass();
            vaVarD.h(u00VarA);
            vz0 vz0VarB = vaVarD.b();
            vz0VarB.getClass();
            return (k30) vz0VarB;
        } catch (Exception e) {
            List list = bd3.a(e, "t", e).s;
            String message = e.getMessage();
            if (message == null) {
                message = e.getClass().getName();
            }
            list.add(message);
            return null;
        }
    }

    public static defpackage.lo1 a(JsonObject jsonObject) {
        ds1 ds1Var = ds1.a;
        try {
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str : f01.a().l("AppSettings MediationConfig: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            String strA = ds1.a(jsonObject, "format");
            Locale locale = Locale.ROOT;
            String lowerCase = strA.toLowerCase(locale);
            lowerCase.getClass();
            String lowerCase2 = ds1.a(jsonObject, "ad_unit_id").toLowerCase(locale);
            lowerCase2.getClass();
            if (lowerCase.length() != 0 && lowerCase2.length() != 0) {
                JsonObject jsonObjectH = jsonObject.H("mediation_config");
                JsonArray jsonArrayF = jsonObjectH != null ? jsonObjectH.F("ad_networks") : null;
                ArrayList arrayList = new ArrayList();
                if (jsonArrayF != null) {
                    Iterator<JsonElement> it = jsonArrayF.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        JsonElement next = it.next();
                        int i2 = i + 1;
                        if (i < 0) {
                            tv.v();
                        }
                        JsonElement jsonElement = next;
                        jsonElement.getClass();
                        JsonObject jsonObjectI = jsonElement.i();
                        jsonObjectI.getClass();
                        ev1 ev1VarH = h(jsonObjectI);
                        if (ev1VarH != null) {
                            arrayList.add(ev1VarH);
                        }
                        i = i2;
                    }
                }
                if (!arrayList.isEmpty()) {
                    String str2 = lowerCase2 + "," + lowerCase;
                    eb ebVarX = kw1.x();
                    ebVarX.getClass();
                    mw1 mw1VarA = defpackage.px3.a(ebVarX);
                    mw1VarA.a(mw1VarA.b(), arrayList);
                    return new defpackage.lo1(str2, mw1VarA.a());
                }
            }
            return null;
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }

    public static mc a(JsonArray jsonArray) {
        ds1 ds1Var = ds1.a;
        try {
            yc ycVarX = mc.x();
            ycVarX.getClass();
            oc ocVarA = h04.a(ycVarX);
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str : f01.a().l("AdUnitPatterns: " + jsonArray)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str);
                }
            }
            lo0 lo0VarB = ocVarA.b();
            ds1 ds1Var2 = ds1.a;
            ArrayList arrayList = new ArrayList();
            if (jsonArray != null) {
                Iterator<JsonElement> it = jsonArray.iterator();
                int i = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement = next;
                    jsonElement.getClass();
                    JsonObject jsonObjectI = jsonElement.i();
                    jsonObjectI.getClass();
                    hc hcVarC = c(jsonObjectI);
                    if (hcVarC != null) {
                        arrayList.add(hcVarC);
                    }
                    i = i2;
                }
            }
            ocVarA.a(lo0VarB, arrayList);
            return ocVarA.a();
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }

    public static defpackage.lo1 a(JsonObject jsonObject, String str) {
        ds1 ds1Var = ds1.a;
        try {
            if (f01.a(2, "GoogleMobileAds")) {
                for (String str2 : f01.a().l("Adapter settings: " + jsonObject)) {
                    Log.v("GoogleMobileAds", Thread.currentThread().getName() + ": " + str2);
                }
            }
            String strA = ds1.a(jsonObject, "adapter_class_name", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
            if (strA.length() == 0) {
                return null;
            }
            JsonElement jsonElementE = jsonObject.E("permission_set");
            JsonArray jsonArrayH = jsonElementE != null ? jsonElementE.h() : null;
            ArrayList arrayList = new ArrayList();
            if (jsonArrayH != null) {
                Iterator<JsonElement> it = jsonArrayH.iterator();
                int i = 0;
                while (it.hasNext()) {
                    JsonElement next = it.next();
                    int i2 = i + 1;
                    if (i < 0) {
                        tv.v();
                    }
                    JsonElement jsonElement = next;
                    jsonElement.getClass();
                    JsonObject jsonObjectI = jsonElement.i();
                    jsonObjectI.getClass();
                    ts tsVarA = a(jsonObjectI, strA, str);
                    defpackage.lo1 lo1Var = tsVarA != null ? new defpackage.lo1(strA, tsVarA) : null;
                    if (lo1Var != null) {
                        arrayList.add(lo1Var);
                    }
                    i = i2;
                }
            }
            return (defpackage.lo1) bw.W(arrayList);
        } catch (Exception e) {
            xs3.a(e);
            return null;
        }
    }
}
