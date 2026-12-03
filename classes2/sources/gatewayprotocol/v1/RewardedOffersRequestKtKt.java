package gatewayprotocol.v1;

import defpackage.nm0;
import gatewayprotocol.v1.RewardedOffersRequestKt;
import gatewayprotocol.v1.RewardedOffersRequestOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class RewardedOffersRequestKtKt {
    /* renamed from: -initializerewardedOffersRequest, reason: not valid java name */
    public static final RewardedOffersRequestOuterClass.RewardedOffersRequest m163initializerewardedOffersRequest(nm0 nm0Var) {
        nm0Var.getClass();
        RewardedOffersRequestKt.Dsl.Companion companion = RewardedOffersRequestKt.Dsl.Companion;
        RewardedOffersRequestOuterClass.RewardedOffersRequest.Builder builderNewBuilder = RewardedOffersRequestOuterClass.RewardedOffersRequest.newBuilder();
        builderNewBuilder.getClass();
        RewardedOffersRequestKt.Dsl dsl_create = companion._create(builderNewBuilder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }

    public static final RewardedOffersRequestOuterClass.RewardedOffersRequest copy(RewardedOffersRequestOuterClass.RewardedOffersRequest rewardedOffersRequest, nm0 nm0Var) {
        rewardedOffersRequest.getClass();
        nm0Var.getClass();
        RewardedOffersRequestKt.Dsl.Companion companion = RewardedOffersRequestKt.Dsl.Companion;
        RewardedOffersRequestOuterClass.RewardedOffersRequest.Builder builder = rewardedOffersRequest.toBuilder();
        builder.getClass();
        RewardedOffersRequestKt.Dsl dsl_create = companion._create(builder);
        nm0Var.invoke(dsl_create);
        return dsl_create._build();
    }
}
