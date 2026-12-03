package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import defpackage.vg4;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.nio.charset.Charset;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ry1 implements defpackage.w24 {
    public static final long d;
    public static final long e;
    public final ex0 a;
    public final vg4 b;
    public final defpackage.dm3 c;

    static {
        a aVar = s80.b;
        d = u80.s(60, defpackage.w80.e);
        e = s80.A(u80.s(1, defpackage.w80.g));
    }

    public ry1(ex0 ex0Var, vg4 vg4Var, defpackage.dm3 dm3Var) {
        ex0Var.getClass();
        vg4Var.getClass();
        dm3Var.getClass();
        this.a = ex0Var;
        this.b = vg4Var;
        this.c = dm3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:31:0x00a7, code lost:
    
        if (r14 == r3) goto L32;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r31 r31Var, WebResourceRequest webResourceRequest, r10 r10Var) {
        py1 py1Var;
        String strA;
        e81 e81VarA;
        ry1 ry1Var;
        String str;
        if (r10Var instanceof py1) {
            py1Var = (py1) r10Var;
            int i = py1Var.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                py1Var.f = i - Integer.MIN_VALUE;
            } else {
                py1Var = new py1(this, r10Var);
            }
        }
        Object objA = py1Var.d;
        Object objF = xz0.f();
        int i2 = py1Var.f;
        if (i2 == 0) {
            n32.b(objA);
            Uri url = webResourceRequest.getUrl();
            if (url == null || (strA = a(url, r31Var)) == null) {
                return null;
            }
            e81VarA = new e81().b(strA).a("Cache-Control", "max-stale=" + e);
            vg4 vg4Var = this.b;
            py1Var.a = this;
            py1Var.b = e81VarA;
            py1Var.c = "User-Agent";
            py1Var.f = 1;
            objA = vg4Var.a(py1Var);
            if (objA == objF) {
                return objF;
            }
            ry1Var = this;
            str = "User-Agent";
        } else {
            if (i2 != 1) {
                if (i2 != 2) {
                    t72.a("call to 'resume' before 'invoke' with coroutine");
                    return null;
                }
                n32.b(objA);
                String str2 = (String) objA;
                if (str2 != null && !es2.f0(str2)) {
                    Charset charsetForName = Charset.forName("UTF-8");
                    charsetForName.getClass();
                    byte[] bytes = str2.getBytes(charsetForName);
                    bytes.getClass();
                    return new WebResourceResponse("application/javascript", "UTF-8", new ByteArrayInputStream(bytes));
                }
                return null;
            }
            str = py1Var.c;
            e81VarA = py1Var.b;
            ry1Var = py1Var.a;
            n32.b(objA);
        }
        f81 f81VarA = e81VarA.a(str, (String) objA).b().a();
        long j = d;
        qy1 qy1Var = new qy1(ry1Var, f81VarA, null);
        py1Var.a = null;
        py1Var.b = null;
        py1Var.c = null;
        py1Var.f = 2;
        objA = fw2.d(j, qy1Var, py1Var);
    }

    public final String a(Uri uri, r31 r31Var) {
        String path = uri.getPath();
        if (path == null || !as2.z(new File(path).getName(), "mraid.js", true)) {
            return null;
        }
        if (r31Var.o.get()) {
            ex0 ex0Var = this.a;
            ex0Var.getClass();
            return (String) ex0Var.a("gad:mraid:url_expanded_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_expanded_banner.js", yr.o);
        }
        u14 u14Var = r31Var.e().a;
        u14 u14Var2 = u14.d;
        ex0 ex0Var2 = this.a;
        if (u14Var == u14Var2) {
            ex0Var2.getClass();
            return (String) ex0Var2.a("gad:mraid:url_interstitial", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_interstitial.js", yr.o);
        }
        ex0Var2.getClass();
        return (String) ex0Var2.a("gad:mraid:url_banner", "https://googleads.g.doubleclick.net/mads/static/mad/sdk/native/production/mraid/v3/mraid_app_banner.js", yr.o);
    }
}
