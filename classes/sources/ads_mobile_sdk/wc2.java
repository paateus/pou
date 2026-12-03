package ads_mobile_sdk;

import android.webkit.WebView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wc2 extends t71 implements lm0 {
    public final /* synthetic */ kd2 a;
    public final /* synthetic */ WebView b;
    public final /* synthetic */ boolean c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wc2(kd2 kd2Var, WebView webView, boolean z) {
        super(0);
        this.a = kd2Var;
        this.b = webView;
        this.c = z;
    }

    public final Object invoke() {
        return new aq1(this.a.j, this.b, this.c);
    }
}
