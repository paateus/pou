package com.unity3d.ads.core.domain;

import com.unity3d.ads.adplayer.AdPlayer;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.domain.adload.PreShowWebViewStrategy;
import defpackage.bn0;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.rk1;
import defpackage.s80;
import defpackage.t50;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1", f = "CleanUpWhenOpportunityExpires.kt", l = {37, 38, 43}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class CleanUpWhenOpportunityExpires$invoke$job$1 extends lt2 implements bn0 {
    final /* synthetic */ AdObject $adObject;
    int label;
    final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1", f = "CleanUpWhenOpportunityExpires.kt", l = {45, 46}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.CleanUpWhenOpportunityExpires$invoke$job$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ AdObject $adObject;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ CleanUpWhenOpportunityExpires this$0;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdObject adObject, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, r10 r10Var) {
            super(2, r10Var);
            this.$adObject = adObject;
            this.this$0 = cleanUpWhenOpportunityExpires;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
        
            if (r7.destroy(r6) == r0) goto L24;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objF = xz0.f();
            int i = this.label;
            try {
            } catch (Throwable th) {
                l32.a aVar = l32.b;
                l32.b(n32.a(th));
            }
            if (i == 0) {
                n32.b(obj);
                this.$adObject.getState().setValue(AdObjectState.EXPIRED);
                CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires = this.this$0;
                AdObject adObject = this.$adObject;
                l32.a aVar2 = l32.b;
                PreShowWebViewStrategy preShowWebViewStrategy = cleanUpWhenOpportunityExpires.preShowStrategy;
                this.label = 1;
                if (preShowWebViewStrategy.onAdExpired(adObject, this) == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    if (i == 2) {
                        n32.b(obj);
                        return j03.a;
                    }
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            l32.b(j03.a);
            AdPlayer adPlayer = this.$adObject.getAdPlayer();
            if (adPlayer != null) {
                this.label = 2;
            } else {
                p20.d(this.$adObject.getAdScope(), null, 1, null);
            }
            return j03.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CleanUpWhenOpportunityExpires$invoke$job$1(AdObject adObject, CleanUpWhenOpportunityExpires cleanUpWhenOpportunityExpires, r10 r10Var) {
        super(2, r10Var);
        this.$adObject = adObject;
        this.this$0 = cleanUpWhenOpportunityExpires;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new CleanUpWhenOpportunityExpires$invoke$job$1(this.$adObject, this.this$0, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((CleanUpWhenOpportunityExpires$invoke$job$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x004a, code lost:
    
        if (r8 == r0) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:25:0x0078, code lost:
    
        if (defpackage.zn.g(r8, r1, r7) == r0) goto L26;
     */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0067  */
    @Override // defpackage.ok
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        s80 s80Var;
        long jW;
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            s80Var = (s80) this.$adObject.getTtl().getValue();
            if (s80Var != null) {
                jW = s80Var.W();
                this.label = 2;
                if (t50.b(jW, this) != objF) {
                    if (this.$adObject.getState().getValue() != AdObjectState.SHOWING) {
                    }
                    return j03.a;
                }
            } else {
                mh0 mh0VarQ = rh0.q(this.$adObject.getTtl());
                this.label = 1;
                obj = rh0.r(mh0VarQ, this);
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            if (this.$adObject.getState().getValue() != AdObjectState.SHOWING) {
                rk1 rk1Var = rk1.b;
                AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$adObject, this.this$0, null);
                this.label = 3;
            }
            return j03.a;
        }
        n32.b(obj);
        s80Var = (s80) obj;
        jW = s80Var.W();
        this.label = 2;
        if (t50.b(jW, this) != objF) {
        }
        return objF;
    }
}
