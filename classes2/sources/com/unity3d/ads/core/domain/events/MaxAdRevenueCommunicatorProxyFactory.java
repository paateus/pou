package com.unity3d.ads.core.domain.events;

import com.unity3d.ads.core.log.Logger;
import com.unity3d.services.core.reflection.CommunicatorSubscriberProxy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class MaxAdRevenueCommunicatorProxyFactory {
    private final Logger logger;

    public MaxAdRevenueCommunicatorProxyFactory(Logger logger) {
        logger.getClass();
        this.logger = logger;
    }

    public final CommunicatorSubscriberProxy create(String str, String str2, CommunicatorSubscriberProxy.CommunicatorMessageListener communicatorMessageListener) {
        str.getClass();
        str2.getClass();
        communicatorMessageListener.getClass();
        return new CommunicatorSubscriberProxy(str, str2, communicatorMessageListener, this.logger);
    }
}
