package com.google.android.libraries.ads.mobile.sdk;

import ads_mobile_sdk.ag0;
import ads_mobile_sdk.aj0;
import ads_mobile_sdk.au;
import ads_mobile_sdk.bu;
import ads_mobile_sdk.cm1;
import ads_mobile_sdk.ee0;
import ads_mobile_sdk.eh3;
import ads_mobile_sdk.i01;
import ads_mobile_sdk.l43;
import ads_mobile_sdk.q01;
import ads_mobile_sdk.qh0;
import ads_mobile_sdk.ui0;
import ads_mobile_sdk.ul1;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.zg3;
import ads_mobile_sdk.zz0;
import android.content.Context;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerRequest;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.android.libraries.ads.mobile.sdk.common.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.common.VersionInfo;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconRequest;
import com.google.android.libraries.ads.mobile.sdk.iconad.IconSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.initialization.InitializationConfig;
import com.google.android.libraries.ads.mobile.sdk.initialization.OnAdapterInitializationCompleteListener;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeRequest;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeSignalRequest;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalError;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalGenerationResult;
import com.google.android.libraries.ads.mobile.sdk.signal.SignalRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialRequest;
import com.google.android.libraries.ads.mobile.sdk.swipeableinterstitial.SwipeableInterstitialSignalRequest;
import defpackage.ec3;
import defpackage.ku3;
import defpackage.sp3;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MobileAds {
    public static final Companion a = new Companion(0);
    public static final Object b = new Object();
    public static volatile boolean c;

    public static final RequestConfiguration c() {
        return a.c();
    }

    public static final void d(Context context, InitializationConfig initializationConfig, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener) {
        a.e(context, initializationConfig, onAdapterInitializationCompleteListener);
    }

    public static final void e(RequestConfiguration requestConfiguration) {
        a.f(requestConfiguration);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static eh3 a(SignalRequest signalRequest) {
            ui0 ui0Var;
            if (signalRequest instanceof BannerSignalRequest) {
                ec3.a.getClass();
                ee0 ee0Var = new ee0(((vf0) zz0.a()).c);
                ee0Var.f = (BannerRequest) signalRequest;
                ui0Var = ee0Var;
            } else if (signalRequest instanceof NativeSignalRequest) {
                ec3.a.getClass();
                qh0 qh0Var = new qh0(((vf0) zz0.a()).c);
                qh0Var.f = (NativeRequest) signalRequest;
                ui0Var = qh0Var;
            } else if (signalRequest instanceof IconSignalRequest) {
                ec3.a.getClass();
                ag0 ag0Var = new ag0(((vf0) zz0.a()).c);
                ag0Var.g = (IconRequest) signalRequest;
                IconSignalRequest iconSignalRequest = (IconSignalRequest) signalRequest;
                NativeSignalRequest.Builder builderA = new NativeSignalRequest.Builder(iconSignalRequest.E()).A(sv.e(NativeAd.NativeAdType.a));
                if (iconSignalRequest.c()) {
                    builderA.x();
                }
                builderA.z(iconSignalRequest.i());
                NativeSignalRequest nativeSignalRequestW = builderA.w();
                nativeSignalRequestW.getClass();
                ag0Var.f = nativeSignalRequestW;
                ui0Var = ag0Var;
            } else if (signalRequest instanceof SwipeableInterstitialSignalRequest) {
                ec3.a.getClass();
                aj0 aj0Var = new aj0(((vf0) zz0.a()).c);
                aj0Var.f = (SwipeableInterstitialRequest) signalRequest;
                ui0Var = aj0Var;
            } else {
                ec3.a.getClass();
                ui0Var = new ui0(((vf0) zz0.a()).c);
            }
            return ui0Var.a((BaseRequest) signalRequest).a(signalRequest).c().b().a().a();
        }

        /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Object b(SignalRequest signalRequest, r10 r10Var) {
            a aVar;
            Object q01Var;
            if (r10Var instanceof a) {
                aVar = (a) r10Var;
                int i = aVar.x;
                if ((i & Integer.MIN_VALUE) != 0) {
                    aVar.x = i - Integer.MIN_VALUE;
                } else {
                    aVar = new a(this, r10Var);
                }
            }
            Object obj = aVar.v;
            Object objF = xz0.f();
            int i2 = aVar.x;
            if (i2 == 0) {
                n32.b(obj);
                ec3.a.getClass();
                ((cm1) ((vf0) zz0.a()).q3.get()).getClass();
                signalRequest.getClass();
                if (signalRequest instanceof NativeSignalRequest) {
                    NativeSignalRequest nativeSignalRequest = (NativeSignalRequest) signalRequest;
                    List listH = nativeSignalRequest.h();
                    q01Var = listH.isEmpty() ? new q01(j03.a) : ku3.b(listH, nativeSignalRequest.b(), nativeSignalRequest.getAdSize(), null);
                } else {
                    q01Var = new q01(j03.a);
                }
                if (q01Var instanceof i01) {
                    return new SignalGenerationResult.Failure(new SignalError(SignalError.ErrorCode.c, sp3.a((i01) q01Var)));
                }
                cm1 cm1Var = (cm1) ((vf0) zz0.a()).q3.get();
                aVar.t = this;
                aVar.u = signalRequest;
                aVar.x = 1;
                Object objH0 = cm1Var.z.h0(aVar);
                if (objH0 != xz0.f()) {
                    objH0 = j03.a;
                }
                if (objH0 != objF) {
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
            signalRequest = aVar.u;
            this = aVar.t;
            n32.b(obj);
            this.getClass();
            eh3 eh3VarA = a(signalRequest);
            aVar.t = null;
            aVar.u = null;
            aVar.x = 2;
            Object objG = zn.g(eh3VarA.a.getCoroutineContext(), new zg3(eh3VarA, null), aVar);
            return objG == objF ? objF : objG;
        }

        public final RequestConfiguration c() {
            ec3.a.getClass();
            return ((l43) ((vf0) zz0.a()).J0.get()).a();
        }

        public final VersionInfo d() {
            bu buVar = au.a;
            return new VersionInfo(1, 5, 0);
        }

        public final void e(Context context, InitializationConfig initializationConfig, OnAdapterInitializationCompleteListener onAdapterInitializationCompleteListener) {
            context.getClass();
            initializationConfig.getClass();
            ec3.a.getClass();
            vf0 vf0Var = (vf0) zz0.a(context, initializationConfig, true);
            ((l43) vf0Var.J0.get()).a(initializationConfig.g());
            cm1 cm1Var = (cm1) vf0Var.q3.get();
            cm1Var.getClass();
            zn.f((a20) null, new ul1(cm1Var, onAdapterInitializationCompleteListener, null), 1, (Object) null);
            synchronized (MobileAds.b) {
                MobileAds.c = true;
                j03 j03Var = j03.a;
            }
        }

        public final void f(RequestConfiguration requestConfiguration) {
            requestConfiguration.getClass();
            ec3.a.getClass();
            ((l43) ((vf0) zz0.a()).J0.get()).a(requestConfiguration);
        }

        private Companion() {
        }
    }
}
