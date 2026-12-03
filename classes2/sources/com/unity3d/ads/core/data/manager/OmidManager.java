package com.unity3d.ads.core.data.manager;

import android.content.Context;
import android.webkit.WebView;
import defpackage.ao1;
import defpackage.by0;
import defpackage.c30;
import defpackage.f3;
import defpackage.j3;
import defpackage.l3;
import defpackage.n3;
import defpackage.so1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public interface OmidManager {
    void activate(Context context);

    f3 createAdEvents(j3 j3Var);

    j3 createAdSession(l3 l3Var, n3 n3Var);

    l3 createAdSessionConfiguration(c30 c30Var, by0 by0Var, ao1 ao1Var, ao1 ao1Var2, boolean z);

    n3 createHtmlAdSessionContext(so1 so1Var, WebView webView, String str, String str2);

    n3 createJavaScriptAdSessionContext(so1 so1Var, WebView webView, String str, String str2);

    String getVersion();

    boolean isActive();
}
