package com.fyber.inneractive.sdk.web;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.WebView;
import com.fyber.inneractive.sdk.external.InneractiveErrorCode;
import com.fyber.inneractive.sdk.external.InneractiveInfrastructureError;
import com.fyber.inneractive.sdk.external.WebViewRendererProcessHasGoneError;
import com.fyber.inneractive.sdk.util.IAlog;
import com.fyber.inneractive.sdk.util.d1;
import com.fyber.inneractive.sdk.util.h1;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONObject;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b extends v0 {
    public final com.fyber.inneractive.sdk.flow.endcard.q N;

    public b(com.fyber.inneractive.sdk.flow.endcard.q qVar, boolean z) {
        super(z, b0.INTERSTITIAL, null);
        this.N = qVar;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:21:0x005b  */
    @Override // com.fyber.inneractive.sdk.web.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(String str, h1 h1Var) {
        String str2;
        char c = 0;
        if (str != null) {
            Locale locale = Locale.US;
            if (str.toLowerCase(locale).startsWith("fmpendcard://".toLowerCase(locale))) {
                com.fyber.inneractive.sdk.flow.endcard.q qVar = this.N;
                if (qVar != null) {
                    g gVar = this.f;
                    w0 w0Var = this.g;
                    Uri uri = Uri.parse(str);
                    String authority = uri != null ? uri.getAuthority() : null;
                    if (!TextUtils.isEmpty(authority)) {
                        authority.getClass();
                        switch (authority.hashCode()) {
                            case -1867169789:
                                if (!authority.equals("success")) {
                                    c = '\uffff';
                                    break;
                                }
                                break;
                            case -1086574198:
                                if (authority.equals("failure")) {
                                    c = 1;
                                    break;
                                }
                                break;
                            case 94750088:
                                if (authority.equals("click")) {
                                    c = 2;
                                    break;
                                }
                                break;
                        }
                        switch (c) {
                            case 0:
                                String queryParameter = uri.getQueryParameter("version");
                                if (!TextUtils.isEmpty(queryParameter)) {
                                    qVar.c = queryParameter;
                                }
                                g gVar2 = this.f;
                                if (gVar2 != null) {
                                    gVar2.a(this);
                                    break;
                                }
                                break;
                            case 1:
                                String queryParameter2 = uri.getQueryParameter("version");
                                if (!TextUtils.isEmpty(queryParameter2)) {
                                    qVar.c = queryParameter2;
                                }
                                String queryParameter3 = uri.getQueryParameter("error");
                                if (gVar != null) {
                                    InneractiveInfrastructureError inneractiveInfrastructureError = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.COULD_NOT_LOAD_FMP_ENDCARD_TO_WEBVIEW);
                                    if (!TextUtils.isEmpty(queryParameter3)) {
                                        inneractiveInfrastructureError.setCause(new Exception(queryParameter3));
                                    }
                                    gVar.a(this, inneractiveInfrastructureError);
                                    break;
                                }
                                break;
                            case 2:
                                if (w0Var != null) {
                                    com.fyber.inneractive.sdk.model.vast.b bVar = qVar.b;
                                    com.fyber.inneractive.sdk.flow.endcard.k kVar = bVar.o;
                                    if (kVar != null) {
                                        com.fyber.inneractive.sdk.flow.endcard.b bVarA = kVar.b.a();
                                        str2 = kVar.a.e.b;
                                        com.fyber.inneractive.sdk.flow.endcard.c cVar = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Other);
                                        if (cVar == null && (cVar = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Html)) == null && (cVar = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Iframe)) == null) {
                                            cVar = (com.fyber.inneractive.sdk.flow.endcard.c) kVar.b.a(com.fyber.inneractive.sdk.model.vast.i.Static);
                                        }
                                        if (bVarA != null && bVarA.j() && cVar != null) {
                                            String str3 = cVar.g.g;
                                            if (!TextUtils.isEmpty(str3)) {
                                                str2 = str3;
                                            }
                                        }
                                    } else {
                                        str2 = bVar.b;
                                    }
                                    w0Var.a(str2, h1Var);
                                    break;
                                }
                                break;
                        }
                    } else if (gVar != null) {
                        InneractiveInfrastructureError inneractiveInfrastructureError2 = new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.COULD_NOT_LOAD_FMP_ENDCARD_TO_WEBVIEW);
                        if (!TextUtils.isEmpty("empty type")) {
                            inneractiveInfrastructureError2.setCause(new Exception("empty type"));
                        }
                        gVar.a(this, inneractiveInfrastructureError2);
                    }
                }
                return true;
            }
        }
        return false;
    }

    @Override // com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.j
    public final void d() {
        if (this.N == null || this.f == null) {
            return;
        }
        this.f.a(this, new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.WEBVIEW_FMP_ENDCARD_ERROR));
    }

    @Override // com.fyber.inneractive.sdk.web.i
    public final com.fyber.inneractive.sdk.measurement.tracker.e f() {
        return null;
    }

    @Override // com.fyber.inneractive.sdk.web.l
    public final void b() {
    }

    @Override // com.fyber.inneractive.sdk.web.l
    public final void c() {
    }

    @Override // com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.j
    public final void a(WebView webView) {
        String string;
        if (webView == null || this.N == null) {
            return;
        }
        webView.setLongClickable(false);
        webView.setOnLongClickListener(new com.fyber.inneractive.sdk.util.q0());
        com.fyber.inneractive.sdk.flow.endcard.q qVar = this.N;
        com.fyber.inneractive.sdk.flow.endcard.p pVar = (com.fyber.inneractive.sdk.flow.endcard.p) qVar.d.f();
        pVar.getClass();
        try {
            JSONObject jSONObject = new JSONObject();
            d1.a(jSONObject, "name", pVar.j);
            JSONArray jSONArray = new JSONArray();
            String str = pVar.k;
            if (!TextUtils.isEmpty(str)) {
                jSONArray.put(str);
            }
            d1.a(jSONObject, "icons", jSONArray);
            string = jSONObject.toString();
        } catch (Exception e) {
            IAlog.a("%s FMP End-Card JSON error: %s", e, pVar.a, e.getMessage());
            string = null;
        }
        if (TextUtils.isEmpty(string)) {
            IAlog.f("%s FMP End-Card JSON required", qVar.a);
            return;
        }
        com.fyber.inneractive.sdk.util.r0.a(webView, "loadAssets(" + string + ");");
    }

    @Override // com.fyber.inneractive.sdk.web.i, com.fyber.inneractive.sdk.web.j
    public final void a() {
        super.a();
        if (this.f != null) {
            this.f.a(this, new InneractiveInfrastructureError(InneractiveErrorCode.SDK_INTERNAL_ERROR, com.fyber.inneractive.sdk.flow.k.WEBVIEW_FMP_ENDCARD_ERROR, new WebViewRendererProcessHasGoneError()));
        }
    }
}
