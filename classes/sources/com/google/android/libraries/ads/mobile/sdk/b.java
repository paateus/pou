package com.google.android.libraries.ads.mobile.sdk;

import ads_mobile_sdk.eh3;
import ads_mobile_sdk.ws3;
import ads_mobile_sdk.yg3;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalGenerationCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends lt2 implements nm0 {
    public final /* synthetic */ eh3 t;
    public final /* synthetic */ SignalGenerationCallback u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(eh3 eh3Var, SignalGenerationCallback signalGenerationCallback, r10 r10Var) {
        super(1, r10Var);
        this.t = eh3Var;
        this.u = signalGenerationCallback;
    }

    public final r10 create(r10 r10Var) {
        return new b(this.t, this.u, r10Var);
    }

    public final Object invoke(Object obj) {
        return new b(this.t, this.u, (r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        eh3 eh3Var = this.t;
        SignalGenerationCallback signalGenerationCallback = this.u;
        eh3Var.getClass();
        signalGenerationCallback.getClass();
        o20 o20Var = eh3Var.a;
        yg3 yg3Var = new yg3(eh3Var, signalGenerationCallback, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(yg3Var, null), 2, (Object) null);
        return j03.a;
    }
}
