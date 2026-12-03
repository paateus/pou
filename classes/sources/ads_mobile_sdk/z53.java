package ads_mobile_sdk;

import android.net.Uri;
import com.google.common.base.Splitter;
import defpackage.ja4;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class z53 extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ c63 b;
    public final /* synthetic */ Uri c;
    public final /* synthetic */ v3 d;
    public final /* synthetic */ ks3 e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z53(c63 c63Var, Uri uri, v3 v3Var, ks3 ks3Var, r10 r10Var) {
        super(2, r10Var);
        this.b = c63Var;
        this.c = uri;
        this.d = v3Var;
        this.e = ks3Var;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new z53(this.b, this.c, this.d, this.e, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0061, code lost:
    
        if (r3.a(r4, r5, r6, r7, r8) == r0) goto L24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object invokeSuspend(Object obj) {
        Exception exc;
        z53 z53Var;
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            try {
                Map mapA = c63.a(this.b, this.c);
                defpackage.dm3 dm3Var = this.b.e;
                URL url = new URL(this.c.toString());
                this.a = 1;
                obj = defpackage.dm3.a(dm3Var, url, mapA, this, 26);
                if (obj == objF) {
                }
                return objF;
            } catch (Exception e) {
                e = e;
                z53Var = this;
                exc = e;
                Splitter splitter = f01.a;
                f01.b("Error while pinging URL: " + z53Var.c + ": " + exc.getMessage(), null);
                return j03.a;
            }
        }
        try {
        } catch (Exception e2) {
            exc = e2;
            z53Var = this;
            Splitter splitter2 = f01.a;
            f01.b("Error while pinging URL: " + z53Var.c + ": " + exc.getMessage(), null);
            return j03.a;
        }
        if (i != 1) {
            if (i == 2) {
                n32.b(obj);
                return j03.a;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        n32.b(obj);
        ja4 ja4Var = (ja4) obj;
        if (ja4Var instanceof q01) {
            c63 c63Var = this.b;
            Uri uri = this.c;
            q01 q01Var = (q01) ja4Var;
            v3 v3Var = this.d;
            ks3 ks3Var = this.e;
            this.a = 2;
            z53Var = this;
            try {
            } catch (Exception e3) {
                e = e3;
                exc = e;
                Splitter splitter22 = f01.a;
                f01.b("Error while pinging URL: " + z53Var.c + ": " + exc.getMessage(), null);
                return j03.a;
            }
        }
        return j03.a;
    }
}
