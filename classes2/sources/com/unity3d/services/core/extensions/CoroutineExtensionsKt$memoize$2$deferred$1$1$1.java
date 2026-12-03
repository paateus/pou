package com.unity3d.services.core.extensions;

import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nm0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.services.core.extensions.CoroutineExtensionsKt$memoize$2$deferred$1$1$1", f = "CoroutineExtensions.kt", l = {41}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class CoroutineExtensionsKt$memoize$2$deferred$1$1$1 extends lt2 implements bn0 {
    final /* synthetic */ nm0 $action;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CoroutineExtensionsKt$memoize$2$deferred$1$1$1(nm0 nm0Var, r10 r10Var) {
        super(2, r10Var);
        this.$action = nm0Var;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new CoroutineExtensionsKt$memoize$2$deferred$1$1$1(this.$action, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((CoroutineExtensionsKt$memoize$2$deferred$1$1$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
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
        nm0 nm0Var = this.$action;
        this.label = 1;
        Object objInvoke = nm0Var.invoke(this);
        return objInvoke == objF ? objF : objInvoke;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        return this.$action.invoke(this);
    }
}
