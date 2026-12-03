package com.samsungapps.plasma;

import android.app.ProgressDialog;
import android.content.DialogInterface;
import android.graphics.Bitmap;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import com.unity3d.services.UnityAdsConstants;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: /content/classes2.dex */
final class MobileMicroPurchasePaymentMethod extends g {
    protected static final int a = 6022;
    protected static final int b = 6023;
    protected static final String c = "initMicroPurchaseItem";
    protected static final String d = "completeMicroPurchaseItem";
    private WebView e;
    private a g;
    private ProgressDialog f = null;
    private final String h = "https://mobile.inicis.com/smart/mobile/";
    private final String i = "samsungappsinicisresult://";
    private final String j = "samsungappsiniciscancelresult://";
    private final String k = "00";
    private final String l = "01";
    private final String m = "freemode";

    public class b extends WebChromeClient {
        private b() {
        }

        @Override // android.webkit.WebChromeClient
        public void onProgressChanged(WebView webView, int i) {
            super.onProgressChanged(webView, i);
        }
    }

    public class c extends WebViewClient {
        private final String b = "samsungappsinicisresult://";

        public c() {
        }

        @Override // android.webkit.WebViewClient
        public void onLoadResource(WebView webView, String str) {
            com.samsungapps.plasma.a.a("onLoadResource : " + str);
            super.onLoadResource(webView, str);
        }

        @Override // android.webkit.WebViewClient
        public void onPageFinished(WebView webView, String str) {
            com.samsungapps.plasma.a.a("onPageFinished : " + str);
            if (MobileMicroPurchasePaymentMethod.this.f != null) {
                MobileMicroPurchasePaymentMethod.this.f.dismiss();
                MobileMicroPurchasePaymentMethod.this.f = null;
            }
        }

        @Override // android.webkit.WebViewClient
        public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            com.samsungapps.plasma.a.a("onPageStarted : " + str);
            if (MobileMicroPurchasePaymentMethod.this.f == null) {
                MobileMicroPurchasePaymentMethod mobileMicroPurchasePaymentMethod = MobileMicroPurchasePaymentMethod.this;
                mobileMicroPurchasePaymentMethod.f = ProgressDialog.show(mobileMicroPurchasePaymentMethod.p, "", com.samsungapps.plasma.c.L, false);
            }
        }

        @Override // android.webkit.WebViewClient
        public void onReceivedError(WebView webView, int i, String str, String str2) {
            com.samsungapps.plasma.a.a("onReceivedError : " + str2 + " (" + Integer.toString(i) + ") " + str);
            super.onReceivedError(webView, i, str, str2);
        }

