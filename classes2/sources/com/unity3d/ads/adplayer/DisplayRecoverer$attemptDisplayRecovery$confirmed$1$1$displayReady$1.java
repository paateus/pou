package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.DisplayMessage;
import defpackage.ax;
import defpackage.bn0;
import defpackage.fk2;
import defpackage.fn;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.vz0;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1", f = "DisplayRecoverer.kt", l = {178}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1 extends lt2 implements bn0 {
    final /* synthetic */ ax $listenerStarted;
    int label;
    final /* synthetic */ DisplayRecoverer this$0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$1", f = "DisplayRecoverer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ ax $listenerStarted;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(ax axVar, r10 r10Var) {
            super(2, r10Var);
            this.$listenerStarted = axVar;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass1(this.$listenerStarted, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(nh0 nh0Var, r10 r10Var) {
            return ((AnonymousClass1) create(nh0Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ax axVar = this.$listenerStarted;
            j03 j03Var = j03.a;
            axVar.L(j03Var);
            return j03Var;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$2", f = "DisplayRecoverer.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ DisplayRecoverer this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(DisplayRecoverer displayRecoverer, r10 r10Var) {
            super(2, r10Var);
            this.this$0 = displayRecoverer;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, r10Var);
            anonymousClass2.L$0 = obj;
            return anonymousClass2;
        }

        @Override // defpackage.bn0
        public final Object invoke(DisplayMessage displayMessage, r10 r10Var) {
            return ((AnonymousClass2) create(displayMessage, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            DisplayMessage displayMessage = (DisplayMessage) this.L$0;
            return fn.a((displayMessage instanceof DisplayMessage.DisplayReady) && vz0.a(displayMessage.getOpportunityId(), this.this$0.opportunityId));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1(ax axVar, DisplayRecoverer displayRecoverer, r10 r10Var) {
        super(2, r10Var);
        this.$listenerStarted = axVar;
        this.this$0 = displayRecoverer;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1(this.$listenerStarted, this.this$0, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((DisplayRecoverer$attemptDisplayRecovery$confirmed$1$1$displayReady$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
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
        fk2 fk2VarE = rh0.E(AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages(), new AnonymousClass1(this.$listenerStarted, null));
        AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0, null);
        this.label = 1;
        Object objS = rh0.s(fk2VarE, anonymousClass2, this);
        return objS == objF ? objF : objS;
    }
}
