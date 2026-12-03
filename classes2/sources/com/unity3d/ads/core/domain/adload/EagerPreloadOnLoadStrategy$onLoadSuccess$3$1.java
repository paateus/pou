package com.unity3d.ads.core.domain.adload;

import com.unity3d.ads.adplayer.AndroidWebViewContainer;
import defpackage.bn0;
import defpackage.j03;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.core.domain.adload.EagerPreloadOnLoadStrategy$onLoadSuccess$3$1", f = "EagerPreloadOnLoadStrategy.kt", l = {79}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class EagerPreloadOnLoadStrategy$onLoadSuccess$3$1 extends lt2 implements bn0 {
    final /* synthetic */ AndroidWebViewContainer $container;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(AndroidWebViewContainer androidWebViewContainer, r10 r10Var) {
        super(2, r10Var);
        this.$container = androidWebViewContainer;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new EagerPreloadOnLoadStrategy$onLoadSuccess$3$1(this.$container, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((EagerPreloadOnLoadStrategy$onLoadSuccess$3$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            AndroidWebViewContainer androidWebViewContainer = this.$container;
            this.label = 1;
            if (androidWebViewContainer.destroy(this) == objF) {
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
