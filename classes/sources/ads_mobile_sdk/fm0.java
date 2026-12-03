package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdValue;
import com.google.android.libraries.ads.mobile.sdk.common.FullScreenContentError;
import com.google.android.libraries.ads.mobile.sdk.common.OnAppEventListener;
import com.google.android.libraries.ads.mobile.sdk.interstitial.InterstitialAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.nativead.OnCustomClickListener;
import com.google.android.libraries.ads.mobile.sdk.pip.PictureInPictureAdEventCallback;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnAdMetadataChangedListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.OnUserEarnedRewardListener;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardItem;
import com.google.android.libraries.ads.mobile.sdk.rewarded.RewardedAdEventCallback;
import defpackage.bq3;
import defpackage.f44;
import defpackage.la4;
import java.util.List;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class fm0 implements defpackage.wd3, bq3, f44 {
    public final o20 a;
    public final ks3 b;
    public final g83 c;
    public AdEventCallback d;
    public OnAppEventListener e;
    public OnAdMetadataChangedListener f;
    public BannerAdEventCallback g;
    public InterstitialAdEventCallback h;
    public RewardedAdEventCallback i;
    public NativeAdEventCallback l;
    public PictureInPictureAdEventCallback m;
    public OnCustomClickListener n;
    public OnUserEarnedRewardListener o;
    public final ArrayBlockingQueue r;
    public final AtomicBoolean s;

    public fm0(o20 o20Var, ex0 ex0Var, ks3 ks3Var, g83 g83Var) {
        o20Var.getClass();
        ex0Var.getClass();
        ks3Var.getClass();
        g83Var.getClass();
        this.a = o20Var;
        this.b = ks3Var;
        this.c = g83Var;
        this.r = new ArrayBlockingQueue(ex0Var.q());
        this.s = new AtomicBoolean(true);
    }

    @Override // defpackage.wd3
    public final j03 a(String str, String str2, r10 r10Var) {
        if (!this.s.get()) {
            defpackage.wx3 wx3Var = o21.f;
            zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new bm0(null, this, str, str2), 3, (Object) null);
            return j03.a;
        }
        if (!this.r.offer(new defpackage.lo1(str, str2))) {
            f01.b("The queue for app events is full, dropping the new event.", null);
            g83 g83Var = this.c;
            s11 s11Var = s11.CUI_NAME_UNKNOWN;
            List listL = tv.l();
            ks3 ks3Var = this.b;
            if (hs3.c() == null) {
                tu2 tu2VarA = g83.a(g83Var, s11Var, listL, ks3Var);
                try {
                    xs3.a("App events queue overflow. name: " + str + ", data: " + str2, null, 6);
                    j03 j03Var = j03.a;
                    fu.a(tu2VarA, (Throwable) null);
                } catch (Throwable th) {
                    try {
                        tu2VarA.b(th);
                        if (th instanceof la4) {
                            throw th;
                        }
                        if (!(th instanceof dw2) && !(th instanceof CancellationException)) {
                            tu2VarA.a(th);
                        }
                        if (th instanceof dw2) {
                            throw new i21((dw2) th);
                        }
                        if (th instanceof CancellationException) {
                            throw new wz0(th);
                        }
                        if (th instanceof w01) {
                            throw th;
                        }
                        throw new b01(th);
                    } finally {
                    }
                }
            } else {
                rr3 rr3VarA = hs3.a(s11Var, tv.l(), true);
                try {
                    xs3.a("App events queue overflow. name: " + str + ", data: " + str2, null, 6);
                    j03 j03Var2 = j03.a;
                    fu.a(rr3VarA, (Throwable) null);
                } catch (Throwable th2) {
                    try {
                        rr3VarA.b(th2);
                        if (th2 instanceof la4) {
                            throw th2;
                        }
                        if (!(th2 instanceof dw2) && !(th2 instanceof CancellationException)) {
                            rr3VarA.a(th2);
                        }
                        if (th2 instanceof dw2) {
                            throw new i21((dw2) th2);
                        }
                        if (th2 instanceof CancellationException) {
                            throw new wz0(th2);
                        }
                        if (th2 instanceof w01) {
                            throw th2;
                        }
                        throw new b01(th2);
                    } finally {
                    }
                }
            }
        }
        return j03.a;
    }

    @Override // defpackage.wd3
    public final j03 f(r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new am0(this, null), 3, (Object) null);
        return j03.a;
    }

    public final OnCustomClickListener g() {
        OnCustomClickListener onCustomClickListener;
        synchronized (this) {
            onCustomClickListener = this.n;
        }
        return onCustomClickListener;
    }

    @Override // defpackage.wd3
    public final Object h(r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        Object objG = zn.g(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So), new rl0(this, null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    @Override // defpackage.wd3
    public final Object o(r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ql0(this, null), 3, (Object) null);
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object p(r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        Object objG = zn.g(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So), new yl0(this, null), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    @Override // defpackage.wd3
    public final Object r(r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new ul0(this, null), 3, (Object) null);
        return j03.a;
    }

    public final AdEventCallback f() {
        AdEventCallback adEventCallback;
        synchronized (this) {
            adEventCallback = this.d;
        }
        return adEventCallback;
    }

    @Override // defpackage.kz3
    public final boolean h() {
        return true;
    }

    public final void a(AdEventCallback adEventCallback) {
        synchronized (this) {
            this.d = adEventCallback;
            j03 j03Var = j03.a;
        }
    }

    public final void a(BannerAdEventCallback bannerAdEventCallback) {
        synchronized (this) {
            this.g = bannerAdEventCallback;
            a((AdEventCallback) bannerAdEventCallback);
            a((OnAppEventListener) bannerAdEventCallback);
            j03 j03Var = j03.a;
        }
    }

    public final void a(OnAdMetadataChangedListener onAdMetadataChangedListener) {
        synchronized (this) {
            this.f = onAdMetadataChangedListener;
            j03 j03Var = j03.a;
        }
    }

    public final void a(OnAppEventListener onAppEventListener) {
        synchronized (this) {
            this.e = onAppEventListener;
            j03 j03Var = j03.a;
        }
        o20 o20Var = this.a;
        cm0 cm0Var = new cm0(this, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(cm0Var, null), 2, (Object) null);
    }

    public final void a(PictureInPictureAdEventCallback pictureInPictureAdEventCallback) {
        synchronized (this) {
            this.m = pictureInPictureAdEventCallback;
            a((AdEventCallback) pictureInPictureAdEventCallback);
            a((OnAppEventListener) pictureInPictureAdEventCallback);
            j03 j03Var = j03.a;
        }
    }

    @Override // defpackage.wd3
    public final j03 a(String str, r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new dm0(null, this, str), 3, (Object) null);
        return j03.a;
    }

    @Override // defpackage.wd3
    public final Object a(FullScreenContentError fullScreenContentError, r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new sl0(null, this, fullScreenContentError), 3, (Object) null);
        return j03.a;
    }

    @Override // defpackage.wd3
    public final j03 a(AdValue adValue, r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        zn.d(p20.a(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So)), (a20) null, (s20) null, new xl0(null, this, adValue), 3, (Object) null);
        return j03.a;
    }

    @Override // defpackage.bq3
    public final Object a(RewardItem rewardItem, r10 r10Var) {
        defpackage.wx3 wx3Var = o21.f;
        Object objG = zn.g(rk1.b.plus(r10Var.getContext()).minusKey(rs3.b).minusKey(i20.Ro).minusKey(b21.So), new em0(null, this, rewardItem), r10Var);
        return objG == xz0.f() ? objG : j03.a;
    }

    @Override // defpackage.f44
    public final Object a(Bundle bundle, r10 r10Var) {
        Object objE = p20.e(new wl0(this, null), r10Var);
        return objE == xz0.f() ? objE : j03.a;
    }
}
