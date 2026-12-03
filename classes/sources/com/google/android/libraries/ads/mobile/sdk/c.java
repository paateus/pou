package com.google.android.libraries.ads.mobile.sdk;

import ads_mobile_sdk.hf;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.zz0;
import defpackage.ec3;
import java.util.List;
import java.util.Set;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c extends lt2 implements bn0 {
    public int t;

    public c(r10 r10Var) {
        super(2, r10Var);
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new c(r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new c((r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.t;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        ec3.a.getClass();
        hf hfVar = (hf) ((vf0) zz0.a()).f1.get();
        this.t = 1;
        List list = hf.A;
        Set setE = vj2.e();
        hfVar.getClass();
        Object objA = hf.a(hfVar, setE, (r10) this);
        return objA == objF ? objF : objA;
    }
}
