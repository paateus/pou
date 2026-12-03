package com.google.android.libraries.ads.mobile.sdk.pip;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PictureInPictureAdOptions {
    public final PictureInPictureAdPresentationScope a;
    public final PictureInPictureAdPosition b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Builder {
        public PictureInPictureAdPresentationScope a = PictureInPictureAdPresentationScope.a;
        public PictureInPictureAdPosition b = PictureInPictureAdPosition.a;

        public final PictureInPictureAdOptions a() {
            return new PictureInPictureAdOptions(this.a, this.b, 0);
        }

        public final Builder b(PictureInPictureAdPosition pictureInPictureAdPosition) {
            pictureInPictureAdPosition.getClass();
            this.b = pictureInPictureAdPosition;
            return this;
        }

        public final Builder c(PictureInPictureAdPresentationScope pictureInPictureAdPresentationScope) {
            pictureInPictureAdPresentationScope.getClass();
            this.a = pictureInPictureAdPresentationScope;
            return this;
        }
    }

    public PictureInPictureAdOptions(PictureInPictureAdPresentationScope pictureInPictureAdPresentationScope, PictureInPictureAdPosition pictureInPictureAdPosition) {
        this.a = pictureInPictureAdPresentationScope;
        this.b = pictureInPictureAdPosition;
    }

    public final PictureInPictureAdPosition a() {
        return this.b;
    }

    public final PictureInPictureAdPresentationScope b() {
        return this.a;
    }

    public /* synthetic */ PictureInPictureAdOptions(PictureInPictureAdPresentationScope pictureInPictureAdPresentationScope, PictureInPictureAdPosition pictureInPictureAdPosition, int i) {
        this(pictureInPictureAdPresentationScope, pictureInPictureAdPosition);
    }
}
