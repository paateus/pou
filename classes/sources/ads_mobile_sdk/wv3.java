package ads_mobile_sdk;

import android.os.Bundle;
import android.view.View;
import com.google.android.gms.ads.formats.NativeAd;
import com.google.android.gms.ads.mediation.UnifiedNativeAdMapper;
import defpackage.c34;
import defpackage.k74;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class wv3 implements c34 {
    public final UnifiedNativeAdMapper a;
    public final String b;
    public final ArrayList c;
    public final String d;
    public final uv3 e;
    public final String f;
    public final String g;
    public final String h;
    public final String i;
    public final boolean j;
    public final View k;
    public final View l;
    public final Object m;
    public final Bundle n;
    public final boolean o;
    public final boolean p;
    public final float q;

    public wv3(UnifiedNativeAdMapper unifiedNativeAdMapper) {
        ArrayList arrayList;
        unifiedNativeAdMapper.getClass();
        this.a = unifiedNativeAdMapper;
        this.b = unifiedNativeAdMapper.getHeadline();
        List<NativeAd.Image> images = unifiedNativeAdMapper.getImages();
        if (images != null) {
            arrayList = new ArrayList(uv.w(images, 10));
            Iterator<T> it = images.iterator();
            while (it.hasNext()) {
                arrayList.add(new vv3((NativeAd.Image) it.next()));
            }
        } else {
            arrayList = null;
        }
        this.c = arrayList;
        this.d = this.a.getBody();
        NativeAd.Image icon = this.a.getIcon();
        this.e = icon != null ? new uv3(icon) : null;
        this.f = this.a.getCallToAction();
        this.g = this.a.getAdvertiser();
        this.a.getStarRating();
        this.h = this.a.getStore();
        this.i = this.a.getPrice();
        this.a.getVideoController();
        this.j = this.a.getHasVideoContent();
        NativeAd.AdChoicesInfo attributionInfo = this.a.getAttributionInfo();
        if (attributionInfo != null) {
            attributionInfo.getText();
            List<NativeAd.Image> images2 = attributionInfo.getImages();
            if (images2 != null) {
                ArrayList arrayList2 = new ArrayList(uv.w(images2, 10));
                Iterator<T> it2 = images2.iterator();
                while (it2.hasNext()) {
                    arrayList2.add(new tv3((NativeAd.Image) it2.next()));
                }
            }
        }
        this.k = this.a.getAdChoicesContent();
        this.l = this.a.getMediaView();
        this.m = this.a.getMediatedAd();
        this.n = this.a.getExtras();
        this.o = this.a.getOverrideImpressionRecording();
        this.p = this.a.getOverrideClickHandling();
        this.q = this.a.getMediaContentAspectRatio();
    }

    @Override // defpackage.c34
    public final void a(View view, Map map, Map map2) {
        view.getClass();
        map.getClass();
        map2.getClass();
        this.a.trackViews(view, map, map2);
    }

    @Override // defpackage.c34
    public final void b(View view) {
        view.getClass();
        this.a.untrackView(view);
    }

    @Override // defpackage.c34
    public final View c() {
        return this.k;
    }

    @Override // defpackage.c34
    public final boolean d() {
        return this.p;
    }

    @Override // defpackage.c34
    public final void destroy() {
        this.a.destroy();
    }

    @Override // defpackage.c34
    public final float e() {
        return this.q;
    }

    @Override // defpackage.c34
    public final ArrayList f() {
        return this.c;
    }

    @Override // defpackage.c34
    public final String getAdvertiser() {
        return this.g;
    }

    @Override // defpackage.c34
    public final String getBody() {
        return this.d;
    }

    @Override // defpackage.c34
    public final String getCallToAction() {
        return this.f;
    }

    @Override // defpackage.c34
    public final Bundle getExtras() {
        return this.n;
    }

    @Override // defpackage.c34
    public final boolean getHasVideoContent() {
        return this.j;
    }

    @Override // defpackage.c34
    public final String getHeadline() {
        return this.b;
    }

    @Override // defpackage.c34
    public final k74 getIcon() {
        return this.e;
    }

    @Override // defpackage.c34
    public final String getPrice() {
        return this.i;
    }

    @Override // defpackage.c34
    public final String getStore() {
        return this.h;
    }

    @Override // defpackage.c34
    public final void recordImpression() {
        this.a.recordImpression();
    }

    @Override // defpackage.c34
    public final boolean b() {
        return this.o;
    }

    @Override // defpackage.c34
    public final void a(View view) {
        view.getClass();
        this.a.handleClick(view);
    }

    @Override // defpackage.c34
    public final View a() {
        return this.l;
    }
}
