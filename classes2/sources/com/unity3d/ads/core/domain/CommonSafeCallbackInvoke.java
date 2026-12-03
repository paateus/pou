package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.domain.CommonSafeCallbackInvoke;
import com.unity3d.services.core.misc.Utilities;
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
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CommonSafeCallbackInvoke implements SafeCallbackInvoke {
    private final h20 mainDispatcher;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.core.domain.CommonSafeCallbackInvoke$invoke$1", f = "CommonSafeCallbackInvoke.kt", l = {}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.core.domain.CommonSafeCallbackInvoke$invoke$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ lm0 $block;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(lm0 lm0Var, r10 r10Var) {
            super(2, r10Var);
            this.$block = lm0Var;
        }

        public static void f(lm0 lm0Var) {
            lm0Var.invoke();
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            return new AnonymousClass1(this.$block, r10Var);
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        @Override // defpackage.ok
        public final Object invokeSuspend(Object obj) throws Throwable {
            xz0.f();
            if (this.label != 0) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            final lm0 lm0Var = this.$block;
            Utilities.wrapCustomerListener(new Runnable() { // from class: com.unity3d.ads.core.domain.b
                @Override // java.lang.Runnable
                public final void run() {
                    CommonSafeCallbackInvoke.AnonymousClass1.f(lm0Var);
                }
            });
            return j03.a;
        }
    }

    public CommonSafeCallbackInvoke(h20 h20Var) {
        h20Var.getClass();
        this.mainDispatcher = h20Var;
    }

    @Override // com.unity3d.ads.core.domain.SafeCallbackInvoke
    public void invoke(lm0 lm0Var) {
        lm0Var.getClass();
        bo.d(p20.a(this.mainDispatcher), null, null, new AnonymousClass1(lm0Var, null), 3, null);
    }
}
