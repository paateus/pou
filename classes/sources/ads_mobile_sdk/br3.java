package ads_mobile_sdk;

import com.google.android.libraries.ads.mobile.sdk.common.VideoController;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class br3 implements VideoController.VideoLifecycleCallbacks {
    public final s02 a;
    public final o20 b;

    public br3(s02 s02Var, o20 o20Var) {
        s02Var.getClass();
        o20Var.getClass();
        this.a = s02Var;
        this.b = o20Var;
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoEnd() {
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;
        VideoController videoController = this.a.m;
        if (videoController == null || (videoLifecycleCallbacks = videoController.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        o20 o20Var = this.b;
        uq3 uq3Var = new uq3(videoLifecycleCallbacks, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(uq3Var, null), 2, (Object) null);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoMute(boolean z) {
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;
        VideoController videoController = this.a.m;
        if (videoController == null || (videoLifecycleCallbacks = videoController.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        o20 o20Var = this.b;
        wq3 wq3Var = new wq3(videoLifecycleCallbacks, null, z);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(wq3Var, null), 2, (Object) null);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoPause() {
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;
        VideoController videoController = this.a.m;
        if (videoController == null || (videoLifecycleCallbacks = videoController.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        o20 o20Var = this.b;
        yq3 yq3Var = new yq3(videoLifecycleCallbacks, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(yq3Var, null), 2, (Object) null);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoPlay() {
        VideoController.VideoLifecycleCallbacks videoLifecycleCallbacks;
        VideoController videoController = this.a.m;
        if (videoController == null || (videoLifecycleCallbacks = videoController.getVideoLifecycleCallbacks()) == null) {
            return;
        }
        o20 o20Var = this.b;
        ar3 ar3Var = new ar3(videoLifecycleCallbacks, null);
        sb0 sb0Var = sb0.a;
        o20Var.getClass();
        sb0Var.getClass();
        zn.d(o20Var, sb0Var, (s20) null, new ws3(ar3Var, null), 2, (Object) null);
    }

    @Override // com.google.android.libraries.ads.mobile.sdk.common.VideoController.VideoLifecycleCallbacks
    public final void onVideoStart() {
    }
}
