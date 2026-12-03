package com.google.android.libraries.ads.mobile.sdk.pip;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class PictureInPictureAdPosition {
    public static final PictureInPictureAdPosition a;
    public static final PictureInPictureAdPosition b;
    public static final PictureInPictureAdPosition c;
    public static final PictureInPictureAdPosition d;
    public static final PictureInPictureAdPosition e;
    public static final /* synthetic */ PictureInPictureAdPosition[] f;

    static {
        PictureInPictureAdPosition pictureInPictureAdPosition = new PictureInPictureAdPosition("DEFAULT", 0);
        a = pictureInPictureAdPosition;
        PictureInPictureAdPosition pictureInPictureAdPosition2 = new PictureInPictureAdPosition("BOTTOM_RIGHT", 1);
        b = pictureInPictureAdPosition2;
        PictureInPictureAdPosition pictureInPictureAdPosition3 = new PictureInPictureAdPosition("BOTTOM_LEFT", 2);
        c = pictureInPictureAdPosition3;
        PictureInPictureAdPosition pictureInPictureAdPosition4 = new PictureInPictureAdPosition("TOP_LEFT", 3);
        d = pictureInPictureAdPosition4;
        PictureInPictureAdPosition pictureInPictureAdPosition5 = new PictureInPictureAdPosition("TOP_RIGHT", 4);
        e = pictureInPictureAdPosition5;
        PictureInPictureAdPosition[] pictureInPictureAdPositionArr = {pictureInPictureAdPosition, pictureInPictureAdPosition2, pictureInPictureAdPosition3, pictureInPictureAdPosition4, pictureInPictureAdPosition5};
        f = pictureInPictureAdPositionArr;
        jc0.a(pictureInPictureAdPositionArr);
    }

    public PictureInPictureAdPosition(String str, int i) {
    }

    public static PictureInPictureAdPosition[] values() {
        return (PictureInPictureAdPosition[]) f.clone();
    }
}
