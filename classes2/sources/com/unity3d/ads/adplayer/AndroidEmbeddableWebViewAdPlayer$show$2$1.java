package com.unity3d.ads.adplayer;

import defpackage.bn0;
import defpackage.bq2;
import defpackage.j03;
import defpackage.jb4;
import defpackage.lt2;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$2$1", f = "AndroidEmbeddableWebViewAdPlayer.kt", l = {46, 47}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class AndroidEmbeddableWebViewAdPlayer$show$2$1 extends lt2 implements bn0 {
    final /* synthetic */ ShowOptions $showOptions;
    int label;
    final /* synthetic */ AndroidEmbeddableWebViewAdPlayer this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AndroidEmbeddableWebViewAdPlayer$show$2$1(AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer, ShowOptions showOptions, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = androidEmbeddableWebViewAdPlayer;
        this.$showOptions = showOptions;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new AndroidEmbeddableWebViewAdPlayer$show$2$1(this.this$0, this.$showOptions, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(o20 o20Var, r10 r10Var) {
        return ((AndroidEmbeddableWebViewAdPlayer$show$2$1) create(o20Var, r10Var)).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x004e, code lost:
    
        if (r5.collect(r1, r4) == r0) goto L16;
     */
    @Override // defpackage.ok
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objF = xz0.f();
        int i = this.label;
        if (i == 0) {
            n32.b(obj);
            WebViewAdPlayer webViewAdPlayer = this.this$0.webViewAdPlayer;
            Map<String, Object> unityAdsShowOptions = ((AndroidShowOptions) this.$showOptions).getUnityAdsShowOptions();
            this.label = 1;
            if (webViewAdPlayer.requestShow(unityAdsShowOptions, this) != objF) {
            }
            return objF;
        }
        if (i != 1) {
            if (i != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            jb4.a();
            return null;
        }
        n32.b(obj);
        bq2 appActive = this.this$0.lifecycleDataSource.getAppActive();
        final AndroidEmbeddableWebViewAdPlayer androidEmbeddableWebViewAdPlayer = this.this$0;
        nh0 nh0Var = new nh0() { // from class: com.unity3d.ads.adplayer.AndroidEmbeddableWebViewAdPlayer$show$2$1.1
            public final Object emit(boolean z, r10 r10Var) throws Throwable {
                Object objSendFocusChange = androidEmbeddableWebViewAdPlayer.webViewAdPlayer.sendFocusChange(z, r10Var);
                return objSendFocusChange == xz0.f() ? objSendFocusChange : j03.a;
            }

            @Override // defpackage.nh0
            public /* bridge */ /* synthetic */ Object emit(Object obj2, r10 r10Var) {
                return emit(((Boolean) obj2).booleanValue(), r10Var);
            }
        };
        this.label = 2;
    }
}
