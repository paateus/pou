package org.chromium.net.impl;

import android.content.Context;
import android.net.http.HttpEngine;
import android.os.Build;
import defpackage.ba;
import defpackage.ww0;
import defpackage.xw0;
import org.chromium.net.CronetEngine;
import org.chromium.net.CronetProvider;
import org.chromium.net.ExperimentalCronetEngine;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class HttpEngineNativeProvider extends CronetProvider {
    public HttpEngineNativeProvider(Context context) {
        super(context);
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 30 && sk3.a(31) >= 7;
    }

    public CronetEngine.Builder createBuilder() {
        b72 b72VarA = b72.a("HttpEngineNativeProvider#createBuilder");
        try {
            xw0.a();
            ExperimentalCronetEngine.Builder builder = new ExperimentalCronetEngine.Builder(new ba(ww0.a(((CronetProvider) this).mContext)));
            if (b72VarA != null) {
                b72VarA.close();
            }
            return builder;
        } catch (Throwable th) {
            if (b72VarA != null) {
                try {
                    b72VarA.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    public String getName() {
        return "HttpEngine-Native-Provider";
    }

    public String getVersion() {
        return HttpEngine.getVersionString();
    }

    public boolean isEnabled() {
        return a();
    }
}
