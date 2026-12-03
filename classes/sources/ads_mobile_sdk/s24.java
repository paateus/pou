package ads_mobile_sdk;

import android.net.Uri;
import android.webkit.WebResourceRequest;
import defpackage.d34;
import defpackage.ja4;
import java.net.URL;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class s24 implements d34 {
    public final ls0 a;
    public final o20 b;
    public final o21 c;
    public final ex0 d;
    public final i2 e;
    public final defpackage.dm3 f;

    public s24(ls0 ls0Var, o20 o20Var, o21 o21Var, ex0 ex0Var, i2 i2Var, defpackage.dm3 dm3Var) {
        ls0Var.getClass();
        o20Var.getClass();
        o21Var.getClass();
        ex0Var.getClass();
        i2Var.getClass();
        dm3Var.getClass();
        this.a = ls0Var;
        this.b = o20Var;
        this.c = o21Var;
        this.d = ex0Var;
        this.e = i2Var;
        this.f = dm3Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x00ef, code lost:
    
        if (r15 == r1) goto L43;
     */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(WebResourceRequest webResourceRequest, r10 r10Var) {
        q24 q24Var;
        Uri url;
        String string;
        String string2;
        Object objA;
        if (r10Var instanceof q24) {
            q24Var = (q24) r10Var;
            int i = q24Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                q24Var.g = i - Integer.MIN_VALUE;
            } else {
                q24Var = new q24(this, r10Var);
            }
        }
        Object objA2 = q24Var.e;
        Object objF = xz0.f();
        int i2 = q24Var.g;
        if (i2 == 0) {
            n32.b(objA2);
            url = webResourceRequest.getUrl();
            String string3 = url.toString();
            string3.getClass();
            if (!es2.R(string3, this.d.R(), false, 2, (Object) null)) {
                return null;
            }
            Object objA3 = this.a.a("generateEventId");
            string = objA3 != null ? objA3.toString() : null;
            if (string == null) {
                return null;
            }
            is0 is0Var = this.c.a(url) ? is0.b : this.c.c(url) ? is0.c : null;
            if (is0Var == null) {
                return null;
            }
            o20 o20Var = this.b;
            r24 r24Var = new r24(this, is0Var, string, null);
            sb0 sb0Var = sb0.a;
            o20Var.getClass();
            sb0Var.getClass();
            zn.d(o20Var, sb0Var, (s20) null, new ws3(r24Var, null), 2, (Object) null);
            Object objA4 = this.a.a("getAppInstanceId");
            string2 = objA4 != null ? objA4.toString() : null;
            ls0 ls0Var = this.a;
            q24Var.a = this;
            q24Var.b = url;
            q24Var.c = string;
            q24Var.d = string2;
            q24Var.g = 1;
            ls0Var.getClass();
            objA = ls0.a(ls0Var, q24Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 1) {
            if (i2 != 2) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(objA2);
            ja4 ja4Var = (ja4) objA2;
            if (ja4Var instanceof q01) {
                return defpackage.xr3.a((h81) ((q01) ja4Var).b);
            }
            return null;
        }
        String str = q24Var.d;
        string = q24Var.c;
        url = q24Var.b;
        s24 s24Var = q24Var.a;
        n32.b(objA2);
        string2 = str;
        this = s24Var;
        objA = objA2;
        defpackage.dm3 dm3Var = this.f;
        URL url2 = new URL(url.toString());
        ss0 ss0Var = new ss0((String) objA, string2, string);
        q24Var.a = null;
        q24Var.b = null;
        q24Var.c = null;
        q24Var.d = null;
        q24Var.g = 2;
        objA2 = dm3Var.a(url2, ss0Var, (r10) q24Var);
    }
}
