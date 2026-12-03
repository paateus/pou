package com.google.android.libraries.ads.mobile.sdk.nativead;

import com.google.android.libraries.ads.mobile.sdk.common.Ad;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface NativeAd extends Ad {

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NativeAdType {
        public static final NativeAdType a;
        public static final NativeAdType b;
        public static final NativeAdType c;
        public static final /* synthetic */ NativeAdType[] d;

        static {
            NativeAdType nativeAdType = new NativeAdType("NATIVE", 0);
            a = nativeAdType;
            NativeAdType nativeAdType2 = new NativeAdType("CUSTOM_NATIVE", 1);
            b = nativeAdType2;
            NativeAdType nativeAdType3 = new NativeAdType("BANNER", 2);
            c = nativeAdType3;
            NativeAdType[] nativeAdTypeArr = {nativeAdType, nativeAdType2, nativeAdType3};
            d = nativeAdTypeArr;
            jc0.a(nativeAdTypeArr);
        }

        public NativeAdType(String str, int i) {
        }

        public static NativeAdType[] values() {
            return (NativeAdType[]) d.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class NativeMediaAspectRatio {
        public static final NativeMediaAspectRatio a;
        public static final NativeMediaAspectRatio b;
        public static final NativeMediaAspectRatio c;
        public static final NativeMediaAspectRatio d;
        public static final NativeMediaAspectRatio e;
        public static final /* synthetic */ NativeMediaAspectRatio[] f;

        static {
            NativeMediaAspectRatio nativeMediaAspectRatio = new NativeMediaAspectRatio("UNKNOWN", 0);
            a = nativeMediaAspectRatio;
            NativeMediaAspectRatio nativeMediaAspectRatio2 = new NativeMediaAspectRatio("ANY", 1);
            b = nativeMediaAspectRatio2;
            NativeMediaAspectRatio nativeMediaAspectRatio3 = new NativeMediaAspectRatio("LANDSCAPE", 2);
            c = nativeMediaAspectRatio3;
            NativeMediaAspectRatio nativeMediaAspectRatio4 = new NativeMediaAspectRatio("PORTRAIT", 3);
            d = nativeMediaAspectRatio4;
            NativeMediaAspectRatio nativeMediaAspectRatio5 = new NativeMediaAspectRatio("SQUARE", 4);
            e = nativeMediaAspectRatio5;
            NativeMediaAspectRatio[] nativeMediaAspectRatioArr = {nativeMediaAspectRatio, nativeMediaAspectRatio2, nativeMediaAspectRatio3, nativeMediaAspectRatio4, nativeMediaAspectRatio5};
            f = nativeMediaAspectRatioArr;
            jc0.a(nativeMediaAspectRatioArr);
        }

        public NativeMediaAspectRatio(String str, int i) {
        }

        public static NativeMediaAspectRatio[] values() {
            return (NativeMediaAspectRatio[]) f.clone();
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class SwipeGestureDirection {
        public static final SwipeGestureDirection b;
        public static final SwipeGestureDirection c;
        public static final SwipeGestureDirection d;
        public static final SwipeGestureDirection e;
        public static final /* synthetic */ SwipeGestureDirection[] f;
        public final int a;

        static {
            SwipeGestureDirection swipeGestureDirection = new SwipeGestureDirection("RIGHT", 0, 1);
            b = swipeGestureDirection;
            SwipeGestureDirection swipeGestureDirection2 = new SwipeGestureDirection("LEFT", 1, 2);
            c = swipeGestureDirection2;
            SwipeGestureDirection swipeGestureDirection3 = new SwipeGestureDirection("UP", 2, 4);
            d = swipeGestureDirection3;
            SwipeGestureDirection swipeGestureDirection4 = new SwipeGestureDirection("DOWN", 3, 8);
            e = swipeGestureDirection4;
            SwipeGestureDirection[] swipeGestureDirectionArr = {swipeGestureDirection, swipeGestureDirection2, swipeGestureDirection3, swipeGestureDirection4};
            f = swipeGestureDirectionArr;
            jc0.a(swipeGestureDirectionArr);
        }

        public SwipeGestureDirection(String str, int i, int i2) {
            this.a = i2;
        }

        public static SwipeGestureDirection[] values() {
            return (SwipeGestureDirection[]) f.clone();
        }

        public final int d() {
            return this.a;
        }
    }
}
