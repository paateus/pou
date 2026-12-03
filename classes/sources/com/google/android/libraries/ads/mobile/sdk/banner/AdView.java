package com.google.android.libraries.ads.mobile.sdk.banner;

import ads_mobile_sdk.bd;
import ads_mobile_sdk.cd;
import ads_mobile_sdk.cm1;
import ads_mobile_sdk.f01;
import ads_mobile_sdk.j53;
import ads_mobile_sdk.qo;
import ads_mobile_sdk.vf0;
import ads_mobile_sdk.xh0;
import ads_mobile_sdk.zz0;
import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.FrameLayout;
import com.google.android.libraries.ads.mobile.sdk.common.AdLoadCallback;
import com.google.android.libraries.ads.mobile.sdk.common.AdRequest;
import com.google.android.libraries.ads.mobile.sdk.common.BaseRequest;
import com.google.common.base.Splitter;
import defpackage.ec3;
import defpackage.kh3;
import defpackage.lj3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class AdView extends FrameLayout {
    public BannerAd a;
    public AdSize b;
    public zr c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdView(Context context) {
        super(context);
        context.getClass();
    }

    public static /* synthetic */ void b(AdView adView, BannerAd bannerAd) {
        Context context = adView.getContext();
        adView.c(bannerAd, context instanceof Activity ? (Activity) context : null);
    }

    public final void a() {
        zr zrVar = this.c;
        if (zrVar != null) {
            ec3.a.getClass();
            zn.d((o20) ((vf0) zz0.a()).u.get(), (a20) null, (s20) null, new cd(zrVar, null), 3, (Object) null);
        }
    }

    public final void c(BannerAd bannerAd, Activity activity) {
        removeAllViews();
        this.a = bannerAd;
        this.b = bannerAd.getAdSize();
        d();
        View view = activity == null ? bannerAd.getView() : bannerAd.getView(activity);
        ViewParent parent = view.getParent();
        if (parent instanceof ViewGroup) {
            String strB = bannerAd.getResponseInfo().b();
            Splitter splitter = f01.a;
            f01.c("Banner view provided from " + strB + " already has a parent view. Removing its old parent.", null);
            ((ViewGroup) parent).removeView(view);
        }
        addView(view);
    }

    public final void d() {
        AdSize adSize = this.b;
        if (this.a == null && adSize != null) {
            Context context = getContext();
            context.getClass();
            int iD = adSize.d();
            context.getClass();
            context.getClass();
            context.getResources().getDisplayMetrics().getClass();
            setMinimumHeight((int) Math.ceil(TypedValue.applyDimension(1, iD, r1)));
            Context context2 = getContext();
            context2.getClass();
            int iG = adSize.g();
            context2.getClass();
            context2.getClass();
            context2.getResources().getDisplayMetrics().getClass();
            setMinimumWidth((int) Math.ceil(TypedValue.applyDimension(1, iG, r1)));
        } else {
            setMinimumHeight(0);
            setMinimumWidth(0);
        }
        requestLayout();
    }

    public final void e() {
        BannerAd bannerAd = this.a;
        g();
        if (bannerAd != null) {
            bannerAd.destroy();
        }
    }

    public final void f(BannerAdRequest bannerAdRequest, AdLoadCallback adLoadCallback) {
        bannerAdRequest.getClass();
        adLoadCallback.getClass();
        a();
        bd bdVar = new bd(adLoadCallback, this);
        bannerAdRequest.getClass();
        ec3.a.getClass();
        cm1 cm1Var = (cm1) ((vf0) zz0.a()).q3.get();
        xh0 xh0Var = new xh0(((vf0) zz0.a()).c);
        xh0Var.d = j53.f;
        lj3 lj3VarA = ((kh3) ((kh3) ((kh3) ((kh3) xh0Var.a((AdRequest) bannerAdRequest)).a((BaseRequest) bannerAdRequest)).a((BannerRequest) bannerAdRequest).a(bannerAdRequest).b(false)).a(false)).a();
        cm1Var.a(new qo(lj3VarA, bdVar, this, true, null));
        this.c = lj3VarA.c();
    }

    public final BannerAd g() {
        BannerAd bannerAd = this.a;
        this.a = null;
        removeAllViews();
        a();
        d();
        return bannerAd;
    }

    public final BannerAd getBannerAd() {
        return this.a;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
    }
}
