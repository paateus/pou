package com.unity3d.coherence;

import defpackage.rw;
import defpackage.sj;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class b implements sj {
    public final a a;

    public b(a aVar) {
        this.a = aVar;
    }

    @Override // defpackage.sj
    public byte[] a(rw rwVar) {
        if (rwVar != null) {
            return CoherenceBridge.getCommonAttributes(this.a.a(), rwVar.b(), rwVar.a());
        }
        kn.a("config must not be null");
        return null;
    }
}
