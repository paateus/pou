package com.unity3d.ads.adplayer;

import defpackage.bn0;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.AndroidWebViewContainer$applySafeAreaInsets$1$1", f = "AndroidWebViewContainer.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidWebViewContainer$applySafeAreaInsets$1$1 extends lt2 implements bn0 {
    final /* synthetic */ String $js;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ AndroidWebViewContainer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidWebViewContainer$applySafeAreaInsets$1$1(AndroidWebViewContainer androidWebViewContainer, String str, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = androidWebViewContainer;
        this.$js = str;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        AndroidWebViewContainer$applySafeAreaInsets$1$1 androidWebViewContainer$applySafeAreaInsets$1$1 = new AndroidWebViewContainer$applySafeAreaInsets$1$1(this.this$0, this.$js, r10Var);
        androidWebViewContainer$applySafeAreaInsets$1$1.L$0 = obj;
        return androidWebViewContainer$applySafeAreaInsets$1$1;
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((AndroidWebViewContainer$applySafeAreaInsets$1$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        xz0.f();
        if (this.label != 0) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        AndroidWebViewContainer androidWebViewContainer = this.this$0;
        String str = this.$js;
        try {
            l32.a aVar = l32.b;
            androidWebViewContainer.getWebView().evaluateJavascript(str, null);
            l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            l32.b(n32.a(th));
        }
        return j03.a;
    }
}
