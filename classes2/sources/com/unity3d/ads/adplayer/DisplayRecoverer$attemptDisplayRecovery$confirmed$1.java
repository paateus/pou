package com.unity3d.ads.adplayer;

import android.app.Activity;
import defpackage.ax;
import defpackage.b21;
import defpackage.bn0;
import defpackage.bo;
import defpackage.cx;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.o50;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1", f = "DisplayRecoverer.kt", l = {173}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class DisplayRecoverer$attemptDisplayRecovery$confirmed$1 extends lt2 implements bn0 {
    final /* synthetic */ Activity $foregrounded;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1", f = "DisplayRecoverer.kt", l = {180, 185}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ Activity $foregrounded;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisplayRecoverer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(DisplayRecoverer displayRecoverer, Activity activity, r10 r10Var) {
            super(2, r10Var);
            this.this$0 = displayRecoverer;
            this.$foregrounded = activity;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$foregrounded, r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:18:0x0064, code lost:
        
            if (r12 == r0) goto L19;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            o50 o50VarB;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                o20 o20Var = (o20) this.L$0;
                ax axVarC = cx.c(null, 1, null);
                o50VarB = bo.b(o20Var, null, null, new DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1(axVarC, this.this$0, null), 3, null);
                this.L$0 = o50VarB;
                this.label = 1;
                if (axVarC.G(this) != objF) {
                }
                return objF;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return (DisplayMessage) obj;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            o50VarB = (o50) this.L$0;
            n32.b(obj);
            if (l32.g(this.this$0.m28launchDisplayIoAF18A(this.$foregrounded))) {
                b21.a.a(o50VarB, null, 1, null);
                return null;
            }
            this.L$0 = null;
            this.label = 2;
            obj = o50VarB.G(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$confirmed$1(DisplayRecoverer displayRecoverer, Activity activity, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = displayRecoverer;
        this.$foregrounded = activity;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new DisplayRecoverer$attemptDisplayRecovery$confirmed$1(this.this$0, this.$foregrounded, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((DisplayRecoverer$attemptDisplayRecovery$confirmed$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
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
        AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$foregrounded, null);
        this.label = 1;
        Object objE = p20.e(anonymousClass1, this);
        return objE == objF ? objF : objE;
    }
}
