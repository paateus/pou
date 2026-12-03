package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import com.google.common.base.Splitter;
import defpackage.ab4;
import defpackage.f74;
import defpackage.ja4;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class c41 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ Uri b;
    public final /* synthetic */ g41 c;
    public final /* synthetic */ WebResourceRequest d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c41(Uri uri, WebResourceRequest webResourceRequest, g41 g41Var, r10 r10Var) {
        super(2, r10Var);
        this.b = uri;
        this.c = g41Var;
        this.d = webResourceRequest;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new c41(this.b, this.d, this.c, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0054, code lost:
    
        if (r7 == r0) goto L39;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x0066, code lost:
    
        if (android.util.Log.isLoggable("GoogleMobileAdsNetwork", 2) == false) goto L50;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00ac, code lost:
    
        if (r7 == r0) goto L39;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        try {
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.c("Failed to intercept request for network tracing: " + this.b, e);
        }
        if (i == 0) {
            n32.b(obj);
            f74 f74Var = g41.v;
            Uri uri = this.b;
            f74Var.getClass();
            if (f74.c(uri) && !this.c.b().G()) {
                ab4 ab4VarA = this.c.a();
                if (ab4VarA != null) {
                    this.a = 1;
                    obj = ((if1) ab4VarA).v(this);
                }
            }
            return null;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return null;
            }
            if (i != 3) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
            ja4 ja4Var = (ja4) obj;
            if (ja4Var instanceof q01) {
                h81 h81Var = (h81) ((q01) ja4Var).a();
                int iB = h81Var.b();
                if (300 > iB || iB >= 400) {
                    return defpackage.xr3.a(h81Var);
                }
                return null;
            }
            return null;
        }
        n32.b(obj);
        if (!((Boolean) obj).booleanValue()) {
        }
        boolean zA = p21.a(this.b);
        g41 g41Var = this.c;
        if (zA) {
            defpackage.dm3 dm3Var = g41Var.h;
            String string = this.b.toString();
            string.getClass();
            Map<String, String> requestHeaders = this.d.getRequestHeaders();
            this.a = 2;
            if (dm3Var.a(string, (Map) requestHeaders, (r10) this) == objF) {
            }
            return null;
        }
        defpackage.dm3 dm3Var2 = g41Var.h;
        URL url = new URL(this.b.toString());
        Map<String, String> requestHeaders2 = this.d.getRequestHeaders();
        this.a = 3;
        obj = defpackage.dm3.a(dm3Var2, url, requestHeaders2, this, 10);
        return objF;
    }
}
