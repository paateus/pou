package com.unity3d.ads.core.data.manager;

import android.content.Context;
import android.webkit.WebView;
import defpackage.ao1;
import defpackage.by0;
import defpackage.c30;
import defpackage.em1;
import defpackage.f3;
import defpackage.j3;
import defpackage.l3;
import defpackage.n3;
import defpackage.so1;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class AndroidOmidManager implements OmidManager {
    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public void activate(Context context) {
        context.getClass();
        em1.a(context);
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public f3 createAdEvents(j3 j3Var) {
        j3Var.getClass();
        f3 f3VarA = f3.a(j3Var);
        f3VarA.getClass();
        return f3VarA;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public j3 createAdSession(l3 l3Var, n3 n3Var) {
        l3Var.getClass();
        n3Var.getClass();
        j3 j3VarA = j3.a(l3Var, n3Var);
        j3VarA.getClass();
        return j3VarA;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public l3 createAdSessionConfiguration(c30 c30Var, by0 by0Var, ao1 ao1Var, ao1 ao1Var2, boolean z) {
        c30Var.getClass();
        by0Var.getClass();
        ao1Var.getClass();
        ao1Var2.getClass();
        l3 l3VarA = l3.a(c30Var, by0Var, ao1Var, ao1Var2, z);
        l3VarA.getClass();
        return l3VarA;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public n3 createHtmlAdSessionContext(so1 so1Var, WebView webView, String str, String str2) {
        n3 n3VarA = n3.a(so1Var, webView, str, str2);
        n3VarA.getClass();
        return n3VarA;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public n3 createJavaScriptAdSessionContext(so1 so1Var, WebView webView, String str, String str2) {
        n3 n3VarB = n3.b(so1Var, webView, str, str2);
        n3VarB.getClass();
        return n3VarB;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public String getVersion() {
        String strB = em1.b();
        strB.getClass();
        return strB;
    }

    @Override // com.unity3d.ads.core.data.manager.OmidManager
    public boolean isActive() {
        return em1.c();
    }
}
