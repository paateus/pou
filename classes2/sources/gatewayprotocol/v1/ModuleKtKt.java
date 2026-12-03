package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.ModuleKt;
import gatewayprotocol.v1.ModuleOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class ModuleKtKt {
    /* renamed from: -initializemodule, reason: not valid java name */
    public static final ModuleOuterClass.Module m144initializemodule(nm0 nm0Var) {
        nm0Var.getClass();
        ModuleKt.Dsl.Companion companion = ModuleKt.Dsl.Companion;
        ModuleOuterClass.Module.Builder builderNewBuilder = ModuleOuterClass.Module.newBuilder();
        builderNewBuilder.getClass();
        ModuleKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final ModuleOuterClass.Module copy(ModuleOuterClass.Module module, nm0 nm0Var) {
        module.getClass();
        nm0Var.getClass();
        ModuleKt.Dsl.Companion companion = ModuleKt.Dsl.Companion;
        ModuleOuterClass.Module.Builder builder = module.toBuilder();
        builder.getClass();
        ModuleKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
