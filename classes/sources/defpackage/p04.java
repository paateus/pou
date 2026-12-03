package defpackage;

import ads_mobile_sdk.ck1;
import ads_mobile_sdk.di1;
import ads_mobile_sdk.mm1;
import ads_mobile_sdk.o53;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.wo;
import ads_mobile_sdk.zz0;
import android.content.Context;
import android.os.Looper;
import com.google.android.libraries.ads.mobile.sdk.banner.AdSize;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoadResult;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class p04 {
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(ck1 ck1Var, r10 r10Var) {
        mm1 mm1Var;
        if (r10Var instanceof mm1) {
            mm1Var = (mm1) r10Var;
            int i = mm1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                mm1Var.d = i - Integer.MIN_VALUE;
            } else {
                mm1Var = new mm1(this, r10Var);
            }
        }
        Object objG = mm1Var.b;
        Object objF = xz0.f();
        int i2 = mm1Var.d;
        if (i2 == 0) {
            n32.b(objG);
            ec3.a.getClass();
            a20 a20Var = (a20) ((vf0) zz0.a()).w.get();
            mm1Var.a = ck1Var;
            mm1Var.d = 1;
            if (vz0.a(Looper.getMainLooper(), Looper.myLooper())) {
                AdSize adSizeM = ck1Var.m();
                Context context = ck1Var.n.getContext();
                context.getClass();
                o53 o53Var = new o53(context, adSizeM);
                o53Var.addView(ck1Var.n);
                objG = o53Var;
            } else {
                objG = zn.g(a20Var, new di1(ck1Var, null), mm1Var);
            }
            if (objG == objF) {
                return objF;
            }
        } else {
            if (i2 != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            ck1Var = mm1Var.a;
            n32.b(objG);
        }
        return new NativeAdLoadResult.BannerAdSuccess(new wo(ck1Var, (o53) objG));
    }
}
