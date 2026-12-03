package com.vungle.ads.internal.ui.view;

import android.app.Activity;
import com.vungle.ads.internal.util.t;
import com.vungle.ads.internal.util.u;
import defpackage.vz0;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class l extends com.vungle.ads.internal.util.b {
    public final /* synthetic */ m a;

    public l(m mVar) {
        this.a = mVar;
    }

    @Override // com.vungle.ads.internal.util.b
    public final void a(Activity activity) throws IllegalStateException {
        activity.getClass();
        WeakReference weakReference = this.a.f;
        if (vz0.a(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            boolean z = u.a;
            t.a("NativeAd-VideoContentView", "onActivityPaused and pause video");
            d videoView = this.a.getVideoView();
            if (videoView != null) {
                videoView.h();
            }
        }
    }

    @Override // com.vungle.ads.internal.util.b
    public final void b(Activity activity) throws IllegalStateException {
        activity.getClass();
        WeakReference weakReference = this.a.f;
        if (vz0.a(weakReference != null ? (Activity) weakReference.get() : null, activity)) {
            boolean z = u.a;
            t.a("NativeAd-VideoContentView", "onActivityResumed and try to play video");
            d videoView = this.a.getVideoView();
            if (videoView != null) {
                videoView.j();
            }
        }
    }
}
