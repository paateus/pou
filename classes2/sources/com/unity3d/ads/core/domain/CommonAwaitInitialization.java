package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.InitializationState;
import com.unity3d.ads.core.data.repository.SessionRepository;
import defpackage.bn0;
import defpackage.fw2;
import defpackage.j03;
import defpackage.lt2;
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
/* loaded from: /content/classes2.dex */
public final class CommonAwaitInitialization implements AwaitInitialization {
    private final SessionRepository sessionRepository;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2", f = "CommonAwaitInitialization.kt", l = {15}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2, reason: invalid class name */
    public static final class AnonymousClass2 extends lt2 implements bn0 {
        int label;

        public AnonymousClass2(r10 r10Var) {
            super(2, r10Var);
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return CommonAwaitInitialization.this.new AnonymousClass2(r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass2) create(o20Var, r10Var)).invokeSuspend(j03.a);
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
            final mh0 observeInitializationState = CommonAwaitInitialization.this.sessionRepository.getObserveInitializationState();
            mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements nh0 {
                    final /* synthetic */ nh0 $this_unsafeFlow;

                    @r40(c = "com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2", f = "CommonAwaitInitialization.kt", l = {50}, m = "emit")
                    /* renamed from: com.unity3d.ads.core.domain.CommonAwaitInitialization$invoke$2$invokeSuspend$$inlined$filter$1$2$1, reason: invalid class name */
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

                    public AnonymousClass2(nh0 nh0Var) {
                        this.$this_unsafeFlow = nh0Var;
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
                            InitializationState initializationState = (InitializationState) obj;
                            if (initializationState == InitializationState.INITIALIZED || initializationState == InitializationState.FAILED) {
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
                    Object objCollect = observeInitializationState.collect(new AnonymousClass2(nh0Var), r10Var);
                    return objCollect == xz0.f() ? objCollect : j03.a;
                }
            };
            this.label = 1;
            Object objR = rh0.r(mh0Var, this);
            return objR == objF ? objF : objR;
        }
    }

    public CommonAwaitInitialization(SessionRepository sessionRepository) {
        sessionRepository.getClass();
        this.sessionRepository = sessionRepository;
    }

    @Override // com.unity3d.ads.core.domain.AwaitInitialization
    public Object invoke(long j, r10 r10Var) {
        return fw2.e(j, new AnonymousClass2(null), r10Var);
    }
}
