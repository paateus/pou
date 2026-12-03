package com.unity3d.ads.adplayer;

import com.google.protobuf.ByteString;
import com.unity3d.ads.MediationInfo;
import com.unity3d.ads.adplayer.DisplayMessage;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import defpackage.bn0;
import defpackage.bo;
import defpackage.j03;
import defpackage.l32;
import defpackage.lt2;
import defpackage.n32;
import defpackage.r10;
import defpackage.r40;
import defpackage.xz0;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
@r40(c = "com.unity3d.ads.adplayer.FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3", f = "FullScreenWebViewDisplay.kt", l = {}, m = "invokeSuspend")
/* loaded from: /content/classes2.dex */
public final class FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3 extends lt2 implements bn0 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ FullScreenWebViewDisplay this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3(FullScreenWebViewDisplay fullScreenWebViewDisplay, r10 r10Var) {
        super(2, r10Var);
        this.this$0 = fullScreenWebViewDisplay;
    }

    @Override // defpackage.ok
    public final r10 create(Object obj, r10 r10Var) {
        FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3 fullScreenWebViewDisplay$listenToAdPlayerEvents$2$3 = new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3(this.this$0, r10Var);
        fullScreenWebViewDisplay$listenToAdPlayerEvents$2$3.L$0 = obj;
        return fullScreenWebViewDisplay$listenToAdPlayerEvents$2$3;
    }

    @Override // defpackage.bn0
    public final Object invoke(DisplayMessage displayMessage, r10 r10Var) {
        return ((FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3) create(displayMessage, r10Var)).invokeSuspend(j03.a);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [android.app.Activity, com.unity3d.ads.adplayer.FullScreenWebViewDisplay] */
    @Override // defpackage.ok
    public final Object invokeSuspend(Object obj) throws Throwable {
        Object objB;
        xz0.f();
        if (this.label != 0) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        DisplayMessage displayMessage = (DisplayMessage) this.L$0;
        ?? r0 = this.this$0;
        try {
            l32.a aVar = l32.b;
            if (displayMessage instanceof DisplayMessage.DisplayFinishRequest) {
                r0.finishBySdk();
            } else if (displayMessage instanceof DisplayMessage.WebViewInstanceResponse) {
                r0.loadWebView(((DisplayMessage.WebViewInstanceResponse) displayMessage).getWebView());
            } else if (displayMessage instanceof DisplayMessage.SetOrientation) {
                r0.setRequestedOrientation(((DisplayMessage.SetOrientation) displayMessage).getOrientation());
            } else if (displayMessage instanceof DisplayMessage.OpenUrl) {
                r0.openUrl(displayMessage.getOpportunityId(), ((DisplayMessage.OpenUrl) displayMessage).getIntent(), ((DisplayMessage.OpenUrl) displayMessage).getUseActivityForResult());
            } else if (displayMessage instanceof DisplayMessage.DisplayStarted) {
                AdObject adObject = r0.getAdObject();
                if ((adObject != null ? adObject.getWebViewLessLoadingRequiredData() : null) != null) {
                    SendDiagnosticEvent.DefaultImpls.invoke$default(r0.getSendDiagnosticEvent(), "native_webview_less_ad_display_started", (Double) null, (Map) null, (Map) null, (AdObject) null, (Integer) null, (ByteString) null, (MediationInfo) null, 254, (Object) null);
                }
            }
            objB = l32.b(j03.a);
        } catch (Throwable th) {
            l32.a aVar2 = l32.b;
            objB = l32.b(n32.a(th));
        }
        FullScreenWebViewDisplay fullScreenWebViewDisplay = this.this$0;
        Throwable thE = l32.e(objB);
        if (thE != null) {
            bo.d(f91.a(fullScreenWebViewDisplay), fullScreenWebViewDisplay.getDispatchers().getDefault(), null, new FullScreenWebViewDisplay$listenToAdPlayerEvents$2$3$2$1(fullScreenWebViewDisplay, thE, null), 2, null);
        }
        return j03.a;
    }
}
