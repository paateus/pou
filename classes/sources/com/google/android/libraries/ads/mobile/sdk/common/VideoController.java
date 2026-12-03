package com.google.android.libraries.ads.mobile.sdk.common;

import defpackage.kz3;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public interface VideoController {
    VideoLifecycleCallbacks getVideoLifecycleCallbacks();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface VideoLifecycleCallbacks extends kz3 {
        default void onVideoEnd() {
        }

        default void onVideoPause() {
        }

        default void onVideoPlay() {
        }

        default void onVideoStart() {
        }

        default void onVideoMute(boolean z) {
        }
    }
}
