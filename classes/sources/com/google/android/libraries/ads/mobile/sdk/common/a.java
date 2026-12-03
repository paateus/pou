package com.google.android.libraries.ads.mobile.sdk.common;

import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import defpackage.vp3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a extends lt2 implements bn0 {
    public int t;
    public final /* synthetic */ vp3 u;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(vp3 vp3Var, r10 r10Var) {
        super(2, r10Var);
        this.u = vp3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new a(this.u, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return new a(this.u, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.t;
        if (i == 0) {
            n32.b(obj);
            vp3 vp3Var = this.u;
            FullScreenContentError fullScreenContentError = new FullScreenContentError(FullScreenContentError.ErrorCode.d, "Activity failed to start, platform generated window has no DecorView.", null);
            this.t = 1;
            if (vp3Var.a(fullScreenContentError, this) == objF) {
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
