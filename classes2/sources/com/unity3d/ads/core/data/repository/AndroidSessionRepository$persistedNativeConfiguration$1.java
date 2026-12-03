package com.unity3d.ads.core.data.repository;

import defpackage.cn0;
import defpackage.fn;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.xx2;
import defpackage.xz0;
import gatewayprotocol.v1.NativeConfigurationOuterClass;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.data.repository.AndroidSessionRepository$persistedNativeConfiguration$1", f = "AndroidSessionRepository.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidSessionRepository$persistedNativeConfiguration$1 extends lt2 implements cn0 {
    /* synthetic */ Object L$0;
    /* synthetic */ boolean Z$0;
    int label;

    public AndroidSessionRepository$persistedNativeConfiguration$1(r10 r10Var) {
        super(3, r10Var);
    }

    public final Object invoke(NativeConfigurationOuterClass.NativeConfiguration nativeConfiguration, boolean z, r10 r10Var) {
        AndroidSessionRepository$persistedNativeConfiguration$1 androidSessionRepository$persistedNativeConfiguration$1 = new AndroidSessionRepository$persistedNativeConfiguration$1(r10Var);
        androidSessionRepository$persistedNativeConfiguration$1.L$0 = nativeConfiguration;
        androidSessionRepository$persistedNativeConfiguration$1.Z$0 = z;
        return androidSessionRepository$persistedNativeConfiguration$1.invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        xz0.f();
        if (this.label == 0) {
            n32.b(obj);
            return xx2.a((NativeConfigurationOuterClass.NativeConfiguration) this.L$0, fn.a(this.Z$0));
        }
        t72.a("call to 'resume' before 'invoke' with coroutine");
        return null;
    }

    @Override // defpackage.cn0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
        return invoke((NativeConfigurationOuterClass.NativeConfiguration) obj, ((Boolean) obj2).booleanValue(), (r10) obj3);
    }
}
