package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import com.google.common.base.Splitter;
import defpackage.d34;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class b41 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g41 b;
    public final /* synthetic */ WebResourceRequest c;
    public final /* synthetic */ Uri d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b41(Uri uri, WebResourceRequest webResourceRequest, g41 g41Var, r10 r10Var) {
        super(2, r10Var);
        this.b = g41Var;
        this.c = webResourceRequest;
        this.d = uri;
    }

    public final r10 create(Object obj, r10 r10Var) {
        g41 g41Var = this.b;
        return new b41(this.d, this.c, g41Var, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        try {
            if (i == 0) {
                n32.b(obj);
                d34 d34VarC = this.b.c();
                if (d34VarC == null) {
                    return null;
                }
                WebResourceRequest webResourceRequest = this.c;
                this.a = 1;
                obj = ((s24) d34VarC).a(webResourceRequest, this);
                if (obj == objF) {
                    return objF;
                }
            } else {
                if (i != 1) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(obj);
            }
            return (WebResourceResponse) obj;
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Failed to intercept request using WebViewFirebaseAnalyticsEventsHandler: " + this.d, e);
            return null;
        }
    }
}
