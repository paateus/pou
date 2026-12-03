package ads_mobile_sdk;

import android.webkit.WebView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ye2 extends lt2 implements nm0 {
    public final /* synthetic */ ze2 a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ye2(ze2 ze2Var, WebView webView, boolean z, r10 r10Var) {
        super(1, r10Var);
        this.a = ze2Var;
        this.b = webView;
        this.c = z;
    }

    public final r10 create(r10 r10Var) {
        return new ye2(this.a, this.b, this.c, r10Var);
    }

    public final Object invoke(Object obj) {
        return create((r10) obj).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        xz0.f();
        n32.b(obj);
        kd2 kd2Var = this.a.c;
        WebView webView = this.b;
        boolean z = this.c;
        kd2Var.getClass();
        webView.getClass();
        return (aq1) kd2Var.f.b("CreateJavaScriptSessionService", new wc2(kd2Var, webView, z));
    }
}
