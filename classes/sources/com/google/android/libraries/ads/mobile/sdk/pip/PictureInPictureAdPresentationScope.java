package com.google.android.libraries.ads.mobile.sdk.pip;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PictureInPictureAdPresentationScope {
    public static final PictureInPictureAdPresentationScope a;
    public static final PictureInPictureAdPresentationScope b;
    public static final /* synthetic */ PictureInPictureAdPresentationScope[] c;

    static {
        PictureInPictureAdPresentationScope pictureInPictureAdPresentationScope = new PictureInPictureAdPresentationScope("SCREEN", 0);
        a = pictureInPictureAdPresentationScope;
        PictureInPictureAdPresentationScope pictureInPictureAdPresentationScope2 = new PictureInPictureAdPresentationScope("APPLICATION", 1);
        b = pictureInPictureAdPresentationScope2;
        PictureInPictureAdPresentationScope[] pictureInPictureAdPresentationScopeArr = {pictureInPictureAdPresentationScope, pictureInPictureAdPresentationScope2};
        c = pictureInPictureAdPresentationScopeArr;
        jc0.a(pictureInPictureAdPresentationScopeArr);
    }

    public PictureInPictureAdPresentationScope(String str, int i) {
    }

    public static PictureInPictureAdPresentationScope[] values() {
        return (PictureInPictureAdPresentationScope[]) c.clone();
    }
}
