package com.unity3d.ads.core.domain.capability;

import gatewayprotocol.v1.InitializationRequestOuterClass;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface CapabilitiesChecker {
    List<InitializationRequestOuterClass.QuickCapabilities.Android.Capability> invoke();
}
