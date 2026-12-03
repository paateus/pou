package ads_mobile_sdk;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.util.Base64;
import defpackage.ja4;
import defpackage.z94;
import java.net.URL;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class xs {
    public final defpackage.dm3 a;
    public final ex0 b;
    public final z94 c;

    public xs(defpackage.dm3 dm3Var, ex0 ex0Var, z94 z94Var) {
        dm3Var.getClass();
        ex0Var.getClass();
        z94Var.getClass();
        this.a = dm3Var;
        this.b = ex0Var;
        this.c = z94Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static Object a(xs xsVar, String str, double d, boolean z, r10 r10Var) {
        ws wsVar;
        double d2;
        Object m01Var;
        Object j01Var;
        byte[] bArr;
        xs xsVar2 = xsVar;
        boolean z2 = z;
        if (r10Var instanceof ws) {
            wsVar = (ws) r10Var;
            int i = wsVar.f;
            if ((i & Integer.MIN_VALUE) != 0) {
                wsVar.f = i - Integer.MIN_VALUE;
            } else {
                wsVar = new ws(xsVar2, r10Var);
            }
        }
        Object objA = wsVar.d;
        Object objF = xz0.f();
        int i2 = wsVar.f;
        if (i2 == 0) {
            n32.b(objA);
            ex0 ex0Var = xsVar2.b;
            ex0Var.getClass();
            if (((Boolean) ex0Var.a("gads:native_bitmap_loader_supports_data_url", Boolean.TRUE, yr.b)).booleanValue() && as2.L(str, "data:", false, 2, (Object) null)) {
                int iD0 = es2.d0(str, ",", 0, false, 6, (Object) null);
                if (iD0 == -1) {
                    m01Var = new m01("Bad data URL: no ',' found for base64 data", kk1.n);
                } else if (as2.y(str.substring(0, iD0), ";base64", false, 2, (Object) null)) {
                    int iD02 = es2.d0(str, ":", 0, false, 6, (Object) null);
                    int iD03 = es2.d0(str, ";", 0, false, 6, (Object) null);
                    if (iD02 == -1 || !as2.L(str.substring(iD02 + 1, iD03), "image/", false, 2, (Object) null)) {
                        m01Var = new m01("Bad data URL: only image media is supported", kk1.n);
                    } else {
                        try {
                            j01Var = new q01(Base64.decode(str.substring(iD0 + 1), 0));
                        } catch (IllegalArgumentException e) {
                            j01Var = new j01(e, kk1.n, "Bad data URL: could not decode base64");
                        }
                        m01Var = j01Var;
                    }
                } else {
                    m01Var = new m01("Bad data URL: only base64 is supported", kk1.n);
                }
                return m01Var instanceof i01 ? (i01) m01Var : xsVar2.a((byte[]) ((q01) m01Var).b, d, z2);
            }
            defpackage.dm3 dm3Var = xsVar2.a;
            URL url = new URL(Uri.parse(str).toString());
            wsVar.a = xsVar2;
            wsVar.b = d;
            wsVar.c = z2;
            wsVar.f = 1;
            objA = defpackage.dm3.a(dm3Var, url, null, wsVar, 30);
            if (objA == objF) {
                return objF;
            }
            d2 = d;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            boolean z3 = wsVar.c;
            d2 = wsVar.b;
            xs xsVar3 = wsVar.a;
            n32.b(objA);
            z2 = z3;
            xsVar2 = xsVar3;
        }
        ja4 ja4Var = (ja4) objA;
        if (ja4Var instanceof i01) {
            return (i01) ja4Var;
        }
        ja4Var.getClass();
        try {
            p53 p53Var = ((h81) ((q01) ja4Var).b).d;
            return (p53Var == null || (bArr = p53Var.a) == null) ? new m01("HTTP response body is null", kk1.a) : xsVar2.a(bArr, d2, z2);
        } catch (Exception e2) {
            ((as3) xsVar2.c).a("Error downloading bitmap from url.", (Throwable) e2);
            return new j01(e2, kk1.e, null, 4);
        }
    }

    public final ja4 a(byte[] bArr, double d, boolean z) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inDensity = (int) (160.0d * d);
        if (!z) {
            options.inPreferredConfig = Bitmap.Config.RGB_565;
        }
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        options.inJustDecodeBounds = false;
        int i = options.outWidth * options.outHeight;
        if (i > 0) {
            ex0 ex0Var = this.b;
            options.inSampleSize = 1 << ((33 - Integer.numberOfLeadingZeros((i - 1) / ((Number) ex0Var.a("gads:nativeads:image:sample:pixels", defpackage.hh3.a(ex0Var, "gads:nativeads:image:sample:pixels", "key", 1048576), yr.f)).intValue())) / 2);
        }
        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArr, 0, bArr.length, options);
        if (bitmapDecodeByteArray == null) {
            return new m01("Cannot decode image", kk1.a);
        }
        return new q01(bitmapDecodeByteArray);
    }
}
