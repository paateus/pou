package com.fyber.inneractive.sdk.external;

import com.fyber.inneractive.sdk.flow.v0;
import com.fyber.inneractive.sdk.flow.w0;
import com.fyber.inneractive.sdk.renderers.a0;
import java.lang.ref.WeakReference;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class InneractiveAdViewVideoContentController extends w0 {
    @Override // com.fyber.inneractive.sdk.flow.l0
    public boolean canControl(InneractiveAdSpot inneractiveAdSpot) {
        return inneractiveAdSpot.getAdContent() instanceof v0;
    }

    public void setControlledRenderer(a0 a0Var) {
        new WeakReference(a0Var);
    }

    public void pauseVideo() {
    }

    public void playVideo() {
    }
}
