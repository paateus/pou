package com.unity3d.ads.core.domain;

import defpackage.b21;
import defpackage.bn0;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o50;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.AndroidAdRefresh$invoke$3$1$1$2", f = "AndroidAdRefresh.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidAdRefresh$invoke$3$1$1$2 extends lt2 implements bn0 {
    final /* synthetic */ o50 $showing;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidAdRefresh$invoke$3$1$1$2(o50 o50Var, r10 r10Var) {
        super(2, r10Var);
        this.$showing = o50Var;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new AndroidAdRefresh$invoke$3$1$1$2(this.$showing, r10Var);
    }

    public final Object invoke(Object obj, r10 r10Var) {
        return ((AndroidAdRefresh$invoke$3$1$1$2) create(l32.a(obj), r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        xz0.f();
        if (this.label != 0) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        b21.a.a(this.$showing, null, 1, null);
        return j03.a;
    }

    @Override // defpackage.bn0
    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        return invoke(((l32) obj).j(), (r10) obj2);
    }
}
