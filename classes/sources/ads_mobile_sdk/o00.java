package ads_mobile_sdk;

import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.SystemClock;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.internal.initialization.ConfigLoaderRequest;
import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonSyntaxException;
import defpackage.aw3;
import defpackage.d94;
import defpackage.ha4;
import defpackage.hc4;
import defpackage.ja4;
import defpackage.ng1;
import defpackage.z94;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class o00 extends nc1 implements defpackage.hp3 {
    public final a20 c;
    public final o20 d;
    public final Context e;
    public final ja1 f;
    public final String g;
    public final defpackage.au3 h;
    public final pn i;
    public final hf j;
    public final z94 k;
    public final d94 l;
    public final ex0 m;
    public final g83 n;
    public final g30 o;
    public final defpackage.dm3 p;
    public final o21 q;
    public final aw3 r;
    public final ng1 s;
    public boolean t;
    public long u;
    public long v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o00(a20 a20Var, o20 o20Var, Context context, ja1 ja1Var, String str, defpackage.au3 au3Var, pn pnVar, hf hfVar, z94 z94Var, d94 d94Var, ex0 ex0Var, g83 g83Var, g30 g30Var, defpackage.dm3 dm3Var, o21 o21Var, aw3 aw3Var) {
        super((s11) null, 1);
        a20Var.getClass();
        o20Var.getClass();
        context.getClass();
        ja1Var.getClass();
        str.getClass();
        au3Var.getClass();
        pnVar.getClass();
        hfVar.getClass();
        z94Var.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        g83Var.getClass();
        g30Var.getClass();
        dm3Var.getClass();
        o21Var.getClass();
        aw3Var.getClass();
        this.c = a20Var;
        this.d = o20Var;
        this.e = context;
        this.f = ja1Var;
        this.g = str;
        this.h = au3Var;
        this.i = pnVar;
        this.j = hfVar;
        this.k = z94Var;
        this.l = d94Var;
        this.m = ex0Var;
        this.n = g83Var;
        this.o = g30Var;
        this.p = dm3Var;
        this.q = o21Var;
        this.r = aw3Var;
        this.s = tg1.b(false, 1, (Object) null);
        a aVar = s80.b;
        this.u = aVar.c();
        this.v = aVar.c();
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x02fb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ja4 a(JsonObject jsonObject) {
        LinkedHashSet linkedHashSet;
        JsonArray jsonArrayE;
        boolean z;
        boolean z2;
        JsonElement jsonElementE;
        JsonElement jsonElementE2;
        JsonObject jsonObjectA;
        JsonArray jsonArrayE2;
        JsonObject jsonObjectI;
        JsonObject jsonObjectA2;
        JsonArray jsonArrayE3;
        JsonElement jsonElementE3 = jsonObject.E("status");
        if (jsonElementE3 == null || jsonElementE3.g() != 1) {
            return new m01("Response status not OK - " + jsonObject.E("status"));
        }
        List listC0 = this.m.c0();
        JsonObject jsonObjectB = ds1.b(jsonObject, "common_settings");
        ds1.a(jsonObjectB, "app_id", jsonObject.E("app_id"));
        jsonObject.K("prefetch_directive");
        jsonObject.K("persistable_banner_ad_unit_ids");
        JsonElement jsonElementE4 = null;
        JsonObject jsonObjectA3 = ds1.a(jsonObject, "exp_param", (JsonObject) null);
        if (jsonObjectA3 == null || (jsonArrayE3 = ds1.e(jsonObjectA3, "loeid")) == null) {
            linkedHashSet = new LinkedHashSet();
        } else {
            linkedHashSet = new LinkedHashSet();
            Iterator<JsonElement> it = jsonArrayE3.iterator();
            while (it.hasNext()) {
                linkedHashSet.add(it.next().r());
            }
        }
        if (!linkedHashSet.isEmpty()) {
            jsonObjectB.x("loeid", new Gson().toJsonTree(bw.v0(linkedHashSet)));
            jsonObject.K("exp_param");
        }
        if (!jsonObject.I("cache_ttl_sec")) {
            ex0 ex0Var = this.m;
            ex0Var.getClass();
            a aVar = s80.b;
            jsonObject.z("cache_ttl_sec", Long.valueOf(s80.A(((s80) ex0Var.a("gads:default_cld_ttl_secs", hc4.a(3, defpackage.w80.h, "gads:default_cld_ttl_secs", "key"), yr.l)).W())));
        }
        JsonArray jsonArrayE4 = ds1.e(jsonObject, "ad_unit_settings");
        if (jsonArrayE4 != null) {
            jsonObject.x("ad_unit_id_settings", jsonArrayE4);
            jsonObject.K("ad_unit_settings");
        }
        JsonArray jsonArrayE5 = ds1.e(jsonObject, "ad_unit_id_settings");
        if (jsonArrayE5 != null) {
            Iterator<JsonElement> it2 = jsonArrayE5.iterator();
            while (it2.hasNext()) {
                JsonElement next = it2.next();
                if (next.v()) {
                    JsonObject jsonObjectI2 = next.i();
                    jsonObjectI2.getClass();
                    JsonElement jsonElementE5 = jsonObjectI2.E("is_mediation");
                    if (ds1.a(jsonElementE5, listC0)) {
                        ds1.b(jsonObjectI2, "request_signals").x("is_mediation", jsonElementE5);
                    }
                }
            }
            ex0 ex0Var2 = this.m;
            ex0Var2.getClass();
            i12 i12Var = new i12((String) ex0Var2.a("gads:ad_manager_inventory_unit_regex", "^/(\\d+)(/.*)?$", yr.o));
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            Iterator<JsonElement> it3 = jsonArrayE5.iterator();
            while (it3.hasNext()) {
                JsonElement next2 = it3.next();
                if (next2.v()) {
                    JsonObject jsonObjectI3 = next2.i();
                    JsonElement jsonElementE6 = jsonObjectI3.E("ad_unit_id");
                    String strR = jsonElementE6 != null ? jsonElementE6.r() : null;
                    JsonElement jsonElementE7 = jsonObjectI3.E("format");
                    String strR2 = jsonElementE7 != null ? jsonElementE7.r() : null;
                    if (strR != null && strR.length() != 0 && strR2 != null && strR2.length() != 0 && i12Var.e(strR)) {
                        Object arrayList = linkedHashMap.get(strR2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            linkedHashMap.put(strR2, arrayList);
                        }
                        ((List) arrayList).add(strR);
                    }
                }
            }
            if (!linkedHashMap.isEmpty()) {
                ex0 ex0Var3 = this.m;
                ex0Var3.getClass();
                boolean zBooleanValue = ((Boolean) ex0Var3.a("gads:match_child_ad_unit_regex:enabled", Boolean.TRUE, yr.b)).booleanValue();
                JsonObject jsonObject2 = new JsonObject();
                for (Map.Entry entry : linkedHashMap.entrySet()) {
                    String str = (String) entry.getKey();
                    List list = (List) entry.getValue();
                    JsonArray jsonArray = new JsonArray();
                    for (String str2 : bw.p0(list, new ha4())) {
                        JsonArray jsonArray2 = new JsonArray();
                        jsonArray2.y(a(str2, zBooleanValue));
                        JsonObject jsonObject3 = new JsonObject();
                        jsonObject3.x("including", jsonArray2);
                        jsonObject3.x("excluding", new JsonArray());
                        jsonObject3.B("effective_ad_unit_id", str2);
                        jsonArray.x(jsonObject3);
                    }
                    jsonObject2.x(str, jsonArray);
                }
                jsonObject.x("ad_unit_patterns", jsonObject2);
            }
        }
        JsonObject jsonObjectB2 = ds1.b(ds1.b(jsonObject, "initializer_settings"), "config");
        ex0 ex0Var4 = this.m;
        ex0Var4.getClass();
        List listO = tv.o(new String[]{"GADMediationAdapterAdColony", "GADMAdapterAdColony", "com.google.ads.mediation.adcolony.AdColonyMediationAdapter", "com.jirbo.adcolony.AdColonyAdapter"});
        listO.getClass();
        Iterator it4 = ((List) ex0Var4.a("gads:ad_colony_adapters_name_list_for_cld", listO, yr.g)).iterator();
        while (it4.hasNext()) {
            JsonObject jsonObjectA4 = ds1.a(jsonObjectB2, (String) it4.next(), (JsonObject) null);
            if (jsonObjectA4 != null && (jsonArrayE2 = ds1.e(jsonObjectA4, "data")) != null) {
                JsonArray jsonArray3 = new JsonArray();
                Iterator<JsonElement> it5 = jsonArrayE2.iterator();
                while (it5.hasNext()) {
                    JsonElement next3 = it5.next();
                    if (next3.v() && (jsonObjectA2 = ds1.a((jsonObjectI = next3.i()), "data", (JsonObject) null)) != null) {
                        ds1.a(jsonObjectA2, "zone_ids", jsonObjectA2.E("zone_id"));
                        ds1.a(jsonObjectA2, "zone_id", jsonObjectA2.E("zone_ids"));
                        if (jsonObjectA2.I("zone_id") && jsonObjectA2.I("zone_ids") && jsonObjectA2.I("app_id")) {
                            jsonArray3.x(jsonObjectI);
                        }
                    }
                }
                jsonObjectA4.x("data", jsonArray3);
            }
        }
        JsonArray jsonArrayE6 = ds1.e(jsonObject, "publisher_permissions");
        jsonObject.K("publisher_permissions");
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        boolean z3 = jsonArrayE6 != null && jsonArrayE6.size() > 0;
        if (jsonArrayE6 == null) {
            jsonArrayE6 = new JsonArray();
        }
        Iterator<JsonElement> it6 = jsonArrayE6.iterator();
        while (it6.hasNext()) {
            JsonElement next4 = it6.next();
            if (next4.v()) {
                JsonObject jsonObjectI4 = next4.i();
                if (z3) {
                    ds1 ds1Var = ds1.a;
                    z3 = ds1.a(jsonObjectI4.E("eoid_enabled"), listC0);
                    JsonElement jsonElementE8 = jsonObjectI4.E("platform");
                    String strR3 = jsonElementE8 != null ? jsonElementE8.r() : null;
                    if (strR3 != null) {
                        ds1 ds1Var2 = ds1.a;
                        if (ds1.a(jsonObjectI4.E("same_app_key_opt_out"), listC0)) {
                            arrayList2.add(strR3);
                        }
                        if (ds1.a(jsonObjectI4.E("same_app_key_p13n_disabled"), listC0)) {
                            arrayList3.add(strR3);
                        }
                    }
                }
            }
        }
        jsonObjectB.y("eoid_opt_in", Boolean.valueOf(z3));
        if (!arrayList2.isEmpty()) {
            jsonObjectB.x("same_app_key_opt_out_platforms", new Gson().toJsonTree(arrayList2));
        }
        if (!arrayList3.isEmpty()) {
            jsonObjectB.x("same_app_key_p13n_disabled_platforms", new Gson().toJsonTree(arrayList3));
        }
        JsonObject jsonObjectA5 = ds1.a(jsonObject, "platform_settings", (JsonObject) null);
        jsonObject.K("platform_settings");
        if (jsonObjectA5 != null && (jsonObjectA = ds1.a(jsonObjectA5, "ga_settings", (JsonObject) null)) != null) {
            jsonElementE4 = jsonObjectA.E("gmp_app_id");
        }
        ds1.a(jsonObjectB, "gmp_app_id", jsonElementE4);
        jsonObject.K("odf_settings");
        JsonArray jsonArrayE7 = ds1.e(jsonObject, "signal_adapters");
        if ((jsonArrayE7 == null || jsonArrayE7.size() == 0) && (jsonArrayE = ds1.e(jsonObject, "adapter_settings")) != null && jsonArrayE.size() > 0) {
            jsonArrayE7 = new JsonArray();
            Iterator<JsonElement> it7 = jsonArrayE.iterator();
            while (it7.hasNext()) {
                JsonElement next5 = it7.next();
                if (next5.v()) {
                    JsonObject jsonObjectI5 = next5.i();
                    JsonObject jsonObject4 = new JsonObject();
                    ds1 ds1Var3 = ds1.a;
                    ds1.a(jsonObject4, "adapter_class_name", jsonObjectI5.E("adapter_class_name"));
                    JsonArray jsonArrayE8 = ds1.e(jsonObjectI5, "permission_set");
                    if (jsonArrayE8 != null) {
                        Iterator<JsonElement> it8 = jsonArrayE8.iterator();
                        while (it8.hasNext()) {
                            JsonElement next6 = it8.next();
                            if (next6.v() && ((jsonElementE2 = next6.i().E("collect_secure_signals")) == null || !jsonElementE2.d())) {
                                z = false;
                                break;
                            }
                        }
                        z = true;
                        jsonObject4.y("collect_signals", Boolean.valueOf(z));
                        Iterator<JsonElement> it9 = jsonArrayE8.iterator();
                        while (it9.hasNext()) {
                            JsonElement next7 = it9.next();
                            if (!next7.v() || ((jsonElementE = next7.i().E("enable_rendering")) != null && jsonElementE.d())) {
                            }
                            z2 = false;
                        }
                        z2 = true;
                        jsonObject4.y("keep_for_rendering", Boolean.valueOf(z2));
                    }
                    jsonArrayE7.x(jsonObject4);
                }
            }
            jsonObject.x("signal_adapters", jsonArrayE7);
        }
        if (jsonArrayE7 != null && jsonArrayE7.size() != 0) {
            JsonArray jsonArray4 = new JsonArray();
            Iterator<JsonElement> it10 = jsonArrayE7.iterator();
            while (it10.hasNext()) {
                JsonElement next8 = it10.next();
                if (next8.v()) {
                    JsonObject jsonObjectI6 = next8.i();
                    ds1 ds1Var4 = ds1.a;
                    if (!ds1.a(jsonObjectI6.E("keep_for_rendering"), listC0)) {
                        jsonArray4.x(jsonObjectI6);
                    }
                }
            }
            jsonObject.x("signal_adapters", jsonArray4);
        }
        JsonObject jsonObject5 = new JsonObject();
        jsonObject5.y("isSuccessful", Boolean.TRUE);
        jsonObject5.B("appSettingsJson", jsonObject.toString());
        jsonObject5.B("errorReason", RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        return new q01(jsonObject5);
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x0074, code lost:
    
        if (r10 == r1) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:8:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(ConfigLoaderRequest configLoaderRequest, r10 r10Var) {
        f00 f00Var;
        if (r10Var instanceof f00) {
            f00Var = (f00) r10Var;
            int i = f00Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                f00Var.e = i - Integer.MIN_VALUE;
            } else {
                f00Var = new f00(this, r10Var);
            }
        }
        f00 f00Var2 = f00Var;
        Object objA = f00Var2.c;
        Object objF = xz0.f();
        int i2 = f00Var2.e;
        if (i2 == 0) {
            n32.b(objA);
            f00Var2.a = this;
            f00Var2.b = configLoaderRequest;
            f00Var2.e = 1;
            objA = a(configLoaderRequest, (r10) f00Var2);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            this = f00Var2.a;
            n32.b(objA);
            ja4 ja4Var = (ja4) objA;
            if (ja4Var instanceof i01) {
                return (i01) ja4Var;
            }
            ja4Var.getClass();
            p53 p53Var = ((h81) ((q01) ja4Var).b).d;
            try {
                JsonObject jsonObject = (JsonObject) new Gson().fromJson(p53Var != null ? p53.a(p53Var) : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED, JsonObject.class);
                return jsonObject == null ? new m01("Failed to parse CLD response.", kk1.a) : this.a(jsonObject);
            } catch (JsonSyntaxException unused) {
                return new m01("Failed to parse CLD response.", kk1.a);
            }
        }
        configLoaderRequest = f00Var2.b;
        this = f00Var2.a;
        n32.b(objA);
        ja4 ja4Var2 = (ja4) objA;
        if (ja4Var2 instanceof i01) {
            return (i01) ja4Var2;
        }
        ja4Var2.getClass();
        f81 f81Var = (f81) ((q01) ja4Var2).b;
        defpackage.dm3 dm3Var = this.p;
        f00Var2.a = this;
        f00Var2.b = configLoaderRequest;
        f00Var2.e = 2;
        objA = defpackage.dm3.b(dm3Var, f81Var, null, false, f00Var2, 30);
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        o20 o20Var = this.d;
        l00 l00Var = new l00(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(l00Var, null), 2, (Object) null);
        return new q01(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(o00 o00Var, r10 r10Var) {
        e00 e00Var;
        ng1 ng1Var;
        long jElapsedRealtime;
        if (r10Var instanceof e00) {
            e00Var = (e00) r10Var;
            int i = e00Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                e00Var.e = i - Integer.MIN_VALUE;
            } else {
                e00Var = new e00(o00Var, r10Var);
            }
        }
        Object obj = e00Var.c;
        Object objF = xz0.f();
        int i2 = e00Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = o00Var.s;
            e00Var.a = o00Var;
            e00Var.b = ng1Var;
            e00Var.e = 1;
            if (ng1Var.c(null, e00Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = e00Var.b;
            o00 o00Var2 = e00Var.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            o00Var = o00Var2;
        }
        try {
            if (s80.s(o00Var.v, s80.b.c())) {
                jElapsedRealtime = 0;
            } else {
                o00Var.l.getClass();
                jElapsedRealtime = SystemClock.elapsedRealtime() - s80.y(o00Var.v);
            }
            return fn.d(jElapsedRealtime);
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, r10 r10Var) {
        n00 n00Var;
        if (r10Var instanceof n00) {
            n00Var = (n00) r10Var;
            int i = n00Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                n00Var.e = i - Integer.MIN_VALUE;
            } else {
                n00Var = new n00(this, r10Var);
            }
        }
        Object obj = n00Var.c;
        Object objF = xz0.f();
        int i2 = n00Var.e;
        if (i2 == 0) {
            n32.b(obj);
            ex0 ex0Var = this.m;
            ex0Var.getClass();
            a aVar = s80.b;
            long jW = ((s80) ex0Var.a("gads:cld_fetch_delay_on_cache_hit", hc4.a(60, defpackage.w80.e, "gads:cld_fetch_delay_on_cache_hit", "key"), yr.l)).W();
            n00Var.a = this;
            n00Var.b = str;
            n00Var.e = 1;
            if (t50.b(jW, n00Var) != objF) {
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        str = n00Var.b;
        this = n00Var.a;
        n32.b(obj);
        n00Var.a = null;
        n00Var.b = null;
        n00Var.e = 2;
        Object objG = zn.g(this.c, new g00(this, false, str, null), n00Var);
        return objG == objF ? objF : objG;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0087, code lost:
    
        if (r14 >= 0) goto L19;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x00c6, code lost:
    
        if (t50.b(r5, r0) != r1) goto L13;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:33:0x00c6 -> B:13:0x0038). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(o00 o00Var, ConfigLoaderRequest configLoaderRequest, r10 r10Var) {
        b00 b00Var;
        int i;
        int iIntValue;
        long jW;
        int i2;
        int i3;
        o00 o00Var2;
        long j;
        ConfigLoaderRequest configLoaderRequest2;
        ja4 ja4Var;
        o00Var.getClass();
        if (r10Var instanceof b00) {
            b00Var = (b00) r10Var;
            int i4 = b00Var.h;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                b00Var.h = i4 - Integer.MIN_VALUE;
            } else {
                b00Var = new b00(o00Var, r10Var);
            }
        }
        Object obj = b00Var.f;
        Object objF = xz0.f();
        int i5 = b00Var.h;
        if (i5 != 0) {
            if (i5 == 1) {
                i3 = b00Var.d;
                j = b00Var.e;
                i2 = b00Var.c;
                configLoaderRequest2 = b00Var.b;
                o00Var2 = b00Var.a;
                n32.b(obj);
                ja4Var = (ja4) obj;
                if (ja4Var instanceof q01) {
                    b00Var.a = o00Var2;
                    b00Var.b = configLoaderRequest2;
                    b00Var.c = i2;
                    b00Var.e = j;
                    b00Var.d = i3;
                    b00Var.h = 2;
                }
                return ja4Var;
            }
            if (i5 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            i3 = b00Var.d;
            j = b00Var.e;
            i2 = b00Var.c;
            configLoaderRequest2 = b00Var.b;
            o00Var2 = b00Var.a;
            n32.b(obj);
            iIntValue = i2;
            configLoaderRequest = configLoaderRequest2;
            long jQ = s80.Q(j, 3);
            if (i3 != iIntValue) {
                i = i3 + 1;
                o00Var = o00Var2;
                jW = jQ;
                b00Var.a = o00Var;
                b00Var.b = configLoaderRequest;
                b00Var.c = iIntValue;
                b00Var.e = jW;
                b00Var.d = i;
                b00Var.h = 1;
                Object objB = o00Var.b(configLoaderRequest, (r10) b00Var);
                if (objB != objF) {
                    long j2 = jW;
                    o00Var2 = o00Var;
                    i3 = i;
                    j = j2;
                    configLoaderRequest2 = configLoaderRequest;
                    i2 = iIntValue;
                    obj = objB;
                    ja4Var = (ja4) obj;
                    if ((ja4Var instanceof q01) || ((ja4Var instanceof i01) && (!configLoaderRequest2.c || i3 == i2))) {
                        return ja4Var;
                    }
                    b00Var.a = o00Var2;
                    b00Var.b = configLoaderRequest2;
                    b00Var.c = i2;
                    b00Var.e = j;
                    b00Var.d = i3;
                    b00Var.h = 2;
                }
                return objF;
            }
            return new m01("Failed to successfully fetch app settings after all retries.", kk1.a);
        }
        n32.b(obj);
        ex0 ex0Var = o00Var.m;
        i = 0;
        iIntValue = ((Number) ex0Var.a("gads:cld_request_retries", defpackage.hh3.a(ex0Var, "gads:cld_request_retries", "key", 0), yr.f)).intValue();
        ex0 ex0Var2 = o00Var.m;
        ex0Var2.getClass();
        a aVar = s80.b;
        jW = ((s80) ex0Var2.a("gads:cld_request_throttle_interval_ms", hc4.a(5, defpackage.w80.e, "gads:cld_request_throttle_interval_ms", "key"), yr.j)).W();
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0016  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(o00 o00Var, r10 r10Var) {
        m00 m00Var;
        o00Var.getClass();
        if (r10Var instanceof m00) {
            m00Var = (m00) r10Var;
            int i = m00Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                m00Var.d = i - Integer.MIN_VALUE;
            } else {
                m00Var = new m00(o00Var, r10Var);
            }
        }
        Object objC = m00Var.b;
        Object objF = xz0.f();
        int i2 = m00Var.d;
        if (i2 == 0) {
            n32.b(objC);
            if (o00Var.t) {
                return fn.a(false);
            }
            pn pnVar = o00Var.i;
            m00Var.a = o00Var;
            m00Var.d = 1;
            pnVar.getClass();
            objC = pn.c(pnVar, m00Var);
            if (objC == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o00Var = m00Var.a;
            n32.b(objC);
        }
        if (((Boolean) objC).booleanValue()) {
            return fn.a(false);
        }
        long j = o00Var.u;
        a aVar = s80.b;
        if (!s80.s(j, aVar.c())) {
            o00Var.l.getClass();
            long jN = s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), o00Var.u);
            ex0 ex0Var = o00Var.m;
            ex0Var.getClass();
            if (s80.o(jN, ((s80) ex0Var.a("gads:fetch_app_settings_using_cld:throttle_interval_ms", hc4.a(5, defpackage.w80.e, "gads:fetch_app_settings_using_cld:throttle_interval_ms", "key"), yr.j)).W()) < 0) {
                return fn.a(false);
            }
        }
        if (!s80.s(o00Var.v, aVar.c())) {
            o00Var.l.getClass();
            long jN2 = s80.N(u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d), o00Var.v);
            ex0 ex0Var2 = o00Var.m;
            ex0Var2.getClass();
            if (s80.o(jN2, ((s80) ex0Var2.a("gads:fetch_app_settings_using_cld:refresh_interval_ms", hc4.a(2, defpackage.w80.g, "gads:fetch_app_settings_using_cld:refresh_interval_ms", "key"), yr.j)).W()) < 0) {
                return fn.a(false);
            }
        }
        return fn.a(true);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ConfigLoaderRequest configLoaderRequest, r10 r10Var) {
        vz vzVar;
        String str;
        o00 o00Var;
        e81 e81Var;
        if (r10Var instanceof vz) {
            vzVar = (vz) r10Var;
            int i = vzVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                vzVar.f = i - Integer.MIN_VALUE;
            } else {
                vzVar = new vz(this, r10Var);
            }
        }
        Object obj = vzVar.d;
        Object objF = xz0.f();
        int i2 = vzVar.f;
        if (i2 == 0) {
            n32.b(obj);
            if (this.q.d()) {
                str = "https://mediation.goog";
            } else {
                str = "https://googleads.g.doubleclick.net";
            }
            e81 e81VarB = new e81().b(str.concat("/getconfig/pubsetting")).b("app_name", configLoaderRequest.d).b("eid", configLoaderRequest.g).b("js", configLoaderRequest.f);
            Integer num = configLoaderRequest.e;
            if (num != null) {
                e81VarB.b("vnm", String.valueOf(num.intValue()));
            }
            if1 if1Var = (if1) this.r.get();
            vzVar.a = this;
            vzVar.b = configLoaderRequest;
            vzVar.c = e81VarB;
            vzVar.f = 1;
            Object objV = if1Var.v(vzVar);
            if (objV == objF) {
                return objF;
            }
            o00Var = this;
            e81Var = e81VarB;
            obj = objV;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            e81Var = vzVar.c;
            configLoaderRequest = vzVar.b;
            o00Var = vzVar.a;
            n32.b(obj);
        }
        if (((Boolean) obj).booleanValue()) {
            e81Var.b("aie", "1");
        }
        String str2 = configLoaderRequest.a;
        String str3 = configLoaderRequest.b;
        defpackage.wc1 wc1VarC = i12.c(new i12(o00Var.m.e()), str2, 0, 2, (Object) null);
        if (wc1VarC != null && wc1VarC.b().size() > 2) {
            String strE = dt.CLIENT.e();
            strE.getClass();
            e81Var.b(strE, (String) wc1VarC.b().get(1));
            e81Var.b("admob_appcc", (String) wc1VarC.b().get(2));
            return new q01(e81Var.a());
        }
        defpackage.wc1 wc1VarC2 = i12.c(new i12(o00Var.m.c()), str2, 0, 2, (Object) null);
        if (wc1VarC2 != null && wc1VarC2.b().size() > 2) {
            e81Var.b("iu", (String) wc1VarC2.b().get(1));
            e81Var.b("msid", (String) wc1VarC2.b().get(2));
            return new q01(e81Var.a());
        }
        if (str3 != null) {
            defpackage.wc1 wc1VarC3 = i12.c(new i12(o00Var.m.d()), str3, 0, 2, (Object) null);
            if (wc1VarC3 != null && wc1VarC3.b().size() > 2) {
                e81Var.b("client", (String) wc1VarC3.b().get(1));
                e81Var.b("slotname", (String) wc1VarC3.b().get(2));
                return new q01(e81Var.a());
            }
            return new m01("No ad unit id match found.", kk1.b);
        }
        return new m01("No client id found.", kk1.b);
    }

    public final String a(String str) {
        String strO = this.m.o();
        StringBuilder sb = new StringBuilder();
        int length = str.length();
        for (int i = 0; i < length; i++) {
            char cCharAt = str.charAt(i);
            if (es2.Q(strO, cCharAt, false, 2, (Object) null)) {
                String string = Integer.toString(cCharAt, xs.a(16));
                string.getClass();
                sb.append("\\x{" + string + "}");
            } else {
                sb.append(cCharAt);
            }
        }
        return sb.toString();
    }

    /* JADX WARN: Code restructure failed: missing block: B:40:0x00b4, code lost:
    
        if (ads_mobile_sdk.pn.a(r4, r0, r10, r2) != r3) goto L42;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(nm0 nm0Var, r10 r10Var) {
        wz wzVar;
        o00 o00Var;
        ng1 ng1Var;
        JsonObject jsonObject;
        o00 o00Var2 = this;
        if (r10Var instanceof wz) {
            wzVar = (wz) r10Var;
            int i = wzVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                wzVar.f = i - Integer.MIN_VALUE;
            } else {
                wzVar = new wz(o00Var2, r10Var);
            }
        }
        Object objInvoke = wzVar.d;
        Object objF = xz0.f();
        int i2 = wzVar.f;
        try {
            if (i2 == 0) {
                n32.b(objInvoke);
                wzVar.a = o00Var2;
                wzVar.f = 1;
                objInvoke = nm0Var.invoke(wzVar);
                if (objInvoke == objF) {
                }
                return objF;
            }
            if (i2 == 1) {
                o00Var2 = wzVar.a;
                n32.b(objInvoke);
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    o00Var2 = wzVar.a;
                    n32.b(objInvoke);
                    o20 o20Var = o00Var2.d;
                    xz xzVar = new xz(o00Var2, null);
                    sb0 sb0Var = sb0.a;
                    o20Var.getClass();
                    sb0Var.getClass();
                    zn.d(o20Var, sb0Var, (s20) null, new ws3(xzVar, null), 2, (Object) null);
                    return fn.a(true);
                }
                ng1 ng1Var2 = wzVar.c;
                JsonObject jsonObject2 = wzVar.b;
                o00Var = wzVar.a;
                try {
                    n32.b(objInvoke);
                    jsonObject = jsonObject2;
                    ng1Var = ng1Var2;
                    o00Var2 = o00Var;
                    try {
                        a aVar = s80.b;
                        o00Var2.l.getClass();
                        o00Var2.v = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                        j03 j03Var = j03.a;
                        ng1Var.b(null);
                        pn pnVar = o00Var2.i;
                        o00Var2.l.getClass();
                        long jCurrentTimeMillis = System.currentTimeMillis();
                        wzVar.a = o00Var2;
                        wzVar.b = null;
                        wzVar.c = null;
                        wzVar.f = 3;
                        pnVar.getClass();
                    } catch (Throwable th) {
                        ng1Var.b(null);
                        throw th;
                    }
                } catch (Exception e) {
                    e = e;
                    rr3 rr3VarA = hs3.a();
                    rr3VarA.e().m = false;
                    rr3VarA.a(e);
                    ((as3) o00Var.k).a("ConfigLoader.executeCldFetch", (Throwable) e);
                    o00Var2 = o00Var;
                    o20 o20Var2 = o00Var2.d;
                    yz yzVar = new yz(o00Var2, null);
                    sb0 sb0Var2 = sb0.a;
                    o20Var2.getClass();
                    sb0Var2.getClass();
                    zn.d(o20Var2, sb0Var2, (s20) null, new ws3(yzVar, null), 2, (Object) null);
                    return fn.a(false);
                }
            }
            JsonObject jsonObject3 = (JsonObject) objInvoke;
            if (jsonObject3 != null) {
                ng1 ng1Var3 = o00Var2.s;
                wzVar.a = o00Var2;
                wzVar.b = jsonObject3;
                wzVar.c = ng1Var3;
                wzVar.f = 2;
                if (ng1Var3.c(null, wzVar) != objF) {
                    ng1Var = ng1Var3;
                    jsonObject = jsonObject3;
                    a aVar2 = s80.b;
                    o00Var2.l.getClass();
                    o00Var2.v = u80.t(SystemClock.elapsedRealtime(), defpackage.w80.d);
                    j03 j03Var2 = j03.a;
                    ng1Var.b(null);
                    pn pnVar2 = o00Var2.i;
                    o00Var2.l.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    wzVar.a = o00Var2;
                    wzVar.b = null;
                    wzVar.c = null;
                    wzVar.f = 3;
                    pnVar2.getClass();
                }
                return objF;
            }
        } catch (Exception e2) {
            e = e2;
            o00Var = o00Var2;
            rr3 rr3VarA2 = hs3.a();
            rr3VarA2.e().m = false;
            rr3VarA2.a(e);
            ((as3) o00Var.k).a("ConfigLoader.executeCldFetch", (Throwable) e);
            o00Var2 = o00Var;
            o20 o20Var22 = o00Var2.d;
            yz yzVar2 = new yz(o00Var2, null);
            sb0 sb0Var22 = sb0.a;
            o20Var22.getClass();
            sb0Var22.getClass();
            zn.d(o20Var22, sb0Var22, (s20) null, new ws3(yzVar2, null), 2, (Object) null);
            return fn.a(false);
        }
        o20 o20Var222 = o00Var2.d;
        yz yzVar22 = new yz(o00Var2, null);
        sb0 sb0Var222 = sb0.a;
        o20Var222.getClass();
        sb0Var222.getClass();
        zn.d(o20Var222, sb0Var222, (s20) null, new ws3(yzVar22, null), 2, (Object) null);
        return fn.a(false);
    }

    @Override // defpackage.hp3
    public final Object a(BaseRequest baseRequest, r10 r10Var) {
        return a(this, baseRequest, r10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(o00 o00Var, BaseRequest baseRequest, r10 r10Var) {
        h00 h00Var;
        if (r10Var instanceof h00) {
            h00Var = (h00) r10Var;
            int i = h00Var.c;
            if ((i & Integer.MIN_VALUE) != 0) {
                h00Var.c = i - Integer.MIN_VALUE;
            } else {
                h00Var = new h00(o00Var, r10Var);
            }
        }
        Object objB = h00Var.a;
        Object objF = xz0.f();
        int i2 = h00Var.c;
        if (i2 == 0) {
            n32.b(objB);
            String strS = baseRequest.s();
            h00Var.c = 1;
            objB = o00Var.b(strS, (r10) h00Var);
            if (objB == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objB);
        }
        ((Boolean) objB).getClass();
        return j03.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final Object a(o00 o00Var, boolean z, String str, r10 r10Var) {
        zz zzVar;
        String strC;
        Integer numValueOf;
        boolean z2;
        ex0 ex0Var;
        ApplicationInfo applicationInfo;
        boolean zBooleanValue;
        o00 o00Var2;
        boolean z3;
        ng1 ng1Var;
        o00 o00Var3 = o00Var;
        o00Var3.getClass();
        if (r10Var instanceof zz) {
            zzVar = (zz) r10Var;
            int i = zzVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                zzVar.f = i - Integer.MIN_VALUE;
            } else {
                zzVar = new zz(o00Var3, r10Var);
            }
        }
        zz zzVar2 = zzVar;
        Object objA = zzVar2.d;
        Object objF = xz0.f();
        int i2 = zzVar2.f;
        try {
            if (i2 == 0) {
                n32.b(objA);
                InitializationConfig initializationConfigA = o00Var3.f.a();
                if (initializationConfigA == null || (strC = initializationConfigA.c()) == null) {
                    strC = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
                }
                String packageName = o00Var3.e.getPackageName();
                packageName.getClass();
                try {
                    applicationInfo = o00Var3.e.getApplicationInfo();
                } catch (PackageManager.NameNotFoundException unused) {
                }
                if (applicationInfo != null) {
                    numValueOf = Integer.valueOf(o00Var3.e.getPackageManager().getPackageInfo(applicationInfo.packageName, 0).versionCode);
                    z2 = z;
                    ConfigLoaderRequest configLoaderRequest = new ConfigLoaderRequest(strC, str, z2, packageName, numValueOf, o00Var3.g, o00Var3.m.s.c());
                    JsonObject jsonObjectI = new Gson().toJsonTree(configLoaderRequest).i();
                    ex0Var = o00Var3.m;
                    ex0Var.getClass();
                    if (!((Boolean) ex0Var.a("gads:fetch_cld_in_native:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                    }
                } else {
                    numValueOf = null;
                    z2 = z;
                    ConfigLoaderRequest configLoaderRequest2 = new ConfigLoaderRequest(strC, str, z2, packageName, numValueOf, o00Var3.g, o00Var3.m.s.c());
                    JsonObject jsonObjectI2 = new Gson().toJsonTree(configLoaderRequest2).i();
                    ex0Var = o00Var3.m;
                    ex0Var.getClass();
                    if (!((Boolean) ex0Var.a("gads:fetch_cld_in_native:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                        zzVar2.a = o00Var3;
                        zzVar2.c = z2;
                        zzVar2.f = 1;
                        objA = o00Var3.a((nm0) new d00(o00Var3, configLoaderRequest2, null), (r10) zzVar2);
                        if (objA == objF) {
                            return objF;
                        }
                        zBooleanValue = ((Boolean) objA).booleanValue();
                    } else {
                        jsonObjectI2.getClass();
                        zzVar2.a = o00Var3;
                        zzVar2.c = z2;
                        zzVar2.f = 2;
                        objA = o00Var3.a((nm0) new c00(o00Var3, jsonObjectI2, null), (r10) zzVar2);
                        if (objA == objF) {
                            return objF;
                        }
                        zBooleanValue = ((Boolean) objA).booleanValue();
                    }
                }
            } else if (i2 == 1) {
                boolean z4 = zzVar2.c;
                o00 o00Var4 = zzVar2.a;
                n32.b(objA);
                z2 = z4;
                o00Var3 = o00Var4;
                zBooleanValue = ((Boolean) objA).booleanValue();
            } else {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    z3 = zzVar2.c;
                    ng1Var = zzVar2.b;
                    o00Var2 = zzVar2.a;
                    n32.b(objA);
                    o00Var2.t = false;
                    j03 j03Var = j03.a;
                    ng1Var.b(null);
                    return fn.a(z3);
                }
                boolean z5 = zzVar2.c;
                o00 o00Var5 = zzVar2.a;
                n32.b(objA);
                z2 = z5;
                o00Var3 = o00Var5;
                zBooleanValue = ((Boolean) objA).booleanValue();
            }
            o00Var2.t = false;
            j03 j03Var2 = j03.a;
            ng1Var.b(null);
            return fn.a(z3);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
        o00Var2 = o00Var3;
        z3 = zBooleanValue;
        ex0 ex0Var2 = o00Var2.m;
        if ((ex0Var2.w || ex0Var2.x > 0.0d) && z3 && !z2) {
            o20 o20Var = o00Var2.d;
            a00 a00Var = new a00(o00Var2, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(a00Var, null), 2, (Object) null);
        }
        ng1Var = o00Var2.s;
        zzVar2.a = o00Var2;
        zzVar2.b = ng1Var;
        zzVar2.c = z3;
        zzVar2.f = 3;
        if (ng1Var.c(null, zzVar2) == objF) {
            return objF;
        }
    }

    public final String a(String str, boolean z) {
        str.getClass();
        String strA = a(str);
        String string = "^" + strA + "/?$";
        String string2 = "^" + strA + "/(//)*[^/]";
        if (z) {
            i12 i12Var = new i12("\\d+");
            defpackage.wc1 wc1VarC = i12.c(i12Var, string, 0, 2, (Object) null);
            if (wc1VarC != null) {
                string = es2.z0(string, wc1VarC.d(), wc1VarC.getValue() + "(,\\d+)?").toString();
            }
            defpackage.wc1 wc1VarC2 = i12.c(i12Var, string2, 0, 2, (Object) null);
            if (wc1VarC2 != null) {
                string2 = es2.z0(string2, wc1VarC2.d(), wc1VarC2.getValue() + "(,\\d+)?").toString();
            }
        }
        return ((Object) string) + "|" + ((Object) string2);
    }
}
