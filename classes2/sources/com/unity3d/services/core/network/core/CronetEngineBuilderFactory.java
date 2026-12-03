package com.unity3d.services.core.network.core;

import android.content.Context;
import org.chromium.net.CronetEngine;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class CronetEngineBuilderFactory {
    public final CronetEngine.Builder createCronetEngineBuilder(Context context) {
        context.getClass();
        return new CronetEngine.Builder(context);
    }
}
