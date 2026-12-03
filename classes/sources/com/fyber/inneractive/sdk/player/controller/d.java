package com.fyber.inneractive.sdk.player.controller;

import android.content.Context;
import android.text.TextUtils;
import android.webkit.WebSettings;
import com.fyber.inneractive.sdk.R;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import com.fyber.inneractive.sdk.config.enums.UnitDisplayType;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.ui.IAmraidWebViewController;
import com.fyber.inneractive.sdk.util.i1;
import com.fyber.inneractive.sdk.util.m0;
import com.fyber.inneractive.sdk.web.v0;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d {
    public v0 a;
    public final com.fyber.inneractive.sdk.web.b0 b;
    public final UnitDisplayType c;
    public final com.fyber.inneractive.sdk.web.y d;
    public final boolean e;

    public d(Context context, com.fyber.inneractive.sdk.flow.vast.a aVar, com.fyber.inneractive.sdk.model.vast.i iVar, com.fyber.inneractive.sdk.flow.endcard.q qVar) {
        this.b = com.fyber.inneractive.sdk.web.b0.INLINE;
        com.fyber.inneractive.sdk.web.y yVar = com.fyber.inneractive.sdk.web.y.ENABLED;
        this.d = yVar;
        UnitDisplayType unitDisplayType = aVar.a;
        boolean z = aVar.b;
        this.c = unitDisplayType;
        this.e = z;
        int i = c.a[unitDisplayType.ordinal()];
        if (i == 1 || i == 2) {
            this.d = yVar;
            if (z) {
                this.b = com.fyber.inneractive.sdk.web.b0.INTERSTITIAL;
            }
        } else {
            this.d = yVar;
        }
        try {
            UnitDisplayType unitDisplayType2 = aVar.a;
            boolean z2 = !(unitDisplayType2 == null || unitDisplayType2.isFullscreenUnit()) || IAConfigManager.Q.u.b.a(true, "use_fraud_detection_fullscreen");
            v0 bVar = iVar == com.fyber.inneractive.sdk.model.vast.i.FMP_End_Card ? new com.fyber.inneractive.sdk.web.b(qVar, z2) : new IAmraidWebViewController(z2, this.b, this.d, com.fyber.inneractive.sdk.web.c0.AD_CONTROLLED, true, null, null);
            this.a = bVar;
            com.fyber.inneractive.sdk.web.m mVar = bVar.b;
            if (mVar != null) {
                int i2 = c.b[iVar.ordinal()];
                if (i2 == 1) {
                    mVar.setId(R.id.ia_inneractive_vast_endcard_static);
                } else if (i2 == 2 || i2 == 3) {
                    mVar.setId(R.id.ia_inneractive_vast_endcard_html);
                } else if (i2 == 4) {
                    mVar.setId(R.id.ia_inneractive_vast_endcard_iframe);
                }
            }
            v0 v0Var = this.a;
            com.fyber.inneractive.sdk.web.m mVar2 = v0Var.b;
            if (mVar2 != null) {
                m0.a.a(context, mVar2, v0Var);
            }
            v0 v0Var2 = this.a;
            com.fyber.inneractive.sdk.web.m mVar3 = v0Var2.b;
            if (mVar3 != null) {
                mVar3.setTapListener(v0Var2);
            }
            i1 i1VarA = com.fyber.inneractive.sdk.renderers.p.a(aVar.c, aVar.d, aVar.e);
            this.a.setAdDefaultSize(i1VarA.a, i1VarA.b);
        } catch (Throwable unused) {
            this.a = null;
        }
    }

    public final void a(String str, com.fyber.inneractive.sdk.web.g gVar, boolean z) {
        String str2;
        com.fyber.inneractive.sdk.flow.z zVar;
        if (this.a == null || TextUtils.isEmpty(str)) {
            gVar.a(null, new InneractiveInfrastructureError(InneractiveErrorCode.UNSPECIFIED, com.fyber.inneractive.sdk.flow.k.NO_WEBVIEW_CONTROLLER_AVAILABLE));
            return;
        }
        v0 v0Var = this.a;
        UnitDisplayType unitDisplayType = this.c;
        boolean z2 = true;
        v0Var.setAutoplayMRAIDVideos(unitDisplayType != null && unitDisplayType.isFullscreenUnit());
        this.a.setCenteringTagsRequired(false);
        v0 v0Var2 = this.a;
        if (v0Var2 == null || (zVar = v0Var2.s) == null || (!IAConfigManager.Q.l && !zVar.f)) {
            z2 = false;
        }
        v0Var2.setMuteMraidVideo(z2);
        v0 v0Var3 = this.a;
        int i = com.fyber.inneractive.sdk.config.n.a;
        String property = System.getProperty("ia.testEnvironmentConfiguration.name");
        if (TextUtils.isEmpty(property)) {
            str2 = "wv.inner-active.mobi/simpleM2M/";
        } else {
            str2 = property + ".inner-active.mobi/simpleM2M/";
        }
        String str3 = str2;
        UnitDisplayType unitDisplayType2 = this.c;
        boolean z3 = this.e;
        StringBuilder sb = new StringBuilder();
        if (unitDisplayType2 != null && unitDisplayType2.isFullscreenUnit() && !z3) {
            sb.append("<script type=\"text/javascript\">  var IaCloseBtnHelper = (function initIaCloseBtnHelper(){    var styleContent = '.celtra-close-button {display:none !important;} .close-button {display:none !important;}';    function getStyle(doc){      var style = doc.createElement('style');      style.type = 'text/css';      if (style.styleSheet){        style.styleSheet.cssText = styleContent;      } else {        style.appendChild(doc.createTextNode(styleContent));      }      return style;    }    function onDomReady(){      var iframes = window.document.getElementsByTagName('iframe'),          i = 0,          len = iframes && iframes.length || 0;      for(; i < len; ++i){        if(!iframes[i].src){          try {            iframes[i].contentDocument.body.appendChild(getStyle(iframes[i].contentDocument));          }catch(e){          }}}}    function registerWindowEvents(){      window.addEventListener('load', function onWindowLoad(){        window.removeEventListener('load', onWindowLoad);        onDomReady();      });    }    return {      init: function init(){        if(window.document.readyState != 'complete'){          registerWindowEvents();        }else{          onDomReady();        }}}})();  IaCloseBtnHelper.init();</script>");
        }
        String string = sb.toString();
        UnitDisplayType unitDisplayType3 = this.c;
        StringBuilder sb2 = new StringBuilder();
        if (unitDisplayType3 != null && !unitDisplayType3.isFullscreenUnit()) {
            if (unitDisplayType3 == UnitDisplayType.BANNER) {
                sb2.append(" body {display: flex;} #iawrapper { position:unset !important; display: unset !important; } ");
            } else {
                sb2.append(" #iawrapper { position:unset !important; display: unset !important; }");
            }
        }
        String string2 = sb2.toString();
        v0Var3.f = gVar;
        try {
            v0Var3.h();
            com.fyber.inneractive.sdk.web.e eVar = new com.fyber.inneractive.sdk.web.e(v0Var3, str, z, string, string2, str3);
            v0Var3.o = eVar;
            eVar.a().post(new com.fyber.inneractive.sdk.util.c(eVar));
        } catch (Throwable th) {
            v0Var3.a(new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.COULD_NOT_CONFIGURE_WEBVIEW, th));
        }
    }

    public final void a() {
        com.fyber.inneractive.sdk.web.m mVar;
        v0 v0Var = this.a;
        if (v0Var == null || (mVar = v0Var.b) == null) {
            return;
        }
        WebSettings settings = mVar.getSettings();
        settings.setMediaPlaybackRequiresUserGesture(false);
        settings.setLoadWithOverviewMode(true);
        settings.setUseWideViewPort(true);
    }
}
