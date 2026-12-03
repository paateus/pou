package com.unity3d.services;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.InitializeBoldSDK;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import com.unity3d.ads.core.extensions.TimeExtensionsKt;
import com.vungle.ads.internal.protos.Sdk;
import defpackage.bn0;
import defpackage.fn;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import defpackage.yv2;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.services.UnityAdsSDK$initialize$1$newInitializationJob$1", f = "UnityAdsSDK.kt", l = {Sdk.SDKError.Reason.INVALID_RI_ENDPOINT_VALUE}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class UnityAdsSDK$initialize$1$newInitializationJob$1 extends lt2 implements bn0 {
    final /* synthetic */ o20 $initScope;
    final /* synthetic */ g81 $initializeBoldSDK$delegate;
    final /* synthetic */ long $publicApiEntry;
    final /* synthetic */ g81 $sendDiagnosticEvent$delegate;
    final /* synthetic */ String $source;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UnityAdsSDK$initialize$1$newInitializationJob$1(String str, long j, o20 o20Var, g81 g81Var, g81 g81Var2, r10 r10Var) {
        super(2, r10Var);
        this.$source = str;
        this.$publicApiEntry = j;
        this.$initScope = o20Var;
        this.$sendDiagnosticEvent$delegate = g81Var;
        this.$initializeBoldSDK$delegate = g81Var2;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new UnityAdsSDK$initialize$1$newInitializationJob$1(this.$source, this.$publicApiEntry, this.$initScope, this.$sendDiagnosticEvent$delegate, this.$initializeBoldSDK$delegate, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((UnityAdsSDK$initialize$1$newInitializationJob$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            SendDiagnosticEvent sendDiagnosticEventInitialize$lambda$7$lambda$6 = UnityAdsSDK.initialize$lambda$7$lambda$6(this.$sendDiagnosticEvent$delegate);
            long jB = yv2.a.b();
            InitializeBoldSDK initializeBoldSDKInitialize$lambda$7$lambda$5 = UnityAdsSDK.initialize$lambda$7$lambda$5(this.$initializeBoldSDK$delegate);
            SendDiagnosticEvent.DefaultImpls.invoke$default(sendDiagnosticEventInitialize$lambda$7$lambda$6, "native_init_di_resolution_time", fn.b(TimeExtensionsKt.elapsedMillis(yv2.a.a(jB))), (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 252, (Object) null);
            String str = this.$source;
            yv2.a aVarA = yv2.a.a(this.$publicApiEntry);
            this.label = 1;
            if (initializeBoldSDKInitialize$lambda$7$lambda$5.invoke(str, aVarA, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        p20.d(this.$initScope, null, 1, null);
        return j03.a;
    }
}
