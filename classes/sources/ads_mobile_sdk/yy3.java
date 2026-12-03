package ads_mobile_sdk;

import androidx.webkit.WebViewCompat;
import androidx.webkit.WebViewStartUpResult;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class yy3 implements WebViewCompat.WebViewStartUpCallback {
    public final /* synthetic */ defpackage.vr3 a;

    public yy3(wz3 wz3Var) {
        this.a = wz3Var;
    }

    @Override // androidx.webkit.WebViewCompat.WebViewStartUpCallback
    public final void onSuccess(WebViewStartUpResult webViewStartUpResult) {
        webViewStartUpResult.getClass();
        defpackage.vr3 vr3Var = this.a;
        if (vr3Var != null) {
            AtomicBoolean atomicBoolean = az3.a;
            zy3 zy3Var = new zy3(webViewStartUpResult);
            xp xpVar = ((wz3) vr3Var).a;
            a aVar = l32.b;
            xpVar.resumeWith(l32.b(new q01(zy3Var)));
        }
    }
}
