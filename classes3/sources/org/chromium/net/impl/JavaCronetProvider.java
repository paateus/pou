package org.chromium.net.impl;

import android.content.Context;
import java.util.Arrays;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class JavaCronetProvider extends CronetProvider {
    public JavaCronetProvider(Context context) {
        super(context);
    }

    public final boolean a() {
        if (!HttpEngineNativeProvider.a()) {
            return false;
        }
        return false;
    }

    public CronetEngine.Builder createBuilder() {
        return a() ? new HttpEngineNativeProvider(((CronetProvider) this).mContext).createBuilder() : new ExperimentalCronetEngine.Builder(new g(((CronetProvider) this).mContext));
    }

    public boolean equals(Object obj) {
        if (obj != this) {
            return (obj instanceof JavaCronetProvider) && ((CronetProvider) this).mContext.equals(((CronetProvider) ((JavaCronetProvider) obj)).mContext);
        }
        return true;
    }

    public String getName() {
        return "Fallback-Cronet-Provider";
    }

    public String getVersion() {
        return ImplVersion.getCronetVersion();
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{JavaCronetProvider.class, ((CronetProvider) this).mContext});
    }

    public boolean isEnabled() {
        return true;
    }
}