        @Override // android.webkit.WebViewClient
        public boolean shouldOverrideUrlLoading(WebView webView, String str) throws UnsupportedEncodingException {
            com.samsungapps.plasma.a.a("shouldOverrideUrlLoading : " + str);
            if (str.startsWith("http://") || str.startsWith("https://") || str.startsWith("javascript:")) {
                com.samsungapps.plasma.a.a("Load URL again : ".concat(str));
                webView.loadUrl(str);
                return true;
            }
            if (str.startsWith("ispmobile://")) {
                com.samsungapps.plasma.a.a("ISP is not supported.");
                MobileMicroPurchasePaymentMethod.this.a(com.samsungapps.plasma.c.J);
                return true;
            }
            if (str.startsWith("samsungappsinicisresult://")) {
                try {
                    str = URLDecoder.decode(str, "EUC-KR");
                    Uri uri = Uri.parse(str);
                    String queryParameter = uri.getQueryParameter("P_STATUS");
                    String queryParameter2 = uri.getQueryParameter("P_RMESG1");
                    if (!"00".equals(queryParameter)) {
                        if ("01".equals(queryParameter)) {
                            MobileMicroPurchasePaymentMethod.this.f();
                            return true;
                        }
                        if (TextUtils.isEmpty(queryParameter2)) {
                            queryParameter2 = com.samsungapps.plasma.c.J;
                        }
                        MobileMicroPurchasePaymentMethod.this.a(queryParameter2);
                        return true;
                    }
                    if (MobileMicroPurchasePaymentMethod.this.g == null) {
                        return false;
                    }
                    String queryParameter3 = uri.getQueryParameter("P_TID");
                    if (TextUtils.isEmpty(queryParameter3)) {
                        return false;
                    }
                    MobileMicroPurchasePaymentMethod mobileMicroPurchasePaymentMethod = MobileMicroPurchasePaymentMethod.this;
                    if (!mobileMicroPurchasePaymentMethod.a(mobileMicroPurchasePaymentMethod.g.h, MobileMicroPurchasePaymentMethod.this.g.g, queryParameter3)) {
                        MobileMicroPurchasePaymentMethod.this.a(com.samsungapps.plasma.c.J);
                        return true;
                    }
                } catch (Exception unused) {
                    MobileMicroPurchasePaymentMethod.this.a(com.samsungapps.plasma.c.J);
                    return true;
                }
            }
            if (str.startsWith("samsungappsiniciscancelresult://")) {
                MobileMicroPurchasePaymentMethod.this.a(com.samsungapps.plasma.c.J);
            }
            return true;
        }
    }

    public MobileMicroPurchasePaymentMethod() {
        this.I = a;
    }

    private boolean w() {
        com.samsungapps.plasma.b bVarE = this.o.e();
        v();
        o oVar = new o();
        oVar.a(true);
        oVar.b(a);
        oVar.a(c);
        HashMap<String, String> map = new HashMap<>();
        map.put("itemID", this.C);
        map.put("itemGroupID", this.E);
        map.put("imei", bVarE.a());
        map.put("transID", this.H);
        map.put("mode", String.valueOf(this.o.b()));
        oVar.a(map);
        return this.o.a(this.B, oVar, (j) this, false);
    }

    private String x() {
        StringBuffer stringBuffer = new StringBuffer();
        stringBuffer.append(a("P_MID", this.g.i));
        stringBuffer.append(a("P_OID", this.g.g));
        stringBuffer.append(a("P_AMT", Integer.toString((int) k.b(this.g.d))));
        stringBuffer.append(a("P_UNAME", "SamsungApps \uc0ac\uc6a9\uc790"));
        stringBuffer.append(a("P_NOTI", ""));
        stringBuffer.append(a("P_CANCEL_URL", "samsungappsiniciscancelresult://"));
        stringBuffer.append(a("P_NEXT_URL", "samsungappsinicisresult://"));
        stringBuffer.append(a("P_NOTI_URL", ""));
        stringBuffer.append(a("P_RETURN_URL", "samsungappsinicisresult://"));
        stringBuffer.append(a("P_GOODS", this.g.c));
        stringBuffer.append(a("P_MOBILE", ""));
        stringBuffer.append(a("P_EMAIL", ""));
        stringBuffer.append(a("P_HPP_METHOD", UnityAdsConstants.OpenMeasurement.OM_PARTNER_VERSION));
        stringBuffer.append(a("P_VBANK_DT", ""));
        stringBuffer.append(a("P_CARD_OPTION", ""));
        stringBuffer.append(a("P_APP_BASE", ""));
        stringBuffer.append(a("P_MLOGO_IMAGE", this.g.f));
        stringBuffer.append(a("P_GOOD_IMAGE", this.g.e));
        stringBuffer.append(a("P_RESERVED", k.a(this.p) ? "nexturl=get".concat("&device=tablet") : "nexturl=get"));
        stringBuffer.append(a("P_TAX", ""));
        stringBuffer.append(a("P_TAXFREE", ""));
        return stringBuffer.toString();
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, p pVar) {
        if (pVar == null) {
            a((String) null);
            return;
        }
        int iC = pVar.c();
        if (iC != a) {
            if (iC != b) {
                super.a(i, pVar);
                return;
            } else {
                this.o.b(i, pVar);
                return;
            }
        }
        a aVarA = a(pVar);
        if (aVarA == null) {
            com.samsungapps.plasma.a.a("Inicis MicroPurchase cannot initialize.");
            return;
        }
        this.g = aVarA;
        if (this.o.c() || "freemode".equals(this.g.i)) {
            a(this.g.h, this.g.g, this.g.i);
            return;
        }
        String str = "https://mobile.inicis.com/smart/mobile/?" + x();
        com.samsungapps.plasma.a.a("Loading Inicis WebView from ".concat(str));
        this.e.requestFocus();
        this.e.loadUrl(str);
    }

    @Override // com.samsungapps.plasma.g
    public String a_() {
        return com.samsungapps.plasma.c.l;
    }

    @Override // com.samsungapps.plasma.g
    public boolean b_() {
        return true;
    }

    @Override // com.samsungapps.plasma.g
    public boolean d() {
        return w();
    }

    @Override // com.samsungapps.plasma.g
    public View e() {
        new LinearLayout.LayoutParams(-1, -2).setMargins(0, 0, 0, i.a(this.p, 6.0f));
        LinearLayout linearLayoutA = l.a(this.p);
        ScrollView scrollView = new ScrollView(this.p);
        linearLayoutA.addView(scrollView, new LinearLayout.LayoutParams(-1, -1, 1.0f));
        LinearLayout linearLayout = new LinearLayout(this.p);
        linearLayout.setOrientation(1);
        int iA = i.a(this.p, 7.0f);
        linearLayout.setPadding(iA, iA, iA, iA);
        scrollView.addView(linearLayout);
        WebView webView = new WebView(this.p);
        this.e = webView;
        WebSettings settings = webView.getSettings();
        settings.setJavaScriptEnabled(true);
        settings.setSavePassword(false);
        settings.setSupportZoom(true);
        this.e.setWebChromeClient(new b());
        this.e.setWebViewClient(new c());
        linearLayout.addView(this.e);
        u();
        return linearLayoutA;
    }

    public void f() {
        if (this.e != null) {
            this.e = null;
        }
        d dVar = this.o;
        if (dVar != null) {
            dVar.a();
        }
    }

    private a a(p pVar) {
        HashMap<String, String> map;
        ArrayList<HashMap<String, String>> arrayListD = pVar.d();
        if (arrayListD == null || (map = arrayListD.get(0)) == null) {
            return null;
        }
        a aVar = new a();
        if (aVar.a(map, this.o.c())) {
            return aVar;
        }
        return null;
    }

    @Override // com.samsungapps.plasma.g
    public String a() {
        return com.samsungapps.plasma.c.l;
    }

    private String a(String str, String str2) throws UnsupportedEncodingException {
        if (str == null || str2 == null) {
            return "";
        }
        try {
            str2 = URLEncoder.encode(str2, "EUC-KR");
        } catch (UnsupportedEncodingException unused) {
        }
        StringBuilder sb = "P_MID".equals(str) ? new StringBuilder() : new StringBuilder("&");
        sb.append(str);
        sb.append('=');
        sb.append(str2);
        return sb.toString();
    }

    @Override // com.samsungapps.plasma.g, com.samsungapps.plasma.j
    public void a(int i, int i2, int i3, String str) {
        com.samsungapps.plasma.a.a("onReceivedResponseWithError : (" + Integer.toString(i3) + ")" + str);
        this.o.a(i3, str, new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.MobileMicroPurchasePaymentMethod.2
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                MobileMicroPurchasePaymentMethod.this.f();
            }
        }).show();
    }

    public void a(String str) {
        this.o.a(Plasma.STATUS_CODE_PROCESSERROR, str, new DialogInterface.OnDismissListener() { // from class: com.samsungapps.plasma.MobileMicroPurchasePaymentMethod.1
            @Override // android.content.DialogInterface.OnDismissListener
            public void onDismiss(DialogInterface dialogInterface) {
                MobileMicroPurchasePaymentMethod.this.f();
            }
        }).show();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean a(String str, String str2, String str3) {
        o oVar = new o();
        oVar.a(true);
        oVar.b(b);
        oVar.a(d);
        HashMap<String, String> map = new HashMap<>();
        map.put("orderID", str);
        map.put("paymentID", str2);
        map.put("token", str3);
        map.put("mode", String.valueOf(this.o.b()));
        oVar.a(map);
        return this.o.a(this.B, oVar, (j) this, false);
    }

    public final class a {
        private String b;
        private String c;
        private String d;
        private String e;
        private String f;
        private String g;
        private String h;
        private String i;

        private a() {
            this.f = "http://img.samsungapps.com/marketing/common/images/logo_on.gif";
        }

        /* JADX INFO: Access modifiers changed from: private */
        public boolean a(HashMap<String, String> map, boolean z) {
            com.samsungapps.plasma.a.a("initializing the InicisInitData...");
            this.b = map.get("itemID");
            this.c = map.get("itemName");
            this.d = map.get("itemPrice");
            this.e = map.get("itemImageUrl");
            com.samsungapps.plasma.a.a("item image url : " + this.e);
            if (!a(this.e)) {
                this.e = map.get("productImageUrl");
                com.samsungapps.plasma.a.a("product image url : " + this.e);
            }
            this.g = map.get("paymentID");
            this.h = map.get("orderID");
            this.i = map.get("merchantID");
            if (!a(this.b) || !a(this.c) || !a(this.d) || !a(this.g) || !a(this.h) || !a(this.i)) {
                return false;
            }
            com.samsungapps.plasma.a.a("Success to initialize the InicisInitData");
            return true;
        }

        private boolean a(String str) {
            return str != null && str.length() > 0;
        }
    }
}
