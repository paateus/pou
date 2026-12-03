package com.fyber.inneractive.sdk.network;

import android.os.Build;
import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.IabTcfGdprAppliesStatus;
import com.fyber.inneractive.sdk.external.InneractiveAdManager;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveUserConfig;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import defpackage.b44;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class q0 extends t0 implements o {
    public final InneractiveAdRequest q;
    public StringBuffer r;
    public final com.fyber.inneractive.sdk.serverapi.d s;
    public boolean t;
    public final com.fyber.inneractive.sdk.network.timeouts.request.a u;

    public q0(q qVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.config.global.r rVar) {
        com.fyber.inneractive.sdk.serverapi.c cVar = new com.fyber.inneractive.sdk.serverapi.c(rVar);
        super(qVar, g0.c.a(), rVar);
        this.t = false;
        this.o = true;
        this.q = inneractiveAdRequest;
        this.s = cVar;
        if (inneractiveAdRequest != null) {
            String strA = com.fyber.inneractive.sdk.util.p1.a(inneractiveAdRequest.getSpotId());
            String mediationName = inneractiveAdRequest.getMediationName();
            com.fyber.inneractive.sdk.config.global.features.k kVar = (com.fyber.inneractive.sdk.config.global.features.k) rVar.a(com.fyber.inneractive.sdk.config.global.features.k.class);
            this.u = TextUtils.isEmpty(mediationName) ? new com.fyber.inneractive.sdk.network.timeouts.request.b(kVar, strA) : new com.fyber.inneractive.sdk.network.timeouts.request.d(strA, kVar, mediationName);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x006e  */
    @Override // com.fyber.inneractive.sdk.network.t0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final o0 a(l lVar, Map map, int i) throws n0 {
        StringBuffer stringBufferB;
        String str;
        if (map != null) {
            this.p = com.fyber.inneractive.sdk.util.s.a(map);
        }
        InputStream inputStream = lVar == null ? null : lVar.c;
        super.d(System.currentTimeMillis());
        IAlog.a("%s : NetworkRequestAd : set start read timestamp", IAlog.a(this));
        if (inputStream != null) {
            try {
                stringBufferB = com.fyber.inneractive.sdk.util.v.b(inputStream);
            } catch (Exception e) {
                IAlog.a("failed create response builder in network request ad for url: %s msg: %s", r(), e.getMessage());
                stringBufferB = null;
            }
            this.r = stringBufferB;
        }
        b(System.currentTimeMillis());
        o0 o0Var = new o0();
        try {
            HashMap map2 = this.p;
            if (map2 != null) {
                str = (String) map2.get(n.RETURNED_AD_TYPE.key.toLowerCase(Locale.US));
                if (TextUtils.isEmpty(str) || !TextUtils.isDigitsOnly(str)) {
                    str = null;
                }
            }
            o0Var.a = a(str != null ? Integer.parseInt(str) : 6, this, (com.fyber.inneractive.sdk.response.j) null);
            return o0Var;
        } catch (Exception e2) {
            b(System.currentTimeMillis());
            IAlog.a("failed parse ad network request url: %s msg: %s", r(), e2.getMessage());
            throw new n0(e2);
        }
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final void b(long j) {
        super.b(j);
        IAlog.a("%s : NetworkRequestAd : set end read timestamp, total execution time: %d", IAlog.a(this), Integer.valueOf(q()));
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final void c(long j) {
        super.c(j);
        IAlog.a("%s : NetworkRequestAd : set start connection timestamp", IAlog.a(this));
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final void d() {
        super.d();
        IAlog.a("%s : NetworkRequestAd cancel by timeout - resolve request with no fill", IAlog.a(this));
        this.a = true;
        a(null, new k1("no fill", 204), false, null);
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final byte[] f() throws JSONException {
        JSONArray jSONArrayA;
        byte[] bytes = new byte[0];
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            com.fyber.inneractive.sdk.config.global.r rVar = ((com.fyber.inneractive.sdk.serverapi.c) this.s).a;
            if (rVar != null) {
                jSONArrayA = com.fyber.inneractive.sdk.config.global.g.a(rVar.b, true);
                IAlog.a("%s: active experiments json set = %s", "SupportedFeaturesProvider", jSONArrayA);
            } else {
                jSONArrayA = null;
            }
            if (jSONArrayA != null && jSONArrayA.length() > 0) {
                jSONObject2.put("experiments", jSONArrayA);
                jSONObject.put("sdk_experiments", jSONObject2);
            }
            JSONArray jSONArrayA2 = IAConfigManager.Q.x.a(com.fyber.inneractive.sdk.serverapi.b.a(this.q.getSpotId()));
            if (jSONArrayA2 != null && jSONArrayA2.length() > 0) {
                jSONObject.put("user_sessions", jSONArrayA2);
            }
            try {
                Object objB = IAConfigManager.b();
                if (objB != null) {
                    jSONObject.put("pub_extra_data", objB);
                }
            } catch (JSONException e) {
                IAlog.a("Failed to add extra data to ad request body!", e, new Object[0]);
            }
            a(jSONObject);
            String string = jSONObject.toString();
            bytes = string.getBytes(StandardCharsets.UTF_8);
            IAlog.a("request json body - %s", string);
            IAlog.d("request json body - %s", string);
            return bytes;
        } catch (Exception unused) {
            IAlog.a("Failed building body for ad request!", new Object[0]);
            return bytes;
        }
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final int g() {
        return 0;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final int j() {
        return q();
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final Map l() {
        int i = com.fyber.inneractive.sdk.config.n.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.response");
        if (TextUtils.isEmpty(property)) {
            return null;
        }
        HashMap map = new HashMap();
        map.put("mockadnetworkresponseid", property);
        IAlog.a("NetworkRequestAd: Adding mock response header - %s", property);
        return map;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final m0 m() {
        return m0.POST;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final g1 o() {
        return g1.HIGH;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final l1 p() {
        com.fyber.inneractive.sdk.network.timeouts.request.a aVar = this.u;
        return new l1(aVar.i, aVar.h);
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final String r() {
        String str;
        String str2;
        int i = com.fyber.inneractive.sdk.config.n.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.name");
        String strA = TextUtils.isEmpty(property) ? "https://" + IAConfigManager.Q.j.e : com.fyber.inneractive.sdk.config.a.a(property, "clientRequestEnhancedXmlAd");
        if (this.q.getFloorPrice() != null) {
            String property2 = System.getProperty("ia.testEnvironmentConfiguration.name");
            strA = TextUtils.isEmpty(property2) ? "https://" + IAConfigManager.Q.j.g : com.fyber.inneractive.sdk.config.a.a(property2, "clientRequestEnhancedXmlAd");
        }
        InneractiveAdRequest inneractiveAdRequest = this.q;
        com.fyber.inneractive.sdk.serverapi.d dVar = this.s;
        r0 r0Var = new r0(inneractiveAdRequest, dVar);
        r0Var.b = new HashMap();
        r0Var.a("fromSDK", Boolean.toString(true));
        r0Var.a("po", System.getProperty("ia.testEnvironmentConfiguration.number"));
        r0Var.a("secure", !com.fyber.inneractive.sdk.util.s.a() || IAConfigManager.Q.r ? "1" : "0");
        r0Var.a("spotid", inneractiveAdRequest.getSpotId());
        String property3 = System.getProperty("ia.testEnvironmentConfiguration.chosenUnitId");
        if (property3 == null) {
            property3 = inneractiveAdRequest.getSelectedUnitConfig() == null ? null : ((com.fyber.inneractive.sdk.config.w0) inneractiveAdRequest.getSelectedUnitConfig()).a;
        }
        r0Var.a("uid", property3);
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        boolean zIsEmpty = TextUtils.isEmpty(iAConfigManager.o);
        String str3 = iAConfigManager.m;
        if (zIsEmpty) {
            r0Var.a("med", str3);
        } else {
            r0Var.a("med", str3 + "_" + iAConfigManager.o);
        }
        dVar.getClass();
        r0Var.a("f", Integer.toString(372));
        com.fyber.inneractive.sdk.serverapi.c cVar = (com.fyber.inneractive.sdk.serverapi.c) dVar;
        List list = com.fyber.inneractive.sdk.serverapi.c.d;
        if (!list.isEmpty()) {
            ArrayList arrayList = new ArrayList();
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(String.valueOf((Integer) it.next()));
            }
            r0Var.a("protocols", com.fyber.inneractive.sdk.util.o.a(arrayList));
        }
        List list2 = com.fyber.inneractive.sdk.serverapi.c.c;
        if (!list2.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(String.valueOf((Integer) it2.next()));
            }
            r0Var.a("api", com.fyber.inneractive.sdk.util.o.a(arrayList2));
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            r0Var.a("zip", iAConfigManager.k.getZipCode());
        }
        InneractiveUserConfig.Gender gender = iAConfigManager.k.getGender();
        if (InneractiveUserConfig.Gender.MALE.equals(gender)) {
            r0Var.a("g", "m");
        } else if (InneractiveUserConfig.Gender.FEMALE.equals(gender)) {
            r0Var.a("g", "f");
        }
        r0Var.a("t", Long.toString(System.currentTimeMillis()));
        StringBuilder sb = new StringBuilder("2.2.0-Android-8.5.0");
        if (!TextUtils.isEmpty(InneractiveAdManager.getDevPlatform())) {
            sb.append('-');
            sb.append(InneractiveAdManager.getDevPlatform());
        }
        r0Var.a("v", sb.toString());
        com.fyber.inneractive.sdk.config.h hVar = iAConfigManager.E;
        Boolean boolE = hVar != null ? hVar.e() : null;
        if (boolE != null) {
            r0Var.a("gdpr_privacy_consent", boolE.booleanValue() ? "1" : "0");
        }
        com.fyber.inneractive.sdk.config.h hVar2 = iAConfigManager.E;
        if (hVar2 != null) {
            Boolean bool = com.fyber.inneractive.sdk.util.o.a == null ? null : hVar2.i;
            if (bool != null) {
                r0Var.a("lgpd_consent", bool.booleanValue() ? "1" : "0");
            }
            Boolean bool2 = iAConfigManager.E.j;
            if (bool2 != null && bool2.booleanValue()) {
                r0Var.a("coppaApplies", "1");
            }
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            String property4 = System.getProperty("ia.testEnvironmentConfiguration.device");
            com.fyber.inneractive.sdk.config.z zVar = com.fyber.inneractive.sdk.config.x.a;
            com.fyber.inneractive.sdk.config.y yVar = zVar.b;
            String str4 = yVar != null ? yVar.c : false ? "amazonId" : "aaid";
            if (TextUtils.isEmpty(property4)) {
                com.fyber.inneractive.sdk.config.y yVar2 = zVar.b;
                property4 = yVar2 != null ? yVar2.a : null;
            }
            r0Var.a(str4, property4);
        }
        if (!InneractiveAdManager.isCurrentUserAChild()) {
            com.fyber.inneractive.sdk.config.y yVar3 = com.fyber.inneractive.sdk.config.x.a.b;
            r0Var.a("dnt", Boolean.toString(yVar3 != null ? yVar3.b : false));
        }
        r0Var.a("dml", com.fyber.inneractive.sdk.util.k.g());
        int iC = com.fyber.inneractive.sdk.util.o.c(com.fyber.inneractive.sdk.util.o.d());
        int iC2 = com.fyber.inneractive.sdk.util.o.c(com.fyber.inneractive.sdk.util.o.c());
        if (iC > 0 && iC2 > 0) {
            r0Var.a("w", Integer.toString(iC));
            r0Var.a("h", Integer.toString(iC2));
        }
        int iB = com.fyber.inneractive.sdk.util.o.b();
        r0Var.a("o", iB == 1 ? "p" : iB == 2 ? "l" : "u");
        boolean zIsCurrentUserAChild = InneractiveAdManager.isCurrentUserAChild();
        String odt = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (!zIsCurrentUserAChild) {
            r0Var.a("ciso", com.fyber.inneractive.sdk.util.k.f());
            String str5 = cVar.b;
            r0Var.a("mcc", str5 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str5.substring(0, Math.min(3, str5.length())));
            String str6 = cVar.b;
            r0Var.a("mnc", str6 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : str6.substring(Math.min(3, str6.length())));
            com.fyber.inneractive.sdk.util.b1 b1VarA = com.fyber.inneractive.sdk.util.b1.a();
            IAlog.a("ExchangeRequestParamsProvider: getNetwork : type: %s value: %s", b1VarA, b1VarA.b());
            r0Var.a("nt", b1VarA.b());
            r0Var.a("crn", cVar.a());
        }
        r0Var.a("os", "Android");
        r0Var.a("lng", iAConfigManager.p);
        ArrayList arrayList3 = iAConfigManager.q;
        if (arrayList3 != null && !arrayList3.isEmpty()) {
            r0Var.a("in_lng", com.fyber.inneractive.sdk.util.o.a(arrayList3));
        }
        r0Var.a("bid", com.fyber.inneractive.sdk.util.o.a.getPackageName());
        r0Var.a("appv", com.fyber.inneractive.sdk.util.k.i());
        com.fyber.inneractive.sdk.config.h hVar3 = iAConfigManager.E;
        if (hVar3 != null) {
            if (hVar3.n() == IabTcfGdprAppliesStatus.DOES_NOT_APPLY || com.fyber.inneractive.sdk.util.o.a == null) {
                str = null;
            } else {
                hVar3.p();
                if (hVar3.e == null) {
                    hVar3.e = hVar3.l();
                }
                str = hVar3.d;
                if (str == null) {
                    str = hVar3.e;
                }
            }
            r0Var.a("gdpr_consent_data", str);
            com.fyber.inneractive.sdk.config.h hVar4 = iAConfigManager.E;
            if (com.fyber.inneractive.sdk.util.o.a == null) {
                hVar4.getClass();
                str2 = null;
            } else {
                str2 = hVar4.h;
            }
            r0Var.a("us_privacy", str2);
        }
        r0Var.a("mute_video", Boolean.toString(iAConfigManager.l));
        r0Var.a("osv", Build.VERSION.RELEASE);
        com.fyber.inneractive.sdk.ignite.q qVar = iAConfigManager.F.p;
        r0Var.a("ignitep", qVar != null ? qVar.a.d() : null);
        com.fyber.inneractive.sdk.ignite.q qVar2 = iAConfigManager.F.p;
        r0Var.a("ignitev", qVar2 != null ? qVar2.a.i() : null);
        com.fyber.inneractive.sdk.ignite.k kVar = iAConfigManager.F.q;
        r0Var.a("ignitei", kVar != null ? kVar.d : null);
        com.fyber.inneractive.sdk.ignite.k kVar2 = iAConfigManager.F.q;
        r0Var.a("ignitea", kVar2 != null ? kVar2.e : null);
        HashMap map = new HashMap();
        cVar.a(inneractiveAdRequest.getSpotId(), map);
        for (Map.Entry entry : map.entrySet()) {
            r0Var.a((String) entry.getKey(), (String) entry.getValue());
        }
        if (InneractiveAdManager.isCurrentUserAChild()) {
            r0Var.a("childMode", "1");
        }
        com.fyber.inneractive.sdk.ignite.q qVar3 = IAConfigManager.Q.F.p;
        if (qVar3 != null) {
            odt = qVar3.getOdt();
        }
        r0Var.a("odt", odt);
        Double floorPrice = r0Var.a.getFloorPrice();
        r0Var.a("floorprice", floorPrice != null ? b44.a(new BigDecimal(Double.toString(floorPrice.doubleValue())).setScale(5, RoundingMode.CEILING)).toPlainString() : null);
        String strA2 = com.fyber.inneractive.sdk.util.g1.a(strA, r0Var.b);
        if (!this.t) {
            IAlog.d("%s %s", "AD_REQUEST", strA2);
            this.t = true;
        }
        return strA2;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final int s() {
        return this.u.f;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final boolean u() {
        return false;
    }

    @Override // com.fyber.inneractive.sdk.network.o
    public final Map b() {
        return this.p;
    }

    @Override // com.fyber.inneractive.sdk.network.o
    public final StringBuffer a() {
        return this.r;
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final l a(String str) {
        IAlog.a("%s: NetworkRequestAd Ad request execution started, timeouts(connection: %d read: %d)", IAlog.a(this), Integer.valueOf(p().a), Integer.valueOf(p().b));
        return super.a(str);
    }

    @Override // com.fyber.inneractive.sdk.network.t0
    public final void a(long j) {
        super.a(j);
        IAlog.a("%s : NetworkRequestAd : set end connection timestamp, total execution time: %d", IAlog.a(this), Integer.valueOf(q()));
    }

    public final void a(JSONObject jSONObject) throws JSONException {
        com.fyber.inneractive.sdk.config.h hVar = IAConfigManager.Q.E;
        if (hVar == null) {
            IAlog.b("%sFailed to add GPP sections to GPP object, ConfigDataProtectionProvider is null!", IAlog.a(this));
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            com.fyber.inneractive.sdk.gpp.a aVar = hVar.n;
            String str = aVar.a.get() == null ? null : aVar.b;
            if (str != null && !str.trim().isEmpty()) {
                jSONObject2.put("gppSid", str);
            }
        } catch (JSONException e) {
            IAlog.a("%sFailed to add GPP sections to GPP object!", e, IAlog.a(this));
        }
        try {
            String str2 = hVar.n.d;
            if (str2 != null && !str2.trim().isEmpty()) {
                jSONObject2.put("gppEncodedString", str2);
            }
        } catch (JSONException e2) {
            IAlog.a("%sFailed to add GPP string to GPP object!", e2, IAlog.a(this));
        }
        if (jSONObject2.length() > 0) {
            try {
                jSONObject.put("gpp", jSONObject2);
                return;
            } catch (JSONException e3) {
                IAlog.a("%sFailed to add GPP to ad request body!", e3, IAlog.a(this));
                return;
            }
        }
        IAlog.a("%sGPP object is empty, not adding to request", IAlog.a(this));
    }
}
