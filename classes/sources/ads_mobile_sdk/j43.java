package ads_mobile_sdk;

import ads_mobile_sdk.yh1;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdSizeBundle;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AdapterVersionData;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.AppStats;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.QualitySignals;
import com.google.android.libraries.ads.mobile.sdk.internal.signals.Signals;
import com.google.android.libraries.ads.mobile.sdk.internal.util.AndroidBundleTypeAdapterFactory;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.common.base.Splitter;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import defpackage.bn3;
import defpackage.cn1;
import defpackage.ja4;
import defpackage.la4;
import defpackage.ne4;
import defpackage.z94;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.CancellationException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class j43 {
    public final ex0 a;
    public final g30 b;
    public final z94 c;
    public final at d;
    public final Optional e;
    public final j40 f;
    public final defpackage.au3 g;
    public final int h;
    public final Context i;
    public String j;
    public boolean k;
    public boolean l;
    public boolean m;
    public final LinkedHashSet n;
    public final LinkedHashSet o;
    public final LinkedHashMap p;
    public Map q;
    public final LinkedHashMap r;
    public final Gson s;
    public Signals t;
    public JsonObject u;
    public final JsonObject v;
    public final LinkedHashMap w;

    public j43(ex0 ex0Var, g30 g30Var, z94 z94Var, at atVar, Optional optional, j40 j40Var, defpackage.au3 au3Var, int i, Context context) {
        ex0Var.getClass();
        g30Var.getClass();
        z94Var.getClass();
        atVar.getClass();
        optional.getClass();
        j40Var.getClass();
        au3Var.getClass();
        context.getClass();
        this.a = ex0Var;
        this.b = g30Var;
        this.c = z94Var;
        this.d = atVar;
        this.e = optional;
        this.f = j40Var;
        this.g = au3Var;
        this.h = i;
        this.i = context;
        this.j = "https://googleads.g.doubleclick.net/mads/gma";
        this.n = new LinkedHashSet();
        this.o = new LinkedHashSet();
        this.p = new LinkedHashMap();
        this.r = new LinkedHashMap();
        this.s = new GsonBuilder().registerTypeAdapterFactory(new AndroidBundleTypeAdapterFactory()).create();
        this.v = new JsonObject();
        this.w = new LinkedHashMap();
    }

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:136:0x037f A[Catch: all -> 0x0048, TRY_LEAVE, TryCatch #3 {all -> 0x0048, blocks: (B:16:0x0043, B:133:0x0379, B:134:0x037b, B:136:0x037f, B:23:0x005b, B:124:0x0336, B:26:0x006a, B:112:0x0306, B:29:0x0079, B:72:0x01bb), top: B:173:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:143:0x0394 A[Catch: all -> 0x03a0, TryCatch #0 {all -> 0x03a0, blocks: (B:141:0x038d, B:143:0x0394, B:145:0x0398, B:147:0x039c, B:150:0x03a3, B:152:0x03a7, B:154:0x03ab, B:156:0x03af, B:157:0x03b0, B:158:0x03b5, B:159:0x03b6, B:160:0x03bd, B:161:0x03be, B:162:0x03c5, B:163:0x03c6), top: B:168:0x038d }] */
    /* JADX WARN: Removed duplicated region for block: B:163:0x03c6 A[Catch: all -> 0x03a0, TRY_LEAVE, TryCatch #0 {all -> 0x03a0, blocks: (B:141:0x038d, B:143:0x0394, B:145:0x0398, B:147:0x039c, B:150:0x03a3, B:152:0x03a7, B:154:0x03ab, B:156:0x03af, B:157:0x03b0, B:158:0x03b5, B:159:0x03b6, B:160:0x03bd, B:161:0x03be, B:162:0x03c5, B:163:0x03c6), top: B:168:0x038d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0019  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(j43 j43Var, Signals signals, yp2 yp2Var, hj2 hj2Var, Map map, r10 r10Var) {
        r10 d43Var;
        r10 r10VarA;
        j43 j43Var2;
        r10 r10Var2;
        hj2 hj2Var2;
        Uri uriBuild;
        String str;
        String str2;
        boolean z;
        String string;
        String string2;
        ja4 ja4Var;
        r10 r10Var3 = signals;
        if (r10Var instanceof d43) {
            d43Var = (d43) r10Var;
            int i = d43Var.h;
            if ((i & Integer.MIN_VALUE) != 0) {
                d43Var.h = i - Integer.MIN_VALUE;
            } else {
                d43Var = new d43(j43Var, r10Var);
            }
        }
        Object obj = d43Var.f;
        Object objF = xz0.f();
        int i2 = d43Var.h;
        try {
        } catch (Throwable th) {
            th = th;
        }
        try {
            if (i2 == 0) {
                n32.b(obj);
                s11 s11Var = s11.CUI_NAME_ADREQUEST_BUILDURL_CLIENT;
                WeakHashMap weakHashMap = hs3.a;
                r10VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    j43Var.l = false;
                    j43Var.m = false;
                    j43Var.q = map;
                    j43Var.t = r10Var3;
                    j43Var.f();
                    JsonObject jsonObjectI = j43Var.s.toJsonTree(r10Var3).i();
                    jsonObjectI.getClass();
                    j43Var.u = jsonObjectI;
                    j43Var.a(yp2Var);
                    Set<Map.Entry> setEntrySet = j43Var.w.entrySet();
                    LinkedHashMap linkedHashMap = new LinkedHashMap(h02.c(cc1.e(uv.w(setEntrySet, 10)), 16));
                    for (Map.Entry entry : setEntrySet) {
                        Object key = entry.getKey();
                        ne3 ne3Var = (ne3) entry.getValue();
                        defpackage.lo1 lo1VarA = xx2.a(key, ne3Var.A() ? ne3Var.v() ? "1" : "0" : ne3Var.D() ? ne3Var.z() : ne3Var.B() ? String.valueOf(ne3Var.x()) : ne3Var.C() ? String.valueOf(ne3Var.y()) : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
                        linkedHashMap.put(lo1VarA.c(), lo1VarA.d());
                    }
                    r10Var3.Q1 = linkedHashMap;
                    d43Var.a = j43Var;
                    d43Var.b = r10Var3;
                    d43Var.c = hj2Var;
                    d43Var.d = r10VarA;
                    d43Var.e = r10VarA;
                    d43Var.h = 1;
                    if (j43Var.a(d43Var) != objF) {
                        j43Var2 = j43Var;
                        r10Var2 = r10Var3;
                        r10Var3 = r10VarA;
                        hj2Var2 = hj2Var;
                    }
                    return objF;
                } catch (Throwable th2) {
                    th = th2;
                    r10Var3 = r10VarA;
                    r10VarA.b(th);
                    if (th instanceof la4) {
                    }
                }
            } else {
                if (i2 != 1) {
                    if (i2 == 2) {
                        r10Var3 = (Closeable) d43Var.b;
                        d43Var = (rr3) d43Var.a;
                        n32.b(obj);
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(r10Var3, (Throwable) null);
                        return ja4Var;
                    }
                    if (i2 == 3) {
                        r10Var3 = (Closeable) d43Var.b;
                        d43Var = (rr3) d43Var.a;
                        n32.b(obj);
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(r10Var3, (Throwable) null);
                        return ja4Var;
                    }
                    if (i2 == 4) {
                        r10Var3 = (Closeable) d43Var.b;
                        d43Var = (rr3) d43Var.a;
                        n32.b(obj);
                        ja4Var = (ja4) obj;
                        if (ja4Var instanceof i01) {
                        }
                        fu.a(r10Var3, (Throwable) null);
                        return ja4Var;
                    }
                    if (i2 != 5) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    r10Var3 = (Closeable) d43Var.b;
                    d43Var = (rr3) d43Var.a;
                    n32.b(obj);
                    ja4Var = (ja4) obj;
                    if (ja4Var instanceof i01) {
                        xs3.a((i01) ja4Var, false);
                    }
                    fu.a(r10Var3, (Throwable) null);
                    return ja4Var;
                }
                r10Var3 = d43Var.e;
                r10 r10Var4 = d43Var.d;
                hj2Var2 = d43Var.c;
                r10Var2 = (Signals) d43Var.b;
                j43Var2 = (j43) d43Var.a;
                try {
                    n32.b(obj);
                    r10VarA = r10Var4;
                } catch (Throwable th3) {
                    th = th3;
                    d43Var = r10Var4;
                    r10VarA = d43Var;
                    try {
                        r10VarA.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            r10VarA.a(th);
                        }
                        if (th instanceof dw2) {
                            throw new i21((dw2) th);
                        }
                        if (th instanceof CancellationException) {
                            throw new wz0(th);
                        }
                        if (th instanceof w01) {
                            throw th;
                        }
                        throw new b01(th);
                    } catch (Throwable th4) {
                        try {
                            throw th4;
                        } catch (Throwable th5) {
                            fu.a(r10Var3, th4);
                            throw th5;
                        }
                    }
                }
            }
            r10Var2.T1 = j43Var2.v;
            JsonObject jsonObjectI2 = j43Var2.s.toJsonTree(r10Var2).i();
            jsonObjectI2.getClass();
            j43Var2.u = jsonObjectI2;
            Splitter splitter = f01.a;
            f01.a(new e43(j43Var2));
            Iterator it = hj2Var2.x().iterator();
            while (true) {
                if (it.hasNext()) {
                    ej2 ej2Var = (ej2) it.next();
                    ej2Var.getClass();
                    ja4 ja4VarB = j43Var2.b(ej2Var);
                    if (ja4VarB instanceof i01) {
                        d43Var.a = r10VarA;
                        d43Var.b = r10Var3;
                        d43Var.c = null;
                        d43Var.d = null;
                        d43Var.e = null;
                        d43Var.h = 2;
                        Object objA = j43Var2.a((i01) ja4VarB, d43Var);
                        if (objA != objF) {
                            d43Var = r10VarA;
                            obj = objA;
                        }
                    } else {
                        ja4VarB.getClass();
                        ((q01) ja4VarB).getClass();
                    }
                } else {
                    j43Var2.g();
                    for (Map.Entry entry2 : j43Var2.r.entrySet()) {
                        String str3 = (String) entry2.getKey();
                        StringBuilder sb = (StringBuilder) entry2.getValue();
                        if (j43Var2.o.isEmpty() || j43Var2.o.contains(str3)) {
                            j43Var2.p.put(str3, sb.toString());
                        }
                    }
                    Bundle bundle = r10Var2.p1;
                    if (bundle != null && (string2 = bundle.getString("_testRequestUri")) != null) {
                        j43Var2.j = string2;
                        j03 j03Var = j03.a;
                    }
                    boolean zA = vz0.a(r10Var2.N1, fn.a(true));
                    Uri uriA = j43Var2.a();
                    if (zA) {
                        uriA.getClass();
                        uriBuild = uriA;
                        z = false;
                        str = null;
                        str2 = null;
                    } else {
                        String strB = j43Var2.b();
                        ex0 ex0Var = j43Var2.a;
                        ex0Var.getClass();
                        nr nrVar = yr.f;
                        int iIntValue = ((Number) ex0Var.a("gads:request_compression_min_length", -1, nrVar)).intValue();
                        if (j43Var2.m && iIntValue >= 0 && (iIntValue == 0 || j43Var2.a(iIntValue, strB))) {
                            ex0 ex0Var2 = j43Var2.a;
                            ex0Var2.getClass();
                            List list = ex0.C;
                            list.getClass();
                            defpackage.lo1 lo1VarA2 = j43Var2.a(strB, bw.z0((List) ex0Var2.a("gads:request_compression_exception_params", list, yr.g)));
                            uriBuild = (Uri) lo1VarA2.a();
                            str = (String) lo1VarA2.b();
                            str2 = "application/x-www-form-urlencoded";
                            z = true;
                        } else {
                            uriBuild = (Uri) j43Var2.a(strB, (Set) null).a();
                            int length = uriBuild.toString().length();
                            ex0 ex0Var3 = j43Var2.a;
                            ex0Var3.getClass();
                            if (length >= ((Number) ex0Var3.a("gads:url_size_to_post", 15000, nrVar)).intValue()) {
                                String encodedQuery = uriBuild.getEncodedQuery();
                                uriBuild = uriBuild.buildUpon().clearQuery().build();
                                uriBuild.getClass();
                                str = encodedQuery;
                                str2 = "text/plain";
                            } else {
                                str = null;
                                str2 = null;
                            }
                            z = false;
                        }
                    }
                    if (zA) {
                        String query = uriBuild.getQuery();
                        if (query == null) {
                            m01 m01Var = new m01("Csrb scar query result is empty", kk1.a);
                            d43Var.a = r10VarA;
                            d43Var.b = r10Var3;
                            d43Var.c = null;
                            d43Var.d = null;
                            d43Var.e = null;
                            d43Var.h = 3;
                            Object objA2 = j43Var2.a(m01Var, d43Var);
                            if (objA2 != objF) {
                                d43Var = r10VarA;
                                obj = objA2;
                            }
                        } else {
                            ja4 ja4VarA = j43Var2.d.a(query);
                            if (ja4VarA instanceof q01) {
                                string = (String) ((q01) ja4VarA).b;
                            } else {
                                if (!(ja4VarA instanceof i01)) {
                                    throw new ok1();
                                }
                                d43Var.a = r10VarA;
                                d43Var.b = r10Var3;
                                d43Var.c = null;
                                d43Var.d = null;
                                d43Var.e = null;
                                d43Var.h = 4;
                                Object objA3 = j43Var2.a(ja4VarA, d43Var);
                                if (objA3 != objF) {
                                    d43Var = r10VarA;
                                    obj = objA3;
                                }
                            }
                        }
                    } else {
                        string = uriBuild.toString();
                        string.getClass();
                    }
                    q01 q01Var = new q01(new zt(tv.l(), null, str, j43Var2.l, string, uriA.getQuery(), null, z, str2));
                    d43Var.a = r10VarA;
                    d43Var.b = r10Var3;
                    d43Var.c = null;
                    d43Var.d = null;
                    d43Var.e = null;
                    d43Var.h = 5;
                    Object objA4 = j43Var2.a(q01Var, d43Var);
                    if (objA4 != objF) {
                        d43Var = r10VarA;
                        obj = objA4;
                    }
                }
            }
            return objF;
        } catch (Throwable th6) {
            th = th6;
            r10VarA.b(th);
            if (th instanceof la4) {
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(r10 r10Var) {
        g43 g43Var;
        JsonObject jsonObject;
        JsonObject jsonObject2;
        JsonObject jsonObject3;
        String str;
        if (r10Var instanceof g43) {
            g43Var = (g43) r10Var;
            int i = g43Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                g43Var.g = i - Integer.MIN_VALUE;
            } else {
                g43Var = new g43(this, r10Var);
            }
        }
        Object obj = g43Var.e;
        Object objF = xz0.f();
        int i2 = g43Var.g;
        if (i2 == 0) {
            n32.b(obj);
            JsonObject jsonObject4 = this.v;
            jsonObject = new JsonObject();
            g30 g30Var = this.b;
            g43Var.a = jsonObject;
            g43Var.b = jsonObject;
            g43Var.c = jsonObject4;
            g43Var.d = "sdk_core";
            g43Var.g = 1;
            g30Var.getClass();
            Object objH = g30.h(g30Var, g43Var);
            if (objH == objF) {
                return objF;
            }
            jsonObject2 = jsonObject4;
            jsonObject3 = jsonObject;
            obj = objH;
            str = "sdk_core";
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = g43Var.d;
            jsonObject2 = g43Var.c;
            jsonObject = g43Var.b;
            jsonObject3 = g43Var.a;
            n32.b(obj);
        }
        Map mapI = (Map) obj;
        if (mapI == null) {
            mapI = dc1.i();
        }
        for (Map.Entry entry : mapI.entrySet()) {
            jsonObject.B((String) entry.getKey(), (String) entry.getValue());
        }
        j03 j03Var = j03.a;
        jsonObject2.x(str, jsonObject3);
        return j03Var;
    }

    public final void c() {
        this.v.B("a_url", this.h + ".android." + this.i.getPackageName() + "." + this.a.v());
    }

    public final void d() {
        ne3 ne3Var = (ne3) this.w.get(dt.NON_PERSONALIZED_AD.e());
        boolean zV = ne3Var != null ? ne3Var.v() : false;
        ne3 ne3Var2 = (ne3) this.w.get(dt.TAG_FOR_UNDER_AGE_OF_CONSENT.e());
        boolean zV2 = ne3Var2 != null ? ne3Var2.v() : false;
        Signals signals = this.t;
        if (signals == null) {
            vz0.l("signals");
            signals = null;
        }
        boolean z = signals.m0.getInt("IABTCF_CmpSdkID", 0) == 300;
        int i = zV2 ? 2 : 0;
        if (zV) {
            i |= 8;
        }
        if (z) {
            i |= 128;
        }
        this.v.B(dt.GDPR_USER_CONSENT_INFO.e(), "0.0.0.0.0.0.0." + i);
    }

    public final void e() {
        int iIntValue;
        String strZ;
        Signals signals = this.t;
        Signals signals2 = null;
        if (signals == null) {
            vz0.l("signals");
            signals = null;
        }
        Integer num = signals.Z1;
        if (num == null || (iIntValue = num.intValue()) <= 1) {
            return;
        }
        Signals signals3 = this.t;
        if (signals3 == null) {
            vz0.l("signals");
            signals3 = null;
        }
        Boolean bool = signals3.E1;
        int iMin = (bool == null || !bool.booleanValue()) ? Math.min(iIntValue, 5) : Math.min(iIntValue, this.a.e0());
        Signals signals4 = this.t;
        if (signals4 == null) {
            vz0.l("signals");
        } else {
            signals2 = signals4;
        }
        String str = signals2.o;
        if (str == null) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        if (str.length() == 0) {
            return;
        }
        ne3 ne3Var = (ne3) this.w.get("sra_regex");
        if (ne3Var != null && (strZ = ne3Var.z()) != null) {
            defpackage.wx3 wx3Var = o21.f;
            String strJ = defpackage.wx3.j(strZ, str);
            if (strJ != null) {
                str = strJ;
            }
        }
        String[] strArr = new String[iMin];
        for (int i = 0; i < iMin; i++) {
            strArr[i] = "slotname=".concat(str);
        }
        this.v.B(dt.SRA_URLS.e(), oj.Z(strArr, ",", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null));
    }

    public final void f() {
        try {
            Signals signals = this.t;
            Signals signals2 = null;
            if (signals == null) {
                vz0.l("signals");
                signals = null;
            }
            Bundle bundle = signals.p1;
            if (bundle == null) {
                bundle = new Bundle();
            }
            Gson gson = this.s;
            Signals signals3 = this.t;
            if (signals3 == null) {
                vz0.l("signals");
                signals3 = null;
            }
            String str = signals3.s0;
            if (str == null) {
                str = "{}";
            }
            JsonObject jsonObject = (JsonObject) gson.fromJson(str, JsonObject.class);
            JsonObject jsonObjectA = ds1.a(jsonObject, "global_extras", (JsonObject) null);
            if (jsonObjectA != null) {
                Map mapC = jsonObjectA.C();
                mapC.getClass();
                for (Map.Entry entry : mapC.entrySet()) {
                    bundle.putString((String) entry.getKey(), ((JsonElement) entry.getValue()).toString());
                }
            }
            ds1 ds1Var = ds1.a;
            Signals signals4 = this.t;
            if (signals4 == null) {
                vz0.l("signals");
                signals4 = null;
            }
            String str2 = signals4.o;
            if (str2 == null) {
                str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            JsonObject jsonObjectA2 = ds1.a(jsonObject, str2, (JsonObject) null);
            if (jsonObjectA2 != null) {
                Map mapC2 = jsonObjectA2.C();
                mapC2.getClass();
                for (Map.Entry entry2 : mapC2.entrySet()) {
                    bundle.putString((String) entry2.getKey(), ((JsonElement) entry2.getValue()).toString());
                }
            }
            Signals signals5 = this.t;
            if (signals5 == null) {
                vz0.l("signals");
            } else {
                signals2 = signals5;
            }
            signals2.p1 = bundle;
        } catch (Throwable unused) {
        }
    }

    public final void g() {
        Integer num;
        n6 n6VarW = xt.w();
        n6VarW.getClass();
        cq3 cq3VarA = defpackage.yg3.a(n6VarW);
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        Signals signals = this.t;
        Signals signals2 = null;
        if (signals == null) {
            vz0.l("signals");
            signals = null;
        }
        List<m83> listA = signals.a();
        if (listA == null) {
            listA = tv.l();
        }
        for (m83 m83Var : listA) {
            lo0 lo0VarB = cq3VarA.b();
            mk mkVarV = wt.v();
            mkVarV.getClass();
            eq3 eq3VarA = defpackage.gl3.a(mkVarV);
            String str = m83Var.a;
            String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            if (str == null) {
                str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
            }
            eq3VarA.a(str);
            linkedHashSet.add(eq3VarA.b());
            eq3VarA.b(defpackage.mi3.a(m83Var.c));
            eq3VarA.a(defpackage.mi3.a(m83Var.b));
            eq3VarA.a(1);
            String str3 = m83Var.d;
            if (str3 != null && !es2.f0(str3)) {
                String str4 = m83Var.d;
                if (str4 != null) {
                    str2 = str4;
                }
                eq3VarA.b(str2);
            }
            Long l = m83Var.g;
            eq3VarA.a(l != null ? l.longValue() : 0L);
            if (m83Var.e != null || ((num = m83Var.f) != null && num.intValue() != 0)) {
                bl blVarV = tt.v();
                blVarV.getClass();
                gq3 gq3VarA = defpackage.io3.a(blVarV);
                Integer num2 = m83Var.f;
                jt jtVar = jt.ADAPTER_CREATION_FAILURE;
                int number = jtVar.getNumber();
                if (num2 == null || num2.intValue() != number) {
                    jtVar = jt.SIGNAL_COLLECTION_FAILURE;
                    int number2 = jtVar.getNumber();
                    if (num2 == null || num2.intValue() != number2) {
                        jtVar = jt.SIGNAL_COLLECTION_TIMEOUT;
                        int number3 = jtVar.getNumber();
                        if (num2 == null || num2.intValue() != number3) {
                            jtVar = jt.UNKNOWN_ERROR;
                        }
                    }
                }
                gq3VarA.a(jtVar);
                String str5 = m83Var.e;
                if (str5 == null) {
                    str5 = "An undefined error occurred. Error code = " + m83Var.f;
                }
                gq3VarA.a(str5);
                eq3VarA.a(gq3VarA.a());
            }
            cq3VarA.a(lo0VarB, eq3VarA.a());
        }
        Signals signals3 = this.t;
        if (signals3 == null) {
            vz0.l("signals");
            signals3 = null;
        }
        for (Map.Entry<String, AdapterVersionData> entry : signals3.Q.entrySet()) {
            String key = entry.getKey();
            AdapterVersionData value = entry.getValue();
            if (!linkedHashSet.contains(key)) {
                linkedHashSet.add(key);
                lo0 lo0VarB2 = cq3VarA.b();
                mk mkVarV2 = wt.v();
                mkVarV2.getClass();
                eq3 eq3VarA2 = defpackage.gl3.a(mkVarV2);
                eq3VarA2.a(key);
                eq3VarA2.a(0);
                eq3VarA2.b(defpackage.mi3.a(value.b));
                eq3VarA2.a(defpackage.mi3.a(value.a));
                cq3VarA.a(lo0VarB2, eq3VarA2.a());
            }
        }
        Signals signals4 = this.t;
        if (signals4 == null) {
            vz0.l("signals");
            signals4 = null;
        }
        Bundle bundle = signals4.p1;
        if (bundle == null) {
            bundle = new Bundle();
        }
        String string = bundle.getString("a3p_cs");
        Signals signals5 = this.t;
        if (signals5 == null) {
            vz0.l("signals");
            signals5 = null;
        }
        String str6 = signals5.x0;
        if (string != null && string.length() != 0 && str6.length() != 0) {
            lo0 lo0VarB3 = cq3VarA.b();
            mk mkVarV3 = wt.v();
            mkVarV3.getClass();
            eq3 eq3VarA3 = defpackage.gl3.a(mkVarV3);
            Signals signals6 = this.t;
            if (signals6 == null) {
                vz0.l("signals");
            } else {
                signals2 = signals6;
            }
            eq3VarA3.a(signals2.x0);
            eq3VarA3.b(string);
            eq3VarA3.a(1);
            cq3VarA.a(lo0VarB3, eq3VarA3.a());
        }
        xt xtVarA = cq3VarA.a();
        if (xtVarA.v().size() > 0) {
            byte[] bArrEncode = Base64.encode(xtVarA.c(), 10);
            bArrEncode.getClass();
            a("a3p", as2.H(new String(bArrEncode, defpackage.zs.b), "=", ".", false, 4, (Object) null), "third_party_params");
        }
    }

    public final defpackage.lo1 a(String str, Set set) {
        Uri uriBuild;
        Uri.Builder builderBuildUpon = Uri.parse(this.j).buildUpon();
        String encodedQuery = null;
        Uri.Builder builder = set != null ? new Uri.Builder() : null;
        for (Map.Entry entry : this.p.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (this.o.isEmpty() || this.o.contains(str2)) {
                if (!this.n.contains(str2)) {
                    Uri.Builder builder2 = (builder == null || (set != null && set.contains(str2))) ? builderBuildUpon : builder;
                    builder2.getClass();
                    defpackage.mi3.g(builder2, str2, str3);
                } else if (this.n.contains(str2) && au.a() == bu.c) {
                    String str4 = str2 + "l";
                    String strValueOf = String.valueOf(str3.length());
                    Uri.Builder builder3 = (builder == null || (set != null && set.contains(str4))) ? builderBuildUpon : builder;
                    builder3.getClass();
                    defpackage.mi3.g(builder3, str4, strValueOf);
                }
            }
        }
        if (str != null && str.length() > 0) {
            String strT = this.a.t();
            Uri.Builder builder4 = (builder == null || (set != null && set.contains(strT))) ? builderBuildUpon : builder;
            builder4.getClass();
            defpackage.mi3.g(builder4, strT, str);
        }
        Uri uriBuild2 = builderBuildUpon.build();
        if (builder != null && (uriBuild = builder.build()) != null) {
            encodedQuery = uriBuild.getEncodedQuery();
        }
        return new defpackage.lo1(uriBuild2, encodedQuery);
    }

    public final Uri a() {
        Uri.Builder builderBuildUpon = Uri.parse(this.j).buildUpon();
        for (Map.Entry entry : this.p.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            if (this.o.isEmpty() || this.o.contains(str)) {
                builderBuildUpon.getClass();
                defpackage.mi3.g(builderBuildUpon, str, str2);
            }
        }
        return builderBuildUpon.build();
    }

    public final Object a(Signals signals, yp2 yp2Var, hj2 hj2Var, Map map, s10 s10Var) {
        return a(this, signals, yp2Var, hj2Var, map, s10Var);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        f43 f43Var;
        AppStats appStats;
        j43 j43Var = this;
        if (r10Var instanceof f43) {
            f43Var = (f43) r10Var;
            int i = f43Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                f43Var.d = i - Integer.MIN_VALUE;
            } else {
                f43Var = new f43(j43Var, r10Var);
            }
        }
        Object obj = f43Var.b;
        Object objF = xz0.f();
        int i2 = f43Var.d;
        Signals signals = null;
        if (i2 == 0) {
            n32.b(obj);
            j43Var.d();
            NativeRequest nativeRequest = (NativeRequest) cn1.b(j43Var.e);
            if (nativeRequest != null) {
                b6 b6VarV = h42.v();
                b6VarV.getClass();
                b6VarV.getClass();
                if (nativeRequest.c()) {
                    b6VarV.m();
                }
                if (nativeRequest.k()) {
                    b6VarV.q();
                }
                if (nativeRequest.getMediaAspectRatio() != NativeAd.NativeMediaAspectRatio.a) {
                    String lowerCase = nativeRequest.getMediaAspectRatio().name().toLowerCase(Locale.ROOT);
                    lowerCase.getClass();
                    lowerCase.getClass();
                    b6VarV.l(lowerCase);
                }
                b6VarV.h(nativeRequest.i().d());
                NativeAd.SwipeGestureDirection swipeGestureDirectionE = nativeRequest.e();
                if (swipeGestureDirectionE != null) {
                    k9 k9VarV = j42.v();
                    k9VarV.getClass();
                    k9VarV.getClass();
                    k9VarV.h(swipeGestureDirectionE.d());
                    if (nativeRequest.n()) {
                        k9VarV.i();
                    }
                    vz0 vz0VarB = k9VarV.b();
                    vz0VarB.getClass();
                    j42 j42Var = (j42) vz0VarB;
                    j42Var.getClass();
                    b6VarV.i(j42Var);
                }
                if (nativeRequest.getAdSize() != null) {
                    b6VarV.p();
                    b6VarV.n();
                }
                VideoOptions videoOptionsG = nativeRequest.g();
                if (videoOptionsG != null) {
                    hb hbVarV = l42.v();
                    hbVarV.getClass();
                    hbVarV.getClass();
                    if (videoOptionsG.c()) {
                        hbVarV.j();
                    }
                    if (videoOptionsG.a()) {
                        hbVarV.h();
                    }
                    if (videoOptionsG.b()) {
                        hbVarV.i();
                    }
                    vz0 vz0VarB2 = hbVarV.b();
                    vz0VarB2.getClass();
                    l42 l42Var = (l42) vz0VarB2;
                    l42Var.getClass();
                    b6VarV.j(l42Var);
                }
                vz0 vz0VarB3 = b6VarV.b();
                vz0VarB3.getClass();
                JsonObject jsonObject = j43Var.v;
                String str = (String) dt.NATIVE_AD_OPTIONS.a.get(0);
                byte[] bArrEncode = Base64.encode(((h42) vz0VarB3).c(), 10);
                bArrEncode.getClass();
                jsonObject.B(str, as2.H(new String(bArrEncode, defpackage.zs.b), "=", ".", false, 4, (Object) null));
            }
            Signals signals2 = j43Var.t;
            if (signals2 == null) {
                vz0.l("signals");
                signals2 = null;
            }
            Set<String> set = signals2.I;
            if (set != null) {
                ArrayList arrayList = new ArrayList(uv.w(set, 10));
                Iterator<T> it = set.iterator();
                while (it.hasNext()) {
                    arrayList.add(Uri.encode((String) it.next()));
                }
                JsonArray jsonArray = new JsonArray();
                int size = arrayList.size();
                int i3 = 0;
                while (i3 < size) {
                    Object obj2 = arrayList.get(i3);
                    i3++;
                    jsonArray.y((String) obj2);
                }
                j43Var.v.x("neighboring_content_urls", jsonArray);
            }
            ex0 ex0Var = j43Var.a;
            ex0Var.getClass();
            Map mapL = dc1.l(new defpackage.lo1[]{xx2.a("IAB_AUDIENCE_1_1", "3"), xx2.a("IAB_CONTENT_2_1", "4"), xx2.a("IAB_CONTENT_2_2", "5")});
            mapL.getClass();
            Map map = (Map) ex0Var.a("pps_tx", mapL, yr.p);
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String strA = j43Var.a((String) entry.getKey(), (String) entry.getValue());
                if (strA != null) {
                    arrayList2.add(strA);
                }
            }
            String strC0 = bw.c0(arrayList2, "~", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null);
            if (!es2.f0(strC0)) {
                j43Var.v.B((String) dt.PUB_PROVIDED_SIGNALS.a.get(0), strC0);
            }
            Signals signals3 = j43Var.t;
            if (signals3 == null) {
                vz0.l("signals");
                signals3 = null;
            }
            QualitySignals qualitySignals = signals3.U;
            if (qualitySignals != null && (appStats = qualitySignals.a) != null) {
                long j = appStats.d;
                j43Var.v.B((String) dt.TIME_IN_SESSION.a.get(0), String.valueOf(j));
                j43Var.v.B((String) dt.SESSION_START_TIMESTAMP.a.get(0), String.valueOf(((System.currentTimeMillis() - j) / 60000) * 60000));
            }
            Signals signals4 = j43Var.t;
            if (signals4 == null) {
                vz0.l("signals");
                signals4 = null;
            }
            String str2 = signals4.h;
            if (str2 != null) {
                j43Var.v.B((String) dt.IU_SIZES.a.get(0), str2);
            }
            Signals signals5 = j43Var.t;
            if (signals5 == null) {
                vz0.l("signals");
                signals5 = null;
            }
            String str3 = signals5.f;
            if (str3 != null) {
                ne3 ne3Var = (ne3) j43Var.w.get("request_type");
                if (ne3Var != null && ne3Var.y() == i53.REQUEST_TYPE_ADX.getNumber() && !vz0.a(str3, "interstitial_mb")) {
                    j43Var.v.B((String) dt.FORMAT.a.get(0), as2.H(str3, "_as", "_mb", false, 4, (Object) null));
                } else {
                    j43Var.v.B((String) dt.FORMAT.a.get(0), str3);
                }
            }
            Signals signals6 = j43Var.t;
            if (signals6 == null) {
                vz0.l("signals");
                signals6 = null;
            }
            AdSizeBundle adSizeBundle = (AdSizeBundle) bw.W(signals6.b);
            if (adSizeBundle != null) {
                JsonObject jsonObject2 = j43Var.v;
                JsonObject jsonObject3 = new JsonObject();
                jsonObject3.z("width", Integer.valueOf(adSizeBundle.a));
                jsonObject3.z("height", Integer.valueOf(adSizeBundle.b));
                j03 j03Var = j03.a;
                jsonObject2.x("p_sz", jsonObject3);
            }
            JsonObject jsonObject4 = j43Var.v;
            String str4 = (String) dt.MOBILE_SCREEN_ORIENTATION.a.get(0);
            Signals signals7 = j43Var.t;
            if (signals7 == null) {
                vz0.l("signals");
                signals7 = null;
            }
            int i4 = signals7.j;
            Signals signals8 = j43Var.t;
            if (signals8 == null) {
                vz0.l("signals");
                signals8 = null;
            }
            jsonObject4.B(str4, i4 > signals8.k ? "l" : "p");
            JsonObject jsonObject5 = j43Var.v;
            String str5 = (String) dt.SCREEN_WIDTH.a.get(0);
            Signals signals9 = j43Var.t;
            if (signals9 == null) {
                vz0.l("signals");
                signals9 = null;
            }
            jsonObject5.B(str5, String.valueOf(signals9.l));
            JsonObject jsonObject6 = j43Var.v;
            String str6 = (String) dt.SCREEN_HEIGHT.a.get(0);
            Signals signals10 = j43Var.t;
            if (signals10 == null) {
                vz0.l("signals");
            } else {
                signals = signals10;
            }
            jsonObject6.B(str6, String.valueOf(signals.m));
            f43Var.a = j43Var;
            f43Var.d = 1;
            if (j43Var.b((r10) f43Var) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            j43Var = f43Var.a;
            n32.b(obj);
        }
        j43Var.v.B("c", j43Var.f.a());
        j43Var.e();
        j43Var.c();
        return j03.a;
    }

    public final String b() {
        Uri.Builder builder = new Uri.Builder();
        for (String str : this.n) {
            String str2 = (String) this.p.get(str);
            if (str2 != null) {
                defpackage.mi3.g(builder, str, str2);
            }
        }
        String query = builder.build().getQuery();
        if (query == null) {
            query = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        ja4 ja4VarA = this.d.a(query);
        q01 q01Var = ja4VarA instanceof q01 ? (q01) ja4VarA : null;
        if (q01Var != null) {
            return (String) q01Var.b;
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x003f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final ja4 b(ej2 ej2Var) throws ok1 {
        if (ej2Var.O()) {
            zt1 zt1VarH = ej2Var.H();
            zt1VarH.getClass();
            if (!a(zt1VarH)) {
                for (ej2 ej2Var2 : ej2Var.C()) {
                    ej2Var2.getClass();
                    ja4 ja4VarB = b(ej2Var2);
                    if (ja4VarB instanceof i01) {
                        return (i01) ja4VarB;
                    }
                    ja4VarB.getClass();
                    ((q01) ja4VarB).getClass();
                }
            } else {
                ja4 ja4VarA = a(ej2Var);
                if (ja4VarA instanceof i01) {
                    return (i01) ja4VarA;
                }
                ja4VarA.getClass();
                for (ej2 ej2Var3 : ej2Var.y()) {
                    ej2Var3.getClass();
                    ja4 ja4VarB2 = b(ej2Var3);
                    if (ja4VarB2 instanceof i01) {
                        return (i01) ja4VarB2;
                    }
                    ja4VarB2.getClass();
                    ((q01) ja4VarB2).getClass();
                }
            }
        }
        return new q01(j03.a);
    }

    public final void a(yp2 yp2Var) {
        for (vp2 vp2Var : yp2Var.x()) {
            if (vp2Var.x()) {
                zt1 zt1VarW = vp2Var.w();
                zt1VarW.getClass();
                if (a(zt1VarW)) {
                }
            }
            Map mapV = vp2Var.v();
            mapV.getClass();
            for (Map.Entry entry : mapV.entrySet()) {
                String str = (String) entry.getKey();
                ne3 ne3Var = (ne3) entry.getValue();
                LinkedHashMap linkedHashMap = this.w;
                str.getClass();
                ne3Var.getClass();
                linkedHashMap.put(str, ne3Var);
            }
        }
    }

    public final String a(String str, String str2) {
        Iterable iterable;
        String strC0;
        Signals signals = this.t;
        if (signals == null) {
            vz0.l("signals");
            signals = null;
        }
        Bundle bundle = signals.p1;
        if (bundle == null || (stringArrayList = bundle.getIntegerArrayList(str)) == null) {
            Signals signals2 = this.t;
            if (signals2 == null) {
                vz0.l("signals");
                signals2 = null;
            }
            Bundle bundle2 = signals2.p1;
            if (bundle2 != null) {
                Iterable stringArrayList = bundle2.getStringArrayList(str);
                iterable = stringArrayList;
            } else {
                iterable = null;
            }
        } else {
            iterable = stringArrayList;
        }
        if (iterable != null && (strC0 = bw.c0(iterable, "|", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, (nm0) null, 62, (Object) null)) != null) {
            String str3 = str2 + "=" + strC0;
            if (new i12(this.a.N0()).e(str3)) {
                return str3;
            }
        }
        return null;
    }

    public final void a(ej2 ej2Var, ia1 ia1Var) throws ok1 {
        String strN;
        JsonObject jsonObject = this.u;
        j03 j03Var = null;
        if (jsonObject == null) {
            vz0.l("signalJson");
            jsonObject = null;
        }
        yh1.f fVarG = ia1Var.G();
        fVarG.getClass();
        JsonElement jsonElementK = defpackage.mi3.k(jsonObject, fVarG);
        if (jsonElementK == null) {
            return;
        }
        int iOrdinal = ia1Var.I().ordinal();
        if (iOrdinal == 0) {
            strN = null;
        } else if (iOrdinal == 1) {
            strN = defpackage.mi3.n(jsonElementK, ia1Var);
        } else if (iOrdinal == 2) {
            strN = defpackage.mi3.e(jsonElementK, ia1Var);
        } else if (iOrdinal != 3) {
            if (iOrdinal != 4) {
                defpackage.iq3.a();
                return;
            }
            strN = null;
        } else {
            strN = defpackage.mi3.l(jsonElementK, ia1Var);
        }
        if (strN == null) {
            return;
        }
        if (ia1Var.L()) {
            String strX = ia1Var.x();
            strX.getClass();
            if (strX.length() > 0) {
                defpackage.wx3 wx3Var = o21.f;
                String strX2 = ia1Var.x();
                strX2.getClass();
                String strJ = defpackage.wx3.j(strX2, strN);
                if (strJ != null) {
                    j03Var = j03.a;
                    strN = strJ;
                }
                if (j03Var == null) {
                    return;
                }
            }
        }
        if (!ia1Var.M() || strN.length() <= ia1Var.D()) {
            String strJ2 = ia1Var.J();
            if (strJ2 == null || es2.f0(strJ2)) {
                yh1.f fVarG2 = ia1Var.G();
                fVarG2.getClass();
                strJ2 = (String) bw.f0(fVarG2);
            }
            if (strJ2 != null && !es2.f0(strJ2)) {
                String strI = ej2Var.I();
                strI.getClass();
                a(strJ2, strN, strI);
                return;
            }
            String str = "Rule " + ej2Var.I() + " attempted to include a signal with no URL key or path.";
            ((as3) this.c).a(str, (Throwable) new Exception(str));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x0091 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0033 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(int i, String str) {
        int length;
        int length2;
        int length3 = this.j.length() + 1;
        if (length3 >= i) {
            return true;
        }
        if (str != null && str.length() != 0) {
            length3 += str.length() + this.a.t().length() + 2;
            if (length3 >= i) {
                return true;
            }
        }
        for (Map.Entry entry : this.p.entrySet()) {
            String str2 = (String) entry.getKey();
            String str3 = (String) entry.getValue();
            if (this.o.isEmpty() || this.o.contains(str2)) {
                if (!this.n.contains(str2)) {
                    if (str3.length() > 0) {
                        length = str2.length();
                        length2 = str3.length();
                        length3 = length2 + length + 2 + length3;
                    }
                    if (length3 < i) {
                        return true;
                    }
                } else {
                    if (au.a == bu.c) {
                        length = str2.length() + 1;
                        length2 = String.valueOf(str3.length()).length();
                        length3 = length2 + length + 2 + length3;
                    }
                    if (length3 < i) {
                    }
                }
            }
        }
        return false;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
    
        if (r11 == r1) goto L51;
     */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0072 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0149 A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ja4 ja4Var, r10 r10Var) throws ok1 {
        h43 h43Var;
        ne4 ne4Var;
        ja4 ja4VarA;
        zt ztVar;
        if (r10Var instanceof h43) {
            h43Var = (h43) r10Var;
            int i = h43Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                h43Var.e = i - Integer.MIN_VALUE;
            } else {
                h43Var = new h43(this, r10Var);
            }
        }
        Object objC = h43Var.c;
        Object objF = xz0.f();
        int i2 = h43Var.e;
        String str = null;
        boolean z = true;
        if (i2 == 0) {
            n32.b(objC);
            int i3 = this.a.y;
            if (i3 != 2) {
                if (i3 == 1) {
                    bn3 bn3Var = this.g;
                    h43Var.a = this;
                    h43Var.b = ja4Var;
                    h43Var.e = 1;
                    objC = ((rp0) bn3Var).c(h43Var);
                }
                z = false;
                if (!z) {
                }
            } else {
                if (!z) {
                    return ja4Var;
                }
                JsonObject jsonObject = new JsonObject();
                JsonElement jsonElement = this.u;
                if (jsonElement == null) {
                    vz0.l("signalJson");
                    jsonElement = null;
                }
                jsonObject.x("signals", jsonElement);
                if (ja4Var instanceof m01) {
                    jsonObject.B("error", ((m01) ja4Var).c);
                } else if (ja4Var instanceof i01) {
                    jsonObject.B("error", ja4Var.toString());
                } else if (ja4Var instanceof q01) {
                    Splitter splitter = f01.a;
                    f01.a(new i43(ja4Var));
                    zt ztVar2 = (zt) ((q01) ja4Var).b;
                    jsonObject.y("cookies_include", fn.a(ztVar2.d));
                    jsonObject.B("url", ztVar2.e);
                    JsonObject jsonObject2 = new JsonObject();
                    for (Map.Entry entry : this.p.entrySet()) {
                        jsonObject2.B((String) entry.getKey(), (String) entry.getValue());
                    }
                    j03 j03Var = j03.a;
                    jsonObject.x("c_params", jsonObject2);
                    String str2 = ztVar2.c;
                    if (str2 != null) {
                        jsonObject.B("post_body", str2);
                        String str3 = ztVar2.i;
                        if (str3 == null) {
                            str3 = "text/plain";
                        }
                        jsonObject.B("content_type", str3);
                        jsonObject.y("use_compression", fn.a(ztVar2.h));
                    }
                }
                ne4 ne4Var2 = zt.j;
                bn3 bn3Var2 = this.g;
                h43Var.a = ja4Var;
                h43Var.b = ne4Var2;
                h43Var.e = 2;
                bn3Var2.getClass();
                String string = jsonObject.toString();
                string.getClass();
                objC = ((rp0) bn3Var2).a("google.afma.request.patchCSRB", string, (r10) h43Var);
                if (objC != objF) {
                    ne4Var = ne4Var2;
                    ne4Var.getClass();
                    ja4VarA = ne4.a((ja4) objC);
                    if (!(ja4VarA instanceof i01)) {
                    }
                }
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ne4Var = (ne4) h43Var.b;
            ja4Var = (ja4) h43Var.a;
            n32.b(objC);
            ne4Var.getClass();
            ja4VarA = ne4.a((ja4) objC);
            if (!(ja4VarA instanceof i01)) {
                return ja4VarA;
            }
            if (ja4VarA instanceof q01) {
                zt ztVar3 = (zt) ((q01) ja4VarA).b;
                q01 q01Var = ja4Var instanceof q01 ? (q01) ja4Var : null;
                if (q01Var != null && (ztVar = (zt) q01Var.b) != null) {
                    str = ztVar.f;
                }
                ztVar3.f = str;
                return ja4VarA;
            }
            defpackage.iq3.a();
            return null;
        }
        ja4Var = (ja4) h43Var.b;
        this = (j43) h43Var.a;
        n32.b(objC);
        if (!((Boolean) objC).booleanValue()) {
            z = false;
        }
        if (!z) {
        }
    }

    public final boolean a(zt1 zt1Var) {
        if (zt1Var.v().size() > 0) {
            yh1.f<zt1> fVarV = zt1Var.v();
            fVarV.getClass();
            if (fVarV != null && fVarV.isEmpty()) {
                return true;
            }
            for (zt1 zt1Var2 : fVarV) {
                zt1Var2.getClass();
                if (!a(zt1Var2)) {
                    return false;
                }
            }
            return true;
        }
        if (zt1Var.z().size() > 0) {
            yh1.f<zt1> fVarZ = zt1Var.z();
            fVarZ.getClass();
            if (fVarZ != null && fVarZ.isEmpty()) {
                return false;
            }
            for (zt1 zt1Var3 : fVarZ) {
                zt1Var3.getClass();
                if (a(zt1Var3)) {
                    return true;
                }
            }
            return false;
        }
        if (zt1Var.B()) {
            zt1 zt1VarY = zt1Var.y();
            zt1VarY.getClass();
            return !a(zt1VarY);
        }
        if (!zt1Var.A()) {
            return true;
        }
        JsonObject jsonObject = this.u;
        if (jsonObject == null) {
            vz0.l("signalJson");
            jsonObject = null;
        }
        qu1 qu1VarX = zt1Var.x();
        qu1VarX.getClass();
        return defpackage.mi3.j(jsonObject, qu1VarX);
    }

    public final ja4 a(ej2 ej2Var) throws ok1 {
        kk1 kk1Var;
        Map mapF = ej2Var.F();
        mapF.getClass();
        for (Map.Entry entry : mapF.entrySet()) {
            String str = (String) entry.getKey();
            String str2 = (String) entry.getValue();
            str.getClass();
            str2.getClass();
            String strI = ej2Var.I();
            strI.getClass();
            a(str, str2, strI);
        }
        for (ia1 ia1Var : ej2Var.G()) {
            ia1Var.getClass();
            a(ej2Var, ia1Var);
        }
        for (String str3 : ej2Var.A()) {
            LinkedHashSet linkedHashSet = this.n;
            str3.getClass();
            linkedHashSet.add(str3);
        }
        for (String str4 : ej2Var.B()) {
            Splitter splitter = f01.a;
            str4.getClass();
            f01.b(str4, null);
        }
        for (String str5 : ej2Var.x()) {
            LinkedHashSet linkedHashSet2 = this.o;
            str5.getClass();
            linkedHashSet2.add(str5);
        }
        if (ej2Var.K()) {
            this.l = ej2Var.w();
        }
        if (ej2Var.J()) {
            this.m = ej2Var.v();
        }
        if (ej2Var.N()) {
            if (ej2Var.M()) {
                switch (ej2Var.D()) {
                    case 0:
                        kk1Var = kk1.a;
                        break;
                    case 1:
                        kk1Var = kk1.b;
                        break;
                    case 2:
                        kk1Var = kk1.e;
                        break;
                    case 3:
                        kk1Var = kk1.c;
                        break;
                    case 4:
                        kk1Var = kk1.j;
                        break;
                    case 5:
                        kk1Var = kk1.k;
                        break;
                    case 6:
                    case 7:
                    case 9:
                    default:
                        kk1Var = kk1.a;
                        break;
                    case 8:
                        kk1Var = kk1.d;
                        break;
                    case 10:
                        kk1Var = kk1.i;
                        break;
                    case 11:
                        kk1Var = kk1.h;
                        break;
                    case 12:
                        kk1Var = kk1.f;
                        break;
                }
            } else {
                kk1Var = kk1.a;
            }
            String strE = ej2Var.E();
            strE.getClass();
            return new m01(strE, kk1Var);
        }
        if (ej2Var.L()) {
            if (this.k) {
                String str6 = "Rule " + ej2Var.I() + " attempted to modify the base URL after it has been set.";
                ((as3) this.c).a(str6, (Throwable) new Exception(str6));
            } else {
                String strZ = ej2Var.z();
                strZ.getClass();
                this.j = strZ;
                this.k = true;
            }
        }
        return new q01(j03.a);
    }

    public final void a(String str, String str2, String str3) {
        if (es2.f0(str)) {
            String str4 = "Rule " + str3 + " attempted to set a blank URL parameter.";
            ((as3) this.c).a(str4, (Throwable) new Exception(str4));
            return;
        }
        if (this.p.containsKey(str)) {
            String str5 = "URL parameter " + str + " was attempted to be overwritten by rule " + str3 + ".";
            ((as3) this.c).a(str5, (Throwable) new Exception(str5));
            return;
        }
        Map map = this.q;
        Map map2 = null;
        if (map == null) {
            vz0.l("concatenatedSignalsRules");
            map = null;
        }
        if (map.containsKey(str)) {
            Map map3 = this.q;
            if (map3 == null) {
                vz0.l("concatenatedSignalsRules");
            } else {
                map2 = map3;
            }
            Object obj = map2.get(str);
            obj.getClass();
            String str6 = (String) obj;
            StringBuilder sb = (StringBuilder) this.r.get(str);
            if (sb == null) {
                sb = new StringBuilder();
            }
            if (sb.length() > 0) {
                sb.append(str6);
            }
            sb.append(str2);
            this.r.put(str, sb);
            return;
        }
        this.p.put(str, str2);
    }
}
