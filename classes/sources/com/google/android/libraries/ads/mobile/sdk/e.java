package com.google.android.libraries.ads.mobile.sdk;

import ads_mobile_sdk.hf;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.zz0;
import com.google.android.libraries.ads.mobile.sdk.initialization.AdapterInitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import defpackage.ec3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class e extends lt2 implements nm0 {
    public int t;
    public final /* synthetic */ AdapterInitializationConfig u;
    public final /* synthetic */ OnAdapterInitializationCompleteListener v;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AdapterInitializationConfig adapterInitializationConfig, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener, r10 r10Var) {
        super(1, r10Var);
        this.u = adapterInitializationConfig;
        this.v = onAdapterInitializationCompleteListener;
    }

    public final r10 create(r10 r10Var) {
        return new e(this.u, this.v, r10Var);
    }

    public final Object invoke(Object obj) {
        return new e(this.u, this.v, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.t;
        if (i == 0) {
            n32.b(obj);
            ec3.a.getClass();
            hf hfVar = (hf) ((vf0) zz0.a()).f1.get();
            AdapterInitializationConfig adapterInitializationConfig = this.u;
            OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener = this.v;
            this.t = 1;
            hfVar.getClass();
            if (hf.a(hfVar, adapterInitializationConfig, onAdapterInitializationCompleteListener, (r10) this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
