package org.chromium.net.impl;

import android.content.Context;
import android.os.Build;
import android.util.Log;
import defpackage.t30;
import org.chromium.net.impl.b;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract class c {
    public static final String a = "c";
    public static b b;

    /* JADX WARN: Removed duplicated region for block: B:18:0x002a A[Catch: all -> 0x001c, TryCatch #1 {, blocks: (B:4:0x0003, B:6:0x0007, B:8:0x000d, B:10:0x0013, B:15:0x001f, B:16:0x0026, B:18:0x002a, B:19:0x0031, B:20:0x0033), top: B:26:0x0003, inners: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static b a(Context context, b.c cVar) {
        b bVar;
        synchronized (c.class) {
            if (b == null && Build.VERSION.SDK_INT >= 30 && d.c(context, cVar)) {
                try {
                    b = new t30(1);
                } catch (Exception e) {
                    Log.e(a, "Exception creating an instance of CronetLoggerImpl", e);
                }
                if (b == null) {
                }
                bVar = b;
            } else {
                if (b == null) {
                    b = new k();
                }
                bVar = b;
            }
        }
        return bVar;
    }
}
