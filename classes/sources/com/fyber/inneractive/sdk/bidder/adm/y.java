package com.fyber.inneractive.sdk.bidder.adm;

import android.text.TextUtils;
import android.util.Base64;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.CreativeType;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.ImpressionData;
import com.fyber.inneractive.sdk.flow.e0;
import com.fyber.inneractive.sdk.network.f1;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y implements com.fyber.inneractive.sdk.response.j {
    public AdmParametersOuterClass$AdmParameters a;
    public final String b;
    public String c;
    public final String d;

    public y(String str, String str2) {
        this.b = str;
        this.d = str2;
    }

    /* JADX WARN: Removed duplicated region for block: B:169:0x0329  */
    @Override // com.fyber.inneractive.sdk.response.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(com.fyber.inneractive.sdk.response.b bVar) throws NumberFormatException {
        String str;
        String str2;
        String str3;
        com.fyber.inneractive.sdk.ignite.r rVar;
        bVar.a.A = true;
        IAConfigManager.Q.x.f = true;
        ImpressionData impressionData = new ImpressionData();
        AdmParametersOuterClass$AdmParameters admParametersOuterClass$AdmParameters = this.a;
        if (admParametersOuterClass$AdmParameters == null) {
            return;
        }
        int iA = admParametersOuterClass$AdmParameters.getAdType().a();
        if (this.a.hasErrorMessage()) {
            this.a.getErrorMessage();
        }
        String sessionId = this.a.hasSessionId() ? this.a.getSessionId() : null;
        Long lValueOf = this.a.hasContentId() ? Long.valueOf(this.a.getContentId()) : null;
        if (this.a.hasPublisherId()) {
            this.a.getPublisherId();
        }
        Integer numValueOf = this.a.hasAdWidth() ? Integer.valueOf(this.a.getAdWidth()) : null;
        Integer numValueOf2 = this.a.hasAdHeight() ? Integer.valueOf(this.a.getAdHeight()) : null;
        String sdkImpressionUrl = this.a.hasSdkImpressionUrl() ? this.a.getSdkImpressionUrl() : null;
        String sdkClickUrl = this.a.hasSdkClickUrl() ? this.a.getSdkClickUrl() : null;
        Integer numValueOf3 = this.a.hasAdExpirationInterval() ? Integer.valueOf(this.a.getAdExpirationInterval()) : null;
        String adCompletionUrl = this.a.hasAdCompletionUrl() ? this.a.getAdCompletionUrl() : null;
        bVar.b = this.a.hasAdUnitId() ? this.a.getAdUnitId() : null;
        String strName = this.a.getAdUnitType().name();
        Locale locale = Locale.US;
        strName.toLowerCase(locale);
        String lowerCase = this.a.hasAdUnitId() ? this.a.getAdUnitDisplayType().name().toLowerCase(locale) : null;
        String adNetworkName = this.a.hasAdNetworkName() ? this.a.getAdNetworkName() : null;
        Long lValueOf2 = this.a.hasAdNetworkId() ? Long.valueOf(this.a.getAdNetworkId()) : null;
        String creativeId = this.a.hasCreativeId() ? this.a.getCreativeId() : null;
        Long l = lValueOf;
        String adDomain = this.a.hasAdDomain() ? this.a.getAdDomain() : null;
        Integer num = numValueOf;
        String appBundleId = this.a.hasAppBundleId() ? this.a.getAppBundleId() : null;
        Integer num2 = numValueOf2;
        String campaignId = this.a.hasCampaignId() ? this.a.getCampaignId() : null;
        Integer num3 = numValueOf3;
        String string = this.a.hasPricingValue() ? Double.toString(this.a.getPricingValue()) : null;
        String str4 = lowerCase;
        String strValueOf = this.a.hasSpotId() ? String.valueOf(this.a.getSpotId()) : null;
        impressionData.setCpmValue(string);
        impressionData.setCurrency("USD");
        if (this.a.hasMrcData()) {
            int pixelPercent = this.a.getMrcData().hasPixelPercent() ? this.a.getMrcData().getPixelPercent() : 0;
            str3 = campaignId;
            int pixelDuration = this.a.getMrcData().hasPixelDuration() ? this.a.getMrcData().getPixelDuration() : -1;
            str2 = adDomain;
            String pixelImpressionUrl = this.a.getMrcData().hasPixelImpressionUrl() ? this.a.getMrcData().getPixelImpressionUrl() : null;
            str = creativeId;
            com.fyber.inneractive.sdk.response.e eVar = bVar.a;
            eVar.s = pixelPercent;
            eVar.t = pixelDuration;
            eVar.u = pixelImpressionUrl;
        } else {
            str = creativeId;
            str2 = adDomain;
            str3 = campaignId;
        }
        Boolean boolValueOf = this.a.hasSkipMode() ? Boolean.valueOf(this.a.getSkipMode()) : null;
        if (bVar.b()) {
            bVar.a.q = this.a.toString();
        }
        com.fyber.inneractive.sdk.response.e eVar2 = bVar.a;
        String string2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        eVar2.a(num3 != null ? num3.toString() : RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED);
        impressionData.setImpressionId(sessionId);
        impressionData.setDemandSource(adNetworkName);
        com.fyber.inneractive.sdk.response.e eVar3 = bVar.a;
        if (l != null) {
            string2 = l.toString();
        }
        eVar3.d = string2;
        bVar.a.getClass();
        bVar.a.getClass();
        com.fyber.inneractive.sdk.response.e eVar4 = bVar.a;
        eVar4.x = appBundleId;
        eVar4.y = this.d;
        eVar4.z = strValueOf;
        if (lValueOf2 != null) {
            impressionData.setDemandId(lValueOf2);
        }
        com.fyber.inneractive.sdk.response.e eVar5 = bVar.a;
        eVar5.g = iA;
        if (num != null) {
            eVar5.e = num.intValue();
        }
        if (num2 != null) {
            bVar.a.f = num2.intValue();
        }
        com.fyber.inneractive.sdk.response.e eVar6 = bVar.a;
        eVar6.k = sdkImpressionUrl;
        eVar6.l = sdkClickUrl;
        eVar6.o = adCompletionUrl;
        eVar6.m = bVar.b;
        try {
            eVar6.n = UnitDisplayType.fromValue(str4);
        } catch (IllegalArgumentException unused) {
            bVar.a.n = UnitDisplayType.INTERSTITIAL;
        }
        if (!TextUtils.isEmpty(str)) {
            impressionData.setCreativeId(str);
        }
        if (!TextUtils.isEmpty(str2)) {
            impressionData.setAdvertiserDomain(str2);
        }
        if (!TextUtils.isEmpty(str3)) {
            impressionData.setCampaignId(str3);
        }
        impressionData.setCountry(com.fyber.inneractive.sdk.util.k.f());
        bVar.a.r = impressionData;
        bVar.a.v = boolValueOf == null ? -1 : boolValueOf.booleanValue() ? 1 : 0;
        String igniteInstallUrl = this.a.hasIgniteInstallUrl() ? this.a.getIgniteInstallUrl() : null;
        if (!TextUtils.isEmpty(igniteInstallUrl)) {
            bVar.a.D = igniteInstallUrl;
        }
        com.fyber.inneractive.sdk.response.e eVar7 = bVar.a;
        com.fyber.inneractive.sdk.ignite.r rVar2 = com.fyber.inneractive.sdk.ignite.r.NONE;
        AdmParametersOuterClass$AdmParameters admParametersOuterClass$AdmParameters2 = this.a;
        if (admParametersOuterClass$AdmParameters2 == null) {
            rVar = rVar2;
        } else {
            n igniteMode = admParametersOuterClass$AdmParameters2.hasIgniteMode() ? this.a.getIgniteMode() : null;
            if (igniteMode != null && !igniteMode.equals(n.NONE)) {
                rVar = igniteMode.equals(n.SINGLETAP) ? com.fyber.inneractive.sdk.ignite.r.SINGLE_TAP : com.fyber.inneractive.sdk.ignite.r.TRUE_SINGLE_TAP;
            }
        }
        if (rVar != null) {
            rVar2 = rVar;
        } else {
            eVar7.getClass();
        }
        eVar7.E = rVar2;
        String igniteLauncherActivity = this.a.hasIgniteLauncherActivity() ? this.a.getIgniteLauncherActivity() : null;
        if (!TextUtils.isEmpty(igniteLauncherActivity)) {
            bVar.a.F = igniteLauncherActivity;
        }
        Boolean boolValueOf2 = this.a.hasBrandBidderDontShowEndcard() ? Boolean.valueOf(this.a.getBrandBidderDontShowEndcard()) : null;
        if (boolValueOf2 != null) {
            bVar.a.B = boolValueOf2.booleanValue() ? "1" : "0";
        }
        String brandBidderCtaText = this.a.getBrandBidderCtaText();
        if (!TextUtils.isEmpty(brandBidderCtaText)) {
            bVar.a.C = brandBidderCtaText;
        }
        Boolean boolValueOf3 = this.a.hasMraidVideoOMSignal() ? Boolean.valueOf(this.a.getMraidVideoOMSignal()) : null;
        if (boolValueOf3 != null) {
            bVar.a.G = boolValueOf3.booleanValue();
        }
        bVar.a.J = CreativeType.fromValue(this.a.getCreativeType());
        if (this.a.hasSkipDelay()) {
            com.fyber.inneractive.sdk.response.e eVar8 = bVar.a;
            double skipDelay = this.a.getSkipDelay();
            eVar8.getClass();
            eVar8.L = (int) Math.round(skipDelay);
        }
        if (this.a.hasSkipEndcardDelay()) {
            com.fyber.inneractive.sdk.response.e eVar9 = bVar.a;
            double skipEndcardDelay = this.a.getSkipEndcardDelay();
            eVar9.getClass();
            eVar9.K = (int) Math.round(skipEndcardDelay);
        }
    }

    public final void b(e0 e0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        AdmParametersOuterClass$AdmParameters admParametersOuterClass$AdmParameters = this.a;
        com.fyber.inneractive.sdk.response.e eVar = null;
        String markupUrl = (admParametersOuterClass$AdmParameters == null || !admParametersOuterClass$AdmParameters.hasMarkupUrl()) ? null : this.a.getMarkupUrl();
        if (TextUtils.isEmpty(markupUrl)) {
            com.fyber.inneractive.sdk.util.r.b.post(new x(e0Var));
            return;
        }
        try {
            AdmParametersOuterClass$AdmParameters admParametersOuterClass$AdmParameters2 = this.a;
            int iA = admParametersOuterClass$AdmParameters2 != null ? admParametersOuterClass$AdmParameters2.getAdType().a() : c.OTHER.a();
            com.fyber.inneractive.sdk.response.a aVarA = com.fyber.inneractive.sdk.response.a.a(iA);
            if (aVarA == null) {
                aVarA = com.fyber.inneractive.sdk.response.a.RETURNED_ADTYPE_MRAID;
            }
            com.fyber.inneractive.sdk.factories.e eVar2 = (com.fyber.inneractive.sdk.factories.e) com.fyber.inneractive.sdk.factories.d.a.a.get(aVarA);
            com.fyber.inneractive.sdk.response.b bVarB = eVar2 != null ? eVar2.b() : null;
            if (bVarB != null) {
                bVarB.a = bVarB.a();
                a(bVarB);
                eVar = bVarB.a;
            } else {
                IAlog.a("failed parse adm network request with no input stream - received ad type %s does not have an appropriate parser", Integer.valueOf(iA));
            }
        } catch (Exception e) {
            IAlog.a("failed parse adm network request with no input stream", e, new Object[0]);
        }
        com.fyber.inneractive.sdk.response.e eVar3 = eVar;
        f1 f1Var = new f1(new v(this, e0Var, eVar3), markupUrl, this, rVar, eVar3);
        f1Var.d = new w(this);
        IAConfigManager.Q.s.a(f1Var);
    }

    public final void a(e0 e0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        try {
            AdmParametersOuterClass$AdmParameters from = AdmParametersOuterClass$AdmParameters.parseFrom(Base64.decode(this.b, 0));
            this.a = from;
            if (from != null) {
                e0Var.a();
            }
            b(e0Var, rVar);
        } catch (Exception e) {
            IAlog.f("failed to parse ad markup payload %s", e.getMessage());
            com.fyber.inneractive.sdk.util.r.b.post(new u(e0Var, e));
        }
    }

    @Override // com.fyber.inneractive.sdk.response.j
    public final String a() {
        return this.c;
    }
}
