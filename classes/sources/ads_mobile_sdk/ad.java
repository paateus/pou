package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.banner.AdView;
import com.google.android.libraries.ads.mobile.sdk.banner.BannerAd;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class ad extends lt2 implements bn0 {
    public int a;
    public final /* synthetic */ AdLoadCallback b;
    public final /* synthetic */ BannerAd c;
    public final /* synthetic */ AdView d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(AdLoadCallback adLoadCallback, BannerAd bannerAd, AdView adView, r10 r10Var) {
        super(2, r10Var);
        this.b = adLoadCallback;
        this.c = bannerAd;
        this.d = adView;
    }

    public final r10 create(Object obj, r10 r10Var) {
        return new ad(this.b, this.c, this.d, r10Var);
    }

    public final Object invoke(Object obj, Object obj2) {
        return create((o20) obj, (r10) obj2).invokeSuspend(j03.a);
    }

    public final Object invokeSuspend(Object obj) {
        Object objF = xz0.f();
        int i = this.a;
        if (i == 0) {
            n32.b(obj);
            defpackage.ec3.a.getClass();
            a20 a20Var = (a20) ((vf0) zz0.a()).w.get();
            com.google.android.libraries.ads.mobile.sdk.banner.a aVar = new com.google.android.libraries.ads.mobile.sdk.banner.a(this.d, this.c, null);
            this.a = 1;
            if (zn.g(a20Var, aVar, this) == objF) {
                return objF;
            }
        } else {
            if (i != 1) {
                t72.a("call to 'resume' before 'invoke' with coroutine");
                return null;
            }
            n32.b(obj);
        }
        this.b.onAdLoaded(this.c);
        return j03.a;
    }
}
