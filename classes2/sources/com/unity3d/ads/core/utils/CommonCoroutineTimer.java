package com.unity3d.ads.core.utils;

import defpackage.at2;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.h20;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.t50;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonCoroutineTimer implements CoroutineTimer {
    private final h20 dispatcher;
    private final dx job;
    private final o20 scope;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1", f = "CommonCoroutineTimer.kt", l = {21, 24}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.utils.CommonCoroutineTimer$start$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ lm0 $action;
        final /* synthetic */ long $delayStartMillis;
        final /* synthetic */ long $repeatMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, lm0 lm0Var, long j2, r10 r10Var) {
            super(2, r10Var);
            this.$delayStartMillis = j;
            this.$action = lm0Var;
            this.$repeatMillis = j2;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$delayStartMillis, this.$action, this.$repeatMillis, r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            o20 o20Var;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                o20Var = (o20) this.L$0;
                long j = this.$delayStartMillis;
                this.L$0 = o20Var;
                this.label = 1;
                if (t50.a(j, this) != objF) {
                }
                return objF;
            }
            if (i != 1 && i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o20Var = (o20) this.L$0;
            n32.b(obj);
            while (p20.g(o20Var)) {
                this.$action.invoke();
                long j2 = this.$repeatMillis;
                this.L$0 = o20Var;
                this.label = 2;
                if (t50.a(j2, this) == objF) {
                    return objF;
                }
            }
            return j03.a;
        }
    }

    public CommonCoroutineTimer(h20 h20Var) {
        h20Var.getClass();
        this.dispatcher = h20Var;
        dx dxVarB = at2.b(null, 1, null);
        this.job = dxVarB;
        this.scope = p20.a(h20Var.plus(dxVarB));
    }

    @Override // com.unity3d.ads.core.utils.CoroutineTimer
    public b21 start(long j, long j2, lm0 lm0Var) {
        lm0Var.getClass();
        return bo.d(this.scope, this.dispatcher, null, new AnonymousClass1(j, lm0Var, j2, null), 2, null);
    }
}
