package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.AdViewerRequestKt;
import gatewayprotocol.v1.AdViewerRequestOuterClass;
import gatewayprotocol.v1.CampaignStateOuterClass;
import gatewayprotocol.v1.DynamicDeviceInfoOuterClass;
import gatewayprotocol.v1.SessionCountersOuterClass;
import gatewayprotocol.v1.StaticDeviceInfoOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AdViewerRequestKtKt {
    /* renamed from: -initializeadViewerRequest, reason: not valid java name */
    public static final AdViewerRequestOuterClass.AdViewerRequest m106initializeadViewerRequest(nm0 nm0Var) {
        nm0Var.getClass();
        AdViewerRequestKt.Dsl.Companion companion = AdViewerRequestKt.Dsl.Companion;
        AdViewerRequestOuterClass.AdViewerRequest.Builder builderNewBuilder = AdViewerRequestOuterClass.AdViewerRequest.newBuilder();
        builderNewBuilder.getClass();
        AdViewerRequestKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final AdViewerRequestOuterClass.AdViewerRequest copy(AdViewerRequestOuterClass.AdViewerRequest adViewerRequest, nm0 nm0Var) {
        adViewerRequest.getClass();
        nm0Var.getClass();
        AdViewerRequestKt.Dsl.Companion companion = AdViewerRequestKt.Dsl.Companion;
        AdViewerRequestOuterClass.AdViewerRequest.Builder builder = adViewerRequest.toBuilder();
        builder.getClass();
        AdViewerRequestKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final CampaignStateOuterClass.CampaignState getCampaignStateOrNull(AdViewerRequestOuterClass.AdViewerRequestOrBuilder adViewerRequestOrBuilder) {
        adViewerRequestOrBuilder.getClass();
        if (adViewerRequestOrBuilder.hasCampaignState()) {
            return adViewerRequestOrBuilder.getCampaignState();
        }
        return null;
    }

    public static final DynamicDeviceInfoOuterClass.DynamicDeviceInfo getDynamicDeviceInfoOrNull(AdViewerRequestOuterClass.AdViewerRequestOrBuilder adViewerRequestOrBuilder) {
        adViewerRequestOrBuilder.getClass();
        if (adViewerRequestOrBuilder.hasDynamicDeviceInfo()) {
            return adViewerRequestOrBuilder.getDynamicDeviceInfo();
        }
        return null;
    }

    public static final SessionCountersOuterClass.SessionCounters getSessionCountersOrNull(AdViewerRequestOuterClass.AdViewerRequestOrBuilder adViewerRequestOrBuilder) {
        adViewerRequestOrBuilder.getClass();
        if (adViewerRequestOrBuilder.hasSessionCounters()) {
            return adViewerRequestOrBuilder.getSessionCounters();
        }
        return null;
    }

    public static final StaticDeviceInfoOuterClass.StaticDeviceInfo getStaticDeviceInfoOrNull(AdViewerRequestOuterClass.AdViewerRequestOrBuilder adViewerRequestOrBuilder) {
        adViewerRequestOrBuilder.getClass();
        if (adViewerRequestOrBuilder.hasStaticDeviceInfo()) {
            return adViewerRequestOrBuilder.getStaticDeviceInfo();
        }
        return null;
    }
}
