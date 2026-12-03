package ads_mobile_sdk;

import android.net.Uri;
import com.google.common.base.Splitter;
import defpackage.ja4;
import java.net.URL;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class vw3 extends nc1 {
    public final o20 c;
    public final defpackage.dm3 d;
    public final zr e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public vw3(o20 o20Var, defpackage.dm3 dm3Var) {
        super((s11) null, 3);
        o20Var.getClass();
        dm3Var.getClass();
        this.c = o20Var;
        this.d = dm3Var;
        this.e = js.b(Integer.MAX_VALUE, (qn) null, (nm0) null, 6, (Object) null);
    }

    @Override // ads_mobile_sdk.nc1
    public final Object u(r10 r10Var) {
        o20 o20Var = this.c;
        uw3 uw3Var = new uw3(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(uw3Var, null), 2, (Object) null);
        return new q01(j03.a);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0051 A[PHI: r10 r11
      0x0051: PHI (r10v4 'this' ads_mobile_sdk.vw3) = (r10v9 'this' ads_mobile_sdk.vw3), (r10v12 'this' ads_mobile_sdk.vw3) binds: [B:22:0x004e, B:19:0x0039] A[DONT_GENERATE, DONT_INLINE]
      0x0051: PHI (r11v4 java.lang.Object) = (r11v12 java.lang.Object), (r11v1 java.lang.Object) binds: [B:22:0x004e, B:19:0x0039] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0082 A[Catch: Exception -> 0x0031, TRY_LEAVE, TryCatch #1 {Exception -> 0x0031, blocks: (B:13:0x002d, B:29:0x007c, B:31:0x0082), top: B:38:0x002d }] */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:28:0x0079 -> B:29:0x007c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object v(r10 r10Var) {
        tw3 tw3Var;
        if (r10Var instanceof tw3) {
            tw3Var = (tw3) r10Var;
            int i = tw3Var.e;
            if ((i & Integer.MIN_VALUE) != 0) {
                tw3Var.e = i - Integer.MIN_VALUE;
            } else {
                tw3Var = new tw3(this, r10Var);
            }
        }
        Object objA = tw3Var.c;
        Object objF = xz0.f();
        int i2 = tw3Var.e;
        if (i2 == 0) {
            n32.b(objA);
            zr zrVar = this.e;
            tw3Var.a = this;
            tw3Var.b = null;
            tw3Var.e = 1;
            objA = zrVar.o(tw3Var);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 == 1) {
            this = tw3Var.a;
            n32.b(objA);
            defpackage.lo1 lo1Var = (defpackage.lo1) objA;
            Uri uri = (Uri) lo1Var.a();
            Map map = (Map) lo1Var.b();
            defpackage.dm3 dm3Var = this.d;
            URL url = new URL(uri.toString());
            tw3Var.a = this;
            tw3Var.b = uri;
            tw3Var.e = 2;
            objA = defpackage.dm3.a(dm3Var, url, map, tw3Var, 26);
            if (objA != objF) {
            }
            return objF;
        }
        if (i2 != 2) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        Uri uri2 = tw3Var.b;
        vw3 vw3Var = tw3Var.a;
        try {
            n32.b(objA);
        } catch (Exception e) {
            Splitter splitter = f01.a;
            f01.b("Error while pinging URL: " + uri2 + ": " + e.getMessage(), null);
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof q01) {
            ((h81) ((q01) ja4Var).a()).getClass();
        }
        this = vw3Var;
        zr zrVar2 = this.e;
        tw3Var.a = this;
        tw3Var.b = null;
        tw3Var.e = 1;
        objA = zrVar2.o(tw3Var);
        if (objA != objF) {
            defpackage.lo1 lo1Var2 = (defpackage.lo1) objA;
            Uri uri3 = (Uri) lo1Var2.a();
            Map map2 = (Map) lo1Var2.b();
            try {
            } catch (Exception e2) {
                vw3Var = this;
                Splitter splitter2 = f01.a;
                f01.b("Error while pinging URL: " + uri3 + ": " + e2.getMessage(), null);
            }
            defpackage.dm3 dm3Var2 = this.d;
            URL url2 = new URL(uri3.toString());
            tw3Var.a = this;
            tw3Var.b = uri3;
            tw3Var.e = 2;
            objA = defpackage.dm3.a(dm3Var2, url2, map2, tw3Var, 26);
            if (objA != objF) {
                vw3Var = this;
                uri2 = uri3;
                ja4 ja4Var2 = (ja4) objA;
                if (ja4Var2 instanceof q01) {
                }
                this = vw3Var;
                zr zrVar22 = this.e;
                tw3Var.a = this;
                tw3Var.b = null;
                tw3Var.e = 1;
                objA = zrVar22.o(tw3Var);
                if (objA != objF) {
                }
            }
        }
        return objF;
    }
}
