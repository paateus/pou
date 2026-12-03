package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.LoadAdError;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoadResult;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdLoaderCallback;
import defpackage.p04;
import defpackage.sd4;
import defpackage.wm3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class pm1 extends wm3 {
    public static final p04 b = new p04();
    public final NativeAdLoaderCallback a;

    public pm1(NativeAdLoaderCallback nativeAdLoaderCallback) {
        nativeAdLoaderCallback.getClass();
        this.a = nativeAdLoaderCallback;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    @Override // defpackage.wm3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final Object a(sd4 sd4Var, r10 r10Var) {
        om1 om1Var;
        NativeAdLoaderCallback nativeAdLoaderCallback;
        NativeAdLoadResult nativeAdSuccess;
        NativeAdLoadResult failure;
        if (r10Var instanceof om1) {
            om1Var = (om1) r10Var;
            int i = om1Var.d;
            if ((i & Integer.MIN_VALUE) != 0) {
                om1Var.d = i - Integer.MIN_VALUE;
            } else {
                om1Var = new om1(this, r10Var);
            }
        }
        Object objA = om1Var.b;
        Object objF = xz0.f();
        int i2 = om1Var.d;
        if (i2 == 0) {
            n32.b(objA);
            if (sd4Var instanceof wz1) {
                InternalNativeAd internalNativeAd = ((wz1) sd4Var).a;
                internalNativeAd.getClass();
                q02 q02Var = internalNativeAd.k().b;
                int i3 = q02Var == null ? -1 : defpackage.fx3.a[q02Var.ordinal()];
                if (i3 == 1) {
                    nativeAdSuccess = new NativeAdLoadResult.NativeAdSuccess(new l12(internalNativeAd));
                } else if (i3 != 2) {
                    failure = new NativeAdLoadResult.Failure(new LoadAdError(LoadAdError.ErrorCode.b, "Invalid native ad response.", null));
                    if (failure instanceof NativeAdLoadResult.NativeAdSuccess) {
                        boolean z = failure instanceof NativeAdLoadResult.CustomNativeAdSuccess;
                        NativeAdLoaderCallback nativeAdLoaderCallback2 = this.a;
                        if (z) {
                            nativeAdLoaderCallback2.b(((NativeAdLoadResult.CustomNativeAdSuccess) failure).a());
                        } else {
                            nativeAdLoaderCallback2.onAdFailedToLoad(new LoadAdError(LoadAdError.ErrorCode.b, "Invalid native ad response.", null));
                        }
                    } else {
                        this.a.d(((NativeAdLoadResult.NativeAdSuccess) failure).a());
                    }
                } else {
                    nativeAdSuccess = new NativeAdLoadResult.CustomNativeAdSuccess(new nc0(internalNativeAd));
                }
                failure = nativeAdSuccess;
                if (failure instanceof NativeAdLoadResult.NativeAdSuccess) {
                }
            } else if (sd4Var instanceof vz1) {
                nativeAdLoaderCallback = this.a;
                p04 p04Var = b;
                ck1 ck1Var = ((vz1) sd4Var).a;
                om1Var.a = nativeAdLoaderCallback;
                om1Var.d = 1;
                objA = p04Var.a(ck1Var, om1Var);
                if (objA == objF) {
                    return objF;
                }
            }
            return j03.a;
        }
        if (i2 != 1) {
            t72.a("call to 'resume' before 'invoke' with coroutine");
            return null;
        }
        nativeAdLoaderCallback = om1Var.a;
        n32.b(objA);
        nativeAdLoaderCallback.a(((NativeAdLoadResult.BannerAdSuccess) objA).a());
        return j03.a;
    }

    @Override // defpackage.wm3
    public final void a(LoadAdError loadAdError) {
        loadAdError.getClass();
        this.a.onAdFailedToLoad(loadAdError);
    }

    @Override // defpackage.wm3
    public final void a() {
        this.a.c();
    }
}
