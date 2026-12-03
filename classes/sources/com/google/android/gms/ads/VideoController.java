package com.google.android.gms.ads;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class VideoController {
    public static final Companion Companion = new Companion(0);
    public static final int PLAYBACK_STATE_ENDED = 3;
    public static final int PLAYBACK_STATE_PAUSED = 2;
    public static final int PLAYBACK_STATE_PLAYING = 1;
    public static final int PLAYBACK_STATE_READY = 5;
    public static final int PLAYBACK_STATE_UNKNOWN = 0;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    @Retention(RetentionPolicy.RUNTIME)
    public @interface PlaybackState {
    }

    public final float getVideoCurrentTime() {
        return 0.0f;
    }

    public final float getVideoDuration() {
        return 0.0f;
    }

    public final boolean hasVideoContent() {
        return false;
    }

    public final boolean isClickToExpandEnabled() {
        return false;
    }

    public final boolean isCustomControlsEnabled() {
        return false;
    }

    public final boolean isMuted() {
        return false;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class Companion {
        public /* synthetic */ Companion(int i) {
            this();
        }

        private Companion() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static abstract class VideoLifecycleCallbacks {
        public final void onVideoEnd() {
        }

        public final void onVideoPause() {
        }

        public final void onVideoPlay() {
        }

        public final void onVideoStart() {
        }

        public final void onVideoMute(boolean z) {
        }
    }

    public final void pause() {
    }

    public final void play() {
    }

    public final void stop() {
    }

    public final void mute(boolean z) {
    }
}
