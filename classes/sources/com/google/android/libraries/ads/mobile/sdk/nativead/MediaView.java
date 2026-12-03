package com.google.android.libraries.ads.mobile.sdk.nativead;

import ads_mobile_sdk.m32;
import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.google.android.libraries.ads.mobile.sdk.internal.nativead.InternalNativeAd;
import defpackage.ke3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class MediaView extends com.google.android.gms.ads.nativead.MediaView {
    public ImageView.ScaleType a;
    public MediaContent b;
    public ke3 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        context.getClass();
        attributeSet.getClass();
    }

    public final void a(m32 m32Var) {
        synchronized (this) {
            this.c = m32Var;
            j03 j03Var = j03.a;
        }
        ImageView.ScaleType scaleType = this.a;
        if (scaleType != null) {
            m32Var.a(scaleType);
        }
    }

    public final ImageView.ScaleType getImageScaleType() {
        return this.a;
    }

    public final MediaContent getMediaContent() {
        return this.b;
    }

    public final void setImageScaleType(ImageView.ScaleType scaleType) {
        ke3 ke3Var;
        this.a = scaleType;
        if (scaleType != null) {
            synchronized (this) {
                ke3Var = this.c;
            }
            if (ke3Var != null) {
                ((m32) ke3Var).a(scaleType);
            }
        }
    }

    public final void setMediaContent(MediaContent mediaContent) {
        InternalNativeAd internalNativeAdA;
        this.b = mediaContent;
        if (mediaContent == null || (internalNativeAdA = mediaContent.a()) == null) {
            return;
        }
        internalNativeAdA.d(this);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context) {
        super(context);
        context.getClass();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public MediaView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        context.getClass();
        attributeSet.getClass();
    }
}
