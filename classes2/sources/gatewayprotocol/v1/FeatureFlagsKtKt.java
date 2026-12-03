package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.FeatureFlagsKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class FeatureFlagsKtKt {
    /* renamed from: -initializefeatureFlags, reason: not valid java name */
    public static final NativeConfigurationOuterClass.FeatureFlags m130initializefeatureFlags(nm0 nm0Var) {
        nm0Var.getClass();
        FeatureFlagsKt.Dsl.Companion companion = FeatureFlagsKt.Dsl.Companion;
        NativeConfigurationOuterClass.FeatureFlags.Builder builderNewBuilder = NativeConfigurationOuterClass.FeatureFlags.newBuilder();
        builderNewBuilder.getClass();
        FeatureFlagsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NativeConfigurationOuterClass.FeatureFlags copy(NativeConfigurationOuterClass.FeatureFlags featureFlags, nm0 nm0Var) {
        featureFlags.getClass();
        nm0Var.getClass();
        FeatureFlagsKt.Dsl.Companion companion = FeatureFlagsKt.Dsl.Companion;
        NativeConfigurationOuterClass.FeatureFlags.Builder builder = featureFlags.toBuilder();
        builder.getClass();
        FeatureFlagsKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
