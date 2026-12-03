package com.unity3d.ads.core.domain;

import com.unity3d.ads.UnityAdsInitModuleListener;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.AndroidDeliverModuleConfigs$notifyFailure$1$1", f = "AndroidDeliverModuleConfigs.kt", l = {196}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidDeliverModuleConfigs$notifyFailure$1$1 extends lt2 implements bn0 {
    final /* synthetic */ UnityAdsInitModuleListener $listener;
    final /* synthetic */ String $reason;
    Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ AndroidDeliverModuleConfigs this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidDeliverModuleConfigs$notifyFailure$1$1(AndroidDeliverModuleConfigs androidDeliverModuleConfigs, UnityAdsInitModuleListener unityAdsInitModuleListener, String str, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = androidDeliverModuleConfigs;
        this.$listener = unityAdsInitModuleListener;
        this.$reason = str;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new AndroidDeliverModuleConfigs$notifyFailure$1$1(this.this$0, this.$listener, this.$reason, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((AndroidDeliverModuleConfigs$notifyFailure$1$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        ng1 ng1Var;
        AndroidDeliverModuleConfigs androidDeliverModuleConfigs;
        UnityAdsInitModuleListener unityAdsInitModuleListener;
        String str;
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            ng1 ng1VarLockFor = this.this$0.lockFor(this.$listener);
            AndroidDeliverModuleConfigs androidDeliverModuleConfigs2 = this.this$0;
            UnityAdsInitModuleListener unityAdsInitModuleListener2 = this.$listener;
            String str2 = this.$reason;
            this.L$0 = ng1VarLockFor;
            this.L$1 = androidDeliverModuleConfigs2;
            this.L$2 = unityAdsInitModuleListener2;
            this.L$3 = str2;
            this.label = 1;
            if (ng1VarLockFor.c((Object) null, this) == objF) {
                return objF;
            }
            ng1Var = ng1VarLockFor;
            androidDeliverModuleConfigs = androidDeliverModuleConfigs2;
            unityAdsInitModuleListener = unityAdsInitModuleListener2;
            str = str2;
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            str = (String) this.L$3;
            unityAdsInitModuleListener = (UnityAdsInitModuleListener) this.L$2;
            androidDeliverModuleConfigs = (AndroidDeliverModuleConfigs) this.L$1;
            ng1Var = (ng1) this.L$0;
            n32.b(obj);
        }
        try {
            androidDeliverModuleConfigs.fail(unityAdsInitModuleListener, str);
            j03 j03Var = j03.a;
            ng1Var.b((Object) null);
            return j03.a;
        } catch (Throwable th) {
            ng1Var.b((Object) null);
            throw th;
        }
    }
}
