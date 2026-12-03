package com.fyber.inneractive.sdk.util;

import android.text.TextUtils;
import com.fyber.inneractive.sdk.config.IAConfigManager;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d implements Runnable {
    public final /* synthetic */ Object[] a = null;
    public final /* synthetic */ com.fyber.inneractive.sdk.web.e b;

    public d(com.fyber.inneractive.sdk.web.e eVar) {
        this.b = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00e6  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0156  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() throws IOException {
        boolean zA;
        String strB;
        com.fyber.inneractive.sdk.measurement.e eVar;
        com.fyber.inneractive.sdk.web.e eVar2 = this.b;
        Object[] objArr = this.a;
        eVar2.getClass();
        long jCurrentTimeMillis = System.currentTimeMillis();
        String string = eVar2.g;
        if (eVar2.h) {
            com.fyber.inneractive.sdk.web.i iVar = eVar2.l;
            String str = eVar2.i;
            String str2 = eVar2.j;
            com.fyber.inneractive.sdk.web.v0 v0Var = (com.fyber.inneractive.sdk.web.v0) iVar;
            v0Var.getClass();
            StringBuilder sb = new StringBuilder("<html><title>DigitalTurbine Ad</title><head><link rel=\"icon\" href=\"data:,\">");
            boolean z = false;
            if (TextUtils.isEmpty(string)) {
                IAlog.a("loadHtml called with an empty HTML!", new Object[0]);
            } else if (v0Var.F) {
                String strB2 = o.b("ia_js_load_monitor.txt");
                if (!TextUtils.isEmpty(strB2)) {
                    sb.append(strB2);
                    sb.append("<script> window.iaPreCachedAd = true; </script>");
                    IAConfigManager iAConfigManager = IAConfigManager.Q;
                    zA = iAConfigManager.u.b.a(false, "use_js_inline");
                    if (zA || iAConfigManager.G.b == null) {
                        sb.append("<script src=\"https://cdn2.inner-active.mobi/client/ia-js-tags/dt-mraid-video-controller.js\"></script>");
                    } else {
                        sb.append("<script type=\"text/javascript\">");
                        sb.append(iAConfigManager.G.b);
                        sb.append("</script>");
                    }
                    if (!TextUtils.isEmpty(str)) {
                        sb.append(str);
                    }
                    sb.append("<script>var prevWindowOnError = window.onerror; window.onerror = function(err) {if (typeof prevWindowOnError === 'function') {prevWindowOnError.apply();} console.log('WINDOW.ONERROR Javascript Error: ' + err);};</script></head><style>body{text-align:center !important;margin:0;padding:0;}");
                    if (!TextUtils.isEmpty(str2)) {
                        sb.append(str2);
                    }
                    sb.append("</style><body id=\"iaBody\">");
                    if (v0Var.B && v0Var.m()) {
                        if (zA || iAConfigManager.G.c == null) {
                            sb.append("<link rel=\"stylesheet\" href=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.css\">");
                        } else {
                            sb.append("<style type=\"text/css\">");
                            sb.append(iAConfigManager.G.c);
                            sb.append("</style>");
                        }
                        if (zA || iAConfigManager.G.d == null) {
                            sb.append("<script src=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.js\"></script>");
                        } else {
                            sb.append("<script type=\"text/javascript\">");
                            sb.append(iAConfigManager.G.d);
                            sb.append("</script>");
                        }
                    }
                    strB = o.b("ia_mraid_bridge.txt");
                    if (!TextUtils.isEmpty(strB)) {
                        sb.append("<div id='iaScriptBr' style='display:none;'>");
                        sb.append(strB);
                        sb.append("</div>");
                        if (IAlog.a >= 2) {
                            sb.append("<script type=\"text/javascript\">window.mraidbridge.loggingEnabled = true;</script>");
                        }
                    }
                    sb.append(string);
                    sb.append("</body></html>");
                    eVar = v0Var.H;
                    if (eVar == null) {
                        com.fyber.inneractive.sdk.flow.z zVar = v0Var.s;
                        if (zVar != null) {
                            com.fyber.inneractive.sdk.response.e eVar3 = zVar.b;
                            if (eVar3 != null && eVar3.G) {
                                z = true;
                            }
                            String string2 = sb.toString();
                            if (z) {
                                StringBuilder sb2 = new StringBuilder();
                                if (!TextUtils.isEmpty(eVar.c)) {
                                    sb2.append(eVar.c);
                                }
                                if (!TextUtils.isEmpty(eVar.d)) {
                                    sb2.append(eVar.d);
                                }
                                string2 = i72.a(sb2.toString(), string2);
                            }
                            string = !TextUtils.isEmpty(eVar.b) ? i72.a(eVar.b, string2) : string2;
                        }
                    } else {
                        string = sb.toString();
                    }
                }
            } else {
                sb.append("<script> window.iaPreCachedAd = true; </script>");
                IAConfigManager iAConfigManager2 = IAConfigManager.Q;
                zA = iAConfigManager2.u.b.a(false, "use_js_inline");
                if (zA) {
                    sb.append("<script src=\"https://cdn2.inner-active.mobi/client/ia-js-tags/dt-mraid-video-controller.js\"></script>");
                    if (!TextUtils.isEmpty(str)) {
                    }
                    sb.append("<script>var prevWindowOnError = window.onerror; window.onerror = function(err) {if (typeof prevWindowOnError === 'function') {prevWindowOnError.apply();} console.log('WINDOW.ONERROR Javascript Error: ' + err);};</script></head><style>body{text-align:center !important;margin:0;padding:0;}");
                    if (!TextUtils.isEmpty(str2)) {
                    }
                    sb.append("</style><body id=\"iaBody\">");
                    if (v0Var.B) {
                        if (zA) {
                            sb.append("<link rel=\"stylesheet\" href=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.css\">");
                            if (zA) {
                                sb.append("<script src=\"https://cdn2.inner-active.mobi/IA-JSTag/Production/centering_v1.js\"></script>");
                            }
                        }
                    }
                    strB = o.b("ia_mraid_bridge.txt");
                    if (!TextUtils.isEmpty(strB)) {
                    }
                    sb.append(string);
                    sb.append("</body></html>");
                    eVar = v0Var.H;
                    if (eVar == null) {
                    }
                }
            }
            string = null;
        }
        com.fyber.inneractive.sdk.web.i iVar2 = eVar2.l;
        iVar2.getClass();
        IAlog.a("%sbuild html string took %d msec", IAlog.a(iVar2), Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
        com.fyber.inneractive.sdk.web.e eVar4 = this.b;
        if (eVar4.f) {
            return;
        }
        eVar4.c = new e(eVar4, string);
        eVar4.a().post(this.b.c);
    }
}
