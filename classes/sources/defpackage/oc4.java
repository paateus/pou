package defpackage;

import ads_mobile_sdk.ds1;
import ads_mobile_sdk.et;
import ads_mobile_sdk.ex0;
import ads_mobile_sdk.yr;
import ads_mobile_sdk.yy;
import ads_mobile_sdk.zy;
import android.net.Uri;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class oc4 {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    public static zy a(JsonObject jsonObject, ex0 ex0Var) {
        JsonObject jsonObject2;
        long j;
        long j2;
        String str;
        String str2;
        String str3;
        String strR;
        String str4;
        String str5;
        int i;
        boolean z;
        JsonObject jsonObject3;
        boolean z2;
        boolean z3;
        et etVar;
        int i2;
        long j3;
        String str6;
        yy yyVar;
        JsonObject jsonObject4;
        long j4;
        int iG;
        JsonObject jsonObjectI;
        ArrayList arrayList = new ArrayList();
        a aVar = s80.b;
        long jC = aVar.c();
        long jN = s80.N(aVar.c(), u80.s(1, w80.e));
        e12 e12Var = new e12();
        e12Var.a = new JsonObject();
        JsonObject jsonObject5 = new JsonObject();
        e12 e12Var2 = new e12();
        e12Var2.a = new JsonObject();
        e12 e12Var3 = new e12();
        e12Var3.a = new JsonObject();
        String str7 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (jsonObject != null) {
            String strR2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            String strR3 = strR2;
            strR = strR3;
            String strR4 = strR;
            String strR5 = strR4;
            long jO = 0;
            int iG2 = 0;
            et etVar2 = null;
            boolean zD = false;
            boolean zD2 = false;
            JsonObject jsonObjectA = null;
            boolean zD3 = false;
            int iG3 = 1;
            String strR6 = strR5;
            String strR7 = strR6;
            long jS = jN;
            long jS2 = jC;
            JsonObject jsonObjectI2 = jsonObject5;
            for (Map.Entry entry : jsonObject.entrySet()) {
                entry.getClass();
                String str8 = (String) entry.getKey();
                JsonElement jsonElement = (JsonElement) entry.getValue();
                if (str8 != null) {
                    jsonObject4 = jsonObjectI2;
                    switch (str8.hashCode()) {
                        case -2068795272:
                            j4 = jS2;
                            if (str8.equals("is_persistent_ad_enabled")) {
                                zD2 = jsonElement.d();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -1934789405:
                            j4 = jS2;
                            if (str8.equals("adRequestUrl")) {
                                strR2 = jsonElement.r();
                                strR2.getClass();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -1664768712:
                            j4 = jS2;
                            if (str8.equals("inspector_ad_transaction_extras")) {
                                JsonObject jsonObjectA2 = ds1.a(jsonElement);
                                if (jsonObjectA2 == null) {
                                    try {
                                        jsonObjectA2 = (JsonObject) new Gson().fromJson(jsonElement.r(), JsonObject.class);
                                    } catch (Exception e) {
                                        List list = bd3.a(e, "t", e).s;
                                        String message = e.getMessage();
                                        if (message == null) {
                                            message = e.getClass().getName();
                                        }
                                        list.add(message);
                                        jsonObjectA2 = null;
                                    }
                                    if (jsonObjectA2 == null) {
                                        jsonObjectA2 = (JsonObject) e12Var2.a;
                                    }
                                }
                                e12Var2.a = jsonObjectA2;
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -1620470467:
                            j4 = jS2;
                            if (str8.equals("backend_query_id")) {
                                strR5 = jsonElement.r();
                                strR5.getClass();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -1550155393:
                            j4 = jS2;
                            if (str8.equals("nofill_urls")) {
                                ds1 ds1Var = ds1.a;
                                JsonArray jsonArrayH = jsonElement.h();
                                jsonArrayH.getClass();
                                Iterator<JsonElement> it = jsonArrayH.iterator();
                                int i3 = 0;
                                while (it.hasNext()) {
                                    JsonElement next = it.next();
                                    int i4 = i3 + 1;
                                    if (i3 < 0) {
                                        tv.v();
                                    }
                                    JsonElement jsonElement2 = next;
                                    jsonElement2.getClass();
                                    String strR8 = jsonElement2.r();
                                    strR8.getClass();
                                    Uri uri = Uri.parse(strR8);
                                    if (uri != null) {
                                        arrayList.add(uri);
                                    }
                                    i3 = i4;
                                }
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -1076723292:
                            j4 = jS2;
                            if (str8.equals("adapter_response_replacement_key")) {
                                strR = jsonElement.r();
                                strR.getClass();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -996058782:
                            j4 = jS2;
                            if (str8.equals("adResponseHeaders")) {
                                JsonObject jsonObjectA3 = ds1.a(jsonElement);
                                if (jsonObjectA3 == null) {
                                    try {
                                        jsonObjectA3 = (JsonObject) new Gson().fromJson(jsonElement.r(), JsonObject.class);
                                    } catch (Exception e2) {
                                        List list2 = bd3.a(e2, "t", e2).s;
                                        String message2 = e2.getMessage();
                                        if (message2 == null) {
                                            message2 = e2.getClass().getName();
                                        }
                                        list2.add(message2);
                                        jsonObjectA3 = null;
                                    }
                                    if (jsonObjectA3 == null) {
                                        jsonObjectA3 = (JsonObject) e12Var3.a;
                                    }
                                }
                                e12Var3.a = jsonObjectA3;
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -878581970:
                            j4 = jS2;
                            if (str8.equals("gws_query_id")) {
                                strR6 = jsonElement.r();
                                strR6.getClass();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -729197079:
                            j4 = jS2;
                            if (str8.equals("is_idless")) {
                                zD = jsonElement.d();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -644504941:
                            j4 = jS2;
                            if (str8.equals("max_parallel_renderers")) {
                                iG3 = jsonElement.g();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -430112607:
                            j4 = jS2;
                            if (str8.equals("throttle_configuration")) {
                                jsonObjectA = ds1.a(jsonElement);
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case -46576386:
                            j4 = jS2;
                            if (str8.equals("latency")) {
                                jO = jsonElement.o();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case 532938054:
                            j4 = jS2;
                            if (str8.equals("adResponseBody")) {
                                strR4 = jsonElement.r();
                                strR4.getClass();
                            }
                            jsonObjectI2 = jsonObject4;
                            jS2 = j4;
                            break;
                        case 864007346:
                            if (!str8.equals("public_error")) {
                                break;
                            } else {
                                jsonElement.getClass();
                                jsonElement.getClass();
                                if (jsonElement.u()) {
                                    j4 = jS2;
                                } else {
                                    try {
                                        ds1 ds1Var2 = ds1.a;
                                        JsonObject jsonObjectI3 = jsonElement.i();
                                        jsonObjectI3.getClass();
                                        jsonObjectI3.getClass();
                                        iG = jsonObjectI3.E("code").g();
                                        jsonObjectI = jsonElement.i();
                                        jsonObjectI.getClass();
                                        j4 = jS2;
                                    } catch (Exception e3) {
                                        e = e3;
                                        j4 = jS2;
                                    }
                                    try {
                                        jsonObjectI2 = jsonObject4;
                                        etVar2 = new et(iG, ds1.a(jsonObjectI, "description"));
                                        jS2 = j4;
                                    } catch (Exception e4) {
                                        e = e4;
                                        List list3 = bd3.a(e, "t", e).s;
                                        String message3 = e.getMessage();
                                        if (message3 == null) {
                                            message3 = e.getClass().getName();
                                        }
                                        list3.add(message3);
                                        jsonObjectI2 = jsonObject4;
                                        jS2 = j4;
                                        etVar2 = null;
                                    }
                                }
                                jsonObjectI2 = jsonObject4;
                                jS2 = j4;
                                etVar2 = null;
                            }
                        case 868720662:
                            if (str8.equals("response_info_extras")) {
                                jsonObjectI2 = jsonElement.i();
                                jsonObjectI2.getClass();
                                break;
                            } else {
                                break;
                            }
                        case 961728366:
                            if (str8.equals("adRequestPostBody")) {
                                strR3 = jsonElement.r();
                                strR3.getClass();
                                jsonObjectI2 = jsonObject4;
                                break;
                            } else {
                                break;
                            }
                        case 1128093708:
                            if (str8.equals("analytics_query_ad_event_id")) {
                                strR7 = jsonElement.r();
                                strR7.getClass();
                                jsonObjectI2 = jsonObject4;
                                break;
                            } else {
                                break;
                            }
                        case 1282999366:
                            if (str8.equals("refresh_load_delay_time_interval")) {
                                a aVar2 = s80.b;
                                jS = u80.s(jsonElement.g(), w80.e);
                                jsonObjectI2 = jsonObject4;
                                break;
                            } else {
                                break;
                            }
                        case 1474602697:
                            if (str8.equals("is_cross_process_ad_enabled")) {
                                zD3 = jsonElement.d();
                                jsonObjectI2 = jsonObject4;
                                break;
                            } else {
                                break;
                            }
                        case 1676268331:
                            if (str8.equals("response_code")) {
                                iG2 = jsonElement.g();
                                jsonObjectI2 = jsonObject4;
                                break;
                            } else {
                                break;
                            }
                        case 1722800622:
                            if (str8.equals("bidding_data")) {
                                JsonObject jsonObjectA4 = ds1.a(jsonElement);
                                if (jsonObjectA4 == null) {
                                    try {
                                        jsonObjectA4 = (JsonObject) new Gson().fromJson(jsonElement.r(), JsonObject.class);
                                    } catch (Exception e5) {
                                        List list4 = bd3.a(e5, "t", e5).s;
                                        String message4 = e5.getMessage();
                                        if (message4 == null) {
                                            message4 = e5.getClass().getName();
                                        }
                                        list4.add(message4);
                                        jsonObjectA4 = null;
                                    }
                                    if (jsonObjectA4 == null) {
                                        jsonObjectA4 = (JsonObject) e12Var.a;
                                    }
                                }
                                e12Var.a = jsonObjectA4;
                                break;
                            }
                            break;
                        case 1816824233:
                            if (str8.equals("refresh_interval")) {
                                a aVar3 = s80.b;
                                jS2 = u80.s(jsonElement.g(), w80.e);
                                jsonObjectI2 = jsonObject4;
                                break;
                            } else {
                                break;
                            }
                    }
                } else {
                    jsonObject4 = jsonObjectI2;
                }
                j4 = jS2;
                jsonObjectI2 = jsonObject4;
                jS2 = j4;
            }
            JsonObject jsonObject6 = jsonObjectI2;
            long j5 = jS2;
            str2 = strR2;
            str = strR3;
            str3 = strR4;
            i = iG2;
            etVar = etVar2;
            z3 = zD;
            z2 = zD3;
            j = j5;
            jsonObject2 = jsonObject6;
            j2 = jS;
            str5 = strR5;
            j3 = jO;
            z = zD2;
            jsonObject3 = jsonObjectA;
            str4 = strR7;
            i2 = iG3;
            str7 = strR6;
        } else {
            jsonObject2 = jsonObject5;
            j = jC;
            j2 = jN;
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            str2 = str;
            str3 = str2;
            strR = str3;
            str4 = strR;
            str5 = str4;
            i = 0;
            z = false;
            jsonObject3 = null;
            z2 = false;
            z3 = false;
            etVar = null;
            i2 = 1;
            j3 = 0;
        }
        if (ex0Var != null) {
            str6 = str;
            String str9 = (String) ex0Var.a("gads:fullscreen_on_show_trigger", "create", yr.o);
            if (str9 != null) {
                yy.b.getClass();
                yyVar = (yy) yy.c.get(str9);
                if (yyVar == null) {
                    yyVar = yy.d;
                }
            }
            return new zy(strR, str6, str2, str3, (JsonObject) e12Var3.a, (JsonObject) e12Var.a, etVar, str7, (JsonObject) e12Var2.a, z3, j3, i2, arrayList, j, j2, i, jsonObject2, str4, z, jsonObject3, z2, yyVar, str5);
        }
        str6 = str;
        yyVar = yy.d;
        return new zy(strR, str6, str2, str3, (JsonObject) e12Var3.a, (JsonObject) e12Var.a, etVar, str7, (JsonObject) e12Var2.a, z3, j3, i2, arrayList, j, j2, i, jsonObject2, str4, z, jsonObject3, z2, yyVar, str5);
    }
}
