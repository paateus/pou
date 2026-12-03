package com.unity3d.ads.core.domain;

import com.unity3d.services.UnityAdsConstants;
import defpackage.h02;
import gatewayprotocol.v1.NativeConfigurationOuterClass;
import gatewayprotocol.v1.RequestPolicyKt;
import gatewayprotocol.v1.RequestRetryPolicyKt;
import gatewayprotocol.v1.RequestTimeoutPolicyKt;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidGetSafeguardedInitializationPolicy implements GetSafeguardedInitializationPolicy {
    @Override // com.unity3d.ads.core.domain.GetSafeguardedInitializationPolicy
    public NativeConfigurationOuterClass.RequestPolicy invoke(NativeConfigurationOuterClass.RequestPolicy requestPolicy) {
        requestPolicy.getClass();
        RequestPolicyKt.Dsl.Companion companion = RequestPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestPolicy.Builder builder = requestPolicy.toBuilder();
        builder.getClass();
        RequestPolicyKt.Dsl dsl_create = companion._create(builder);
        NativeConfigurationOuterClass.RequestRetryPolicy retryPolicy = dsl_create.getRetryPolicy();
        RequestRetryPolicyKt.Dsl.Companion companion2 = RequestRetryPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestRetryPolicy.Builder builder2 = retryPolicy.toBuilder();
        builder2.getClass();
        RequestRetryPolicyKt.Dsl dsl_create2 = companion2._create(builder2);
        dsl_create2.setMaxDuration(h02.c(dsl_create2.getMaxDuration(), 5000));
        dsl_create2.setRetryWaitBase(h02.c(dsl_create2.getRetryWaitBase(), 0));
        dsl_create2.setRetryMaxInterval(h02.c(dsl_create2.getRetryMaxInterval(), 0));
        dsl_create2.setRetryScalingFactor(h02.b(dsl_create2.getRetryScalingFactor(), 0.1f));
        dsl_create2.setRetryJitterPct(h02.h(dsl_create2.getRetryJitterPct(), UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 100.0f));
        dsl_create.setRetryPolicy(dsl_create2._build());
        NativeConfigurationOuterClass.RequestTimeoutPolicy timeoutPolicy = dsl_create.getTimeoutPolicy();
        RequestTimeoutPolicyKt.Dsl.Companion companion3 = RequestTimeoutPolicyKt.Dsl.Companion;
        NativeConfigurationOuterClass.RequestTimeoutPolicy.Builder builder3 = timeoutPolicy.toBuilder();
        builder3.getClass();
        RequestTimeoutPolicyKt.Dsl dsl_create3 = companion3._create(builder3);
        dsl_create3.setConnectTimeoutMs(h02.c(dsl_create3.getConnectTimeoutMs(), UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
        dsl_create3.setReadTimeoutMs(h02.c(dsl_create3.getReadTimeoutMs(), UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
        dsl_create3.setWriteTimeoutMs(h02.c(dsl_create3.getWriteTimeoutMs(), UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
        dsl_create3.setOverallTimeoutMs(h02.c(dsl_create3.getOverallTimeoutMs(), UnityAdsConstants.SafeGuards.InitRequestTimeoutPolicy.MIN_TIMEOUT));
        dsl_create.setTimeoutPolicy(dsl_create3._build());
        return dsl_create._build();
    }
}
