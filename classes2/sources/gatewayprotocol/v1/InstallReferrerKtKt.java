package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.InitializationRequestOuterClass;
import gatewayprotocol.v1.InstallReferrerKt;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class InstallReferrerKtKt {
    /* renamed from: -initializeinstallReferrer, reason: not valid java name */
    public static final InitializationRequestOuterClass.InstallReferrer m139initializeinstallReferrer(nm0 nm0Var) {
        nm0Var.getClass();
        InstallReferrerKt.Dsl.Companion companion = InstallReferrerKt.Dsl.Companion;
        InitializationRequestOuterClass.InstallReferrer.Builder builderNewBuilder = InitializationRequestOuterClass.InstallReferrer.newBuilder();
        builderNewBuilder.getClass();
        InstallReferrerKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final InitializationRequestOuterClass.InstallReferrer copy(InitializationRequestOuterClass.InstallReferrer installReferrer, nm0 nm0Var) {
        installReferrer.getClass();
        nm0Var.getClass();
        InstallReferrerKt.Dsl.Companion companion = InstallReferrerKt.Dsl.Companion;
        InitializationRequestOuterClass.InstallReferrer.Builder builder = installReferrer.toBuilder();
        builder.getClass();
        InstallReferrerKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
