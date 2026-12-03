package com.unity3d.services.core.domain;

import defpackage.c70;
import defpackage.h20;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class SDKDispatchers implements ISDKDispatchers {
    private final h20 io = c70.b();

    /* renamed from: default, reason: not valid java name */
    private final h20 f0default = c70.a();
    private final h20 main = c70.c();

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public h20 getDefault() {
        return this.f0default;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public h20 getIo() {
        return this.io;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public h20 getMain() {
        return this.main;
    }
}
