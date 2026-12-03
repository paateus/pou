package com.fyber.inneractive.sdk.flow;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.fyber.inneractive.sdk.external.MediaView;
import com.fyber.inneractive.sdk.external.NativeAdContent;
import com.fyber.inneractive.sdk.util.IAlog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class y0 extends z implements NativeAdContent, com.fyber.inneractive.sdk.flow.nativead.u {
    public String h;
    public String i;
    public String j;
    public String k;
    public String l;
    public Uri m;
    public Uri n;
    public MediaView o;
    public Float p;
    public Float q;
    public final ArrayList r;
    public com.fyber.inneractive.sdk.flow.nativead.r s;
    public v0 t;
    public final HashMap u;
    public com.fyber.inneractive.sdk.flow.nativead.j v;
    public com.fyber.inneractive.sdk.flow.nativead.a w;
    public final ArrayList x;
    public final ArrayList y;

    public y0(com.fyber.inneractive.sdk.config.x0 x0Var, com.fyber.inneractive.sdk.config.global.r rVar) {
        super(x0Var, rVar);
        this.r = new ArrayList();
        this.u = new HashMap();
        this.x = new ArrayList();
        this.y = new ArrayList();
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0082  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void b(String str) {
        com.fyber.inneractive.sdk.util.g gVar;
        if (str == null || str.trim().isEmpty()) {
            str = NativeAdContent.ViewTag.OTHER;
        }
        IAlog.c("%s : handleClick(): %s", "y0", str);
        if (this.v != null) {
            switch (str.hashCode()) {
                case -1884772963:
                    if (!str.equals(NativeAdContent.ViewTag.RATING)) {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE;
                        break;
                    } else {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_RATING;
                        break;
                    }
                case -1840402880:
                    if (str.equals(NativeAdContent.ViewTag.MEDIA_VIEW)) {
                        if (!isVideoAd()) {
                            gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_IMAGE;
                            break;
                        } else {
                            gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_VIDEO;
                            break;
                        }
                    }
                    break;
                case 67056:
                    if (str.equals(NativeAdContent.ViewTag.CTA)) {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE_CTA;
                        break;
                    }
                    break;
                case 2241657:
                    if (str.equals(NativeAdContent.ViewTag.AD_ICON)) {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_ICON;
                        break;
                    }
                    break;
                case 2521314:
                    if (str.equals(NativeAdContent.ViewTag.ROOT)) {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_ROOT;
                        break;
                    }
                    break;
                case 75532016:
                    str.equals(NativeAdContent.ViewTag.OTHER);
                    gVar = com.fyber.inneractive.sdk.util.g.NATIVE;
                    break;
                case 79833656:
                    if (str.equals(NativeAdContent.ViewTag.AD_TITLE)) {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_TITLE;
                        break;
                    }
                    break;
                case 428414940:
                    if (str.equals(NativeAdContent.ViewTag.AD_DESCRIPTION)) {
                        gVar = com.fyber.inneractive.sdk.util.g.NATIVE_AD_DESCRIPTION;
                        break;
                    }
                    break;
            }
            com.fyber.inneractive.sdk.flow.nativead.i iVar = (com.fyber.inneractive.sdk.flow.nativead.i) this.u.get(str);
            com.fyber.inneractive.sdk.flow.nativead.j jVar = this.v;
            if (iVar == null) {
                iVar = jVar.a;
            }
            if (iVar == null) {
                jVar.getClass();
                IAlog.a("%s : No active link (no root and object related links), origin: %s", com.fyber.inneractive.sdk.flow.nativead.j.d, gVar);
            } else {
                com.fyber.inneractive.sdk.flow.nativead.p pVar = jVar.c;
                pVar.getClass();
                com.fyber.inneractive.sdk.util.r.a.execute(new com.fyber.inneractive.sdk.flow.nativead.m(pVar, iVar, false, gVar));
            }
        }
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final void bindMediaView(MediaView mediaView) {
        this.o = mediaView;
        com.fyber.inneractive.sdk.flow.nativead.a aVar = this.w;
        if (aVar != null) {
            aVar.bind(mediaView);
        }
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final boolean c() {
        return (this.n == null && this.o == null) ? false : true;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public final void destroy() {
        v0 v0Var = this.t;
        if (v0Var != null) {
            v0Var.destroy();
            this.t = null;
        }
        com.fyber.inneractive.sdk.flow.nativead.j jVar = this.v;
        if (jVar != null) {
            jVar.b = null;
            jVar.c.a = null;
            this.v = null;
        }
        if (this.w != null) {
            this.w = null;
        }
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        int i2 = 0;
        while (i2 < size) {
            Object obj = arrayList.get(i2);
            i2++;
            View view = (View) obj;
            if (view != null) {
                view.setOnClickListener(null);
            }
        }
        ArrayList arrayList2 = this.r;
        int size2 = arrayList2.size();
        while (i < size2) {
            Object obj2 = arrayList2.get(i);
            i++;
            View view2 = (View) obj2;
            if (view2 != null) {
                view2.setOnTouchListener(null);
            }
        }
        this.s = null;
        this.r.clear();
        this.l = null;
        this.p = null;
        this.m = null;
        this.h = null;
        this.n = null;
        this.o = null;
        this.i = null;
        this.k = null;
        this.j = null;
        this.q = null;
        this.u.clear();
        this.x.clear();
        this.y.clear();
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdCallToAction() {
        return this.j;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdDescription() {
        return this.i;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdTitle() {
        return this.h;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getAdvertiserName() {
        return this.k;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final Uri getAppIcon() {
        return this.m;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final Float getMediaAspectRatio() {
        return this.q;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final MediaView getMediaView() {
        return this.o;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final String getPrice() {
        return this.l;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final Float getRating() {
        return this.p;
    }

    @Override // com.fyber.inneractive.sdk.flow.z
    public boolean isVideoAd() {
        return this.t != null;
    }

    @Override // com.fyber.inneractive.sdk.external.NativeAdContent
    public final void registerViewsForInteraction(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, Collection collection) {
        this.r.clear();
        if (collection != null) {
            this.r.addAll(collection);
        }
        if (viewGroup != null && !this.r.contains(viewGroup)) {
            this.r.add(viewGroup);
        }
        if (mediaView != null && !this.r.contains(mediaView)) {
            this.r.add(mediaView);
        }
        if (imageView != null && !this.r.contains(imageView)) {
            this.r.add(imageView);
        }
        MediaView mediaView2 = this.o;
        if (mediaView2 == null || mediaView2.getContext() == null) {
            IAlog.b("%sCould not attach NativeAdViewGestureDetector, MediaView or its context are null", "y0");
            return;
        }
        this.s = new com.fyber.inneractive.sdk.flow.nativead.r(this.o.getContext(), this);
        ArrayList arrayList = this.r;
        int size = arrayList.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList.get(i);
            i++;
            View view = (View) obj;
            if (view != null) {
                view.setOnTouchListener(this.s);
            }
        }
    }
}
