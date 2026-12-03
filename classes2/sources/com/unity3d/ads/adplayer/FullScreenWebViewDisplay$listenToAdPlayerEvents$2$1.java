package com.unity3d.ads.adplayer;

import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.adplayer.model.LoadEvent;
import com.unity3d.ads.core.data.model.AdObject;
import defpackage.bn0;
import defpackage.bo;
import defpackage.j03;
import defpackage.kg1;
import defpackage.l32;
import defpackage.lt2;
import defpackage.mh0;
import defpackage.n32;
import defpackage.nh0;
import defpackage.o20;
import defpackage.p20;
import defpackage.r10;
import defpackage.r40;
import defpackage.rh0;
import defpackage.xp;
import defpackage.xz0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1", f = "FullScreenWebViewDisplay.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1 extends lt2 implements bn0 {
    final /* synthetic */ xp $continuation;
    int label;
    final /* synthetic */ FullScreenWebViewDisplay this$0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @r40(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1", f = "FullScreenWebViewDisplay.kt", l = {140, 156}, m = "invokeSuspend")
    /* renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1, reason: invalid class name */
    public static final class AnonymousClass1 extends lt2 implements bn0 {
        final /* synthetic */ xp $continuation;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ FullScreenWebViewDisplay this$0;

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        @r40(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1", f = "FullScreenWebViewDisplay.kt", l = {144}, m = "invokeSuspend")
        /* renamed from: com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1$1$1, reason: invalid class name and collision with other inner class name */
        public static final class C00111 extends lt2 implements bn0 {
            int label;
            final /* synthetic */ FullScreenWebViewDisplay this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C00111(FullScreenWebViewDisplay fullScreenWebViewDisplay, r10 r10Var) {
                super(2, r10Var);
                this.this$0 = fullScreenWebViewDisplay;
            }

            @Override // defpackage.ok
            public final r10 create(Object obj, r10 r10Var) {
                return new C00111(this.this$0, r10Var);
            }

            @Override // defpackage.bn0
            public final Object invoke(o20 o20Var, r10 r10Var) {
                return ((C00111) create(o20Var, r10Var)).invokeSuspend(j03.a);
            }

            @Override // defpackage.ok
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objF = xz0.f();
                int i = this.label;
                if (i == 0) {
                    n32.b(obj);
                    kg1 displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    DisplayMessage.DisplayError displayError = new DisplayMessage.DisplayError(this.this$0.opportunityId, "Error loading webView");
                    this.label = 1;
                    if (displayMessages.emit(displayError, this) == objF) {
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(FullScreenWebViewDisplay fullScreenWebViewDisplay, xp xpVar, r10 r10Var) {
            super(2, r10Var);
            this.this$0 = fullScreenWebViewDisplay;
            this.$continuation = xpVar;
        }

        @Override // defpackage.ok
        public final r10 create(Object obj, r10 r10Var) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$continuation, r10Var);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        @Override // defpackage.bn0
        public final Object invoke(o20 o20Var, r10 r10Var) {
            return ((AnonymousClass1) create(o20Var, r10Var)).invokeSuspend(j03.a);
        }

        /* JADX WARN: Code restructure failed: missing block: B:22:0x005a, code lost:
        
            if (r12 == r0) goto L31;
         */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0065  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00ad  */
        @Override // defpackage.ok
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object invokeSuspend(Object obj) throws Throwable {
            o20 o20Var;
            LoadEvent loadEvent;
            AdPlayer adPlayer;
            mh0 onLoadEvent;
            kg1 displayMessages;
            DisplayMessage.WebViewInstanceRequest webViewInstanceRequest;
            o20 o20Var2;
            Object objF = xz0.f();
            int i = this.label;
            if (i == 0) {
                n32.b(obj);
                o20Var = (o20) this.L$0;
                AdObject adObject = this.this$0.getAdObject();
                if ((adObject != null ? adObject.getWebViewLessLoadingRequiredData() : null) == null) {
                    displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                    webViewInstanceRequest = new DisplayMessage.WebViewInstanceRequest(this.this$0.opportunityId);
                    this.L$0 = o20Var;
                    this.label = 2;
                    if (displayMessages.emit(webViewInstanceRequest, this) != objF) {
                        o20Var2 = o20Var;
                        p20.f(o20Var2);
                        xp xpVar = this.$continuation;
                        l32.a aVar = l32.b;
                        j03 j03Var = j03.a;
                        xpVar.resumeWith(l32.b(j03Var));
                        return j03Var;
                    }
                } else {
                    AdObject adObject2 = this.this$0.getAdObject();
                    if (adObject2 == null || (adPlayer = adObject2.getAdPlayer()) == null || (onLoadEvent = adPlayer.getOnLoadEvent()) == null) {
                        loadEvent = null;
                        if (loadEvent instanceof LoadEvent.Error) {
                            this.this$0.setResult(0);
                            bo.d(p20.a(this.this$0.getDispatchers().getDefault()), null, null, new C00111(this.this$0, null), 3, null);
                            this.this$0.finishBySdk();
                            xp.a.a(this.$continuation, null, 1, null);
                        }
                        displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
                        webViewInstanceRequest = new DisplayMessage.WebViewInstanceRequest(this.this$0.opportunityId);
                        this.L$0 = o20Var;
                        this.label = 2;
                        if (displayMessages.emit(webViewInstanceRequest, this) != objF) {
                        }
                    } else {
                        this.L$0 = o20Var;
                        this.label = 1;
                        obj = rh0.I(onLoadEvent, this);
                    }
                }
                return objF;
            }
            if (i != 1) {
                if (i != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                o20Var2 = (o20) this.L$0;
                n32.b(obj);
                p20.f(o20Var2);
                xp xpVar2 = this.$continuation;
                l32.a aVar2 = l32.b;
                j03 j03Var2 = j03.a;
                xpVar2.resumeWith(l32.b(j03Var2));
                return j03Var2;
            }
            o20Var = (o20) this.L$0;
            n32.b(obj);
            loadEvent = (LoadEvent) obj;
            if (loadEvent instanceof LoadEvent.Error) {
            }
            displayMessages = AndroidFullscreenWebViewAdPlayer.Companion.getDisplayMessages();
            webViewInstanceRequest = new DisplayMessage.WebViewInstanceRequest(this.this$0.opportunityId);
            this.L$0 = o20Var;
            this.label = 2;
            if (displayMessages.emit(webViewInstanceRequest, this) != objF) {
            }
            return objF;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(FullScreenWebViewDisplay fullScreenWebViewDisplay, xp xpVar, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = fullScreenWebViewDisplay;
        this.$continuation = xpVar;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        return new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1(this.this$0, this.$continuation, r10Var);
    }

    @Override // defpackage.bn0
    public final Object invoke(nh0 nh0Var, r10 r10Var) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$1) create(nh0Var, r10Var)).invokeSuspend(j03.a);
    }

    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        xz0.f();
        if (this.label != 0) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        bo.d(f91.a(this.this$0), this.this$0.getDispatchers().getDefault(), null, new AnonymousClass1(this.this$0, this.$continuation, null), 2, null);
        return j03.a;
    }
}
