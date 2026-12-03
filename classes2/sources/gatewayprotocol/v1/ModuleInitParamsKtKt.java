package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.ModuleInitParamsKt;
import gatewayprotocol.v1.ModuleInitParamsOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ModuleInitParamsKtKt {
    /* renamed from: -initializemoduleInitParams, reason: not valid java name */
    public static final ModuleInitParamsOuterClass.ModuleInitParams m143initializemoduleInitParams(nm0 nm0Var) {
        nm0Var.getClass();
        ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.Companion;
        ModuleInitParamsOuterClass.ModuleInitParams.Builder builderNewBuilder = ModuleInitParamsOuterClass.ModuleInitParams.newBuilder();
        builderNewBuilder.getClass();
        ModuleInitParamsKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ModuleInitParamsOuterClass.ModuleInitParams copy(ModuleInitParamsOuterClass.ModuleInitParams moduleInitParams, nm0 nm0Var) {
        moduleInitParams.getClass();
        nm0Var.getClass();
        ModuleInitParamsKt.Dsl.Companion companion = ModuleInitParamsKt.Dsl.Companion;
        ModuleInitParamsOuterClass.ModuleInitParams.Builder builder = moduleInitParams.toBuilder();
        builder.getClass();
        ModuleInitParamsKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
