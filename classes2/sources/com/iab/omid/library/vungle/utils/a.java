package com.iab.omid.library.vungle.utils;

import android.content.Context;
import com.iab.omid.library.vungle.adsession.DeviceCategory;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class a {
    private static Context a;
    private static volatile DeviceCategory b;

    public static DeviceCategory a() {
        if (b == null && a != null) {
            b();
        }
        return b == null ? DeviceCategory.OTHER : b;
    }

    private static synchronized void b() {
        if (a == null || b != null) {
            return;
        }
        try {
            b = a(a.getResources().getConfiguration().uiMode & 15);
        } catch (RuntimeException unused) {
        }
    }

    private static DeviceCategory a(int i) {
        return i != 1 ? i != 4 ? DeviceCategory.OTHER : DeviceCategory.CTV : DeviceCategory.MOBILE;
    }

    public static void a(Context context) {
        if (context != null) {
            Context applicationContext = context.getApplicationContext();
            a = applicationContext;
            if (applicationContext == null) {
                a = context;
            }
        }
        b = null;
    }
}
