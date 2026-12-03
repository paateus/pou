package com.fyber.inneractive.sdk.flow.endcard;

import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class t implements com.fyber.inneractive.sdk.web.g {
    public final /* synthetic */ com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a a;
    public final /* synthetic */ u b;

    public t(u uVar, com.fyber.inneractive.sdk.flow.endcard.loaders.listeners.a aVar) {
        this.b = uVar;
        this.a = aVar;
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar, InneractiveInfrastructureError inneractiveInfrastructureError) {
        this.b.h.set(false);
        this.b.i.a(iVar, inneractiveInfrastructureError);
        this.a.a(inneractiveInfrastructureError.description());
    }

    @Override // com.fyber.inneractive.sdk.web.g
    public final void a(com.fyber.inneractive.sdk.web.i iVar) {
        this.b.h.set(false);
        this.b.i.a(iVar);
        this.a.a();
    }
}
