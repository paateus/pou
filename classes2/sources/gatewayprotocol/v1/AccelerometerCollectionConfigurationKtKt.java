package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.AccelerometerCollectionConfigurationKt;
import gatewayprotocol.v1.NativeConfigurationOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AccelerometerCollectionConfigurationKtKt {
    /* renamed from: -initializeaccelerometerCollectionConfiguration, reason: not valid java name */
    public static final NativeConfigurationOuterClass.AccelerometerCollectionConfiguration m95initializeaccelerometerCollectionConfiguration(nm0 nm0Var) {
        nm0Var.getClass();
        AccelerometerCollectionConfigurationKt.Dsl.Companion companion = AccelerometerCollectionConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.AccelerometerCollectionConfiguration.Builder builderNewBuilder = NativeConfigurationOuterClass.AccelerometerCollectionConfiguration.newBuilder();
        builderNewBuilder.getClass();
        AccelerometerCollectionConfigurationKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final NativeConfigurationOuterClass.AccelerometerCollectionConfiguration copy(NativeConfigurationOuterClass.AccelerometerCollectionConfiguration accelerometerCollectionConfiguration, nm0 nm0Var) {
        accelerometerCollectionConfiguration.getClass();
        nm0Var.getClass();
        AccelerometerCollectionConfigurationKt.Dsl.Companion companion = AccelerometerCollectionConfigurationKt.Dsl.Companion;
        NativeConfigurationOuterClass.AccelerometerCollectionConfiguration.Builder builder = accelerometerCollectionConfiguration.toBuilder();
        builder.getClass();
        AccelerometerCollectionConfigurationKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
