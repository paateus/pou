package com.vungle.ads.internal.model;

import com.unity3d.services.UnityAdsConstants;
import com.vungle.ads.AdConfig;
import com.vungle.ads.TpatError;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.as2;
import defpackage.b41;
import defpackage.bw;
import defpackage.c41;
import defpackage.ej;
import defpackage.es2;
import defpackage.g12;
import defpackage.gb1;
import defpackage.i12;
import defpackage.j31;
import defpackage.l32;
import defpackage.l61;
import defpackage.n32;
import defpackage.nr2;
import defpackage.ns1;
import defpackage.o91;
import defpackage.q10;
import defpackage.uv;
import defpackage.vz0;
import defpackage.xv;
import defpackage.y61;
import defpackage.yx;
import java.io.File;
import java.net.URI;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class i0 {
    public static final p Companion = new p();
    public final List a;
    public final w2 b;
    public Long c;
    public ConcurrentHashMap d;
    public Map e;
    public boolean f;
    public AdConfig g;
    public com.vungle.ads.internal.util.s h;
    public String i;

    public /* synthetic */ i0(int i, List list, w2 w2Var, Long l, ConcurrentHashMap concurrentHashMap, Map map, boolean z, String str) {
        if ((i & 1) == 0) {
            this.a = null;
        } else {
            this.a = list;
        }
        if ((i & 2) == 0) {
            this.b = null;
        } else {
            this.b = w2Var;
        }
        if ((i & 4) == 0) {
            this.c = null;
        } else {
            this.c = l;
        }
        if ((i & 8) == 0) {
            this.d = new ConcurrentHashMap();
        } else {
            this.d = concurrentHashMap;
        }
        if ((i & 16) == 0) {
            this.e = new HashMap();
        } else {
            this.e = map;
        }
        if ((i & 32) == 0) {
            this.f = false;
        } else {
            this.f = z;
        }
        this.g = null;
        this.h = null;
        if ((i & 64) == 0) {
            this.i = null;
        } else {
            this.i = str;
        }
    }

    public final String A() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.a;
        }
        return null;
    }

    public final void B() {
        this.c = Long.valueOf(System.currentTimeMillis());
    }

    public final void C() {
        this.f = true;
    }

    public final String D() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.t;
        }
        return null;
    }

    public final boolean E() {
        i iVarK = k();
        return (iVarK != null ? vz0.a(iVarK.l(), Boolean.TRUE) : false) && !y();
    }

    public final ArrayList a(File file) {
        i0 i0Var;
        v vVarJ;
        Map mapA;
        i iVarK;
        String strM;
        Object objB;
        File parentFile;
        file.getClass();
        ArrayList arrayList = new ArrayList();
        lo1 lo1Var = null;
        if (!y() && (iVarK = k()) != null && (strM = iVarK.m()) != null) {
            String str = com.vungle.ads.internal.util.n.a(strM) ? strM : null;
            if (str != null) {
                try {
                    l32.a aVar = l32.b;
                    String path = new URI(str).getPath();
                    path.getClass();
                    List listE0 = es2.E0(es2.b1(path, '/'), new char[]{'/'}, false, 0, 6, null);
                    objB = l32.b(listE0.size() >= 2 ? bw.c0(bw.r0(listE0, 2), "_", null, null, 0, null, null, 62, null) : "index.html");
                } catch (Throwable th) {
                    l32.a aVar2 = l32.b;
                    objB = l32.b(n32.a(th));
                }
                if (l32.g(objB)) {
                    objB = null;
                }
                String str2 = (String) objB;
                if (str2 != null && (parentFile = file.getParentFile()) != null) {
                    lo1Var = new lo1(str, new File(parentFile, str2));
                }
            }
        }
        if (lo1Var != null) {
            String str3 = (String) lo1Var.a();
            File file2 = (File) lo1Var.b();
            i0Var = this;
            i0Var.i = file2.getAbsolutePath();
            if (!file2.exists()) {
                boolean z = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.a("AdPayload", "No cacheable index file found, creating new one: " + file2);
                String absolutePath = file2.getAbsolutePath();
                absolutePath.getClass();
                arrayList.add(new b("vmURL", str3, absolutePath, true));
            }
        } else {
            i0Var = this;
        }
        i iVarK2 = i0Var.k();
        if (iVarK2 != null && (vVarJ = iVarK2.j()) != null && (mapA = vVarJ.a()) != null) {
            for (Map.Entry entry : mapA.entrySet()) {
                String str4 = (String) entry.getKey();
                o oVar = (o) entry.getValue();
                String strB = oVar.b();
                if (strB != null && com.vungle.ads.internal.util.n.a(strB)) {
                    String absolutePath2 = new File(file, com.vungle.ads.internal.util.n.a(strB, oVar.a())).getAbsolutePath();
                    absolutePath2.getClass();
                    arrayList.add(new b(str4, strB, absolutePath2, i0Var.y() || !i0Var.b()));
                }
            }
        }
        if (arrayList.size() > 1) {
            xv.A(arrayList, new h0());
        }
        return arrayList;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    public final List b(String str, String str2, String str3) {
        Map mapK;
        Map mapK2;
        str.getClass();
        i iVarK = k();
        if (iVarK != null && (mapK2 = iVarK.k()) != null && !mapK2.containsKey(str)) {
            new TpatError(Sdk.SDKError.Reason.INVALID_TPAT_KEY, com.iab.omid.library.vungle.d.a("Arbitrary tpat key: ", str)).setLogEntry$vungle_ads_release(this.h).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        i iVarK2 = k();
        List list = (iVarK2 == null || (mapK = iVarK2.k()) == null) ? null : (List) mapK.get(str);
        if (list == null || list.isEmpty()) {
            new TpatError(Sdk.SDKError.Reason.EMPTY_TPAT_ERROR, com.iab.omid.library.vungle.d.a("Empty tpat key: ", str)).setLogEntry$vungle_ads_release(this.h).logErrorNoReturnValue$vungle_ads_release();
            return null;
        }
        switch (str.hashCode()) {
            case -2125915830:
                if (str.equals("checkpoint.0")) {
                    ArrayList arrayList = new ArrayList(uv.w(list, 10));
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(a(a(a((String) it.next(), "{{{remote_play}}}", String.valueOf(!this.f)), "{{{carrier}}}", str2), "{{{vol}}}", str3));
                    }
                    return arrayList;
                }
                return list;
            case -747709511:
                if (str.equals("video.length")) {
                    ArrayList arrayList2 = new ArrayList(uv.w(list, 10));
                    Iterator it2 = list.iterator();
                    while (it2.hasNext()) {
                        arrayList2.add(a((String) it2.next(), "{{{vlen}}}", str2));
                    }
                    return arrayList2;
                }
                return list;
            case -132489083:
                if (str.equals("ad.loadDuration")) {
                    ArrayList arrayList3 = new ArrayList(uv.w(list, 10));
                    Iterator it3 = list.iterator();
                    while (it3.hasNext()) {
                        arrayList3.add(a((String) it3.next(), "{{{time_dl}}}", str2));
                    }
                    return arrayList3;
                }
                return list;
            case 1516630125:
                if (str.equals("ad.close")) {
                    ArrayList arrayList4 = new ArrayList(uv.w(list, 10));
                    Iterator it4 = list.iterator();
                    while (it4.hasNext()) {
                        arrayList4.add(a(a((String) it4.next(), "{{{dur}}}", str2), "{{{vol}}}", str3));
                    }
                    return arrayList4;
                }
                return list;
            case 1940309120:
                if (str.equals("deeplink.click")) {
                    ArrayList arrayList5 = new ArrayList(uv.w(list, 10));
                    Iterator it5 = list.iterator();
                    while (it5.hasNext()) {
                        arrayList5.add(a((String) it5.next(), "{{{is_success}}}", str2));
                    }
                    return arrayList5;
                }
                return list;
            default:
                return list;
        }
    }

    public final i c() {
        return k();
    }

    public final int d() {
        f fVar;
        Integer num;
        i iVarK = k();
        if (iVarK == null || (fVar = iVarK.z) == null || (num = fVar.a) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final String e() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.w;
        }
        return null;
    }

    public final w2 f() {
        return this.b;
    }

    public final b41 g() {
        LinkedHashMap linkedHashMapR = r();
        c41 c41Var = new c41();
        for (Map.Entry entry : linkedHashMapR.entrySet()) {
            j31.c(c41Var, (String) entry.getKey(), (String) entry.getValue());
        }
        return c41Var.a();
    }

    public final String h() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.a;
        }
        return null;
    }

    public final s i() {
        List list = this.a;
        if (list == null || list.isEmpty()) {
            return null;
        }
        return (s) list.get(0);
    }

    public final AdConfig j() {
        return this.g;
    }

    public final i k() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.b;
        }
        return null;
    }

    public final String l() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.c;
        }
        return null;
    }

    public final l m() {
        s sVarI = i();
        if (sVarI != null) {
            return sVarI.c;
        }
        return null;
    }

    public final String n() {
        String str;
        i iVarK = k();
        return (iVarK == null || (str = iVarK.v) == null) ? "unknown" : str;
    }

    public final String o() {
        v vVar;
        Map map;
        i iVarK = k();
        if (iVarK == null || (vVar = iVarK.u) == null || (map = vVar.a) == null) {
            return null;
        }
        return (String) map.get("OBSERVED_EXPERIMENTS");
    }

    public final String p() {
        return this.i;
    }

    public final com.vungle.ads.internal.util.s q() {
        return this.h;
    }

    public final LinkedHashMap r() {
        v vVar;
        Map map;
        v vVar2;
        Map map2;
        i iVarK = k();
        if ((iVarK != null ? iVarK.u : null) == null) {
            kn.a("Advertisement does not have MRAID Arguments!");
            return null;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        i iVarK2 = k();
        if (iVarK2 != null && (vVar2 = iVarK2.u) != null && (map2 = vVar2.a) != null) {
            linkedHashMap.putAll(map2);
        }
        i iVarK3 = k();
        if (iVarK3 != null && (vVar = iVarK3.u) != null && (map = vVar.b) != null) {
            for (Map.Entry entry : map.entrySet()) {
                String str = ((o) entry.getValue()).a;
                if (str != null) {
                    linkedHashMap.put(entry.getKey(), str);
                }
            }
        }
        if (!this.d.isEmpty()) {
            linkedHashMap.putAll(this.d);
        }
        if (!this.e.isEmpty()) {
            linkedHashMap.putAll(this.e);
        }
        return linkedHashMap;
    }

    public final String s() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.i;
        }
        return null;
    }

    public final String t() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.o;
        }
        return null;
    }

    public final f0 u() {
        i iVarK = k();
        if (iVarK != null) {
            return iVarK.A;
        }
        return null;
    }

    public final boolean v() {
        i iVarK = k();
        if (iVarK == null) {
            return false;
        }
        Long l = this.c;
        if (iVarK.e != null && l != null) {
            if ((System.currentTimeMillis() - l.longValue()) / 1000 > (iVarK.e != null ? Long.valueOf(r10.intValue()) : null).longValue()) {
                return true;
            }
        } else if (iVarK.d != null) {
            if (System.currentTimeMillis() / 1000 > (iVarK.d != null ? Long.valueOf(r10.intValue()) : null).longValue()) {
                return true;
            }
        }
        return false;
    }

    public final boolean w() {
        v vVarJ;
        Map mapB;
        String str;
        i iVarK = k();
        return (iVarK == null || (vVarJ = iVarK.j()) == null || (mapB = vVarJ.b()) == null || (str = (String) mapB.get("AD_PODDING")) == null || !as2.z(str, "true", true)) ? false : true;
    }

    public final boolean x() {
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (bool = iVarK.g) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final boolean y() {
        return vz0.a(D(), "native");
    }

    public final boolean z() {
        z zVar;
        c0 c0Var;
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (zVar = iVarK.s) == null || (c0Var = zVar.a) == null || (bool = c0Var.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final int a() {
        f fVar;
        Integer num;
        i iVarK = k();
        if (iVarK == null || (fVar = iVarK.z) == null || (num = fVar.b) == null) {
            return 0;
        }
        return num.intValue();
    }

    public final void a(AdConfig adConfig) {
        this.g = adConfig;
    }

    public final void a(com.vungle.ads.internal.util.s sVar) {
        this.h = sVar;
    }

    public final boolean a(String str) {
        v vVarJ;
        Map mapA;
        str.getClass();
        if (!y()) {
            i iVarK = k();
            if (vz0.a(iVarK != null ? iVarK.m() : null, str)) {
                return true;
            }
        }
        i iVarK2 = k();
        if (iVarK2 == null || (vVarJ = iVarK2.j()) == null || (mapA = vVarJ.a()) == null) {
            return false;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Map.Entry entry : mapA.entrySet()) {
            if (vz0.a(((o) entry.getValue()).b(), str)) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        return !linkedHashMap.isEmpty();
    }

    public final boolean b() {
        Boolean bool;
        i iVarK = k();
        if (iVarK == null || (bool = iVarK.h) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static final void a(i0 i0Var, yx yxVar, ns1 ns1Var) {
        i0Var.getClass();
        yxVar.getClass();
        ns1Var.getClass();
        if (yxVar.e(ns1Var, 0) || i0Var.a != null) {
            yxVar.x(ns1Var, 0, new ej(q.a), i0Var.a);
        }
        if (yxVar.e(ns1Var, 1) || i0Var.b != null) {
            yxVar.x(ns1Var, 1, v1.a, i0Var.b);
        }
        if (yxVar.e(ns1Var, 2) || i0Var.c != null) {
            yxVar.x(ns1Var, 2, gb1.a, i0Var.c);
        }
        if (yxVar.e(ns1Var, 3) || !vz0.a(i0Var.d, new ConcurrentHashMap())) {
            l61 l61VarB = g12.b(ConcurrentHashMap.class);
            nr2 nr2Var = nr2.a;
            yxVar.B(ns1Var, 3, new q10(l61VarB, null, new y61[]{nr2Var, nr2Var}), i0Var.d);
        }
        if (yxVar.e(ns1Var, 4) || !vz0.a(i0Var.e, new HashMap())) {
            nr2 nr2Var2 = nr2.a;
            yxVar.B(ns1Var, 4, new o91(nr2Var2, nr2Var2), i0Var.e);
        }
        if (yxVar.e(ns1Var, 5) || i0Var.f) {
            yxVar.n(ns1Var, 5, i0Var.f);
        }
        if (!yxVar.e(ns1Var, 6) && i0Var.i == null) {
            return;
        }
        yxVar.x(ns1Var, 6, nr2.a, i0Var.i);
    }

    public static /* synthetic */ List a(i0 i0Var, String str, String str2, int i) {
        if ((i & 2) != 0) {
            str2 = null;
        }
        return i0Var.b(str, str2, null);
    }

    public final void a(String str, String str2, String str3, String str4) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        if (str.length() > 0) {
            this.e.put("INCENTIVIZED_TITLE_TEXT", str);
        }
        if (str2.length() > 0) {
            this.e.put("INCENTIVIZED_BODY_TEXT", str2);
        }
        if (str3.length() > 0) {
            this.e.put("INCENTIVIZED_CONTINUE_TEXT", str3);
        }
        if (str4.length() > 0) {
            this.e.put("INCENTIVIZED_CLOSE_TEXT", str4);
        }
    }

    public final int a(Boolean bool) {
        Integer numG;
        int iIntValue;
        Integer numH;
        if (vz0.a(bool, Boolean.TRUE)) {
            i iVarK = k();
            if (iVarK == null || (numH = iVarK.h()) == null) {
                return 0;
            }
            iIntValue = numH.intValue();
        } else {
            i iVarK2 = k();
            if (iVarK2 == null || (numG = iVarK2.g()) == null) {
                return 0;
            }
            iIntValue = numG.intValue();
        }
        return iIntValue * UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT;
    }

    public static String a(String str, String str2, String str3) {
        if (str3 == null) {
            str3 = "";
        }
        String strQuote = Pattern.quote(str2);
        strQuote.getClass();
        return new i12(strQuote).f(str, new g0(str3));
    }

    public final synchronized void a(File file, String str) {
        str.getClass();
        file.getClass();
        if (file.exists()) {
            ConcurrentHashMap concurrentHashMap = this.d;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("file://");
            sbA.append(file.getAbsolutePath());
            concurrentHashMap.put(str, sbA.toString());
        }
    }
}
