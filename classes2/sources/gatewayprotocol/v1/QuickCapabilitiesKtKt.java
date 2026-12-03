package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.QuickCapabilitiesKt;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class QuickCapabilitiesKtKt {
    /* renamed from: -initializequickCapabilities, reason: not valid java name */
    public static final InitializationRequestOuterClass.QuickCapabilities m158initializequickCapabilities(nm0 nm0Var) {
        nm0Var.getClass();
        QuickCapabilitiesKt.Dsl.Companion companion = QuickCapabilitiesKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Builder builderNewBuilder = InitializationRequestOuterClass.QuickCapabilities.newBuilder();
        builderNewBuilder.getClass();
        QuickCapabilitiesKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.QuickCapabilities copy(InitializationRequestOuterClass.QuickCapabilities quickCapabilities, nm0 nm0Var) {
        quickCapabilities.getClass();
        nm0Var.getClass();
        QuickCapabilitiesKt.Dsl.Companion companion = QuickCapabilitiesKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Builder builder = quickCapabilities.toBuilder();
        builder.getClass();
        QuickCapabilitiesKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Android getAndroidOrNull(InitializationRequestOuterClass.QuickCapabilitiesOrBuilder quickCapabilitiesOrBuilder) {
        quickCapabilitiesOrBuilder.getClass();
        if (quickCapabilitiesOrBuilder.hasAndroid()) {
            return quickCapabilitiesOrBuilder.getAndroid();
        }
        return null;
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Ios getIosOrNull(InitializationRequestOuterClass.QuickCapabilitiesOrBuilder quickCapabilitiesOrBuilder) {
        quickCapabilitiesOrBuilder.getClass();
        if (quickCapabilitiesOrBuilder.hasIos()) {
            return quickCapabilitiesOrBuilder.getIos();
        }
        return null;
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Android copy(InitializationRequestOuterClass.QuickCapabilities.Android android2, nm0 nm0Var) {
        android2.getClass();
        nm0Var.getClass();
        QuickCapabilitiesKt.AndroidKt.Dsl.Companion companion = QuickCapabilitiesKt.AndroidKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Android.Builder builder = android2.toBuilder();
        builder.getClass();
        QuickCapabilitiesKt.AndroidKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.QuickCapabilities.Ios copy(InitializationRequestOuterClass.QuickCapabilities.Ios ios, nm0 nm0Var) {
        ios.getClass();
        nm0Var.getClass();
        QuickCapabilitiesKt.IosKt.Dsl.Companion companion = QuickCapabilitiesKt.IosKt.Dsl.Companion;
        InitializationRequestOuterClass.QuickCapabilities.Ios.Builder builder = ios.toBuilder();
        builder.getClass();
        QuickCapabilitiesKt.IosKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
