package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.ResponseInfo;
import com.google.common.base.Splitter;
import defpackage.bg4;
import defpackage.ja4;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class zw2 implements nh0 {
    public final /* synthetic */ nh0 a;
    public final /* synthetic */ px2 b;

    public zw2(nh0 nh0Var, px2 px2Var) {
        this.a = nh0Var;
        this.b = px2Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:34:0x00ea, code lost:
    
        if (r2.a(r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0107, code lost:
    
        if (r12.a(r2, r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x0143, code lost:
    
        if (r5.c(r0) == r1) goto L49;
     */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0165, code lost:
    
        if (r11.emit(r12, r0) == r1) goto L49;
     */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object emit(Object obj, r10 r10Var) throws ok1 {
        yw2 yw2Var;
        nh0 nh0Var;
        ja4 ja4Var;
        ResponseInfo responseInfo;
        nh0 nh0Var2;
        zw2 zw2Var;
        ja4 ja4Var2;
        Object rx2Var;
        if (r10Var instanceof yw2) {
            yw2Var = (yw2) r10Var;
            int i = yw2Var.b;
            if ((i & Integer.MIN_VALUE) != 0) {
                yw2Var.b = i - Integer.MIN_VALUE;
            } else {
                yw2Var = new yw2(this, r10Var);
            }
        }
        Object obj2 = yw2Var.a;
        Object objF = xz0.f();
        int i2 = yw2Var.b;
        if (i2 == 0) {
            n32.b(obj2);
            nh0Var = this.a;
            defpackage.lo1 lo1Var = (defpackage.lo1) obj;
            ja4Var = (ja4) lo1Var.a();
            responseInfo = (ResponseInfo) lo1Var.b();
            if (ja4Var instanceof q01) {
                q01 q01Var = (q01) ja4Var;
                if (!((bg4) q01Var.a()).b().A0) {
                    this.b.a().a(((bg4) q01Var.a()).a());
                }
                bg4 bg4Var = (bg4) q01Var.a();
                yw2Var.c = this;
                yw2Var.e = nh0Var;
                yw2Var.f = ja4Var;
                yw2Var.b = 1;
                if (bg4Var.a((r10) yw2Var) != objF) {
                    nh0Var2 = nh0Var;
                    if (!this.b.i) {
                    }
                    zw2Var = this;
                    ja4Var2 = ja4Var;
                    px2 px2Var = zw2Var.b;
                    bg4 bg4Var2 = (bg4) ((q01) ja4Var2).a();
                    yw2Var.c = nh0Var2;
                    yw2Var.e = ja4Var2;
                    yw2Var.f = null;
                    yw2Var.b = 3;
                }
            } else {
                if (!(ja4Var instanceof i01)) {
                    defpackage.iq3.a();
                    return null;
                }
                Splitter splitter = f01.a;
                f01.b("Ad failed to load: " + ja4Var, null);
                xs3.a((i01) ja4Var, true);
                px2 px2Var2 = this.b;
                yw2Var.c = this;
                yw2Var.e = nh0Var;
                yw2Var.f = ja4Var;
                yw2Var.g = responseInfo;
                yw2Var.b = 4;
            }
            return objF;
        }
        if (i2 == 1) {
            ja4 ja4Var3 = yw2Var.f;
            nh0Var2 = (nh0) yw2Var.e;
            zw2 zw2Var2 = (zw2) yw2Var.c;
            n32.b(obj2);
            ja4Var = ja4Var3;
            this = zw2Var2;
            if (!this.b.i) {
                bg4 bg4Var3 = (bg4) ((q01) ja4Var).a();
                yw2Var.c = this;
                yw2Var.e = nh0Var2;
                yw2Var.f = ja4Var;
                yw2Var.b = 2;
            }
            zw2Var = this;
            ja4Var2 = ja4Var;
            px2 px2Var3 = zw2Var.b;
            bg4 bg4Var22 = (bg4) ((q01) ja4Var2).a();
            yw2Var.c = nh0Var2;
            yw2Var.e = ja4Var2;
            yw2Var.f = null;
            yw2Var.b = 3;
        } else if (i2 == 2) {
            ja4Var2 = yw2Var.f;
            nh0Var2 = (nh0) yw2Var.e;
            zw2Var = (zw2) yw2Var.c;
            n32.b(obj2);
            px2 px2Var32 = zw2Var.b;
            bg4 bg4Var222 = (bg4) ((q01) ja4Var2).a();
            yw2Var.c = nh0Var2;
            yw2Var.e = ja4Var2;
            yw2Var.f = null;
            yw2Var.b = 3;
        } else if (i2 == 3) {
            ja4Var2 = (ja4) yw2Var.e;
            nh0Var2 = yw2Var.c;
            n32.b(obj2);
            rx2Var = new rx2(((q01) ja4Var2).a());
        } else {
            if (i2 != 4) {
                if (i2 == 5) {
                    n32.b(obj2);
                    return j03.a;
                }
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ResponseInfo responseInfo2 = yw2Var.g;
            ja4 ja4Var4 = yw2Var.f;
            nh0Var = (nh0) yw2Var.e;
            zw2 zw2Var3 = (zw2) yw2Var.c;
            n32.b(obj2);
            ja4Var = ja4Var4;
            responseInfo = responseInfo2;
            this = zw2Var3;
            this.b.getClass();
            rx2Var = new qx2(px2.a((i01) ja4Var, responseInfo));
            nh0Var2 = nh0Var;
        }
        yw2Var.c = null;
        yw2Var.e = null;
        yw2Var.f = null;
        yw2Var.g = null;
        yw2Var.b = 5;
    }
}
