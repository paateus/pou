package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.VideoOptions;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import defpackage.pf4;
import defpackage.z54;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class d32 implements z54 {
    public final o20 a;
    public final NativeRequest b;
    public final t22 c;
    public final BaseRequest d;
    public final o21 e;
    public final int f;

    public d32(o20 o20Var, NativeRequest nativeRequest, ex0 ex0Var, t22 t22Var, BaseRequest baseRequest, o21 o21Var, int i) {
        o20Var.getClass();
        nativeRequest.getClass();
        ex0Var.getClass();
        t22Var.getClass();
        baseRequest.getClass();
        o21Var.getClass();
        this.a = o20Var;
        this.b = nativeRequest;
        this.c = t22Var;
        this.d = baseRequest;
        this.e = o21Var;
        this.f = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(r10 r10Var) {
        b32 b32Var;
        String strS;
        long jA;
        Object objV;
        long j;
        d32 d32Var = this;
        if (r10Var instanceof b32) {
            b32Var = (b32) r10Var;
            int i = b32Var.g;
            if ((i & Integer.MIN_VALUE) != 0) {
                b32Var.g = i - Integer.MIN_VALUE;
            } else {
                b32Var = new b32(d32Var, r10Var);
            }
        }
        Object obj = b32Var.e;
        Object objF = xz0.f();
        int i2 = b32Var.g;
        if (i2 == 0) {
            n32.b(obj);
            strS = d32Var.d.s();
            if (strS == null) {
                return null;
            }
            jA = d32Var.e.a();
            t22 t22Var = d32Var.c;
            b32Var.a = d32Var;
            b32Var.b = strS;
            b32Var.c = jA;
            b32Var.d = jA;
            b32Var.g = 1;
            objV = t22Var.v(b32Var);
            if (objV != objF) {
                j = jA;
            }
        }
        if (i2 != 1) {
            if (i2 == 2) {
                n32.b(obj);
                return obj;
            }
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        jA = b32Var.d;
        j = b32Var.c;
        String str = b32Var.b;
        d32 d32Var2 = b32Var.a;
        n32.b(obj);
        strS = str;
        d32Var = d32Var2;
        objV = obj;
        if (jA == ((Number) objV).longValue()) {
            t22 t22Var2 = d32Var.c;
            b32Var.a = null;
            b32Var.b = null;
            b32Var.g = 2;
            Object objB = t22Var2.b(strS, b32Var);
            return objB == objF ? objF : objB;
        }
        o20 o20Var = d32Var.a;
        c32 c32Var = new c32(d32Var, j, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(c32Var, null), 2, (Object) null);
        return null;
    }

    @Override // defpackage.z54
    public final y11 f() {
        return y11.NATIVE_AD;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x0017  */
    @Override // defpackage.z54
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object s(r10 r10Var) {
        a32 a32Var;
        Boolean boolA;
        List list;
        Integer num;
        Integer num2;
        String str;
        Boolean bool;
        ArrayList arrayList;
        Boolean bool2;
        Integer num3;
        VideoOptions videoOptions;
        Boolean bool3;
        d32 d32Var = this;
        if (r10Var instanceof a32) {
            a32Var = (a32) r10Var;
            int i = a32Var.o;
            if ((i & Integer.MIN_VALUE) != 0) {
                a32Var.o = i - Integer.MIN_VALUE;
            } else {
                a32Var = new a32(d32Var, r10Var);
            }
        }
        Object obj = a32Var.m;
        Object objF = xz0.f();
        int i2 = a32Var.o;
        if (i2 == 0) {
            n32.b(obj);
            NativeRequest nativeRequest = d32Var.b;
            String lowerCase = nativeRequest.getMediaAspectRatio().name().toLowerCase(Locale.ROOT);
            lowerCase.getClass();
            String str2 = nativeRequest.getMediaAspectRatio() != NativeAd.NativeMediaAspectRatio.a ? lowerCase : null;
            Integer numC = fn.c(3);
            List<NativeAd.NativeAdType> listH = nativeRequest.h();
            ArrayList arrayList2 = new ArrayList();
            for (NativeAd.NativeAdType nativeAdType : listH) {
                nativeAdType.getClass();
                int i3 = pf4.a[nativeAdType.ordinal()];
                String str3 = i3 != 1 ? i3 != 2 ? null : "6" : "3";
                if (str3 != null) {
                    arrayList2.add(str3);
                }
            }
            List listB = nativeRequest.b();
            Boolean boolA2 = fn.a(true);
            Boolean boolA3 = fn.a(nativeRequest.k());
            NativeAd.SwipeGestureDirection swipeGestureDirectionE = nativeRequest.e();
            Integer numC2 = swipeGestureDirectionE != null ? fn.c(swipeGestureDirectionE.d()) : null;
            boolA = nativeRequest.e() != null ? fn.a(nativeRequest.n()) : null;
            VideoOptions videoOptionsG = nativeRequest.g();
            Boolean boolA4 = fn.a(nativeRequest.c());
            Integer numC3 = fn.c(nativeRequest.i().d());
            a32Var.a = d32Var;
            a32Var.b = numC;
            a32Var.c = arrayList2;
            a32Var.d = numC2;
            a32Var.e = boolA3;
            a32Var.f = str2;
            a32Var.g = boolA2;
            a32Var.h = listB;
            a32Var.i = boolA;
            a32Var.j = numC3;
            a32Var.k = boolA4;
            a32Var.l = videoOptionsG;
            a32Var.o = 1;
            Object objA = d32Var.a(a32Var);
            if (objA == objF) {
                return objF;
            }
            String str4 = str2;
            list = listB;
            num = numC;
            num2 = numC2;
            str = str4;
            bool = boolA2;
            arrayList = arrayList2;
            bool2 = boolA3;
            num3 = numC3;
            obj = objA;
            videoOptions = videoOptionsG;
            bool3 = boolA4;
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            VideoOptions videoOptions2 = a32Var.l;
            Boolean bool4 = a32Var.k;
            Integer num4 = a32Var.j;
            boolA = a32Var.i;
            List list2 = a32Var.h;
            Boolean bool5 = a32Var.g;
            String str5 = a32Var.f;
            Boolean bool6 = a32Var.e;
            Integer num5 = a32Var.d;
            ArrayList arrayList3 = a32Var.c;
            Integer num6 = a32Var.b;
            d32 d32Var2 = a32Var.a;
            n32.b(obj);
            list = list2;
            num = num6;
            num2 = num5;
            str = str5;
            bool = bool5;
            arrayList = arrayList3;
            bool2 = bool6;
            videoOptions = videoOptions2;
            d32Var = d32Var2;
            bool3 = bool4;
            num3 = num4;
        }
        Boolean bool7 = boolA;
        Boolean bool8 = (Boolean) obj;
        Integer numC4 = fn.c(d32Var.f);
        return new q01(new y22(num, arrayList, list, bool, str, bool2, num2, bool7, videoOptions, bool3, num3, bool8, numC4.intValue() > 1 ? numC4 : null));
    }
}
