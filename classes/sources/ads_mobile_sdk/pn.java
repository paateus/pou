package ads_mobile_sdk;

import ads_mobile_sdk.vz0;
import com.google.android.libraries.ads.mobile.sdk.common.AdFormat;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.gson.JsonObject;
import defpackage.d94;
import defpackage.eb4;
import defpackage.hc4;
import defpackage.ic4;
import defpackage.ng1;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pn {
    public final a20 a;
    public final mm b;
    public final d94 c;
    public final ex0 d;
    public boolean e;
    public final ng1 f;
    public jm g;
    public JsonObject h;

    public pn(a20 a20Var, mm mmVar, d94 d94Var, ex0 ex0Var) {
        a20Var.getClass();
        mmVar.getClass();
        d94Var.getClass();
        ex0Var.getClass();
        this.a = a20Var;
        this.b = mmVar;
        this.c = d94Var;
        this.d = ex0Var;
        this.f = tg1.a(false);
        this.g = jm.E();
        this.h = new JsonObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:115:0x031b  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0385  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x038b  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x03c3  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(AdapterInitializationConfig adapterInitializationConfig, r10 r10Var) throws ok1 {
        bn bnVar;
        AdapterInitializationConfig adapterInitializationConfig2;
        Object objA;
        AdapterInitializationConfig adapterInitializationConfig3;
        boolean z;
        Map mapI;
        Map mapI2;
        Map mapQ;
        Set setJ;
        String str;
        pn pnVar = this;
        if (r10Var instanceof bn) {
            bnVar = (bn) r10Var;
            int i = bnVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                bnVar.e = i - Integer.MIN_VALUE;
            } else {
                bnVar = new bn(pnVar, r10Var);
            }
        }
        Object obj = bnVar.c;
        Object objF = xz0.f();
        int i2 = bnVar.e;
        int i3 = 1;
        if (i2 == 0) {
            n32.b(obj);
            bnVar.a = pnVar;
            adapterInitializationConfig2 = adapterInitializationConfig;
            bnVar.b = adapterInitializationConfig2;
            bnVar.e = 1;
            objA = a(pnVar, (r10) bnVar);
            if (objA == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            AdapterInitializationConfig adapterInitializationConfig4 = bnVar.b;
            pn pnVar2 = bnVar.a;
            n32.b(obj);
            adapterInitializationConfig2 = adapterInitializationConfig4;
            pnVar = pnVar2;
            objA = obj;
        }
        jm jmVar = (jm) objA;
        if (adapterInitializationConfig2 == null) {
            return jmVar.z().keySet();
        }
        if (adapterInitializationConfig2.c().isEmpty() && adapterInitializationConfig2.b().isEmpty()) {
            setJ = adapterInitializationConfig2.d();
            if (setJ.isEmpty()) {
                setJ = jmVar.z().keySet();
            }
            adapterInitializationConfig3 = adapterInitializationConfig2;
        } else {
            ex0 ex0Var = pnVar.d;
            Set setC = adapterInitializationConfig2.c();
            int i4 = 10;
            ArrayList arrayList = new ArrayList(uv.w(setC, 10));
            Iterator it = setC.iterator();
            while (it.hasNext()) {
                String lowerCase = ((String) it.next()).toLowerCase(Locale.ROOT);
                lowerCase.getClass();
                arrayList.add(lowerCase);
            }
            Set setB = adapterInitializationConfig2.b();
            ArrayList arrayList2 = new ArrayList(uv.w(setB, 10));
            Iterator it2 = setB.iterator();
            while (it2.hasNext()) {
                switch (ic4.a[((AdFormat) it2.next()).ordinal()]) {
                    case 1:
                        defpackage.aq3 aq3Var = j53.b;
                        str = "banner";
                        break;
                    case 2:
                        defpackage.aq3 aq3Var2 = j53.b;
                        str = "app_open_ad";
                        break;
                    case 3:
                        defpackage.aq3 aq3Var3 = j53.b;
                        str = "icon";
                        break;
                    case 4:
                        defpackage.aq3 aq3Var4 = j53.b;
                        str = "interstitial";
                        break;
                    case 5:
                        defpackage.aq3 aq3Var5 = j53.b;
                        str = "native";
                        break;
                    case 6:
                        defpackage.aq3 aq3Var6 = j53.b;
                        str = "rewarded";
                        break;
                    case 7:
                        defpackage.aq3 aq3Var7 = j53.b;
                        str = "rewarded_interstitial";
                        break;
                    case 8:
                        defpackage.aq3 aq3Var8 = j53.b;
                        str = "swipeable_interstitial";
                        break;
                    default:
                        defpackage.iq3.a();
                        return null;
                }
                arrayList2.add(str);
            }
            if (arrayList2.isEmpty()) {
                ic0 ic0Var = j53.n;
                arrayList2 = new ArrayList(uv.w(ic0Var, 10));
                Iterator it3 = ic0Var.iterator();
                while (it3.hasNext()) {
                    String lowerCase2 = ((j53) it3.next()).a.toLowerCase(Locale.ROOT);
                    lowerCase2.getClass();
                    arrayList2.add(lowerCase2);
                }
            }
            LinkedHashSet linkedHashSet = new LinkedHashSet();
            Map mapW = jmVar.w();
            mapW.getClass();
            for (Map.Entry entry : mapW.entrySet()) {
                String str2 = (String) entry.getKey();
                kw1 kw1Var = (kw1) entry.getValue();
                str2.getClass();
                List listF0 = es2.F0(str2, new String[]{","}, false, 0, 6, (Object) null);
                if (listF0.size() == 2) {
                    String str3 = (String) listF0.get(0);
                    String str4 = (String) listF0.get(i3);
                    if (arrayList.isEmpty()) {
                        String lowerCase3 = str4.toLowerCase(Locale.ROOT);
                        lowerCase3.getClass();
                        if (arrayList2.contains(lowerCase3)) {
                            kw1Var.getClass();
                            for (ev1 ev1Var : kw1Var.v()) {
                                List listV = ev1Var.v();
                                listV.getClass();
                                linkedHashSet.addAll(listV);
                                List listX = ev1Var.x();
                                listX.getClass();
                                linkedHashSet.addAll(a(listX, ex0Var));
                            }
                        }
                    }
                    int size = arrayList2.size();
                    int i5 = 0;
                    while (i5 < size) {
                        Object obj2 = arrayList2.get(i5);
                        i5++;
                        String str5 = (String) obj2;
                        String lowerCase4 = str4.toLowerCase(Locale.ROOT);
                        lowerCase4.getClass();
                        if (vz0.a(lowerCase4, str5)) {
                            AdapterInitializationConfig adapterInitializationConfig5 = adapterInitializationConfig2;
                            ArrayList arrayList3 = new ArrayList(uv.w(arrayList, i4));
                            int i6 = 0;
                            for (int size2 = arrayList.size(); i6 < size2; size2 = size2) {
                                Object obj3 = arrayList.get(i6);
                                i6++;
                                arrayList3.add(eb4.a(jmVar, (String) obj3, str5));
                            }
                            if (arrayList.contains(str3) || arrayList3.contains(str3)) {
                                kw1Var.getClass();
                                for (ev1 ev1Var2 : kw1Var.v()) {
                                    List listV2 = ev1Var2.v();
                                    listV2.getClass();
                                    linkedHashSet.addAll(listV2);
                                    List listX2 = ev1Var2.x();
                                    listX2.getClass();
                                    linkedHashSet.addAll(a(listX2, ex0Var));
                                }
                            }
                            adapterInitializationConfig2 = adapterInitializationConfig5;
                            i3 = 1;
                            i4 = 10;
                        } else {
                            i3 = 1;
                        }
                    }
                }
            }
            adapterInitializationConfig3 = adapterInitializationConfig2;
            if (arrayList.isEmpty()) {
                Map mapV = jmVar.v();
                mapV.getClass();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                for (Map.Entry entry2 : mapV.entrySet()) {
                    if (((ts) entry2.getValue()).x()) {
                        linkedHashMap.put(entry2.getKey(), entry2.getValue());
                    }
                }
                Map mapA = jmVar.A();
                mapA.getClass();
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                for (Map.Entry entry3 : mapA.entrySet()) {
                    if (((ts) entry3.getValue()).x()) {
                        linkedHashMap2.put(entry3.getKey(), entry3.getValue());
                    }
                }
                mapQ = dc1.q(linkedHashMap, linkedHashMap2);
            } else if (arrayList.isEmpty()) {
                z = false;
                if (arrayList.isEmpty()) {
                    mapI = dc1.i();
                    if (z) {
                        Map mapA2 = jmVar.A();
                        mapA2.getClass();
                        mapI2 = new LinkedHashMap();
                        for (Map.Entry entry4 : mapA2.entrySet()) {
                            if (((ts) entry4.getValue()).x()) {
                                mapI2.put(entry4.getKey(), entry4.getValue());
                            }
                        }
                    } else {
                        mapI2 = dc1.i();
                    }
                    mapQ = dc1.q(mapI, mapI2);
                } else {
                    int size3 = arrayList.size();
                    int i7 = 0;
                    while (i7 < size3) {
                        Object obj4 = arrayList.get(i7);
                        i7++;
                        ex0Var.getClass();
                        i12 i12Var = new i12((String) ex0Var.a("gads:ad_manager_ad_unit_pattern", "^\\/[0-9]*\\/.*|^\\/[0-9]*,[0-9]*\\/.*", yr.o));
                        String lowerCase5 = ((String) obj4).toLowerCase(Locale.ROOT);
                        lowerCase5.getClass();
                        if (i12Var.e(lowerCase5)) {
                            Map mapV2 = jmVar.v();
                            mapV2.getClass();
                            mapI = new LinkedHashMap();
                            for (Map.Entry entry5 : mapV2.entrySet()) {
                                if (((ts) entry5.getValue()).x()) {
                                    mapI.put(entry5.getKey(), entry5.getValue());
                                }
                            }
                            if (z) {
                            }
                            mapQ = dc1.q(mapI, mapI2);
                        }
                    }
                    mapI = dc1.i();
                    if (z) {
                    }
                    mapQ = dc1.q(mapI, mapI2);
                }
            } else {
                int size4 = arrayList.size();
                int i8 = 0;
                while (i8 < size4) {
                    Object obj5 = arrayList.get(i8);
                    i8++;
                    i12 i12Var2 = new i12(ex0Var.d());
                    String lowerCase6 = ((String) obj5).toLowerCase(Locale.ROOT);
                    lowerCase6.getClass();
                    if (i12Var2.e(lowerCase6)) {
                        z = true;
                        if (arrayList.isEmpty()) {
                        }
                    }
                }
                z = false;
                if (arrayList.isEmpty()) {
                }
            }
            setJ = wj2.j(linkedHashSet, mapQ.keySet());
        }
        return wj2.h(wj2.j(setJ, a(adapterInitializationConfig3.d(), pnVar.d)), adapterInitializationConfig3.e());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object b(String str, String str2, r10 r10Var) {
        dn dnVar;
        String lowerCase;
        String lowerCase2;
        pn pnVar;
        ng1 ng1Var;
        if (r10Var instanceof dn) {
            dnVar = (dn) r10Var;
            int i = dnVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                dnVar.g = i - Integer.MIN_VALUE;
            } else {
                dnVar = new dn(this, r10Var);
            }
        }
        Object obj = dnVar.e;
        Object objF = xz0.f();
        int i2 = dnVar.g;
        if (i2 == 0) {
            n32.b(obj);
            if (str == null) {
                return null;
            }
            Locale locale = Locale.ROOT;
            lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
            lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ng1 ng1Var2 = this.f;
            dnVar.a = this;
            dnVar.b = lowerCase;
            dnVar.c = lowerCase2;
            dnVar.d = ng1Var2;
            dnVar.g = 1;
            if (ng1Var2.c(null, dnVar) == objF) {
                return objF;
            }
            pnVar = this;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = dnVar.d;
            lowerCase2 = dnVar.c;
            lowerCase = dnVar.b;
            pnVar = dnVar.a;
            n32.b(obj);
        }
        try {
            jm jmVar = pnVar.g;
            ng1Var.b(null);
            String str3 = (String) jmVar.x().get(lowerCase2 + "," + lowerCase);
            if (str3 != null) {
                return str3;
            }
            String strA = eb4.a(jmVar, lowerCase2, lowerCase);
            return jmVar.x().get(strA + "," + lowerCase);
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object c(String str, String str2, r10 r10Var) {
        en enVar;
        String lowerCase;
        String lowerCase2;
        pn pnVar;
        ng1 ng1Var;
        if (r10Var instanceof en) {
            enVar = (en) r10Var;
            int i = enVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                enVar.g = i - Integer.MIN_VALUE;
            } else {
                enVar = new en(this, r10Var);
            }
        }
        Object obj = enVar.e;
        Object objF = xz0.f();
        int i2 = enVar.g;
        if (i2 == 0) {
            n32.b(obj);
            if (str == null) {
                return dc1.i();
            }
            Locale locale = Locale.ROOT;
            lowerCase = str2.toLowerCase(locale);
            lowerCase.getClass();
            lowerCase2 = str.toLowerCase(locale);
            lowerCase2.getClass();
            ng1 ng1Var2 = this.f;
            enVar.a = this;
            enVar.b = lowerCase;
            enVar.c = lowerCase2;
            enVar.d = ng1Var2;
            enVar.g = 1;
            if (ng1Var2.c(null, enVar) == objF) {
                return objF;
            }
            pnVar = this;
            ng1Var = ng1Var2;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = enVar.d;
            lowerCase2 = enVar.c;
            lowerCase = enVar.b;
            pnVar = enVar.a;
            n32.b(obj);
        }
        try {
            jm jmVar = pnVar.g;
            ng1Var.b(null);
            String str3 = lowerCase2 + "," + lowerCase;
            kw1 kw1Var = (kw1) jmVar.w().get(str3);
            if (kw1Var == null) {
                str3 = eb4.a(jmVar, lowerCase2, lowerCase) + "," + lowerCase;
                kw1Var = (kw1) jmVar.w().get(str3);
                if (kw1Var == null) {
                    return dc1.i();
                }
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (ev1 ev1Var : kw1Var.v()) {
                for (String str4 : ev1Var.v()) {
                    if (linkedHashMap.containsKey(str4)) {
                        xs3.a("Duplicate adapter (" + str4 + ") for ad unit + format " + str3);
                    } else {
                        str4.getClass();
                        Map mapW = ev1Var.w();
                        mapW.getClass();
                        linkedHashMap.put(str4, mapW);
                    }
                }
            }
            return linkedHashMap;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object b(pn pnVar, r10 r10Var) {
        ym ymVar;
        ng1 ng1Var;
        ng1 ng1Var2;
        pn pnVar2;
        ng1 ng1Var3;
        if (r10Var instanceof ym) {
            ymVar = (ym) r10Var;
            int i = ymVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                ymVar.e = i - Integer.MIN_VALUE;
            } else {
                ymVar = new ym(pnVar, r10Var);
            }
        }
        Object obj = ymVar.c;
        Object objF = xz0.f();
        int i2 = ymVar.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = pnVar.f;
                ymVar.a = pnVar;
                ymVar.b = ng1Var;
                ymVar.e = 1;
                if (ng1Var.c(null, ymVar) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var3 = ymVar.b;
                    pnVar2 = ymVar.a;
                    n32.b(obj);
                    try {
                        return pnVar2.h;
                    } finally {
                    }
                }
                pnVar = ymVar.a;
                n32.b(obj);
                ng1Var2 = pnVar.f;
                ymVar.a = pnVar;
                ymVar.b = ng1Var2;
                ymVar.e = 3;
                if (ng1Var2.c(null, ymVar) != objF) {
                    pnVar2 = pnVar;
                    ng1Var3 = ng1Var2;
                    return pnVar2.h;
                }
                return objF;
            }
            ng1 ng1Var4 = ymVar.b;
            pn pnVar3 = ymVar.a;
            n32.b(obj);
            ng1Var = ng1Var4;
            pnVar = pnVar3;
            jm jmVar = pnVar.g;
            ng1Var.b(null);
            ex0 ex0Var = pnVar.d;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:app_settings_expiry_check_in_getter:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                jmVar.getClass();
                ymVar.a = pnVar;
                ymVar.b = null;
                ymVar.e = 2;
                if (pnVar.a(jmVar, (r10) ymVar) != objF) {
                }
                return objF;
            }
            ng1Var2 = pnVar.f;
            ymVar.a = pnVar;
            ymVar.b = ng1Var2;
            ymVar.e = 3;
            if (ng1Var2.c(null, ymVar) != objF) {
            }
            return objF;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object c(pn pnVar, r10 r10Var) {
        in inVar;
        ng1 ng1Var;
        if (r10Var instanceof in) {
            inVar = (in) r10Var;
            int i = inVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                inVar.e = i - Integer.MIN_VALUE;
            } else {
                inVar = new in(pnVar, r10Var);
            }
        }
        Object obj = inVar.c;
        Object objF = xz0.f();
        int i2 = inVar.e;
        boolean z = true;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = pnVar.f;
            inVar.a = pnVar;
            inVar.b = ng1Var;
            inVar.e = 1;
            if (ng1Var.c(null, inVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = inVar.b;
            pn pnVar2 = inVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            pnVar = pnVar2;
        }
        try {
            if (!pnVar.d.O() || !pnVar.e) {
                z = false;
            }
            Boolean boolA = fn.a(z);
            ng1Var.b(null);
            return boolA;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0097  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(pn pnVar, r10 r10Var) {
        xm xmVar;
        ng1 ng1Var;
        ng1 ng1Var2;
        ng1 ng1Var3;
        pn pnVar2;
        if (r10Var instanceof xm) {
            xmVar = (xm) r10Var;
            int i = xmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                xmVar.e = i - Integer.MIN_VALUE;
            } else {
                xmVar = new xm(pnVar, r10Var);
            }
        }
        Object obj = xmVar.c;
        Object objF = xz0.f();
        int i2 = xmVar.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                ng1Var = pnVar.f;
                xmVar.a = pnVar;
                xmVar.b = ng1Var;
                xmVar.e = 1;
                if (ng1Var.c(null, xmVar) != objF) {
                }
                return objF;
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    ng1Var2 = xmVar.b;
                    pnVar2 = xmVar.a;
                    n32.b(obj);
                    try {
                        jm jmVar = pnVar2.g;
                        ng1Var2.b(null);
                        jmVar.getClass();
                        return jmVar;
                    } finally {
                    }
                }
                pnVar = xmVar.a;
                n32.b(obj);
                ng1Var3 = pnVar.f;
                xmVar.a = pnVar;
                xmVar.b = ng1Var3;
                xmVar.e = 3;
                if (ng1Var3.c(null, xmVar) != objF) {
                    pnVar2 = pnVar;
                    ng1Var2 = ng1Var3;
                    jm jmVar2 = pnVar2.g;
                    ng1Var2.b(null);
                    jmVar2.getClass();
                    return jmVar2;
                }
                return objF;
            }
            ng1 ng1Var4 = xmVar.b;
            pn pnVar3 = xmVar.a;
            n32.b(obj);
            ng1Var = ng1Var4;
            pnVar = pnVar3;
            jm jmVar3 = pnVar.g;
            ng1Var2.b(null);
            ex0 ex0Var = pnVar.d;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:app_settings_expiry_check_in_getter:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
                jmVar3.getClass();
                xmVar.a = pnVar;
                xmVar.b = null;
                xmVar.e = 2;
                if (pnVar.a(jmVar3, (r10) xmVar) != objF) {
                }
                return objF;
            }
            ng1Var3 = pnVar.f;
            xmVar.a = pnVar;
            xmVar.b = ng1Var3;
            xmVar.e = 3;
            if (ng1Var3.c(null, xmVar) != objF) {
            }
            return objF;
        } finally {
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        zm zmVar;
        ng1 ng1Var;
        if (r10Var instanceof zm) {
            zmVar = (zm) r10Var;
            int i = zmVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                zmVar.e = i - Integer.MIN_VALUE;
            } else {
                zmVar = new zm(this, r10Var);
            }
        }
        Object obj = zmVar.c;
        Object objF = xz0.f();
        int i2 = zmVar.e;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.f;
            zmVar.a = this;
            zmVar.b = ng1Var;
            zmVar.e = 1;
            if (ng1Var.c(null, zmVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = zmVar.b;
            pn pnVar = zmVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = pnVar;
        }
        try {
            String strD = this.g.D();
            if (strD.length() == 0) {
                strD = null;
            }
            return strD;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(String str, String str2, r10 r10Var) {
        an anVar;
        String lowerCase;
        String lowerCase2;
        ng1 ng1Var;
        Map mapI;
        Map map;
        if (r10Var instanceof an) {
            anVar = (an) r10Var;
            int i = anVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                anVar.g = i - Integer.MIN_VALUE;
            } else {
                anVar = new an(this, r10Var);
            }
        }
        Object obj = anVar.e;
        Object objF = xz0.f();
        int i2 = anVar.g;
        try {
            if (i2 == 0) {
                n32.b(obj);
                Locale locale = Locale.ROOT;
                lowerCase = str2.toLowerCase(locale);
                lowerCase.getClass();
                if (str != null) {
                    lowerCase2 = str.toLowerCase(locale);
                    lowerCase2.getClass();
                    if (lowerCase2 != null) {
                        ng1Var = this.f;
                        anVar.a = this;
                        anVar.b = lowerCase;
                        anVar.c = lowerCase2;
                        anVar.d = ng1Var;
                        anVar.g = 1;
                        if (ng1Var.c(null, anVar) != objF) {
                        }
                        return objF;
                    }
                }
                return dc1.i();
            }
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                map = (Map) anVar.a;
                n32.b(obj);
                Map mapC = cc1.c();
                for (Map.Entry entry : ((Map) obj).entrySet()) {
                    String str3 = (String) entry.getKey();
                    Map map2 = (Map) entry.getValue();
                    ts tsVar = (ts) map.get(str3);
                    if (tsVar != null) {
                        vz0.a aVarU = tsVar.u();
                        aVarU.getClass();
                        tk tkVar = (tk) aVarU;
                        tkVar.getClass();
                        Map mapP = tkVar.p();
                        mapP.getClass();
                        new no0(mapP);
                        map2.getClass();
                        tkVar.j(map2);
                        vz0 vz0VarB = tkVar.b();
                        vz0VarB.getClass();
                        mapC.put(str3, (ts) vz0VarB);
                    }
                }
                for (Map.Entry entry2 : map.entrySet()) {
                    String str4 = (String) entry2.getKey();
                    ts tsVar2 = (ts) entry2.getValue();
                    if (!mapC.containsKey(str4) && tsVar2.x()) {
                        mapC.put(str4, tsVar2);
                    }
                }
                return cc1.b(mapC);
            }
            ng1 ng1Var2 = anVar.d;
            lowerCase2 = anVar.c;
            lowerCase = anVar.b;
            pn pnVar = (pn) anVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = pnVar;
            jm jmVar = this.g;
            ng1Var.b(null);
            jmVar.getClass();
            jmVar.getClass();
            lowerCase2.getClass();
            ex0 ex0Var = this.d;
            ex0Var.getClass();
            i12 i12Var = new i12((String) ex0Var.a("gads:ad_manager_ad_unit_pattern", "^\\/[0-9]*\\/.*|^\\/[0-9]*,[0-9]*\\/.*", yr.o));
            Locale locale2 = Locale.ROOT;
            String lowerCase3 = lowerCase2.toLowerCase(locale2);
            lowerCase3.getClass();
            boolean zE = i12Var.e(lowerCase3);
            i12 i12Var2 = new i12(this.d.d());
            String lowerCase4 = lowerCase2.toLowerCase(locale2);
            lowerCase4.getClass();
            boolean zE2 = i12Var2.e(lowerCase4);
            if (zE) {
                mapI = jmVar.v();
                mapI.getClass();
            } else if (zE2) {
                mapI = jmVar.A();
                mapI.getClass();
            } else {
                mapI = dc1.i();
            }
            anVar.a = mapI;
            anVar.b = null;
            anVar.c = null;
            anVar.d = null;
            anVar.g = 2;
            Object objC = this.c(lowerCase2, lowerCase, anVar);
            if (objC != objF) {
                Map map3 = mapI;
                obj = objC;
                map = map3;
                Map mapC2 = cc1.c();
                while (r12.hasNext()) {
                }
                while (r10.hasNext()) {
                }
                return cc1.b(mapC2);
            }
            return objF;
        } catch (Throwable th) {
            ng1Var.b(null);
            throw th;
        }
    }

    public static List a(Collection collection, ex0 ex0Var) {
        collection.getClass();
        ex0Var.getClass();
        ArrayList arrayList = new ArrayList();
        Iterator it = collection.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            ex0Var.getClass();
            Map mapL = dc1.l(new defpackage.lo1[]{xx2.a("com\\.google\\.ads\\.mediation\\.inmobi\\.InMobiAdapter", "com.google.ads.mediation.inmobi.InMobiMediationAdapter"), xx2.a("com\\.google\\.ads\\.mediation\\.imobile\\.IMobileAdapter", "com.google.ads.mediation.imobile.IMobileMediationAdapter"), xx2.a("com\\.google\\.ads\\.mediation\\.facebook\\.FacebookAdapter", "com.google.ads.mediation.facebook.FacebookMediationAdapter"), xx2.a("com\\.applovin\\.mediation\\.Applovin.*", "com.google.ads.mediation.applovin.AppLovinMediationAdapter"), xx2.a("com\\.vungle\\.mediation\\.Vungle.*", "com.google.ads.mediation.vungle.VungleMediationAdapter"), xx2.a("com\\.google\\.android\\.gms\\.ads\\.mediation\\.ZucksAdapter", "com.google.ads.mediation.zucks.ZucksMediationAdapter"), xx2.a("com\\.google\\.ads\\.mediation\\.unity\\.UnityAdapter", "com.google.ads.mediation.unity.UnityMediationAdapter"), xx2.a("com.google.ads.mediation.chartboost.ChartboostAdapter", "com.google.ads.mediation.chartboost.ChartboostMediationAdapter"), xx2.a("com\\.google\\.ads\\.mediation\\.mytarget\\.MyTarget.*", "com.google.ads.mediation.mytarget.MyTargetMediationAdapter"), xx2.a("jp\\.maio\\.sdk\\.android\\.mediation\\.admob\\.adapter\\..*", "com.google.ads.mediation.maio.MaioMediationAdapter"), xx2.a("com\\.google\\.ads\\.mediation\\.ironsource\\.IronSource.*", "com.google.ads.mediation.ironsource.IronSourceMediationAdapter"), xx2.a("com\\.google\\.android\\.libraries\\.ads\\.mobile\\.maitier\\.scenarios\\.initialization\\.Mismatched.*", "com.google.android.libraries.ads.mobile.maitier.scenarios.initialization.MismatchedInitializingAdapter")});
            mapL.getClass();
            Map map = (Map) ex0Var.a("gads:waterfall_to_init_regex_map", mapL, yr.p);
            ArrayList arrayList2 = new ArrayList();
            for (Map.Entry entry : map.entrySet()) {
                String str2 = new i12((String) entry.getKey()).e(str) ? (String) entry.getValue() : null;
                if (str2 != null) {
                    arrayList2.add(str2);
                }
            }
            yv.B(arrayList, arrayList2);
        }
        return bw.i0(collection, arrayList);
    }

    public final boolean a(jm jmVar) {
        long jW;
        String strB = jmVar.B();
        strB.getClass();
        if (strB.length() == 0) {
            return true;
        }
        ex0 ex0Var = this.d;
        ex0Var.getClass();
        if (((Boolean) ex0Var.a("gads:use_server_defined_cld_ttl:enabled", Boolean.FALSE, yr.b)).booleanValue()) {
            a aVar = s80.b;
            long jG = jmVar.G();
            defpackage.w80 w80Var = defpackage.w80.e;
            jW = u80.t(jG, w80Var);
            if (s80.s(jW, aVar.c())) {
                ex0 ex0Var2 = this.d;
                ex0Var2.getClass();
                jW = ((s80) ex0Var2.a("gads:sdk_defined_cld_ttl_secs", s80.k(u80.s(-1, w80Var)), yr.l)).W();
            }
        } else {
            ex0 ex0Var3 = this.d;
            ex0Var3.getClass();
            a aVar2 = s80.b;
            jW = ((s80) ex0Var3.a("gads:sdk_defined_cld_ttl_secs", hc4.a(-1, defpackage.w80.e, "gads:sdk_defined_cld_ttl_secs", "key"), yr.l)).W();
        }
        if (s80.o(jW, s80.b.c()) > 0) {
            this.c.getClass();
            if (s80.o(u80.t(System.currentTimeMillis() - jmVar.F(), defpackage.w80.d), jW) > 0) {
                return false;
            }
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(jm jmVar, r10 r10Var) {
        jn jnVar;
        pn pnVar;
        ng1 ng1Var;
        if (r10Var instanceof jn) {
            jnVar = (jn) r10Var;
            int i = jnVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                jnVar.e = i - Integer.MIN_VALUE;
            } else {
                jnVar = new jn(this, r10Var);
            }
        }
        Object obj = jnVar.c;
        Object objF = xz0.f();
        int i2 = jnVar.e;
        try {
            if (i2 == 0) {
                n32.b(obj);
                if (!a(jmVar)) {
                    ng1 ng1Var2 = this.f;
                    jnVar.a = this;
                    jnVar.b = ng1Var2;
                    jnVar.e = 1;
                    if (ng1Var2.c(null, jnVar) == objF) {
                        return objF;
                    }
                    pnVar = this;
                    ng1Var = ng1Var2;
                }
                return j03.a;
            }
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1Var = jnVar.b;
            pnVar = jnVar.a;
            n32.b(obj);
            pnVar.g = jm.E();
            pnVar.h = new JsonObject();
            j03 j03Var = j03.a;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x0073, code lost:
    
        if (zn.g(r7, r9, r0) == r1) goto L25;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(pn pnVar, JsonObject jsonObject, long j, r10 r10Var) {
        kn knVar;
        jm jmVar;
        if (r10Var instanceof kn) {
            knVar = (kn) r10Var;
            int i = knVar.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                knVar.e = i - Integer.MIN_VALUE;
            } else {
                knVar = new kn(pnVar, r10Var);
            }
        }
        Object obj = knVar.c;
        Object objF = xz0.f();
        int i2 = knVar.e;
        if (i2 == 0) {
            n32.b(obj);
            defpackage.lo1 lo1VarA = ma1.a(jsonObject, j);
            if (lo1VarA == null) {
                return j03.a;
            }
            jmVar = (jm) lo1VarA.a();
            JsonObject jsonObject2 = (JsonObject) lo1VarA.b();
            knVar.a = pnVar;
            knVar.b = jmVar;
            knVar.e = 1;
            if (pnVar.a(jmVar, jsonObject2, (r10) knVar) != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jm jmVar2 = knVar.b;
        pn pnVar2 = knVar.a;
        n32.b(obj);
        jmVar = jmVar2;
        pnVar = pnVar2;
        a20 a20Var = pnVar.a;
        ln lnVar = new ln(pnVar, jmVar, null);
        knVar.a = null;
        knVar.b = null;
        knVar.e = 2;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(jm jmVar, JsonObject jsonObject, r10 r10Var) {
        mn mnVar;
        ng1 ng1Var;
        if (r10Var instanceof mn) {
            mnVar = (mn) r10Var;
            int i = mnVar.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                mnVar.g = i - Integer.MIN_VALUE;
            } else {
                mnVar = new mn(this, r10Var);
            }
        }
        Object obj = mnVar.e;
        Object objF = xz0.f();
        int i2 = mnVar.g;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = this.f;
            mnVar.a = this;
            mnVar.b = jmVar;
            mnVar.c = jsonObject;
            mnVar.d = ng1Var;
            mnVar.g = 1;
            if (ng1Var.c(null, mnVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ng1 ng1Var2 = mnVar.d;
            jsonObject = mnVar.c;
            jmVar = mnVar.b;
            pn pnVar = mnVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            this = pnVar;
        }
        try {
            this.g = jmVar;
            this.h = jsonObject;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static /* synthetic */ Object a(pn pnVar, boolean z, r10 r10Var) {
        on onVar;
        ng1 ng1Var;
        if (r10Var instanceof on) {
            onVar = (on) r10Var;
            int i = onVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                onVar.f = i - Integer.MIN_VALUE;
            } else {
                onVar = new on(pnVar, r10Var);
            }
        }
        Object obj = onVar.d;
        Object objF = xz0.f();
        int i2 = onVar.f;
        if (i2 == 0) {
            n32.b(obj);
            ng1Var = pnVar.f;
            onVar.a = pnVar;
            onVar.b = ng1Var;
            onVar.c = z;
            onVar.f = 1;
            if (ng1Var.c(null, onVar) == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            z = onVar.c;
            ng1 ng1Var2 = onVar.b;
            pn pnVar2 = onVar.a;
            n32.b(obj);
            ng1Var = ng1Var2;
            pnVar = pnVar2;
        }
        try {
            pnVar.e = z;
            return j03.a;
        } finally {
            ng1Var.b(null);
        }
    }
}
