package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.o12;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends lt2 implements bn0 {
    public /* synthetic */ Object t;

    public b(r10 r10Var) {
        super(2, r10Var);
    }

    public final r10 create(Object obj, r10 r10Var) {
        b bVar = new b(r10Var);
        bVar.t = obj;
        return bVar;
    }

    public final Object invoke(Object obj, Object obj2) {
        b bVar = new b((r10) obj2);
        bVar.t = (mh0) obj;
        return bVar.invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        return new o12((mh0) this.t);
    }
}
