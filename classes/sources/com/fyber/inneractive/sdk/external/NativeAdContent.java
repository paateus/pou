package com.fyber.inneractive.sdk.external;

import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import java.util.Collection;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface NativeAdContent {

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class ViewTag {
        public static final String AD_DESCRIPTION = "DESCRIPTION";
        public static final String AD_ICON = "ICON";
        public static final String AD_TITLE = "TITLE";
        public static final String CTA = "CTA";
        public static final String MEDIA_VIEW = "MEDIA_VIEW";
        public static final String OTHER = "OTHER";
        public static final String RATING = "RATING";
        public static final String ROOT = "ROOT";
    }

    void bindMediaView(MediaView mediaView);

    void destroy();

    String getAdCallToAction();

    String getAdDescription();

    String getAdTitle();

    String getAdvertiserName();

    Uri getAppIcon();

    Float getMediaAspectRatio();

    MediaView getMediaView();

    String getPrice();

    Float getRating();

    void registerViewsForInteraction(ViewGroup viewGroup, MediaView mediaView, ImageView imageView, Collection<View> collection);
}
