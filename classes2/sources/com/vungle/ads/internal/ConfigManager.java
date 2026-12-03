package com.vungle.ads.internal;

import android.content.Context;
import com.vungle.ads.NetworkUnreachable;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.PrivacyManager;
import defpackage.as2;
import defpackage.bw;
import defpackage.g12;
import defpackage.i81;
import defpackage.j03;
import defpackage.k81;
import defpackage.s92;
import defpackage.v21;
import defpackage.vz0;
import defpackage.y61;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ConfigManager {
    public static volatile com.vungle.ads.internal.model.w2 a;
    public static volatile Map b;
    public static volatile com.vungle.ads.internal.model.i2 c;
    public static volatile List d;
    public static volatile String e;
    public static Map f;
    public static String h;
    public static final ConfigManager INSTANCE = new ConfigManager();
    public static final g81 g = i81.b(k81.a, t0.a);

    private ConfigManager() {
    }

    public static Map a(Context context, com.vungle.ads.internal.model.w2 w2Var, p0 p0Var, i2 i2Var, ServiceLocator serviceLocator, FilePreferences filePreferences) throws Throwable {
        Boolean bool;
        FilePreferences filePreferences2;
        com.vungle.ads.internal.model.s2 s2Var;
        Boolean bool2;
        com.vungle.ads.internal.model.s2 s2Var2;
        Integer num;
        a = w2Var;
        if (p0Var != p0.AD_RESPONSE) {
            b = w2Var != null ? w2Var.e() : null;
        }
        c = w2Var != null ? w2Var.c() : null;
        d = w2Var != null ? w2Var.d() : null;
        VungleApiClient vungleApiClient = (VungleApiClient) serviceLocator.getService(VungleApiClient.class);
        com.vungle.ads.internal.executor.a aVar = (com.vungle.ads.internal.executor.a) serviceLocator.getService(com.vungle.ads.internal.executor.a.class);
        AnalyticsClient analyticsClient = AnalyticsClient.INSTANCE;
        com.vungle.ads.internal.executor.j jVarE = ((com.vungle.ads.internal.executor.d) aVar).e();
        com.vungle.ads.internal.model.w2 w2Var2 = a;
        boolean zBooleanValue = true;
        int iIntValue = (w2Var2 == null || (s2Var2 = w2Var2.d) == null || (num = s2Var2.a) == null) ? 1 : num.intValue();
        com.vungle.ads.internal.model.w2 w2Var3 = a;
        analyticsClient.a(vungleApiClient, jVarE, iIntValue, (w2Var3 == null || (s2Var = w2Var3.d) == null || (bool2 = s2Var.b) == null) ? false : bool2.booleanValue());
        if (p0Var != p0.INIT_CACHED && w2Var != null) {
            a(w2Var, filePreferences);
            String strA = w2Var.a();
            if (strA != null) {
                ConfigManager configManager = INSTANCE;
                configManager.getClass();
                context.getClass();
                synchronized (configManager) {
                    e = strA;
                    j03 j03Var = j03.a;
                }
                ServiceLocator serviceLocatorA = q1.a();
                if (serviceLocatorA != null && (filePreferences2 = (FilePreferences) serviceLocatorA.getService(FilePreferences.class)) != null) {
                    filePreferences2.a("config_extension", strA).b();
                }
            }
        }
        if (i2Var != null) {
            AnalyticsClient.a(analyticsClient, i2Var, (com.vungle.ads.internal.util.s) null, 6);
        }
        PrivacyManager privacyManager = PrivacyManager.INSTANCE;
        com.vungle.ads.internal.model.w2 w2Var4 = a;
        if (w2Var4 != null && (bool = w2Var4.h) != null) {
            zBooleanValue = bool.booleanValue();
        }
        privacyManager.getClass();
        PrivacyManager.a(zBooleanValue);
        Map mapE = w2Var != null ? w2Var.e() : null;
        if (mapE == null || mapE.isEmpty() || vz0.a(mapE, f)) {
            return null;
        }
        f = mapE;
        return mapE;
    }

    public static long b() {
        Long l;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (l = w2Var.p) == null) {
            return -1L;
        }
        return l.longValue();
    }

    public static void c() {
        ServiceLocator serviceLocator;
        final Map map = b;
        if (map == null || map.isEmpty() || (serviceLocator = ServiceLocator.INSTANCE) == null) {
            return;
        }
        final com.vungle.ads.internal.downloader.t tVar = (com.vungle.ads.internal.downloader.t) serviceLocator.getService(com.vungle.ads.internal.downloader.t.class);
        ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) serviceLocator.getService(com.vungle.ads.internal.executor.a.class))).a.execute(new Runnable() { // from class: my
            @Override // java.lang.Runnable
            public final void run() {
                ConfigManager.a(map, tVar);
            }
        });
    }

    public static boolean d() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.n) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static String e() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.e : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.a : str;
    }

    public static int f() {
        com.vungle.ads.internal.model.b2 b2Var;
        Integer num;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (b2Var = w2Var.a) == null || (num = b2Var.b) == null) {
            return 3;
        }
        return num.intValue();
    }

    public static long g() {
        com.vungle.ads.internal.model.b2 b2Var;
        Long l;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (b2Var = w2Var.a) == null || (l = b2Var.a) == null) {
            return 1048576000L;
        }
        return l.longValue() * 1048576;
    }

    public static String h() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.c : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.b : str;
    }

    public static String i() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.e;
    }

    public static String j() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.f;
    }

    public static String k() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.c;
    }

    public static String l() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null) {
            return null;
        }
        return l2Var.b;
    }

    public static boolean m() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.l2 l2Var;
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (v2Var = w2Var.f) == null || (l2Var = v2Var.a) == null || (bool = l2Var.a) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static String n() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.d : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.c : str;
    }

    public static String o() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        if (i2Var != null) {
            return i2Var.b;
        }
        return null;
    }

    public static com.vungle.ads.internal.model.o2 p() {
        com.vungle.ads.internal.model.v2 v2Var;
        com.vungle.ads.internal.model.p2 p2Var;
        LinkedHashMap linkedHashMap = com.vungle.ads.internal.model.o2.b;
        com.vungle.ads.internal.model.w2 w2Var = a;
        return (com.vungle.ads.internal.model.o2) com.vungle.ads.internal.model.o2.b.get((w2Var == null || (v2Var = w2Var.f) == null || (p2Var = v2Var.b) == null) ? null : p2Var.a);
    }

    public static boolean q() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.s) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean r() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.r) == null) {
            return true;
        }
        return bool.booleanValue();
    }

    public static boolean s() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.o) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public static boolean t() {
        Boolean bool;
        com.vungle.ads.internal.model.w2 w2Var = a;
        if (w2Var == null || (bool = w2Var.m) == null) {
            return false;
        }
        return bool.booleanValue();
    }

    public final String getAdsEndpoint() {
        com.vungle.ads.internal.model.i2 i2Var = c;
        String str = null;
        String str2 = i2Var != null ? i2Var.a : null;
        if (str2 != null && str2.length() != 0) {
            str = str2;
        }
        return str == null ? Constants.DEFAULT_ADS_ENDPOINT : str;
    }

    public final String getConfigExtension() {
        String str = e;
        return str == null ? "" : str;
    }

    public static void b(String str) {
        str.getClass();
        h = str;
    }

    public final void a(Context context, com.vungle.ads.internal.model.w2 w2Var, p0 p0Var, i2 i2Var) {
        Long l;
        char c2;
        context.getClass();
        p0Var.getClass();
        try {
            synchronized (this) {
                try {
                    ServiceLocator serviceLocatorA = q1.a();
                    if (serviceLocatorA == null) {
                        return;
                    }
                    FilePreferences filePreferences = (FilePreferences) serviceLocatorA.getService(FilePreferences.class);
                    INSTANCE.getClass();
                    if (w2Var == null || (l = w2Var.p) == null || l.longValue() == -1) {
                        c2 = 0;
                    } else {
                        c2 = w2Var.c == null ? (char) 1 : (char) 2;
                    }
                    if (c2 == 0) {
                        boolean z = com.vungle.ads.internal.util.u.a;
                        com.vungle.ads.internal.util.t.b("ConfigManager", "Config is not available.");
                        return;
                    }
                    if (c2 != 1) {
                        Map mapA = a(context, w2Var, p0Var, i2Var, serviceLocatorA, filePreferences);
                        j03 j03Var = j03.a;
                        if (mapA != null) {
                            a(mapA);
                            return;
                        }
                        return;
                    }
                    if (p0Var != p0.INIT_CACHED && w2Var != null) {
                        Long l2 = w2Var.p;
                        long jLongValue = l2 != null ? l2.longValue() : -1L;
                        com.vungle.ads.internal.model.w2 w2Var2 = a;
                        if (w2Var2 != null) {
                            w2Var2.p = Long.valueOf(jLongValue);
                        }
                        com.vungle.ads.internal.model.w2 w2Var3 = a;
                        if (w2Var3 != null) {
                            a(w2Var3, filePreferences);
                        }
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } catch (Exception e2) {
            boolean z2 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while validating config: ");
            sbA.append(e2.getMessage());
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
        }
    }

    public static void a(final Map map) {
        ServiceLocator serviceLocator = ServiceLocator.INSTANCE;
        if (serviceLocator == null) {
            return;
        }
        final com.vungle.ads.internal.downloader.t tVar = (com.vungle.ads.internal.downloader.t) serviceLocator.getService(com.vungle.ads.internal.downloader.t.class);
        ((com.vungle.ads.internal.executor.d) ((com.vungle.ads.internal.executor.a) serviceLocator.getService(com.vungle.ads.internal.executor.a.class))).a.execute(new Runnable() { // from class: ly
            @Override // java.lang.Runnable
            public final void run() {
                ConfigManager.a(tVar, map);
            }
        });
    }

    public static final void a(Map map, com.vungle.ads.internal.downloader.t tVar) {
        tVar.getClass();
        Set<String> setKeySet = map.keySet();
        ArrayList arrayList = new ArrayList();
        for (String str : setKeySet) {
            tVar.getClass();
            String strA = com.vungle.ads.internal.downloader.t.a(str);
            if (strA != null) {
                arrayList.add(strA);
            }
        }
        tVar.a(bw.z0(arrayList));
        tVar.a(map);
    }

    public static final void a(com.vungle.ads.internal.downloader.t tVar, Map map) {
        tVar.getClass();
        map.getClass();
        tVar.b(map);
    }

    public static j3 a(String str) {
        List list = d;
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (vz0.a(((j3) next).b(), str)) {
                obj = next;
                break;
            }
        }
        return (j3) obj;
    }

    public static com.vungle.ads.internal.model.w2 a(FilePreferences filePreferences, String str) {
        Long lA;
        filePreferences.getClass();
        str.getClass();
        try {
            String string = filePreferences.getString("config_app_id");
            if (string != null && string.length() != 0 && as2.z(string, str, true)) {
                String string2 = filePreferences.getString("config_response");
                if (string2 == null) {
                    return null;
                }
                long jA = filePreferences.a("config_update_time", 0L);
                INSTANCE.getClass();
                v21 v21Var = (v21) g.getValue();
                y61 y61VarB = s92.b(v21Var.a(), g12.k(com.vungle.ads.internal.model.w2.class));
                y61VarB.getClass();
                com.vungle.ads.internal.model.w2 w2Var = (com.vungle.ads.internal.model.w2) v21Var.c(y61VarB, string2);
                com.vungle.ads.internal.model.f2 f2VarB = w2Var.b();
                if (((f2VarB == null || (lA = f2VarB.a()) == null) ? -1L : lA.longValue()) + jA < System.currentTimeMillis()) {
                    boolean z = com.vungle.ads.internal.util.u.a;
                    com.vungle.ads.internal.util.t.c("ConfigManager", "cache config expired. re-config");
                    return null;
                }
                boolean z2 = com.vungle.ads.internal.util.u.a;
                com.vungle.ads.internal.util.t.c("ConfigManager", "use cache config.");
                return w2Var;
            }
            boolean z3 = com.vungle.ads.internal.util.u.a;
            com.vungle.ads.internal.util.t.c("ConfigManager", "app id mismatch, re-config");
            return null;
        } catch (Exception e2) {
            boolean z4 = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Error while parsing cached config: ");
            sbA.append(e2.getMessage());
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
            return null;
        }
    }

    public static void a(com.vungle.ads.internal.model.w2 w2Var, FilePreferences filePreferences) {
        w2Var.getClass();
        filePreferences.getClass();
        try {
            String str = h;
            if (str == null) {
                vz0.l("applicationId");
                str = null;
            }
            filePreferences.a("config_app_id", str);
            filePreferences.b("config_update_time", System.currentTimeMillis());
            v21 v21Var = (v21) g.getValue();
            y61 y61VarB = s92.b(v21Var.a(), g12.k(com.vungle.ads.internal.model.w2.class));
            y61VarB.getClass();
            filePreferences.a("config_response", v21Var.b(y61VarB, w2Var));
            filePreferences.b();
        } catch (Exception e2) {
            boolean z = com.vungle.ads.internal.util.u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception: ");
            sbA.append(e2.getMessage());
            sbA.append(" for updating cached config");
            com.vungle.ads.internal.util.t.b("ConfigManager", sbA.toString());
        }
    }

    public final void a() {
        synchronized (this) {
            c = null;
            d = null;
            a = null;
            b = null;
            e = null;
            f = null;
            j03 j03Var = j03.a;
        }
    }

    public static void a(Context context, n2 n2Var) {
        context.getClass();
        n2Var.getClass();
        try {
            com.vungle.ads.internal.network.m mVarA = ((VungleApiClient) i81.b(k81.a, new q0(context)).getValue()).a();
            if (mVarA != null) {
                mVarA.a(new r0(context, n2Var));
            }
        } catch (Throwable th) {
            if (th instanceof UnknownHostException ? true : th instanceof SecurityException) {
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Config unknown: ");
                sbA.append(th.getMessage());
                new NetworkUnreachable(sbA.toString()).logErrorNoReturnValue$vungle_ads_release();
            } else {
                StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("Config: ");
                sbA2.append(th.getMessage());
                new NetworkUnreachable(sbA2.toString()).logErrorNoReturnValue$vungle_ads_release();
            }
            n2Var.invoke(Boolean.FALSE);
        }
    }
}
