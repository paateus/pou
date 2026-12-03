package com.unity3d.ads.core.data.repository;

import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$nativeConfiguration$1", f = "AndroidSessionRepository.kt", l = {Sdk.SDKError.Reason.AD_LOAD_FAIL_EMPTY_BID_PAYLOAD_VALUE}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidSessionRepository$nativeConfiguration$1 extends lt2 implements bn0 {
    int label;
    final /* synthetic */ AndroidSessionRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidSessionRepository$nativeConfiguration$1(AndroidSessionRepository androidSessionRepository, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = androidSessionRepository;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new AndroidSessionRepository$nativeConfiguration$1(this.this$0, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((AndroidSessionRepository$nativeConfiguration$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        mh0 mh0Var = this.this$0.persistedNativeConfiguration;
        this.label = 1;
        Object objR = rh0.r(mh0Var, this);
        return objR == objF ? objF : objR;
    }
}
