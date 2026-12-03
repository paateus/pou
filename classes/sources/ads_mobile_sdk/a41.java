package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class a41 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ g41 b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ WebResourceRequest d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a41(Uri uri, WebResourceRequest webResourceRequest, g41 g41Var, r10 r10Var) {
        super(2, r10Var);
        this.b = g41Var;
        this.c = uri;
        this.d = webResourceRequest;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new a41(this.c, this.d, this.b, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            s93 s93Var = this.b.u;
            if (s93Var != null) {
                String string = this.c.toString();
                string.getClass();
                w90 w90Var = w90.AD_RESOURCE_CREATIVE;
                Map<String, String> requestHeaders = this.d.getRequestHeaders();
                if (requestHeaders == null) {
                    requestHeaders = dc1.i();
                }
                this.a = 1;
                if (s93.a(s93Var, string, w90Var, requestHeaders, this) == objF) {
                    return objF;
                }
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        return j03.a;
    }
}
