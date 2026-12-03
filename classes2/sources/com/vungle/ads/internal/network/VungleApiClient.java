package com.vungle.ads.internal.network;

import android.app.UiModeManager;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.security.NetworkSecurityPolicy;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.WindowManager;
import android.webkit.URLUtil;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import com.unity3d.ads.core.data.datasource.AndroidTcfDataSource;
import com.unity3d.ads.gatewayclient.CommonGatewayClient;
import com.vungle.ads.VungleAdSize;
import com.vungle.ads.VungleAds;
import com.vungle.ads.VungleCSBData;
import com.vungle.ads.internal.AnalyticsClient;
import com.vungle.ads.internal.ConfigManager;
import com.vungle.ads.internal.j2;
import com.vungle.ads.internal.model.a1;
import com.vungle.ads.internal.model.b3;
import com.vungle.ads.internal.model.c3;
import com.vungle.ads.internal.model.d1;
import com.vungle.ads.internal.model.d3;
import com.vungle.ads.internal.model.h1;
import com.vungle.ads.internal.model.j0;
import com.vungle.ads.internal.model.j3;
import com.vungle.ads.internal.model.k1;
import com.vungle.ads.internal.model.m0;
import com.vungle.ads.internal.model.n1;
import com.vungle.ads.internal.model.q1;
import com.vungle.ads.internal.model.t1;
import com.vungle.ads.internal.model.u0;
import com.vungle.ads.internal.model.u1;
import com.vungle.ads.internal.model.x0;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.persistence.FilePreferences;
import com.vungle.ads.internal.privacy.COPPA;
import com.vungle.ads.internal.privacy.PrivacyConsent;
import com.vungle.ads.internal.privacy.PrivacyManager;
import com.vungle.ads.internal.protos.Sdk;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.as2;
import defpackage.b41;
import defpackage.bw;
import defpackage.c41;
import defpackage.g12;
import defpackage.i81;
import defpackage.k31;
import defpackage.k81;
import defpackage.qz0;
import defpackage.s92;
import defpackage.sv;
import defpackage.tv;
import defpackage.u31;
import defpackage.v21;
import defpackage.vz0;
import defpackage.y61;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class VungleApiClient {
    private static final String BASE_URL = "https://config.ads.vungle.com/";
    private static final boolean interceptorEnabled = false;
    public final Context a;
    public final com.vungle.ads.internal.platform.f b;
    public final FilePreferences c;
    public e0 d;
    public e0 e;
    public c3 f;
    public j0 g;
    public m0 h;
    public String i;
    public Boolean j;
    public final g81 k;
    public ConcurrentHashMap l;
    public tz0 m;
    private static final Set<tz0> networkInterceptors = new HashSet();
    private static final Set<tz0> logInterceptors = new HashSet();
    public static final v21 n = u31.b(null, s.a, 1, null);

    public VungleApiClient(Context context, com.vungle.ads.internal.platform.f fVar, FilePreferences filePreferences) {
        context.getClass();
        fVar.getClass();
        filePreferences.getClass();
        this.a = context;
        this.b = fVar;
        this.c = filePreferences;
        this.i = System.getProperty("http.agent");
        this.k = i81.b(k81.a, new a0(context));
        this.l = new ConcurrentHashMap();
        this.m = new tz0() { // from class: o43
            public final h32 intercept(a aVar) {
                return VungleApiClient.a(this.a, aVar);
            }
        };
        a aVar = new a();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        a aVarO = aVar.P(60L, timeUnit).f(60L, timeUnit).a(this.m).O(new v());
        if (interceptorEnabled) {
            Iterator<tz0> it = logInterceptors.iterator();
            while (it.hasNext()) {
                aVarO.a(it.next());
            }
            Iterator<tz0> it2 = networkInterceptors.iterator();
            while (it2.hasNext()) {
                aVarO.b(it2.next());
            }
        }
        am1 am1VarC = aVarO.c();
        am1 am1VarC2 = aVarO.a(new u()).c();
        this.e = new e0(am1VarC);
        this.d = new e0(am1VarC2);
    }

    public static t1 c(boolean z) {
        String value;
        t1 t1Var = new t1(null, null, null, null, null);
        PrivacyManager.INSTANCE.getClass();
        String strB = PrivacyManager.b();
        String str = PrivacyManager.e;
        if (str == null) {
            str = "no_interaction";
        }
        String str2 = str;
        String str3 = PrivacyManager.f;
        String str4 = str3 == null ? "" : str3;
        Long l = PrivacyManager.g;
        t1Var.a = new h1(l != null ? l.longValue() : 0L, strB, str2, str4);
        PrivacyConsent privacyConsent = PrivacyManager.h;
        if (privacyConsent == null || (value = privacyConsent.getValue()) == null) {
            value = PrivacyConsent.UNKNOWN.getValue();
        }
        t1Var.b = new x0(value);
        if (PrivacyManager.c() != COPPA.COPPA_NOTSET) {
            t1Var.c = new a1(PrivacyManager.c().getValue());
        }
        if (PrivacyManager.f()) {
            SharedPreferences sharedPreferences = PrivacyManager.j;
            String string = sharedPreferences != null ? sharedPreferences.getString(AndroidTcfDataSource.TCF_TCSTRING_KEY, "") : null;
            t1Var.e = new k1(string != null ? string : "");
        }
        if (z) {
            t1Var.d = VungleAds.firstPartyData;
        }
        return t1Var;
    }

    public final synchronized c3 a(boolean z) {
        c3 c3VarA;
        String str;
        try {
            c3 c3VarA2 = this.f;
            if (c3VarA2 == null) {
                c3VarA2 = a(this.a);
                this.f = c3VarA2;
            }
            c3VarA = c3.a(c3VarA2);
            b3 b3Var = new b3();
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Object systemService = this.a.getSystemService("window");
            systemService.getClass();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            c3VarA.a(displayMetrics.heightPixels);
            c3VarA.b(displayMetrics.widthPixels);
            j0 j0VarA = this.g;
            if (j0VarA == null) {
                j0VarA = ((com.vungle.ads.internal.platform.c) this.b).a();
            }
            this.g = j0VarA;
            String strA = j0VarA.a();
            j0 j0Var = this.g;
            Boolean boolValueOf = j0Var != null ? Boolean.valueOf(j0Var.b()) : null;
            PrivacyManager.INSTANCE.getClass();
            if (PrivacyManager.e()) {
                if (strA != null) {
                    if (vz0.a("Amazon", Build.MANUFACTURER)) {
                        b3Var.a(strA);
                    } else {
                        b3Var.f(strA);
                    }
                    c3VarA.a(strA);
                } else {
                    c3VarA.a("");
                }
            }
            if (z || !PrivacyManager.e()) {
                c3VarA.a((String) null);
                b3Var.f(null);
                b3Var.a((String) null);
            }
            boolean zHasSystemFeature = false;
            c3VarA.a(vz0.a(boolValueOf, Boolean.TRUE) ? 1 : 0);
            if (this.j == null) {
                this.j = this.c.a("isPlaySvcAvailable");
            }
            if (this.j == null) {
                this.j = d();
            }
            Boolean bool = this.j;
            b3Var.a(bool != null ? bool.booleanValue() : false);
            if (PrivacyManager.a() != 2) {
                String strB = ((com.vungle.ads.internal.platform.c) this.b).b();
                if (strB != null) {
                    b3Var.b(strB);
                }
                Integer numC = ((com.vungle.ads.internal.platform.c) this.b).c();
                if (numC != null) {
                    b3Var.a(Integer.valueOf(numC.intValue()));
                }
            }
            Intent intentRegisterReceiver = this.a.registerReceiver(null, new IntentFilter("android.intent.action.BATTERY_CHANGED"));
            if (intentRegisterReceiver != null) {
                int intExtra = intentRegisterReceiver.getIntExtra("level", -1);
                int intExtra2 = intentRegisterReceiver.getIntExtra("scale", -1);
                if (intExtra > 0 && intExtra2 > 0) {
                    b3Var.a(intExtra / intExtra2);
                }
                int intExtra3 = intentRegisterReceiver.getIntExtra("status", -1);
                if (intExtra3 == -1) {
                    str = "UNKNOWN";
                } else if (intExtra3 == 2 || intExtra3 == 5) {
                    int intExtra4 = intentRegisterReceiver.getIntExtra("plugged", -1);
                    str = intExtra4 != 1 ? intExtra4 != 2 ? intExtra4 != 4 ? "BATTERY_PLUGGED_OTHERS" : "BATTERY_PLUGGED_WIRELESS" : "BATTERY_PLUGGED_USB" : "BATTERY_PLUGGED_AC";
                } else {
                    str = "NOT_CHARGING";
                }
            } else {
                str = "UNKNOWN";
            }
            b3Var.c(str);
            b3Var.a(((com.vungle.ads.internal.platform.c) this.b).l() ? 1 : 0);
            String strB2 = b();
            if (strB2 != null) {
                b3Var.d(strB2);
            }
            String strC = c();
            if (strC != null) {
                b3Var.e(strC);
            }
            b3Var.i(Locale.getDefault().toString());
            b3Var.h(Locale.getDefault().getLanguage());
            b3Var.j(TimeZone.getDefault().getID());
            b3Var.b(((com.vungle.ads.internal.platform.c) this.b).k());
            b3Var.c(((com.vungle.ads.internal.platform.c) this.b).o() ? 1 : 0);
            boolean zA = vz0.a("Amazon", Build.MANUFACTURER);
            Context context = this.a;
            if (zA) {
                zHasSystemFeature = context.getPackageManager().hasSystemFeature("amazon.hardware.fire_tv");
            } else {
                Object systemService2 = context.getSystemService("uimode");
                systemService2.getClass();
                if (((UiModeManager) systemService2).getCurrentModeType() == 4) {
                    zHasSystemFeature = true;
                }
            }
            b3Var.b(zHasSystemFeature);
            this.b.getClass();
            b3Var.a();
            b3Var.b(((com.vungle.ads.internal.platform.c) this.b).m() ? 1 : 0);
            ConfigManager.INSTANCE.getClass();
            if (ConfigManager.r()) {
                b3Var.d(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).i()));
                b3Var.b(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).h()));
                b3Var.c(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).g()));
                b3Var.a(Long.valueOf(((com.vungle.ads.internal.platform.c) this.b).d()));
            }
            b3Var.g(((com.vungle.ads.internal.platform.c) this.b).f());
            c3VarA.b(this.i);
            c3VarA.a(b3Var);
        } catch (Throwable th) {
            throw th;
        }
        return c3VarA;
    }

    public final n1 b(boolean z) {
        String strA;
        String configExtension = ConfigManager.INSTANCE.getConfigExtension();
        if (configExtension != null && configExtension.length() == 0) {
            configExtension = this.c.getString("config_extension");
        }
        if (z) {
            try {
                strA = ((com.vungle.ads.internal.signals.j) this.k.getValue()).a();
            } catch (Exception e) {
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Couldn't convert signals for sending. Error: ");
                sbA.append(e.getMessage());
                t.b("VungleApiClient", sbA.toString());
            }
        } else {
            strA = null;
        }
        if ((configExtension == null || configExtension.length() == 0) && (strA == null || strA.length() == 0)) {
            return null;
        }
        ConfigManager.INSTANCE.getClass();
        return new n1(configExtension, strA, Long.valueOf(ConfigManager.b()));
    }

    public final Boolean d() {
        Boolean boolValueOf;
        boolean z;
        try {
            try {
                GoogleApiAvailabilityLight googleApiAvailabilityLightG = GoogleApiAvailabilityLight.g();
                googleApiAvailabilityLightG.getClass();
                z = googleApiAvailabilityLightG.h(this.a) == 0;
                boolValueOf = Boolean.valueOf(z);
            } catch (NoClassDefFoundError unused) {
                boolean z2 = u.a;
                t.c("VungleApiClient", "Play services Not available");
                boolValueOf = Boolean.FALSE;
                try {
                    this.c.a(false, "isPlaySvcAvailable").b();
                } catch (Exception unused2) {
                    boolean z3 = u.a;
                    t.c("VungleApiClient", "Failure to write GPS availability to DB");
                }
                return boolValueOf;
            }
            try {
                this.c.a(z, "isPlaySvcAvailable").b();
                return boolValueOf;
            } catch (Exception unused3) {
                boolean z4 = u.a;
                t.c("VungleApiClient", "Unexpected exception from Play services lib.");
                return boolValueOf;
            }
        } catch (Exception unused4) {
            boolValueOf = null;
        }
    }

    public final void d(String str) {
        str.getClass();
        this.e.a(u22.Companion.i(str, nd1.e.b("application/json"))).a(new z());
    }

    public final long b(String str) {
        str.getClass();
        Long l = (Long) this.l.get(str);
        if (l != null) {
            return l.longValue();
        }
        return 0L;
    }

    public final String b() {
        if (m10.a(this.a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.a.getSystemService("connectivity");
        systemService.getClass();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo != null) {
            int type = activeNetworkInfo.getType();
            if (type == 0) {
                return "MOBILE";
            }
            if (type == 1 || type == 6) {
                return "WIFI";
            }
            if (type == 7) {
                return "BLUETOOTH";
            }
            if (type != 9) {
                return "UNKNOWN";
            }
            return "ETHERNET";
        }
        return "NONE";
    }

    public final synchronized void c(String str) {
        PackageInfo packageInfo;
        try {
            str.getClass();
            f0.a(str);
            String str2 = "1.0";
            try {
                int i = Build.VERSION.SDK_INT;
                Context context = this.a;
                if (i >= 33) {
                    packageInfo = j14.a(context.getPackageManager(), this.a.getPackageName(), i14.a(0L));
                    packageInfo.getClass();
                } else {
                    packageInfo = context.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
                    packageInfo.getClass();
                }
                String str3 = packageInfo.versionName;
                str3.getClass();
                str2 = str3;
            } catch (Exception unused) {
            }
            f0.b(str2);
            this.f = a(this.a);
            String packageName = this.a.getPackageName();
            packageName.getClass();
            this.h = new m0(packageName, str2, str);
            this.j = d();
        } catch (Throwable th) {
            throw th;
        }
    }

    public final String c() {
        if (m10.a(this.a, "android.permission.ACCESS_NETWORK_STATE") != 0) {
            return null;
        }
        Object systemService = this.a.getSystemService("connectivity");
        systemService.getClass();
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) systemService).getActiveNetworkInfo();
        if (activeNetworkInfo == null) {
            return "unknown";
        }
        int subtype = activeNetworkInfo.getSubtype();
        if (subtype == 1) {
            return "gprs";
        }
        if (subtype == 2) {
            return "edge";
        }
        if (subtype == 20) {
            return "5g";
        }
        switch (subtype) {
            case 4:
                break;
            case 5:
                break;
            case 6:
                break;
            case 7:
                break;
            case 8:
                break;
            case 9:
                break;
            default:
                switch (subtype) {
                }
        }
        return "unknown";
    }

    public static String a(u22 u22Var) {
        String strO;
        List listA;
        pn pnVar;
        try {
            v21 v21Var = n;
            try {
                pnVar = new pn();
            } catch (Exception unused) {
            }
            if (u22Var != null) {
                u22Var.writeTo(pnVar);
                strO = pnVar.O();
            } else {
                strO = "";
            }
            y61 y61VarB = s92.b(v21Var.a(), g12.k(u1.class));
            y61VarB.getClass();
            q1 q1VarC = ((u1) v21Var.c(y61VarB, strO)).c();
            if (q1VarC == null || (listA = q1VarC.a()) == null) {
                return "";
            }
            String str = (String) listA.get(0);
            return str == null ? "" : str;
        } catch (Exception unused2) {
            return "";
        }
    }

    public final boolean a(String str) {
        str.getClass();
        Long l = (Long) this.l.get(str);
        if ((l != null ? l.longValue() : 0L) > System.currentTimeMillis()) {
            return true;
        }
        this.l.remove(str);
        return false;
    }

    public final m a() {
        m0 m0Var = this.h;
        if (m0Var == null) {
            return null;
        }
        u1 u1Var = new u1(a(true), m0Var, c(false));
        n1 n1VarB = b(false);
        if (n1VarB != null) {
            u1Var.a(n1VarB);
        }
        com.vungle.ads.internal.util.m mVar = com.vungle.ads.internal.util.n.a;
        String str = BASE_URL;
        if (!com.vungle.ads.internal.util.n.a(str)) {
            str = "https://config.ads.vungle.com/";
        }
        if (!as2.y(str, "/", false, 2, null)) {
            str = str + '/';
        }
        return this.e.b(f0.d(), str + "config", u1Var);
    }

    public final m a(String str, VungleAdSize vungleAdSize) {
        str.getClass();
        String adsEndpoint = ConfigManager.INSTANCE.getAdsEndpoint();
        u1 u1VarA = a(!ConfigManager.t(), ConfigManager.d());
        q1 q1Var = new q1(sv.e(str), (Long) null, (String) null, (String) null, (String) null, (d1) null, Sdk.SDKError.Reason.ASSET_FAILED_INSUFFICIENT_SPACE_VALUE);
        if (vungleAdSize != null) {
            q1Var.a(new u0(vungleAdSize.getWidth(), vungleAdSize.getHeight()));
        }
        u1VarA.a(q1Var);
        return this.d.a(f0.d(), adsEndpoint, u1VarA);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x007c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final m a(String str, VungleAdSize vungleAdSize, VungleCSBData vungleCSBData) {
        d1 d1Var;
        b41 b41VarA;
        str.getClass();
        ConfigManager.INSTANCE.getClass();
        String strE = ConfigManager.e();
        u1 u1VarA = a(!ConfigManager.t(), ConfigManager.d());
        if (vungleCSBData != null) {
            Map<String, String> extras = vungleCSBData.getExtras();
            if (extras == null) {
                b41VarA = null;
                d1Var = new d1(vungleCSBData.getBidFloor(), vungleCSBData.getPhase(), vungleCSBData.isVXWinner(), vungleCSBData.getAuctionId(), vungleCSBData.getCreativeId(), vungleCSBData.getAdUnitId(), b41VarA != null ? b41VarA.toString() : null);
            } else {
                if (extras.isEmpty()) {
                    extras = null;
                }
                if (extras != null) {
                    c41 c41Var = new c41();
                    for (Map.Entry<String, String> entry : extras.entrySet()) {
                        c41Var.b(entry.getKey(), k31.c(entry.getValue()));
                    }
                    b41VarA = c41Var.a();
                }
                d1Var = new d1(vungleCSBData.getBidFloor(), vungleCSBData.getPhase(), vungleCSBData.isVXWinner(), vungleCSBData.getAuctionId(), vungleCSBData.getCreativeId(), vungleCSBData.getAdUnitId(), b41VarA != null ? b41VarA.toString() : null);
            }
        } else {
            d1Var = null;
        }
        q1 q1Var = new q1(sv.e(str), (Long) null, (String) null, (String) null, (String) null, d1Var, 62);
        if (vungleAdSize != null) {
            q1Var.a(new u0(vungleAdSize.getWidth(), vungleAdSize.getHeight()));
        }
        u1VarA.a(q1Var);
        return this.d.a(f0.d(), strE, u1VarA);
    }

    public final m a(q1 q1Var) {
        m0 m0Var;
        q1Var.getClass();
        ConfigManager.INSTANCE.getClass();
        String strO = ConfigManager.o();
        if (strO == null || strO.length() == 0 || (m0Var = this.h) == null) {
            return null;
        }
        u1 u1Var = new u1(a(false), m0Var, c(false));
        u1Var.a(q1Var);
        n1 n1VarB = b(false);
        if (n1VarB != null) {
            u1Var.a(n1VarB);
        }
        return this.e.c(f0.d(), strO, u1Var);
    }

    public final d3 a(String str, Map map, String str2, g gVar, com.vungle.ads.internal.util.s sVar) {
        h32 h32VarE;
        str.getClass();
        gVar.getClass();
        if (!com.vungle.ads.internal.util.n.a(str)) {
            return new d3("Invalid URL", true, false, 4);
        }
        try {
            if (!NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(new URL(str).getHost()) && URLUtil.isHttpUrl(str)) {
                return new d3("Clear Text Traffic is blocked", false, false, 6);
            }
            try {
                String str3 = this.i;
                if (str3 == null) {
                    str3 = "";
                }
                o oVarA = this.e.a(str3, str, gVar, map, str2 != null ? u22.Companion.i(str2, nd1.e.b("application/json")) : null).a();
                if (oVarA != null && oVarA.c()) {
                    return null;
                }
                Integer numValueOf = (oVarA == null || (h32VarE = oVarA.e()) == null) ? null : Integer.valueOf(h32VarE.e());
                if (bw.P(tv.o(Integer.valueOf(Sdk.SDKError.Reason.MRAID_ERROR_VALUE), Integer.valueOf(Sdk.SDKError.Reason.INVALID_IFA_STATUS_VALUE), Integer.valueOf(Sdk.SDKError.Reason.AD_EXPIRED_ON_PLAY_VALUE), Integer.valueOf(Sdk.SDKError.Reason.AD_WIN_NOTIFICATION_ERROR_VALUE)), numValueOf)) {
                    AnalyticsClient.a(AnalyticsClient.INSTANCE, Sdk.SDKMetric.SDKMetricType.NOTIFICATION_REDIRECT, 0L, sVar, str, 2);
                    return null;
                }
                boolean z = numValueOf != null && new qz0(500, CommonGatewayClient.CODE_599).o(numValueOf.intValue());
                StringBuilder sb = new StringBuilder("unsuccessful response, error code: ");
                sb.append(numValueOf);
                sb.append(", message: ");
                sb.append(oVarA != null ? oVarA.d() : null);
                return new d3(sb.toString(), false, z, 2);
            } catch (Throwable th) {
                String localizedMessage = th.getLocalizedMessage();
                if (localizedMessage == null) {
                    localizedMessage = "IOException";
                }
                return new d3(localizedMessage, false, true, 2);
            }
        } catch (MalformedURLException e) {
            String localizedMessage2 = e.getLocalizedMessage();
            if (localizedMessage2 == null) {
                localizedMessage2 = "MalformedURLException";
            }
            return new d3(localizedMessage2, true, false, 4);
        }
    }

    public final void a(LinkedBlockingQueue linkedBlockingQueue, com.vungle.ads.internal.x xVar) {
        linkedBlockingQueue.getClass();
        xVar.getClass();
        ConfigManager.INSTANCE.getClass();
        String strN = ConfigManager.n();
        if (strN.length() == 0) {
            xVar.a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKMetric.Builder builder = (Sdk.SDKMetric.Builder) it.next();
            builder.setSessionId(((com.vungle.ads.internal.signals.j) this.k.getValue()).d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            j3 j3VarA = ConfigManager.a(placementReferenceId);
            if (j3VarA != null) {
                String strC = j3VarA.c();
                if (strC == null) {
                    strC = "";
                }
                builder.setPlacementType(strC);
            }
            String strB = b();
            if (strB != null) {
                builder.setConnectionType(strB);
            }
            String strC2 = c();
            if (strC2 != null) {
                builder.setConnectionTypeDetail(strC2);
            }
            Sdk.SDKMetric sDKMetricBuild = builder.build();
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending Metric: ");
            sbA.append(sDKMetricBuild.getType());
            t.b("VungleApiClient", sbA.toString());
            linkedBlockingQueue2.add(sDKMetricBuild);
        }
        Sdk.MetricBatch metricBatchBuild = Sdk.MetricBatch.newBuilder().addAllMetrics(linkedBlockingQueue2).build();
        a aVar = u22.Companion;
        nd1 nd1VarB = nd1.e.b(CommonGatewayClient.HEADER_PROTOBUF);
        byte[] byteArray = metricBatchBuild.toByteArray();
        byteArray.getClass();
        this.e.b(f0.d(), strN, a.n(aVar, nd1VarB, byteArray, 0, 0, 12, (Object) null)).a(new y(xVar));
    }

    public final void a(LinkedBlockingQueue linkedBlockingQueue, com.vungle.ads.internal.w wVar) {
        linkedBlockingQueue.getClass();
        wVar.getClass();
        ConfigManager.INSTANCE.getClass();
        String strH = ConfigManager.h();
        if (strH.length() == 0) {
            wVar.a();
            return;
        }
        LinkedBlockingQueue linkedBlockingQueue2 = new LinkedBlockingQueue();
        Iterator it = linkedBlockingQueue.iterator();
        while (it.hasNext()) {
            Sdk.SDKError.Builder builder = (Sdk.SDKError.Builder) it.next();
            builder.setSessionId(((com.vungle.ads.internal.signals.j) this.k.getValue()).d());
            ConfigManager configManager = ConfigManager.INSTANCE;
            String placementReferenceId = builder.getPlacementReferenceId();
            configManager.getClass();
            j3 j3VarA = ConfigManager.a(placementReferenceId);
            if (j3VarA != null) {
                String strC = j3VarA.c();
                if (strC == null) {
                    strC = "";
                }
                builder.setPlacementType(strC);
            }
            String strB = b();
            if (strB != null) {
                builder.setConnectionType(strB);
            }
            String strC2 = c();
            if (strC2 != null) {
                builder.setConnectionTypeDetail(strC2);
            }
            Sdk.SDKError sDKErrorBuild = builder.build();
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Sending Error: ");
            sbA.append(sDKErrorBuild.getReason());
            t.b("VungleApiClient", sbA.toString());
            linkedBlockingQueue2.add(sDKErrorBuild);
        }
        Sdk.SDKErrorBatch sDKErrorBatchBuild = Sdk.SDKErrorBatch.newBuilder().addAllErrors(linkedBlockingQueue2).build();
        a aVar = u22.Companion;
        byte[] byteArray = sDKErrorBatchBuild.toByteArray();
        byteArray.getClass();
        this.e.a(f0.d(), strH, aVar.m(byteArray, nd1.e.b(CommonGatewayClient.HEADER_PROTOBUF), 0, sDKErrorBatchBuild.toByteArray().length)).a(new x(wVar));
    }

    public final c3 a(Context context) {
        DisplayMetrics displayMetrics = new DisplayMetrics();
        Object systemService = context.getSystemService("window");
        systemService.getClass();
        Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
        if (defaultDisplay != null) {
            defaultDisplay.getMetrics(displayMetrics);
        }
        String str = Build.MANUFACTURER;
        str.getClass();
        String str2 = Build.MODEL;
        str2.getClass();
        String str3 = Build.VERSION.RELEASE;
        str3.getClass();
        c3 c3Var = new c3(str, str2, str3, com.vungle.ads.internal.platform.a.a(context), vz0.a("Amazon", str) ? "amazon" : AndroidStaticDeviceInfoDataSource.PLATFORM_ANDROID, displayMetrics.widthPixels, displayMetrics.heightPixels, this.i);
        try {
            String strJ = ((com.vungle.ads.internal.platform.c) this.b).j();
            this.i = strJ;
            c3Var.b(strJ);
            j2 j2Var = new j2(Sdk.SDKMetric.SDKMetricType.USER_AGENT_LOAD_DURATION_MS);
            j2Var.e();
            ((com.vungle.ads.internal.platform.c) this.b).a(new w(this, j2Var));
            j0 j0VarA = this.g;
            if (j0VarA == null) {
                j0VarA = ((com.vungle.ads.internal.platform.c) this.b).a();
            }
            this.g = j0VarA;
            return c3Var;
        } catch (Exception e) {
            boolean z = u.a;
            StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Cannot Get UserAgent. Setting Default Device UserAgent.");
            sbA.append(e.getLocalizedMessage());
            t.b("VungleApiClient", sbA.toString());
            return c3Var;
        }
    }

    public final u1 a(boolean z, boolean z2) {
        u1 u1Var = new u1(a(false), this.h, c(z2), null, null);
        n1 n1VarB = b(z);
        if (n1VarB != null) {
            u1Var.d = n1VarB;
        }
        return u1Var;
    }

    public static final h32 a(VungleApiClient vungleApiClient, a aVar) throws NumberFormatException {
        vungleApiClient.getClass();
        aVar.getClass();
        t22 t22VarB = aVar.b();
        try {
            try {
                h32 h32VarA = aVar.a(t22VarB);
                String strA = h32VarA.l().a(CommonGatewayClient.HEADER_RETRY_AFTER);
                if (strA != null && strA.length() != 0) {
                    try {
                        long j = Long.parseLong(strA);
                        if (j > 0) {
                            String strD = t22VarB.j().d();
                            long jCurrentTimeMillis = (j * 1000) + System.currentTimeMillis();
                            if (as2.y(strD, "ads", false, 2, null)) {
                                u22 u22VarA = t22VarB.a();
                                vungleApiClient.getClass();
                                String strA2 = a(u22VarA);
                                if (strA2.length() > 0) {
                                    vungleApiClient.l.put(strA2, Long.valueOf(jCurrentTimeMillis));
                                }
                            }
                        }
                    } catch (Exception unused) {
                        boolean z = u.a;
                        t.a("VungleApiClient", "Retry-After value is not an valid value");
                    }
                }
                return h32VarA;
            } catch (Exception e) {
                boolean z2 = u.a;
                StringBuilder sbA = com.iab.omid.library.vungle.internal.l.a("Exception: ");
                sbA.append(e.getMessage());
                sbA.append(" for ");
                sbA.append(t22VarB.j());
                t.b("VungleApiClient", sbA.toString());
                vungleApiClient.getClass();
                return new a().s(t22VarB).g(500).q(ny1.d).n("Server is busy").b(i32.Companion.g("{\"Error\":\"Server is busy\"}", nd1.e.b("application/json"))).c();
            }
        } catch (OutOfMemoryError unused2) {
            boolean z3 = u.a;
            StringBuilder sbA2 = com.iab.omid.library.vungle.internal.l.a("OOM for ");
            sbA2.append(t22VarB.j());
            t.b("VungleApiClient", sbA2.toString());
            vungleApiClient.getClass();
            return new a().s(t22VarB).g(500).q(ny1.d).n("OOM").b(i32.Companion.h(new byte[0], (nd1) null)).c();
        }
    }
}
