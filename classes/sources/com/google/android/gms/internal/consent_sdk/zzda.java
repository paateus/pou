package com.google.android.gms.internal.consent_sdk;

import android.webkit.WebView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zzda {
    public static Boolean a;

    private zzda() {
    }

    public static void a(WebView webView, String str) {
        boolean zBooleanValue;
        synchronized (zzda.class) {
            if (a == null) {
                try {
                    webView.evaluateJavascript("(function(){})()", null);
                    a = Boolean.TRUE;
                } catch (IllegalStateException unused) {
                    a = Boolean.FALSE;
                }
                zBooleanValue = a.booleanValue();
            } else {
                zBooleanValue = a.booleanValue();
            }
        }
        if (zBooleanValue) {
            webView.evaluateJavascript(str, null);
        } else {
            webView.loadUrl("javascript:".concat(str));
        }
    }
}
