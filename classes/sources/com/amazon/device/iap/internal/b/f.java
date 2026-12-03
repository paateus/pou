package com.amazon.device.iap.internal.b;

import com.amazon.android.framework.util.KiwiLogger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public class f implements com.amazon.device.iap.internal.a {
    private static KiwiLogger a = new KiwiLogger("In App Purchasing SDK - Production Mode");

    private static String c(String str, String str2) {
        return str + ": " + str2;
    }

    @Override // com.amazon.device.iap.internal.a
    public void a(String str, String str2) {
        a.trace(c(str, str2));
    }

    @Override // com.amazon.device.iap.internal.a
    public void b(String str, String str2) {
        a.error(c(str, str2));
    }

    @Override // com.amazon.device.iap.internal.a
    public boolean a() {
        return KiwiLogger.TRACE_ON;
    }

    @Override // com.amazon.device.iap.internal.a
    public boolean b() {
        return KiwiLogger.ERROR_ON;
    }
}
