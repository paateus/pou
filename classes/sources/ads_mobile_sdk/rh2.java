package ads_mobile_sdk;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.activity.ComponentActivity;
import com.google.android.gms.ads.RequestConfiguration;
import com.google.android.libraries.ads.mobile.sdk.R;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import com.google.android.libraries.ads.mobile.sdk.nativead.MediaView;
import com.google.android.libraries.ads.mobile.sdk.nativead.NativeAdView;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class rh2 extends defpackage.j04 {
    public final /* synthetic */ Context a;
    public final /* synthetic */ sh2 b;
    public final /* synthetic */ InternalNativeAd c;
    public final /* synthetic */ ImageView.ScaleType d;

    public rh2(Context context, sh2 sh2Var, InternalNativeAd internalNativeAd, ImageView.ScaleType scaleType) {
        this.a = context;
        this.b = sh2Var;
        this.c = internalNativeAd;
        this.d = scaleType;
    }

    @Override // defpackage.j04
    public final void a(ComponentActivity componentActivity, LinearLayout linearLayout) throws Resources.NotFoundException {
        componentActivity.getClass();
        linearLayout.getClass();
        NativeAdView nativeAdView = new NativeAdView(componentActivity);
        nativeAdView.setTag("ad_view_tag");
        nativeAdView.setLayoutParams(new LinearLayout.LayoutParams(-1, -1));
        linearLayout.setBackgroundColor(-1);
        linearLayout.addView(nativeAdView);
        LinearLayout linearLayout2 = new LinearLayout(componentActivity);
        linearLayout2.setTag("layout_tag");
        linearLayout2.setOrientation(1);
        linearLayout2.setBackgroundColor(-1);
        linearLayout2.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
        nativeAdView.addView(linearLayout2);
        Resources resources = this.a.getResources();
        if (resources == null) {
            return;
        }
        String string = resources.getString(R.string.i);
        string.getClass();
        linearLayout2.addView(sh2.a(this.b, componentActivity, string, "headline_header_tag"));
        String str = (String) this.c.k().d.get("headline");
        String str2 = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        if (str == null) {
            str = RequestConfiguration.MAX_AD_CONTENT_RATING_UNSPECIFIED;
        }
        View viewB = sh2.b(this.b, componentActivity, str, "headline_tag");
        nativeAdView.setHeadlineView(viewB);
        linearLayout2.addView(viewB);
        String string2 = resources.getString(R.string.h);
        string2.getClass();
        linearLayout2.addView(sh2.a(this.b, componentActivity, string2, "body_header_tag"));
        String str3 = (String) this.c.k().d.get("body");
        if (str3 != null) {
            str2 = str3;
        }
        View viewB2 = sh2.b(this.b, componentActivity, str2, "body_tag");
        nativeAdView.setBodyView(viewB2);
        linearLayout2.addView(viewB2);
        String string3 = resources.getString(R.string.j);
        string3.getClass();
        linearLayout2.addView(sh2.a(this.b, componentActivity, string3, "media_view_header_tag"));
        MediaView mediaView = new MediaView(componentActivity);
        mediaView.setTag("media_view_tag");
        mediaView.setImageScaleType(this.d);
        linearLayout2.addView(mediaView);
        nativeAdView.c(new l12(this.c), mediaView);
    }

    @Override // defpackage.vp3
    public final void onDestroy() {
        this.c.destroy();
    }
}
