package com.fyber.inneractive.sdk.config;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s implements com.fyber.inneractive.sdk.network.f0 {
    public final /* synthetic */ v a;

    public s(v vVar) {
        this.a = vVar;
    }

    @Override // com.fyber.inneractive.sdk.network.f0
    public final void a(Object obj, Exception exc, boolean z) {
        r rVar = (r) obj;
        if (rVar != null) {
            v vVar = this.a;
            if (rVar.equals(vVar.b)) {
                return;
            }
            vVar.d = true;
            vVar.b = rVar;
            com.fyber.inneractive.sdk.util.r.a.execute(new t(vVar));
        }
    }
}
