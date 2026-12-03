package com.unity3d.ads.core.extensions;

import defpackage.bn0;
import defpackage.bo;
import defpackage.j03;
import defpackage.lm0;
import defpackage.lt2;
import defpackage.m82;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.t3;
import defpackage.t50;
import defpackage.tx1;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class FlowExtensionsKt {
    public static final <T> mh0 timeoutAfter(mh0 mh0Var, long j, boolean z, bn0 bn0Var) {
        mh0Var.getClass();
        bn0Var.getClass();
        return rh0.h(new AnonymousClass1(j, z, bn0Var, mh0Var, null));
    }

    public static /* synthetic */ mh0 timeoutAfter$default(mh0 mh0Var, long j, boolean z, bn0 bn0Var, int i, Object obj) {
        if ((i & 2) != 0) {
            z = true;
        }
        return timeoutAfter(mh0Var, j, z, bn0Var);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1", f = "FlowExtensions.kt", l = {15, 17}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ boolean $active;
        final /* synthetic */ bn0 $block;
        final /* synthetic */ mh0 $this_timeoutAfter;
        final /* synthetic */ long $timeoutMillis;
        private /* synthetic */ Object L$0;
        int label;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1", f = "FlowExtensions.kt", l = {10}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00151 extends lt2 implements bn0 {
            final /* synthetic */ tx1 $$this$channelFlow;
            final /* synthetic */ mh0 $this_timeoutAfter;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00151(mh0 mh0Var, tx1 tx1Var, r10 r10Var) {
                super(2, r10Var);
                this.$this_timeoutAfter = mh0Var;
                this.$$this$channelFlow = tx1Var;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new C00151(this.$this_timeoutAfter, this.$$this$channelFlow, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(o20 o20Var, r10 r10Var) {
                return ((C00151) create(o20Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    mh0 mh0Var = this.$this_timeoutAfter;
                    final tx1 tx1Var = this.$$this$channelFlow;
                    nh0 nh0Var = new nh0() { // from class: com.unity3d.ads.core.extensions.FlowExtensionsKt.timeoutAfter.1.1.1
                        @Override // defpackage.nh0
                        public final Object emit(T t, r10 r10Var) {
                            Object objK = tx1Var.k(t, r10Var);
                            return objK == xz0.f() ? objK : j03.a;
                        }
                    };
                    this.label = 1;
                    if (mh0Var.collect(nh0Var, this) == objF) {
                        return objF;
                    }
                } else {
                    if (i != 1) {
                        t72.a("call to 'resume' before 'invoke' with coroutine");
                        return null;
                    }
                    n32.b(obj);
                }
                m82.a.a(this.$$this$channelFlow, null, 1, null);
                return j03.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(long j, boolean z, bn0 bn0Var, mh0 mh0Var, r10 r10Var) {
            super(2, r10Var);
            this.$timeoutMillis = j;
            this.$active = z;
            this.$block = bn0Var;
            this.$this_timeoutAfter = mh0Var;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$timeoutMillis, this.$active, this.$block, this.$this_timeoutAfter, r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(tx1 tx1Var, r10 r10Var) {
            return ((AnonymousClass1) create(tx1Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:17:0x0059, code lost:
        
            if (r12.invoke(r4, r11) == r0) goto L18;
         */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            tx1 tx1Var;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                tx1 tx1Var2 = (tx1) this.L$0;
                bo.d(tx1Var2, null, null, new C00151(this.$this_timeoutAfter, tx1Var2, null), 3, null);
                long j = this.$timeoutMillis;
                this.L$0 = tx1Var2;
                this.label = 1;
                if (t50.a(j, this) != objF) {
                    tx1Var = tx1Var2;
                }
                return objF;
            }
            if (i != 1) {
                if (i == 2) {
                    n32.b(obj);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            tx1Var = (tx1) this.L$0;
            n32.b(obj);
            if (this.$active) {
                bn0 bn0Var = this.$block;
                AnonymousClass2 anonymousClass2 = new AnonymousClass2(tx1Var);
                this.L$0 = null;
                this.label = 2;
            }
            return j03.a;
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: com.unity3d.ads.core.extensions.FlowExtensionsKt$timeoutAfter$1$2, reason: invalid class name */
        public /* synthetic */ class AnonymousClass2 extends t3 implements lm0 {
            public AnonymousClass2(Object obj) {
                super(0, obj, tx1.class, "close", "close(Ljava/lang/Throwable;)Z", 8);
            }

            /* renamed from: invoke, reason: collision with other method in class */
            public final void m63invoke() {
                m82.a.a((tx1) this.receiver, null, 1, null);
            }

            @Override // defpackage.lm0
            public /* bridge */ /* synthetic */ Object invoke() {
                m63invoke();
                return j03.a;
            }
        }
    }
}
