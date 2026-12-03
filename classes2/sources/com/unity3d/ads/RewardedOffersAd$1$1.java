package com.unity3d.ads;

import com.unity3d.ads.RewardedOffersAd$1$1;
import com.unity3d.ads.core.data.model.AdObjectState;
import com.unity3d.ads.core.domain.SafeCallbackInvoke;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.mg1;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.RewardedOffersAd$1$1", f = "RewardedOffersAd.kt", l = {71}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class RewardedOffersAd$1$1 extends lt2 implements bn0 {
    int label;
    final /* synthetic */ RewardedOffersAd this$0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    /* renamed from: com.unity3d.ads.RewardedOffersAd$1$1$2, reason: invalid class name */
    public static final class AnonymousClass2<T> implements nh0 {
        final /* synthetic */ RewardedOffersAd this$0;

        public AnonymousClass2(RewardedOffersAd rewardedOffersAd) {
            this.this$0 = rewardedOffersAd;
        }

        public static j03 b(RewardedOffersAd rewardedOffersAd) {
            AdExpiredListener<RewardedOffersAd> onAdExpired = rewardedOffersAd.getOnAdExpired();
            if (onAdExpired != null) {
                onAdExpired.onAdExpired(rewardedOffersAd);
            }
            return j03.a;
        }

        @Override // defpackage.nh0
        public final Object emit(AdObjectState adObjectState, r10 r10Var) {
            SafeCallbackInvoke safeCallbackInvoke = this.this$0.safeCallbackInvoke;
            final RewardedOffersAd rewardedOffersAd = this.this$0;
            safeCallbackInvoke.invoke(new lm0() { // from class: com.unity3d.ads.f
                @Override // defpackage.lm0
                public final Object invoke() {
                    return RewardedOffersAd$1$1.AnonymousClass2.b(rewardedOffersAd);
                }
            });
            return j03.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RewardedOffersAd$1$1(RewardedOffersAd rewardedOffersAd, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = rewardedOffersAd;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new RewardedOffersAd$1$1(this.this$0, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((RewardedOffersAd$1$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            final mg1 state = this.this$0.adObject.getState();
            final AdObjectState adObjectState = AdObjectState.EXPIRED;
            mh0 mh0VarJ = rh0.J(new mh0() { // from class: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements nh0 {
                    final /* synthetic */ nh0 $this_unsafeFlow;
                    final /* synthetic */ AdObjectState receiver$inlined;

                    @r40(c = "com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2", f = "RewardedOffersAd.kt", l = {50}, m = "emit")
                    /* renamed from: com.unity3d.ads.RewardedOffersAd$1$1$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends s10 {
                        Object L$0;
                        Object L$1;
                        int label;
                        /* synthetic */ Object result;

                        public AnonymousClass1(r10 r10Var) {
                            super(r10Var);
                        }

                        @Override // defpackage.ok
                        public final Object invokeSuspend(Object obj) {
                            this.result = obj;
                            this.label |= Integer.MIN_VALUE;
                            return AnonymousClass2.this.emit(null, this);
                        }
                    }

                    public AnonymousClass2(nh0 nh0Var, AdObjectState adObjectState) {
                        this.$this_unsafeFlow = nh0Var;
                        this.receiver$inlined = adObjectState;
                    }

                    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
                    @Override // defpackage.nh0
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                    */
                    public final Object emit(Object obj, r10 r10Var) throws Throwable {
                        AnonymousClass1 anonymousClass1;
                        if (r10Var instanceof AnonymousClass1) {
                            anonymousClass1 = (AnonymousClass1) r10Var;
                            int i = anonymousClass1.label;
                            if ((i & Integer.MIN_VALUE) != 0) {
                                anonymousClass1.label = i - Integer.MIN_VALUE;
                            } else {
                                anonymousClass1 = new AnonymousClass1(r10Var);
                            }
                        }
                        Object obj2 = anonymousClass1.result;
                        Object objF = xz0.f();
                        int i2 = anonymousClass1.label;
                        if (i2 == 0) {
                            n32.b(obj2);
                            nh0 nh0Var = this.$this_unsafeFlow;
                            if (this.receiver$inlined.equals(obj)) {
                                anonymousClass1.label = 1;
                                if (nh0Var.emit(obj, anonymousClass1) == objF) {
                                    return objF;
                                }
                            }
                        } else {
                            if (i2 != 1) {
                                t72.a("call to 'resume' before 'invoke' with coroutine");
                                return null;
                            }
                            n32.b(obj2);
                        }
                        return j03.a;
                    }
                }

                @Override // defpackage.mh0
                public Object collect(nh0 nh0Var, r10 r10Var) {
                    Object objCollect = state.collect(new AnonymousClass2(nh0Var, adObjectState), r10Var);
                    return objCollect == xz0.f() ? objCollect : j03.a;
                }
            }, 1);
            AnonymousClass2 anonymousClass2 = new AnonymousClass2(this.this$0);
            this.label = 1;
            if (mh0VarJ.collect(anonymousClass2, this) == objF) {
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
