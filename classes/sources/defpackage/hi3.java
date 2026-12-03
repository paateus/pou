package defpackage;

import ads_mobile_sdk.b2;
import ads_mobile_sdk.bc;
import ads_mobile_sdk.cg2;
import ads_mobile_sdk.dg2;
import ads_mobile_sdk.ds1;
import ads_mobile_sdk.e2;
import ads_mobile_sdk.f01;
import ads_mobile_sdk.f2;
import ads_mobile_sdk.ga2;
import ads_mobile_sdk.h2;
import ads_mobile_sdk.ha2;
import ads_mobile_sdk.i2;
import ads_mobile_sdk.l63;
import ads_mobile_sdk.o93;
import ads_mobile_sdk.p2;
import ads_mobile_sdk.qb2;
import ads_mobile_sdk.qm3;
import ads_mobile_sdk.st2;
import ads_mobile_sdk.uo2;
import ads_mobile_sdk.vc1;
import ads_mobile_sdk.xc;
import ads_mobile_sdk.xh2;
import android.net.Uri;
import android.os.Bundle;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.common.base.Splitter;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.function.UnaryOperator;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class hi3 {
    public static int a(String str) {
        f2[] f2VarArr = f2.a;
        if (vz0.a(str, "landscape")) {
            return 6;
        }
        return vz0.a(str, "portrait") ? 7 : -1;
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x017d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static i2 b(JsonObject jsonObject, int i, o50 o50Var) {
        i2 i2Var;
        bc bcVar;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        ArrayList arrayList5;
        ArrayList arrayList6;
        ArrayList arrayList7;
        ArrayList arrayList8;
        ArrayList arrayList9;
        ga2 ga2Var;
        Iterator<JsonElement> it;
        ArrayList arrayList10;
        Iterator<JsonElement> it2;
        ArrayList arrayList11;
        ArrayList arrayList12;
        ArrayList arrayList13;
        boolean z;
        jsonObject.getClass();
        ds1 ds1Var = ds1.a;
        try {
            ArrayList arrayList14 = new ArrayList();
            bc bcVar2 = bc.b;
            ArrayList arrayList15 = new ArrayList();
            ArrayList arrayList16 = new ArrayList();
            ArrayList arrayList17 = new ArrayList();
            e2 e2Var = e2.d;
            ArrayList arrayList18 = new ArrayList();
            ArrayList arrayList19 = new ArrayList();
            ArrayList arrayList20 = new ArrayList();
            ArrayList arrayList21 = new ArrayList();
            ArrayList arrayList22 = new ArrayList();
            ArrayList arrayList23 = new ArrayList();
            ArrayList arrayList24 = new ArrayList();
            ArrayList arrayList25 = new ArrayList();
            i2Var = null;
            try {
                ArrayList arrayList26 = new ArrayList();
                ArrayList arrayList27 = new ArrayList();
                ArrayList arrayList28 = new ArrayList();
                ArrayList arrayList29 = arrayList24;
                ArrayList arrayList30 = new ArrayList();
                ArrayList arrayList31 = arrayList23;
                final e12 e12Var = new e12();
                e12Var.a = new JsonObject();
                JsonObject jsonObject2 = new JsonObject();
                JsonObject jsonObject3 = new JsonObject();
                a aVar = s80.b;
                long jC = aVar.c();
                dg2 dg2Var = new dg2(cg2.c, xh2.d, false, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                h2 h2Var = h2.d;
                long jC2 = aVar.c();
                JsonObject jsonObject4 = new JsonObject();
                ArrayList arrayList32 = new ArrayList();
                Bundle bundle = Bundle.EMPTY;
                o93 o93Var = new o93();
                st2 st2Var = st2.c;
                JsonObject jsonObject5 = new JsonObject();
                long jC3 = aVar.c();
                JsonObject jsonObject6 = new JsonObject();
                ArrayList arrayList33 = arrayList28;
                String str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                bc bcVar3 = bcVar2;
                e2 e2Var2 = e2Var;
                JsonObject jsonObject7 = jsonObject6;
                long j = jC;
                dg2 dg2Var2 = dg2Var;
                long jS = jC2;
                JsonObject jsonObject8 = jsonObject4;
                o93 o93Var2 = o93Var;
                st2 st2Var2 = st2Var;
                JsonObject jsonObject9 = jsonObject5;
                long jS2 = jC3;
                String str2 = str;
                String str3 = str2;
                String str4 = str3;
                String str5 = str4;
                String str6 = str5;
                String str7 = str6;
                String str8 = str7;
                String str9 = str8;
                String str10 = str9;
                String str11 = str10;
                String str12 = str11;
                String str13 = str12;
                String str14 = str13;
                String str15 = str14;
                String str16 = str15;
                String str17 = str16;
                String str18 = str17;
                double dE = 0.0d;
                xc xcVar = null;
                String str19 = null;
                vc1 vc1Var = null;
                String str20 = null;
                JsonArray jsonArray = null;
                l63 l63Var = null;
                qb2 qb2Var = null;
                qm3 qm3Var = null;
                uo2 uo2Var = null;
                ga2 ga2Var2 = null;
                String str21 = null;
                String str22 = null;
                String str23 = null;
                boolean z2 = false;
                boolean z3 = false;
                boolean z4 = false;
                boolean z5 = false;
                int i2 = -1;
                boolean z6 = false;
                boolean z7 = false;
                boolean z8 = false;
                boolean z9 = false;
                boolean z10 = false;
                boolean z11 = false;
                boolean z12 = false;
                boolean z13 = false;
                boolean z14 = false;
                boolean z15 = false;
                boolean z16 = false;
                boolean z17 = false;
                boolean z18 = false;
                int i3 = 0;
                boolean z19 = false;
                ArrayList arrayList34 = arrayList30;
                JsonObject jsonObject10 = jsonObject3;
                Bundle bundle2 = bundle;
                String str24 = str18;
                boolean z20 = false;
                JsonObject jsonObject11 = jsonObject2;
                boolean z21 = false;
                for (Map.Entry entry : jsonObject.entrySet()) {
                    entry.getClass();
                    String str25 = (String) entry.getKey();
                    JsonElement jsonElement = (JsonElement) entry.getValue();
                    if (str25 != null) {
                        switch (str25.hashCode()) {
                            case -2138196627:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                if (!str25.equals("ad_source_instance_name")) {
                                    Splitter splitter = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR = jsonElement.r();
                                    strR.getClass();
                                    j03 j03Var2 = j03.a;
                                    str7 = strR;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1980587809:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                if (!str25.equals("debug_signals")) {
                                    Splitter splitter2 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI = jsonElement.i();
                                    jsonObjectI.getClass();
                                    j03 j03Var4 = j03.a;
                                    jsonObject11 = jsonObjectI;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1965512151:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                if (str25.equals("omid_settings")) {
                                    JsonObject jsonObjectI2 = jsonElement.i();
                                    jsonObjectI2.getClass();
                                    jsonObjectI2.getClass();
                                    int iA = ds1.a(jsonObjectI2, "media_type", -1);
                                    cg2 cg2Var = iA != 0 ? iA != 1 ? cg2.c : cg2.a : cg2.b;
                                    String str26 = str;
                                    dg2 dg2Var3 = new dg2(cg2Var, hg3.a[cg2Var.ordinal()] == 1 ? xh2.d : xh2.c, ds1.a(jsonObjectI2, "javascript_session_service_enabled", true), ds1.a(jsonObjectI2, "omid_partner_name", str26), ds1.a(jsonObjectI2, "omid_html", str26));
                                    j03 j03Var5 = j03.a;
                                    arrayList29 = arrayList7;
                                    str = str26;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    dg2Var2 = dg2Var3;
                                    break;
                                } else {
                                    Splitter splitter22 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                            case -1964744830:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                if (!str25.equals("offline_ad_config")) {
                                    Splitter splitter222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI3 = jsonElement.i();
                                    jsonObjectI3.getClass();
                                    qb2 qb2VarA = g04.a(jsonObjectI3);
                                    j03 j03Var6 = j03.a;
                                    qb2Var = qb2VarA;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1882692970:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                if (!str25.equals("swipeable_interstitial_ad_config")) {
                                    Splitter splitter2222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI4 = jsonElement.i();
                                    jsonObjectI4.getClass();
                                    qm3 qm3VarA = q34.a(jsonObjectI4);
                                    j03 j03Var7 = j03.a;
                                    qm3Var = qm3VarA;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1843156475:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                if (str25.equals("is_consent")) {
                                    boolean zD = jsonElement.d();
                                    j03 j03Var8 = j03.a;
                                    z18 = zD;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                Splitter splitter22222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var32222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            case -1840512279:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList8 = arrayList27;
                                if (!str25.equals("presentation_urls")) {
                                    arrayList7 = arrayList29;
                                    Splitter splitter222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var2 = ds1.a;
                                    JsonArray jsonArrayH = jsonElement.h();
                                    jsonArrayH.getClass();
                                    Iterator<JsonElement> it3 = jsonArrayH.iterator();
                                    int i4 = 0;
                                    while (it3.hasNext()) {
                                        JsonElement next = it3.next();
                                        int i5 = i4 + 1;
                                        if (i4 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement2 = next;
                                        jsonElement2.getClass();
                                        String strR2 = jsonElement2.r();
                                        strR2.getClass();
                                        Uri uri = Uri.parse(strR2);
                                        if (uri != null) {
                                            arrayList9 = arrayList29;
                                            arrayList9.add(uri);
                                            j03 j03Var9 = j03.a;
                                        } else {
                                            arrayList9 = arrayList29;
                                        }
                                        arrayList29 = arrayList9;
                                        i4 = i5;
                                    }
                                    arrayList7 = arrayList29;
                                    j03 j03Var10 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1828733410:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("network_ping_config")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter2222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    jsonElement.getClass();
                                    jsonElement.getClass();
                                    if (jsonElement.v() && jsonElement.i().I("ping_strategy")) {
                                        JsonElement jsonElementE = jsonElement.i().E("ping_strategy");
                                        if (jsonElementE.v()) {
                                            JsonObject jsonObjectI5 = jsonElementE.i();
                                            jsonObjectI5.getClass();
                                            jsonObjectI5.getClass();
                                            arrayList8 = arrayList27;
                                            arrayList3 = arrayList15;
                                            arrayList4 = arrayList16;
                                            ga2Var = new ga2(new ha2(ds1.a(jsonObjectI5, "max_attempts", 1), ds1.a(jsonObjectI5, "initial_backoff_ms", 0), ds1.a(jsonObjectI5, "buffer_after_max_attempts", false), ds1.a(jsonObjectI5, "backoff_multiplier", 1.0d)));
                                        }
                                        j03 j03Var11 = j03.a;
                                        ga2Var2 = ga2Var;
                                        arrayList7 = arrayList29;
                                        arrayList29 = arrayList7;
                                        arrayList27 = arrayList8;
                                        arrayList16 = arrayList4;
                                        arrayList25 = arrayList5;
                                        arrayList14 = arrayList2;
                                    }
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    ga2Var = null;
                                    j03 j03Var112 = j03.a;
                                    ga2Var2 = ga2Var;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                                break;
                            case -1812055556:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("play_prewarm_options")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter22222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI6 = jsonElement.i();
                                    jsonObjectI6.getClass();
                                    uo2 uo2VarA = w84.a(jsonObjectI6);
                                    j03 j03Var12 = j03.a;
                                    uo2Var = uo2VarA;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1785028569:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("parallel_key")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR3 = jsonElement.r();
                                    j03 j03Var13 = j03.a;
                                    str20 = strR3;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1776946669:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("ad_source_name")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter2222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR4 = jsonElement.r();
                                    strR4.getClass();
                                    j03 j03Var14 = j03.a;
                                    str5 = strR4;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1732897806:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("post_click_lifecycle_interaction_macroed_params")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter22222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR5 = jsonElement.r();
                                    j03 j03Var15 = j03.a;
                                    str22 = strR5;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1620552059:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("preload_sort_type")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    j64 j64Var = st2.a;
                                    int iG = jsonElement.g();
                                    j64Var.getClass();
                                    st2 st2VarA = j64.a(iG);
                                    j03 j03Var16 = j03.a;
                                    st2Var2 = st2VarA;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1620470467:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("backend_query_id")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter2222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR6 = jsonElement.r();
                                    strR6.getClass();
                                    j03 j03Var17 = j03.a;
                                    str14 = strR6;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1550155393:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("nofill_urls")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter22222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var3 = ds1.a;
                                    JsonArray jsonArrayH2 = jsonElement.h();
                                    jsonArrayH2.getClass();
                                    Iterator<JsonElement> it4 = jsonArrayH2.iterator();
                                    int i6 = 0;
                                    while (it4.hasNext()) {
                                        JsonElement next2 = it4.next();
                                        int i7 = i6 + 1;
                                        if (i6 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement3 = next2;
                                        jsonElement3.getClass();
                                        String strR7 = jsonElement3.r();
                                        strR7.getClass();
                                        Uri uri2 = Uri.parse(strR7);
                                        if (uri2 != null) {
                                            it = it4;
                                            arrayList10 = arrayList31;
                                            arrayList10.add(uri2);
                                            j03 j03Var18 = j03.a;
                                        } else {
                                            it = it4;
                                            arrayList10 = arrayList31;
                                        }
                                        arrayList31 = arrayList10;
                                        it4 = it;
                                        i6 = i7;
                                    }
                                    j03 j03Var19 = j03.a;
                                    arrayList31 = arrayList31;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1538424578:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("enable_lock_screen_ad")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD2 = jsonElement.d();
                                    j03 j03Var20 = j03.a;
                                    z4 = zD2;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1456307492:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("post_click_lifecycle_interaction_label")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter2222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR8 = jsonElement.r();
                                    j03 j03Var21 = j03.a;
                                    str21 = strR8;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1440104884:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("is_custom_close_blocked")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter22222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD3 = jsonElement.d();
                                    j03 j03Var22 = j03.a;
                                    z8 = zD3;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1439500848:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("orientation")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    List list = i2.J0;
                                    String strR9 = jsonElement.r();
                                    strR9.getClass();
                                    int iA2 = a(strR9);
                                    j03 j03Var23 = j03.a;
                                    i2 = iA2;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1428969291:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (str25.equals("enable_omid")) {
                                    boolean zD4 = jsonElement.d();
                                    j03 j03Var24 = j03.a;
                                    z9 = zD4;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                arrayList8 = arrayList27;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList7 = arrayList29;
                                Splitter splitter2222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var3222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            case -1406227629:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (!str25.equals("buffer_click_url_as_ready_to_ping")) {
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    Splitter splitter22222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD5 = jsonElement.d();
                                    j03 j03Var25 = j03.a;
                                    z2 = zD5;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1403779768:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (str25.equals("showable_impression_type")) {
                                    wo3 wo3Var = h2.b;
                                    int iG2 = jsonElement.g();
                                    wo3Var.getClass();
                                    h2 h2VarA = wo3.a(iG2);
                                    j03 j03Var26 = j03.a;
                                    h2Var = h2VarA;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                arrayList8 = arrayList27;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList7 = arrayList29;
                                Splitter splitter222222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var322222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            case -1360811658:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                if (str25.equals("ad_sizes")) {
                                    ds1 ds1Var4 = ds1.a;
                                    JsonArray jsonArrayH3 = jsonElement.h();
                                    jsonArrayH3.getClass();
                                    Iterator<JsonElement> it5 = jsonArrayH3.iterator();
                                    int i8 = 0;
                                    while (it5.hasNext()) {
                                        JsonElement next3 = it5.next();
                                        int i9 = i8 + 1;
                                        if (i8 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement4 = next3;
                                        jsonElement4.getClass();
                                        JsonObject jsonObjectI7 = jsonElement4.i();
                                        jsonObjectI7.getClass();
                                        p2 p2VarA = l14.a(jsonObjectI7);
                                        if (p2VarA != null) {
                                            it2 = it5;
                                            arrayList11 = arrayList34;
                                            arrayList11.add(p2VarA);
                                            j03 j03Var27 = j03.a;
                                        } else {
                                            it2 = it5;
                                            arrayList11 = arrayList34;
                                        }
                                        arrayList34 = arrayList11;
                                        it5 = it2;
                                        i8 = i9;
                                    }
                                    j03 j03Var28 = j03.a;
                                    arrayList34 = arrayList34;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                arrayList8 = arrayList27;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList7 = arrayList29;
                                Splitter splitter2222222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var3222222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            case -1306015996:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("adapters")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var5 = ds1.a;
                                    JsonArray jsonArrayH4 = jsonElement.h();
                                    jsonArrayH4.getClass();
                                    Iterator<JsonElement> it6 = jsonArrayH4.iterator();
                                    int i10 = 0;
                                    while (it6.hasNext()) {
                                        JsonElement next4 = it6.next();
                                        int i11 = i10 + 1;
                                        if (i10 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement5 = next4;
                                        jsonElement5.getClass();
                                        String strR10 = jsonElement5.r();
                                        if (strR10 != null) {
                                            arrayList12 = arrayList33;
                                            arrayList12.add(strR10);
                                            j03 j03Var29 = j03.a;
                                        } else {
                                            arrayList12 = arrayList33;
                                        }
                                        arrayList33 = arrayList12;
                                        i10 = i11;
                                    }
                                    ArrayList arrayList35 = arrayList33;
                                    j03 j03Var30 = j03.a;
                                    arrayList8 = arrayList27;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList35;
                                    arrayList7 = arrayList29;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1303332046:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("test_mode_enabled")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD6 = jsonElement.d();
                                    j03 j03Var31 = j03.a;
                                    z14 = zD6;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1289032093:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("extras")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI8 = jsonElement.i();
                                    jsonObjectI8.getClass();
                                    j03 j03Var33 = j03.a;
                                    jsonObject10 = jsonObjectI8;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1240082064:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_event_value")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI9 = jsonElement.i();
                                    jsonObjectI9.getClass();
                                    xc xcVarA = zb4.a(jsonObjectI9);
                                    j03 j03Var34 = j03.a;
                                    xcVar = xcVarA;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1234181075:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("allow_pub_rendered_attribution")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD7 = jsonElement.d();
                                    j03 j03Var35 = j03.a;
                                    z20 = zD7;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1168140544:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("presentation_error_urls")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var6 = ds1.a;
                                    JsonArray jsonArrayH5 = jsonElement.h();
                                    jsonArrayH5.getClass();
                                    Iterator<JsonElement> it7 = jsonArrayH5.iterator();
                                    int i12 = 0;
                                    while (it7.hasNext()) {
                                        JsonElement next5 = it7.next();
                                        int i13 = i12 + 1;
                                        if (i12 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement6 = next5;
                                        jsonElement6.getClass();
                                        String strR11 = jsonElement6.r();
                                        strR11.getClass();
                                        Uri uri3 = Uri.parse(strR11);
                                        if (uri3 != null) {
                                            arrayList13 = arrayList5;
                                            arrayList13.add(uri3);
                                            j03 j03Var36 = j03.a;
                                        } else {
                                            arrayList13 = arrayList5;
                                        }
                                        arrayList5 = arrayList13;
                                        i12 = i13;
                                    }
                                    j03 j03Var37 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList5 = arrayList5;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1152230954:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_type")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ud3 ud3Var = bc.a;
                                    String strR12 = jsonElement.r();
                                    strR12.getClass();
                                    String upperCase = strR12.toUpperCase(Locale.ROOT);
                                    upperCase.getClass();
                                    ud3Var.getClass();
                                    bc bcVarA = ud3.a(upperCase);
                                    j03 j03Var38 = j03.a;
                                    bcVar3 = bcVarA;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1146534047:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("is_scroll_aware")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD8 = jsonElement.d();
                                    j03 j03Var39 = j03.a;
                                    z10 = zD8;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1115838944:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("fill_urls")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var7 = ds1.a;
                                    JsonArray jsonArrayH6 = jsonElement.h();
                                    jsonArrayH6.getClass();
                                    Iterator<JsonElement> it8 = jsonArrayH6.iterator();
                                    int i14 = 0;
                                    while (it8.hasNext()) {
                                        JsonElement next6 = it8.next();
                                        int i15 = i14 + 1;
                                        if (i14 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement7 = next6;
                                        jsonElement7.getClass();
                                        String strR13 = jsonElement7.r();
                                        strR13.getClass();
                                        Uri uri4 = Uri.parse(strR13);
                                        if (uri4 != null) {
                                            arrayList21.add(uri4);
                                            j03 j03Var40 = j03.a;
                                        }
                                        i14 = i15;
                                    }
                                    j03 j03Var41 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1081936678:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("allocation_id")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR14 = jsonElement.r();
                                    strR14.getClass();
                                    j03 j03Var42 = j03.a;
                                    str9 = strR14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1079896384:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_quality_urls")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var8 = ds1.a;
                                    JsonArray jsonArrayH7 = jsonElement.h();
                                    jsonArrayH7.getClass();
                                    Iterator<JsonElement> it9 = jsonArrayH7.iterator();
                                    int i16 = 0;
                                    while (it9.hasNext()) {
                                        JsonElement next7 = it9.next();
                                        int i17 = i16 + 1;
                                        if (i16 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement8 = next7;
                                        jsonElement8.getClass();
                                        String strR15 = jsonElement8.r();
                                        strR15.getClass();
                                        Uri uri5 = Uri.parse(strR15);
                                        if (uri5 != null) {
                                            arrayList22.add(uri5);
                                            j03 j03Var43 = j03.a;
                                        }
                                        i16 = i17;
                                    }
                                    j03 j03Var44 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1078050970:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("video_complete_urls")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var9 = ds1.a;
                                    JsonArray jsonArrayH8 = jsonElement.h();
                                    jsonArrayH8.getClass();
                                    Iterator<JsonElement> it10 = jsonArrayH8.iterator();
                                    int i18 = 0;
                                    while (it10.hasNext()) {
                                        JsonElement next8 = it10.next();
                                        int i19 = i18 + 1;
                                        if (i18 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement9 = next8;
                                        jsonElement9.getClass();
                                        String strR16 = jsonElement9.r();
                                        strR16.getClass();
                                        Uri uri6 = Uri.parse(strR16);
                                        if (uri6 != null) {
                                            arrayList20.add(uri6);
                                            j03 j03Var45 = j03.a;
                                        }
                                        i18 = i19;
                                    }
                                    j03 j03Var46 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -1051269058:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("active_view")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String string = jsonElement.toString();
                                    string.getClass();
                                    j03 j03Var47 = j03.a;
                                    str2 = string;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -982608540:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("valid_from_timestamp")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR17 = jsonElement.r();
                                    strR17.getClass();
                                    j03 j03Var48 = j03.a;
                                    str16 = strR17;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -972056451:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_source_instance_id")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR18 = jsonElement.r();
                                    strR18.getClass();
                                    j03 j03Var49 = j03.a;
                                    str8 = strR18;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -776859333:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("click_urls")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var10 = ds1.a;
                                    JsonArray jsonArrayH9 = jsonElement.h();
                                    jsonArrayH9.getClass();
                                    Iterator<JsonElement> it11 = jsonArrayH9.iterator();
                                    int i20 = 0;
                                    while (it11.hasNext()) {
                                        JsonElement next9 = it11.next();
                                        int i21 = i20 + 1;
                                        if (i20 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement10 = next9;
                                        jsonElement10.getClass();
                                        String strR19 = jsonElement10.r();
                                        strR19.getClass();
                                        Uri uri7 = Uri.parse(strR19);
                                        if (uri7 != null) {
                                            arrayList15.add(uri7);
                                            j03 j03Var50 = j03.a;
                                        }
                                        i20 = i21;
                                    }
                                    j03 j03Var51 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -544216775:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("safe_browsing")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI10 = jsonElement.i();
                                    jsonObjectI10.getClass();
                                    o93 o93VarA = e04.a(jsonObjectI10);
                                    j03 j03Var52 = j03.a;
                                    o93Var2 = o93VarA;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -437057161:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("imp_urls")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var11 = ds1.a;
                                    JsonArray jsonArrayH10 = jsonElement.h();
                                    jsonArrayH10.getClass();
                                    Iterator<JsonElement> it12 = jsonArrayH10.iterator();
                                    int i22 = 0;
                                    while (it12.hasNext()) {
                                        JsonElement next10 = it12.next();
                                        int i23 = i22 + 1;
                                        if (i22 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement11 = next10;
                                        jsonElement11.getClass();
                                        String strR20 = jsonElement11.r();
                                        strR20.getClass();
                                        Uri uri8 = Uri.parse(strR20);
                                        if (uri8 != null) {
                                            arrayList16.add(uri8);
                                            j03 j03Var53 = j03.a;
                                        }
                                        i22 = i23;
                                    }
                                    j03 j03Var54 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -404433734:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("rtb_native_required_assets")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI11 = jsonElement.i();
                                    jsonObjectI11.getClass();
                                    j03 j03Var55 = j03.a;
                                    jsonObject8 = jsonObjectI11;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -404326515:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("render_timeout_ms")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    a aVar2 = s80.b;
                                    long jS3 = u80.s(jsonElement.g(), w80.d);
                                    j03 j03Var56 = j03.a;
                                    j = jS3;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -388807511:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("content_url")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR21 = jsonElement.r();
                                    j03 j03Var57 = j03.a;
                                    str19 = strR21;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -213449460:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (str25.equals("force_disable_hardware_acceleration")) {
                                    boolean zD9 = jsonElement.d();
                                    j03 j03Var58 = j03.a;
                                    z5 = zD9;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                Splitter splitter22222222222222222222222222222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var32222222222222222222222222222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            case -213424028:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (!str25.equals("watermark")) {
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR22 = jsonElement.r();
                                    strR22.getClass();
                                    j03 j03Var59 = j03.a;
                                    str18 = strR22;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case -180214626:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList5 = arrayList25;
                                if (str25.equals("native_required_asset_viewability")) {
                                    boolean zD10 = jsonElement.d();
                                    j03 j03Var60 = j03.a;
                                    z3 = zD10;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                Splitter splitter2222222222222222222222222222222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var3222222222222222222222222222222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            case 3107:
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI12 = jsonElement.i();
                                    jsonObjectI12.getClass();
                                    vc1 vc1VarA = t94.a(jsonObjectI12, o50Var);
                                    arrayList = arrayList26;
                                    JsonObject jsonObject12 = vc1VarA.d;
                                    if (jsonObject12 != null) {
                                        arrayList2 = arrayList14;
                                        JsonArray jsonArrayE = ds1.e(jsonObject12, "slots");
                                        if (jsonArrayE != null && jsonArrayE.size() > 0) {
                                            z = true;
                                        }
                                        j03 j03Var61 = j03.a;
                                        arrayList3 = arrayList15;
                                        arrayList4 = arrayList16;
                                        vc1Var = vc1VarA;
                                        arrayList6 = arrayList33;
                                        arrayList7 = arrayList29;
                                        z16 = z;
                                        arrayList8 = arrayList27;
                                        arrayList29 = arrayList7;
                                        arrayList27 = arrayList8;
                                        arrayList16 = arrayList4;
                                        arrayList25 = arrayList5;
                                        arrayList14 = arrayList2;
                                    } else {
                                        arrayList2 = arrayList14;
                                    }
                                    z = false;
                                    j03 j03Var612 = j03.a;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    vc1Var = vc1VarA;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    z16 = z;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                                break;
                            case 3355:
                                arrayList5 = arrayList25;
                                if (!str25.equals("id")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR23 = jsonElement.r();
                                    strR23.getClass();
                                    j03 j03Var62 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str11 = strR23;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 3076010:
                                arrayList5 = arrayList25;
                                if (!str25.equals("data")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI13 = jsonElement.i();
                                    jsonObjectI13.getClass();
                                    e12Var.a = jsonObjectI13;
                                    j03 j03Var63 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 37109963:
                                arrayList5 = arrayList25;
                                if (!str25.equals("request_id")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR24 = jsonElement.r();
                                    strR24.getClass();
                                    j03 j03Var64 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str12 = strR24;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 63195984:
                                arrayList5 = arrayList25;
                                if (!str25.equals("render_test_label")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD11 = jsonElement.d();
                                    j03 j03Var65 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z12 = zD11;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 107433883:
                                arrayList5 = arrayList25;
                                if (!str25.equals("qdata")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR25 = jsonElement.r();
                                    strR25.getClass();
                                    j03 j03Var66 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str13 = strR25;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 230323073:
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_load_urls")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var12 = ds1.a;
                                    JsonArray jsonArrayH11 = jsonElement.h();
                                    jsonArrayH11.getClass();
                                    Iterator<JsonElement> it13 = jsonArrayH11.iterator();
                                    int i24 = 0;
                                    while (it13.hasNext()) {
                                        JsonElement next11 = it13.next();
                                        int i25 = i24 + 1;
                                        if (i24 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement12 = next11;
                                        jsonElement12.getClass();
                                        String strR26 = jsonElement12.r();
                                        strR26.getClass();
                                        Uri uri9 = Uri.parse(strR26);
                                        if (uri9 != null) {
                                            arrayList17.add(uri9);
                                            j03 j03Var67 = j03.a;
                                        }
                                        i24 = i25;
                                    }
                                    j03 j03Var68 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 418392395:
                                arrayList5 = arrayList25;
                                if (!str25.equals("is_closable_area_disabled")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD12 = jsonElement.d();
                                    j03 j03Var69 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z6 = zD12;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 542250332:
                                arrayList5 = arrayList25;
                                if (!str25.equals("consent_form_action_identifier")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    int iG3 = jsonElement.g();
                                    j03 j03Var70 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    i3 = iG3;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 549176928:
                                arrayList5 = arrayList25;
                                if (!str25.equals("presentation_error_timeout_ms")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    a aVar3 = s80.b;
                                    jS = u80.s(jsonElement.g(), w80.d);
                                    j03 j03Var71 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 597473788:
                                arrayList5 = arrayList25;
                                if (!str25.equals("debug_dialog_string")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR27 = jsonElement.r();
                                    strR27.getClass();
                                    j03 j03Var72 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str24 = strR27;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 639133141:
                                arrayList5 = arrayList25;
                                if (!str25.equals("response_info_extras_override")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectA = ds1.a(jsonElement);
                                    if (jsonObjectA == null) {
                                        jsonObjectA = new JsonObject();
                                    }
                                    j03 j03Var73 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    jsonObject7 = jsonObjectA;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 754887508:
                                arrayList5 = arrayList25;
                                if (!str25.equals("container_sizes")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var13 = ds1.a;
                                    JsonArray jsonArrayH12 = jsonElement.h();
                                    jsonArrayH12.getClass();
                                    Iterator<JsonElement> it14 = jsonArrayH12.iterator();
                                    int i26 = 0;
                                    while (it14.hasNext()) {
                                        JsonElement next12 = it14.next();
                                        int i27 = i26 + 1;
                                        if (i26 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement13 = next12;
                                        jsonElement13.getClass();
                                        JsonObject jsonObjectI14 = jsonElement13.i();
                                        jsonObjectI14.getClass();
                                        p2 p2VarA2 = l14.a(jsonObjectI14);
                                        if (p2VarA2 != null) {
                                            arrayList27.add(p2VarA2);
                                            j03 j03Var74 = j03.a;
                                        }
                                        i26 = i27;
                                    }
                                    j03 j03Var75 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 791122864:
                                arrayList5 = arrayList25;
                                if (!str25.equals("impression_type")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ak3 ak3Var = e2.b;
                                    int iG4 = jsonElement.g();
                                    ak3Var.getClass();
                                    e2 e2VarA = ak3.a(iG4);
                                    j03 j03Var76 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    e2Var2 = e2VarA;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 805095541:
                                arrayList5 = arrayList25;
                                if (!str25.equals("analytics_event_name_to_parameters_map")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var14 = ds1.a;
                                    JsonObject jsonObjectI15 = jsonElement.i();
                                    jsonObjectI15.getClass();
                                    Bundle bundleB = ds1.b(jsonObjectI15);
                                    j03 j03Var77 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    bundle2 = bundleB;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1010584092:
                                arrayList5 = arrayList25;
                                if (!str25.equals("transaction_id")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR28 = jsonElement.r();
                                    strR28.getClass();
                                    j03 j03Var78 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str15 = strR28;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1100650276:
                                arrayList5 = arrayList25;
                                if (!str25.equals("rewards")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    jsonElement.getClass();
                                    l63 l63VarA = ay3.a(jsonElement);
                                    j03 j03Var79 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    l63Var = l63VarA;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1141602460:
                                arrayList5 = arrayList25;
                                if (!str25.equals("adapter_response_info_key")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR29 = jsonElement.r();
                                    strR29.getClass();
                                    j03 j03Var80 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str3 = strR29;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1186014765:
                                arrayList5 = arrayList25;
                                if (!str25.equals("cache_hit_urls")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var15 = ds1.a;
                                    JsonArray jsonArrayH13 = jsonElement.h();
                                    jsonArrayH13.getClass();
                                    Iterator<JsonElement> it15 = jsonArrayH13.iterator();
                                    int i28 = 0;
                                    while (it15.hasNext()) {
                                        JsonElement next13 = it15.next();
                                        int i29 = i28 + 1;
                                        if (i28 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement14 = next13;
                                        jsonElement14.getClass();
                                        String strR30 = jsonElement14.r();
                                        strR30.getClass();
                                        Uri uri10 = Uri.parse(strR30);
                                        if (uri10 != null) {
                                            arrayList32.add(uri10);
                                            j03 j03Var81 = j03.a;
                                        }
                                        i28 = i29;
                                    }
                                    j03 j03Var82 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1303622534:
                                arrayList5 = arrayList25;
                                if (!str25.equals("preload_sort_value")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    dE = jsonElement.e();
                                    j03 j03Var83 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1320579560:
                                arrayList5 = arrayList25;
                                if (!str25.equals("base_creative_conversion_url")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR31 = jsonElement.r();
                                    j03 j03Var84 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str23 = strR31;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1321720943:
                                arrayList5 = arrayList25;
                                if (!str25.equals("allow_pub_owned_ad_view")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD13 = jsonElement.d();
                                    j03 j03Var85 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z21 = zD13;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1364100807:
                                arrayList5 = arrayList25;
                                if (!str25.equals("recursive_request_parameters")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonObject jsonObjectI16 = jsonElement.i();
                                    jsonObjectI16.getClass();
                                    j03 j03Var86 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    jsonObject9 = jsonObjectI16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1422388341:
                                arrayList5 = arrayList25;
                                if (!str25.equals("is_collapsible")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD14 = jsonElement.d();
                                    j03 j03Var87 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z7 = zD14;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1437255331:
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_source_id")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR32 = jsonElement.r();
                                    strR32.getClass();
                                    j03 j03Var88 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str6 = strR32;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1556932485:
                                arrayList5 = arrayList25;
                                if (!str25.equals("post_click_lifecycle_monitoring_duration_ms")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    a aVar4 = s80.b;
                                    jS2 = u80.s(jsonElement.g(), w80.d);
                                    j03 j03Var89 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1565514205:
                                arrayList5 = arrayList25;
                                if (!str25.equals("adapter_only_third_party_impression")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD15 = jsonElement.d();
                                    j03 j03Var90 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z19 = zD15;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1637553475:
                                arrayList5 = arrayList25;
                                if (!str25.equals("bid_response")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR33 = jsonElement.r();
                                    strR33.getClass();
                                    j03 j03Var91 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str10 = strR33;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1638957285:
                                arrayList5 = arrayList25;
                                if (!str25.equals("video_start_urls")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var16 = ds1.a;
                                    JsonArray jsonArrayH14 = jsonElement.h();
                                    jsonArrayH14.getClass();
                                    Iterator<JsonElement> it16 = jsonArrayH14.iterator();
                                    int i30 = 0;
                                    while (it16.hasNext()) {
                                        JsonElement next14 = it16.next();
                                        int i31 = i30 + 1;
                                        if (i30 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement15 = next14;
                                        jsonElement15.getClass();
                                        String strR34 = jsonElement15.r();
                                        strR34.getClass();
                                        Uri uri11 = Uri.parse(strR34);
                                        if (uri11 != null) {
                                            arrayList18.add(uri11);
                                            j03 j03Var92 = j03.a;
                                        }
                                        i30 = i31;
                                    }
                                    j03 j03Var93 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1686319423:
                                arrayList5 = arrayList25;
                                if (!str25.equals("ad_network_class_name")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR35 = jsonElement.r();
                                    strR35.getClass();
                                    j03 j03Var94 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str4 = strR35;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1688341040:
                                arrayList5 = arrayList25;
                                if (!str25.equals("video_reward_urls")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var17 = ds1.a;
                                    JsonArray jsonArrayH15 = jsonElement.h();
                                    jsonArrayH15.getClass();
                                    Iterator<JsonElement> it17 = jsonArrayH15.iterator();
                                    int i32 = 0;
                                    while (it17.hasNext()) {
                                        JsonElement next15 = it17.next();
                                        int i33 = i32 + 1;
                                        if (i32 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement16 = next15;
                                        jsonElement16.getClass();
                                        String strR36 = jsonElement16.r();
                                        strR36.getClass();
                                        Uri uri12 = Uri.parse(strR36);
                                        if (uri12 != null) {
                                            arrayList19.add(uri12);
                                            j03 j03Var95 = j03.a;
                                        }
                                        i32 = i33;
                                    }
                                    j03 j03Var96 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1799285870:
                                arrayList5 = arrayList25;
                                if (!str25.equals("use_third_party_container_height")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD16 = jsonElement.d();
                                    j03 j03Var97 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z15 = zD16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1839650832:
                                arrayList5 = arrayList25;
                                if (!str25.equals("renderers")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var18 = ds1.a;
                                    JsonArray jsonArrayH16 = jsonElement.h();
                                    jsonArrayH16.getClass();
                                    Iterator<JsonElement> it18 = jsonArrayH16.iterator();
                                    int i34 = 0;
                                    while (it18.hasNext()) {
                                        JsonElement next16 = it18.next();
                                        int i35 = i34 + 1;
                                        if (i34 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement17 = next16;
                                        jsonElement17.getClass();
                                        String strR37 = jsonElement17.r();
                                        if (strR37 != null) {
                                            arrayList14.add(strR37);
                                            j03 j03Var98 = j03.a;
                                        }
                                        i34 = i35;
                                    }
                                    j03 j03Var99 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 1875425491:
                                arrayList5 = arrayList25;
                                if (!str25.equals("is_analytics_logging_enabled")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD17 = jsonElement.d();
                                    j03 j03Var100 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z13 = zD17;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 2004337096:
                                arrayList5 = arrayList25;
                                if (!str25.equals("recursive_signal_collection")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    JsonArray jsonArrayH17 = jsonElement.h();
                                    j03 j03Var101 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    jsonArray = jsonArrayH17;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 2068142375:
                                arrayList5 = arrayList25;
                                if (!str25.equals("rule_line_external_id")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    String strR38 = jsonElement.r();
                                    strR38.getClass();
                                    j03 j03Var102 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    str17 = strR38;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 2072888499:
                                arrayList5 = arrayList25;
                                if (!str25.equals("manual_tracking_urls")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    ds1 ds1Var19 = ds1.a;
                                    JsonArray jsonArrayH18 = jsonElement.h();
                                    jsonArrayH18.getClass();
                                    Iterator<JsonElement> it19 = jsonArrayH18.iterator();
                                    int i36 = 0;
                                    while (it19.hasNext()) {
                                        JsonElement next17 = it19.next();
                                        int i37 = i36 + 1;
                                        if (i36 < 0) {
                                            tv.v();
                                        }
                                        JsonElement jsonElement18 = next17;
                                        jsonElement18.getClass();
                                        String strR39 = jsonElement18.r();
                                        strR39.getClass();
                                        Uri uri13 = Uri.parse(strR39);
                                        if (uri13 != null) {
                                            arrayList26.add(uri13);
                                            j03 j03Var103 = j03.a;
                                        }
                                        i36 = i37;
                                    }
                                    j03 j03Var104 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 2075506442:
                                arrayList5 = arrayList25;
                                if (!str25.equals("render_serially")) {
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    Splitter splitter222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                    f01.a(new b2(str25));
                                    j03 j03Var322222222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                } else {
                                    boolean zD18 = jsonElement.d();
                                    j03 j03Var105 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z11 = zD18;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                }
                            case 2117205836:
                                arrayList5 = arrayList25;
                                if (str25.equals("flow_control")) {
                                    boolean zD19 = jsonElement.d();
                                    j03 j03Var106 = j03.a;
                                    arrayList = arrayList26;
                                    arrayList2 = arrayList14;
                                    arrayList3 = arrayList15;
                                    arrayList4 = arrayList16;
                                    z17 = zD19;
                                    arrayList6 = arrayList33;
                                    arrayList7 = arrayList29;
                                    arrayList8 = arrayList27;
                                    arrayList29 = arrayList7;
                                    arrayList27 = arrayList8;
                                    arrayList16 = arrayList4;
                                    arrayList25 = arrayList5;
                                    arrayList14 = arrayList2;
                                    break;
                                }
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                Splitter splitter2222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var3222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                            default:
                                arrayList = arrayList26;
                                arrayList2 = arrayList14;
                                arrayList3 = arrayList15;
                                arrayList4 = arrayList16;
                                arrayList5 = arrayList25;
                                arrayList6 = arrayList33;
                                arrayList7 = arrayList29;
                                arrayList8 = arrayList27;
                                Splitter splitter22222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = f01.a;
                                f01.a(new b2(str25));
                                j03 j03Var32222222222222222222222222222222222222222222222222222222222222222222222222222222222222 = j03.a;
                                arrayList29 = arrayList7;
                                arrayList27 = arrayList8;
                                arrayList16 = arrayList4;
                                arrayList25 = arrayList5;
                                arrayList14 = arrayList2;
                                break;
                        }
                    }
                    arrayList15 = arrayList3;
                    arrayList33 = arrayList6;
                    arrayList26 = arrayList;
                }
                ArrayList arrayList36 = arrayList26;
                ArrayList arrayList37 = arrayList14;
                ArrayList arrayList38 = arrayList15;
                ArrayList arrayList39 = arrayList16;
                ArrayList arrayList40 = arrayList25;
                ArrayList arrayList41 = arrayList33;
                ArrayList arrayList42 = arrayList29;
                ArrayList arrayList43 = arrayList27;
                e2 e2Var3 = e2Var2;
                if (e2Var3 != e2.f) {
                    bcVar = bcVar3;
                    if (bcVar == bc.c && z19) {
                    }
                    arrayList41.replaceAll(new UnaryOperator() { // from class: fi3
                        @Override // java.util.function.Function
                        public final Object apply(Object obj) {
                            return hi3.c(e12Var, (String) obj);
                        }
                    });
                    String str27 = str6;
                    bc bcVar4 = bcVar;
                    String str28 = str2;
                    String str29 = str9;
                    JsonObject jsonObject13 = (JsonObject) e12Var.a;
                    bundle2.getClass();
                    return new i2(str28, arrayList41, jsonObject13, str3, arrayList17, str4, arrayList34, str5, str27, str7, str8, bcVar4, xcVar, str29, z21, z20, bundle2, str10, z2, arrayList32, z3, arrayList38, i, str19, arrayList43, str24, jsonObject11, z4, jsonObject10, arrayList21, arrayList22, z5, str11, e2Var3, arrayList39, vc1Var, str12, i2, z6, z7, z8, z9, z10, arrayList36, arrayList31, dg2Var2, str20, arrayList42, jS, arrayList40, str13, jsonObject9, jsonArray, arrayList37, z11, z12, j, str14, arrayList19, str15, str16, arrayList20, arrayList18, l63Var, jsonObject8, str17, o93Var2, z13, h2Var, z14, z15, str18, qb2Var, qm3Var, uo2Var, ga2Var2, dE, st2Var2, z16, z17, jS2, str21, str22, str23, jsonObject7, z18, i3, 0);
                }
                bcVar = bcVar3;
                h2Var = h2.g;
                arrayList41.replaceAll(new UnaryOperator() { // from class: fi3
                    @Override // java.util.function.Function
                    public final Object apply(Object obj) {
                        return hi3.c(e12Var, (String) obj);
                    }
                });
                String str272 = str6;
                bc bcVar42 = bcVar;
                String str282 = str2;
                String str292 = str9;
                JsonObject jsonObject132 = (JsonObject) e12Var.a;
                bundle2.getClass();
                return new i2(str282, arrayList41, jsonObject132, str3, arrayList17, str4, arrayList34, str5, str272, str7, str8, bcVar42, xcVar, str292, z21, z20, bundle2, str10, z2, arrayList32, z3, arrayList38, i, str19, arrayList43, str24, jsonObject11, z4, jsonObject10, arrayList21, arrayList22, z5, str11, e2Var3, arrayList39, vc1Var, str12, i2, z6, z7, z8, z9, z10, arrayList36, arrayList31, dg2Var2, str20, arrayList42, jS, arrayList40, str13, jsonObject9, jsonArray, arrayList37, z11, z12, j, str14, arrayList19, str15, str16, arrayList20, arrayList18, l63Var, jsonObject8, str17, o93Var2, z13, h2Var, z14, z15, str18, qb2Var, qm3Var, uo2Var, ga2Var2, dE, st2Var2, z16, z17, jS2, str21, str22, str23, jsonObject7, z18, i3, 0);
            } catch (Exception e) {
                e = e;
                List list2 = bd3.a(e, "t", e).s;
                String message = e.getMessage();
                if (message == null) {
                    message = e.getClass().getName();
                }
                list2.add(message);
                return i2Var;
            }
        } catch (Exception e2) {
            e = e2;
            i2Var = null;
        }
    }

    public static final String c(e12 e12Var, String str) {
        e12Var.getClass();
        str.getClass();
        List list = i2.J0;
        return d((JsonObject) e12Var.a, str);
    }

    public static String d(JsonObject jsonObject, String str) {
        str.getClass();
        jsonObject.getClass();
        return i2.J0.contains(str) ? ds1.a(jsonObject, "class_name", str) : str;
    }
}
