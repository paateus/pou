package com.unity3d.ads.core.data.repository;

import com.unity3d.ads.core.data.repository.FocusState;
import com.unity3d.ads.core.domain.AndroidGetLifecycleFlow;
import com.unity3d.ads.core.domain.LifecycleEvent;
import com.unity3d.ads.core.log.Logger;
import defpackage.at2;
import defpackage.fk2;
import defpackage.h20;
import defpackage.hk2;
import defpackage.i20;
import defpackage.j03;
import defpackage.mh0;
import defpackage.mk2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.s10;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class FocusRepository {
    private final fk2 focusState;
    private final Logger logger;

    public FocusRepository(AndroidGetLifecycleFlow androidGetLifecycleFlow, h20 h20Var, Logger logger) {
        fk2 fk2VarB;
        androidGetLifecycleFlow.getClass();
        h20Var.getClass();
        logger.getClass();
        this.logger = logger;
        try {
            final mh0 mh0VarInvoke = androidGetLifecycleFlow.invoke();
            final mh0 mh0Var = new mh0() { // from class: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements nh0 {
                    final /* synthetic */ nh0 $this_unsafeFlow;

                    @r40(c = "com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2", f = "FocusRepository.kt", l = {50}, m = "emit")
                    /* renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$filter$1$2$1, reason: invalid class name */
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
                            LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
                            if ((lifecycleEvent instanceof LifecycleEvent.Paused) || (lifecycleEvent instanceof LifecycleEvent.Resumed)) {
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
                    Object objCollect = mh0VarInvoke.collect(new AnonymousClass2(nh0Var), r10Var);
                    return objCollect == xz0.f() ? objCollect : j03.a;
                }
            };
            fk2VarB = rh0.G(new mh0() { // from class: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1

                /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
                /* renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2, reason: invalid class name */
                public static final class AnonymousClass2<T> implements nh0 {
                    final /* synthetic */ nh0 $this_unsafeFlow;

                    @r40(c = "com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2", f = "FocusRepository.kt", l = {50}, m = "emit")
                    /* renamed from: com.unity3d.ads.core.data.repository.FocusRepository$special$$inlined$map$1$2$1, reason: invalid class name */
                    public static final class AnonymousClass1 extends s10 {
                        Object L$0;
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
                            LifecycleEvent lifecycleEvent = (LifecycleEvent) obj;
                            Object focused = lifecycleEvent instanceof LifecycleEvent.Resumed ? new FocusState.Focused(((LifecycleEvent.Resumed) lifecycleEvent).getActivity()) : new FocusState.Unfocused(lifecycleEvent.getActivity());
                            anonymousClass1.label = 1;
                            if (nh0Var.emit(focused, anonymousClass1) == objF) {
                                return objF;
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
                    Object objCollect = mh0Var.collect(new AnonymousClass2(nh0Var), r10Var);
                    return objCollect == xz0.f() ? objCollect : j03.a;
                }
            }, p20.a(at2.b(null, 1, null).plus(h20Var).plus(new FocusRepository$special$$inlined$CoroutineExceptionHandler$1(i20.Ro, this))), mk2.a.a(), 1);
        } catch (Exception e) {
            this.logger.error("Could not subscribe to lifecycle flow", e);
            fk2VarB = hk2.b(0, 0, null, 7, null);
        }
        this.focusState = fk2VarB;
    }

    public final fk2 getFocusState() {
        return this.focusState;
    }
}
