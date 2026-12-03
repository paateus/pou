package ads_mobile_sdk;

import android.os.Bundle;
import com.google.android.libraries.ads.mobile.sdk.common.AdChoicesInfo;
import com.google.android.libraries.ads.mobile.sdk.common.Image;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAd;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class l12 extends eq implements NativeAd {
    public static final /* synthetic */ v61[] q = {sv3.a(l12.class, "adEventCallback", "getAdEventCallback()Lcom/google/android/libraries/ads/mobile/sdk/nativead/NativeAdEventCallback;", 0)};
    public final InternalNativeAd b;
    public final tn3 c;
    public final String d;
    public final Image e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final Double j;
    public final String k;
    public final String l;
    public final Image m;
    public final Bundle n;
    public final AdChoicesInfo o;
    public final su1 p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l12(InternalNativeAd internalNativeAd) {
        super(internalNativeAd);
        internalNativeAd.getClass();
        this.b = internalNativeAd;
        this.c = new tn3(new k12(this), null);
        this.d = (String) internalNativeAd.k().d.get("headline");
        km1 km1Var = internalNativeAd.k().f;
        this.e = km1Var != null ? km1Var.a() : null;
        this.f = (String) internalNativeAd.k().d.get("body");
        this.g = (String) internalNativeAd.k().d.get("call_to_action");
        this.h = (String) internalNativeAd.k().d.get("advertiser");
        this.i = (String) internalNativeAd.k().d.get("creative_summary");
        this.j = internalNativeAd.k().e;
        this.k = (String) internalNativeAd.k().d.get("store");
        this.l = (String) internalNativeAd.k().d.get("price");
        km1 km1Var2 = internalNativeAd.k().g;
        this.m = km1Var2 != null ? km1Var2.a() : null;
        this.n = internalNativeAd.k().r;
        ak1 ak1Var = internalNativeAd.k().h;
        this.o = ak1Var != null ? defpackage.ng3.a(ak1Var) : null;
        this.p = new su1(internalNativeAd);
        internalNativeAd.s();
        internalNativeAd.e();
    }
}
