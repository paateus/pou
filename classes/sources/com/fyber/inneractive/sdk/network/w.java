package com.fyber.inneractive.sdk.network;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.Track;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.text.SimpleDateFormat;
import java.util.Locale;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class w {
    public static final SimpleDateFormat h = new SimpleDateFormat("yyyy-MM-dd", Locale.US);
    public InneractiveAdRequest a;
    public t b;
    public u c;
    public JSONArray d;
    public final com.fyber.inneractive.sdk.response.e e;
    public final JSONArray f;
    public boolean g;

    public w(com.fyber.inneractive.sdk.response.e eVar) {
        this.g = false;
        this.e = eVar;
        this.f = new JSONArray();
    }

    /* JADX WARN: Code restructure failed: missing block: B:68:0x00e9, code lost:
    
        if (r6 != false) goto L69;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str) {
        String str2;
        String str3;
        Long l;
        String str4;
        String str5;
        String campaignId;
        String spotId;
        InneractiveAdRequest inneractiveAdRequest;
        com.fyber.inneractive.sdk.response.e eVar;
        boolean zIsDeprecated;
        UnitDisplayType unitDisplayType;
        UnitDisplayType unitDisplayType2;
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        if (!iAConfigManager.K.get() && iAConfigManager.f == null) {
            String strA = IAlog.a(this);
            Object obj = this.c;
            if (obj == null) {
                obj = this.b;
            }
            IAlog.a("%sSdk event dispatcher, GDPR header missing - aborting dispatch: %s", strA, obj);
            return false;
        }
        if (!u.INVALID_GDPR_APPLIES_FLAG.equals(this.c) && IAConfigManager.c() && !u.IA_IAB_GDPR_TCF_PURPOSE_1_DISABLED.equals(this.c)) {
            String strA2 = IAlog.a(this);
            Object obj2 = this.c;
            if (obj2 == null) {
                obj2 = this.b;
            }
            IAlog.a("%sSdk event dispatcher, Purpose 1 disabled - aborting dispatch: %s", strA2, obj2);
            return false;
        }
        com.fyber.inneractive.sdk.response.e eVar2 = this.e;
        if (eVar2 != null) {
            ImpressionData impressionData = eVar2.r;
            String impressionId = impressionData != null ? impressionData.getImpressionId() : null;
            ImpressionData impressionData2 = this.e.r;
            String demandSource = impressionData2 != null ? impressionData2.getDemandSource() : null;
            ImpressionData impressionData3 = this.e.r;
            Long demandId = impressionData3 != null ? impressionData3.getDemandId() : null;
            ImpressionData impressionData4 = this.e.r;
            String creativeId = impressionData4 != null ? impressionData4.getCreativeId() : null;
            ImpressionData impressionData5 = this.e.r;
            String advertiserDomain = impressionData5 != null ? impressionData5.getAdvertiserDomain() : null;
            ImpressionData impressionData6 = this.e.r;
            if (impressionData6 != null) {
                str2 = impressionId;
                str3 = demandSource;
                l = demandId;
                str4 = creativeId;
                str5 = advertiserDomain;
                campaignId = impressionData6.getCampaignId();
            } else {
                str2 = impressionId;
                campaignId = null;
                str3 = demandSource;
                l = demandId;
                str4 = creativeId;
                str5 = advertiserDomain;
            }
        } else {
            str2 = null;
            str3 = null;
            l = null;
            str4 = null;
            str5 = null;
            campaignId = null;
        }
        y yVar = new y(iAConfigManager.c, str2, str3, l, str4, str5, campaignId, str);
        InneractiveAdRequest inneractiveAdRequest2 = this.a;
        com.fyber.inneractive.sdk.config.x0 selectedUnitConfig = inneractiveAdRequest2 == null ? null : inneractiveAdRequest2.getSelectedUnitConfig();
        if (selectedUnitConfig != null) {
            com.fyber.inneractive.sdk.config.w0 w0Var = (com.fyber.inneractive.sdk.config.w0) selectedUnitConfig;
            com.fyber.inneractive.sdk.config.t0 t0Var = w0Var.d;
            Track track = Track.ERRORS;
            Set set = t0Var.a;
            if (set == null ? false : set.contains(track)) {
                com.fyber.inneractive.sdk.config.q0 q0Var = w0Var.c;
                if (q0Var == null || (unitDisplayType2 = q0Var.b) == null) {
                    com.fyber.inneractive.sdk.config.y0 y0Var = w0Var.f;
                    zIsDeprecated = (y0Var == null || (unitDisplayType = y0Var.j) == null) ? false : unitDisplayType.isDeprecated();
                } else {
                    zIsDeprecated = unitDisplayType2.isDeprecated();
                }
            }
            return false;
        }
        if (selectedUnitConfig == null && (eVar = this.e) != null) {
            com.fyber.inneractive.sdk.config.a.a(eVar.m);
        }
        com.fyber.inneractive.sdk.response.e eVar3 = this.e;
        String str6 = eVar3 == null ? null : eVar3.d;
        String str7 = TextUtils.isEmpty(iAConfigManager.t) ? null : iAConfigManager.t;
        if (this.b == null && this.c == null) {
            IAlog.a("Sdk event dispatcher - error id or event id must be provided", new Object[0]);
            return false;
        }
        InneractiveAdRequest inneractiveAdRequest3 = this.a;
        if (inneractiveAdRequest3 != null) {
            spotId = inneractiveAdRequest3.getSpotId();
        } else {
            com.fyber.inneractive.sdk.response.e eVar4 = this.e;
            spotId = eVar4 != null ? eVar4.z : null;
        }
        StringBuilder sb = new StringBuilder();
        if (!TextUtils.isEmpty(iAConfigManager.m)) {
            sb.append(iAConfigManager.m);
            sb.append("_");
        }
        com.fyber.inneractive.sdk.response.e eVar5 = this.e;
        UnitDisplayType unitDisplayTypeA = eVar5 == null ? null : eVar5.n;
        if (unitDisplayTypeA == null && (inneractiveAdRequest = this.a) != null && inneractiveAdRequest.getSpotId() != null) {
            unitDisplayTypeA = com.fyber.inneractive.sdk.serverapi.b.a(this.a.getSpotId());
        }
        sb.append(unitDisplayTypeA != null ? unitDisplayTypeA.name().toLowerCase(Locale.US) : "unknown");
        String string = sb.toString();
        com.fyber.inneractive.sdk.response.e eVar6 = this.e;
        Integer numValueOf = eVar6 != null ? Integer.valueOf(eVar6.g) : null;
        com.fyber.inneractive.sdk.response.e eVar7 = this.e;
        com.fyber.inneractive.sdk.util.r.a.execute(new v(this, yVar, str6, str7, string, spotId, numValueOf, eVar7 == null ? RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED : eVar7.h));
        return true;
    }

    public w(t tVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
        this(eVar);
        this.b = tVar;
        this.a = inneractiveAdRequest;
        this.d = null;
    }

    public w(u uVar) {
        this((com.fyber.inneractive.sdk.response.e) null);
        this.c = uVar;
        this.a = null;
        this.d = null;
    }

    public w(u uVar, InneractiveAdRequest inneractiveAdRequest, com.fyber.inneractive.sdk.response.e eVar) {
        this(eVar);
        this.c = uVar;
        this.a = inneractiveAdRequest;
        this.d = null;
    }

    public w(t tVar) {
        this((com.fyber.inneractive.sdk.response.e) null);
        this.b = tVar;
        this.a = null;
        this.d = null;
    }

    public final w a(Object... objArr) {
        if (objArr.length > 0) {
            JSONObject jSONObject = new JSONObject();
            for (int i = 0; i < objArr.length - 1; i += 2) {
                String string = objArr[i].toString();
                Object obj = objArr[i + 1];
                try {
                    jSONObject.put(string, obj);
                } catch (Exception unused) {
                    IAlog.f("Got exception adding param to json object: %s, %s", string, obj);
                }
            }
            this.f.put(jSONObject);
        }
        return this;
    }
}
