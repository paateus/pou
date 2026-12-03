package com.unity3d.ads.core.domain;

import gatewayprotocol.v1.InitializationResponseOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface DeliverModuleConfigs {
    void invoke(InitializationResponseOuterClass.InitializationResponse initializationResponse);

    void notifyFailure(String str);
}
