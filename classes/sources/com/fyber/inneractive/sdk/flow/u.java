package com.fyber.inneractive.sdk.flow;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveAdRequest;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.IAlog;
import com.google.android.gms.ads.RequestConfiguration;
import org.json.JSONException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class u extends m {
    public IAmraidWebViewController m;
    public final s n = new s(this);

    @Override // com.fyber.inneractive.sdk.flow.m, com.fyber.inneractive.sdk.interfaces.b
    public final void a() throws JSONException {
        IAmraidWebViewController iAmraidWebViewController;
        k3 k3Var;
        IAlog.a("%s : IAMraidContentLoader : destroyController", IAlog.a(this));
        if (this.c != null && (iAmraidWebViewController = this.m) != null) {
            com.fyber.inneractive.sdk.measurement.tracker.e eVar = iAmraidWebViewController.I;
            if (eVar != null && (k3Var = eVar.a) != null) {
                try {
                    k3Var.c();
                } catch (Throwable unused) {
                }
                com.fyber.inneractive.sdk.util.r.b.postDelayed(new com.fyber.inneractive.sdk.measurement.tracker.c(eVar), 1000L);
                eVar.a = null;
                eVar.b = null;
            }
            this.m.e();
            this.m = null;
        }
        super.a();
    }

    @Override // com.fyber.inneractive.sdk.flow.m, com.fyber.inneractive.sdk.interfaces.c
    public final void cancel() {
        IAmraidWebViewController iAmraidWebViewController;
        k3 k3Var;
        IAlog.a("%s : IAMraidContentLoader : destroyController", IAlog.a(this));
        if (this.c != null && (iAmraidWebViewController = this.m) != null) {
            com.fyber.inneractive.sdk.measurement.tracker.e eVar = iAmraidWebViewController.I;
            if (eVar != null && (k3Var = eVar.a) != null) {
                try {
                    k3Var.c();
                } catch (Throwable unused) {
                }
                com.fyber.inneractive.sdk.util.r.b.postDelayed(new com.fyber.inneractive.sdk.measurement.tracker.c(eVar), 1000L);
                eVar.a = null;
                eVar.b = null;
            }
            this.m.e();
            this.m = null;
        }
        this.k.a();
        IAlog.a("%s: IAAdContentLoaderImpl : cancel load ad content retry task", IAlog.a(this));
        com.fyber.inneractive.sdk.util.r.b.removeCallbacks(this.l);
        this.a = null;
        this.c = null;
        this.d = null;
        this.e = null;
        this.f = null;
    }

    @Override // com.fyber.inneractive.sdk.flow.m
    public final InneractiveInfrastructureError d() {
        com.fyber.inneractive.sdk.network.timeouts.content.a aVar = this.j;
        if (aVar != null) {
            int i = this.i;
            if (aVar.g) {
                i = aVar.a - i;
            }
            i = (i == aVar.a ? aVar.h : 0) + (aVar.b * i) + aVar.d;
        }
        return new InneractiveInfrastructureError(InneractiveErrorCode.LOAD_TIMEOUT, k.WEBVIEW_LOAD_TIMEOUT, new Exception("LoadTimeout after " + i + " ms"));
    }

    @Override // com.fyber.inneractive.sdk.flow.m
    public final String e() {
        return "send_failed_display_creatives";
    }

    @Override // com.fyber.inneractive.sdk.flow.m
    public final void f() throws JSONException {
        String str;
        com.fyber.inneractive.sdk.web.y yVar;
        String str2;
        String str3;
        InneractiveAdRequest inneractiveAdRequest = this.a;
        s0 s0Var = new s0(inneractiveAdRequest == null ? this.f : inneractiveAdRequest.getSelectedUnitConfig(), this.g);
        this.c = s0Var;
        com.fyber.inneractive.sdk.response.e eVar = this.b;
        s0Var.b = (com.fyber.inneractive.sdk.response.f) eVar;
        InneractiveAdRequest inneractiveAdRequest2 = this.a;
        if (inneractiveAdRequest2 != null) {
            str = inneractiveAdRequest2.b;
        } else if (eVar == null || (str = eVar.y) == null) {
            str = null;
        }
        s0Var.a(str);
        ((s0) this.c).f = this.h;
        com.fyber.inneractive.sdk.response.e eVar2 = this.b;
        UnitDisplayType unitDisplayType = eVar2 != null ? ((com.fyber.inneractive.sdk.response.f) eVar2).n : null;
        com.fyber.inneractive.sdk.web.b0 b0Var = com.fyber.inneractive.sdk.web.b0.INLINE;
        if (unitDisplayType == null) {
            this.n.a(null, new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, k.EMPTY_UNIT_DISPLAY_TYPE, new Exception("Unit display type was not found")));
            return;
        }
        int i = t.a[unitDisplayType.ordinal()];
        if (i == 1 || i == 2) {
            yVar = com.fyber.inneractive.sdk.web.y.ENABLED;
            InneractiveAdRequest inneractiveAdRequest3 = this.a;
            if (inneractiveAdRequest3 == null || inneractiveAdRequest3.getAllowFullscreen()) {
                b0Var = com.fyber.inneractive.sdk.web.b0.INTERSTITIAL;
            }
        } else {
            yVar = com.fyber.inneractive.sdk.web.y.ENABLED;
        }
        com.fyber.inneractive.sdk.web.b0 b0Var2 = b0Var;
        com.fyber.inneractive.sdk.web.y yVar2 = yVar;
        com.fyber.inneractive.sdk.response.e eVar3 = this.b;
        boolean z = (eVar3 == null || (str3 = ((com.fyber.inneractive.sdk.response.f) eVar3).M) == null || str3.contains("iaNotifyLoadFinished")) ? false : true;
        IAConfigManager iAConfigManager = IAConfigManager.Q;
        boolean z2 = !unitDisplayType.isFullscreenUnit() || iAConfigManager.u.b.a(true, "use_fraud_detection_fullscreen");
        try {
            com.fyber.inneractive.sdk.web.c0 c0Var = com.fyber.inneractive.sdk.web.c0.AD_CONTROLLED;
            Boolean boolC = ((com.fyber.inneractive.sdk.config.global.features.m) iAConfigManager.N.a(com.fyber.inneractive.sdk.config.global.features.m.class)).c("enable");
            boolean zBooleanValue = boolC != null ? boolC.booleanValue() : false;
            IAlog.a("OMSDK AB %s", String.valueOf(zBooleanValue));
            IAmraidWebViewController iAmraidWebViewController = new IAmraidWebViewController(z2, b0Var2, yVar2, c0Var, z, zBooleanValue ? iAConfigManager.L : null, this.g);
            this.m = iAmraidWebViewController;
            iAmraidWebViewController.setAdContent(this.c);
            this.m.setAdRequest(this.a);
            IAmraidWebViewController iAmraidWebViewController2 = this.m;
            s0 s0Var2 = (s0) this.c;
            s0Var2.getClass();
            iAmraidWebViewController2.setMuteMraidVideo(iAConfigManager.l || s0Var2.f);
            ((s0) this.c).j = this.m;
            com.fyber.inneractive.sdk.response.e eVar4 = this.b;
            if (eVar4 != null) {
                UnitDisplayType unitDisplayType2 = ((com.fyber.inneractive.sdk.response.f) eVar4).n;
                InneractiveAdRequest inneractiveAdRequest4 = this.a;
                boolean z3 = inneractiveAdRequest4 == null || inneractiveAdRequest4.getAllowFullscreen();
                StringBuilder sb = new StringBuilder();
                if (unitDisplayType2 != null && unitDisplayType2.isFullscreenUnit() && !z3) {
                    sb.append("<script type=\"text/javascript\">  var IaCloseBtnHelper = (function initIaCloseBtnHelper(){    var styleContent = '.celtra-close-button {display:none !important;} .close-button {display:none !important;}';    function getStyle(doc){      var style = doc.createElement('style');      style.type = 'text/css';      if (style.styleSheet){        style.styleSheet.cssText = styleContent;      } else {        style.appendChild(doc.createTextNode(styleContent));      }      return style;    }    function onDomReady(){      var iframes = window.document.getElementsByTagName('iframe'),          i = 0,          len = iframes && iframes.length || 0;      for(; i < len; ++i){        if(!iframes[i].src){          try {            iframes[i].contentDocument.body.appendChild(getStyle(iframes[i].contentDocument));          }catch(e){          }}}}    function registerWindowEvents(){      window.addEventListener('load', function onWindowLoad(){        window.removeEventListener('load', onWindowLoad);        onDomReady();      });    }    return {      init: function init(){        if(window.document.readyState != 'complete'){          registerWindowEvents();        }else{          onDomReady();        }}}})();  IaCloseBtnHelper.init();</script>");
                }
                String string = sb.toString();
                StringBuilder sb2 = new StringBuilder();
                if (unitDisplayType2 != null && !unitDisplayType2.isFullscreenUnit()) {
                    if (unitDisplayType2 == UnitDisplayType.BANNER) {
                        sb2.append(" body {display: flex;} #iawrapper { position:unset !important; display: unset !important; } ");
                    } else {
                        sb2.append(" #iawrapper { position:unset !important; display: unset !important; }");
                    }
                }
                String string2 = sb2.toString();
                this.m.setAutoplayMRAIDVideos(unitDisplayType.isFullscreenUnit() || UnitDisplayType.MRECT.equals(unitDisplayType));
                IAmraidWebViewController iAmraidWebViewController3 = this.m;
                int i2 = com.fyber.inneractive.sdk.config.n.a;
                String property = System.getProperty("ia.testEnvironmentConfiguration.name");
                if (TextUtils.isEmpty(property)) {
                    str2 = "wv.inner-active.mobi/simpleM2M/";
                } else {
                    str2 = property + ".inner-active.mobi/simpleM2M/";
                }
                String str4 = str2;
                String str5 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED + ((com.fyber.inneractive.sdk.response.f) this.b).M;
                iAmraidWebViewController3.f = this.n;
                try {
                    iAmraidWebViewController3.h();
                    com.fyber.inneractive.sdk.web.e eVar5 = new com.fyber.inneractive.sdk.web.e(iAmraidWebViewController3, str5, true, string, string2, str4);
                    iAmraidWebViewController3.o = eVar5;
                    eVar5.a().post(new com.fyber.inneractive.sdk.util.c(eVar5));
                } catch (Throwable th) {
                    InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, k.COULD_NOT_CONFIGURE_WEBVIEW, th);
                    com.fyber.inneractive.sdk.web.g gVar = iAmraidWebViewController3.f;
                    if (gVar != null) {
                        gVar.a(iAmraidWebViewController3, inneractiveInfrastructureError);
                    }
                    iAmraidWebViewController3.b(true);
                }
            }
        } catch (Throwable th2) {
            b(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, k.COULD_NOT_CREATE_WEBVIEW_CONTROLLER, th2));
        }
    }
}
