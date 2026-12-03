package com.google.android.gms.common.util;

import android.content.Context;
import android.content.pm.PackageManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public final class DeviceProperties {
    public static Boolean a;
    public static Boolean b;
    public static Boolean c;
    public static Boolean d;

    private DeviceProperties() {
    }

    public static boolean a(Context context) {
        return g(context.getPackageManager());
    }

    public static boolean b(Context context) {
        return d(context.getPackageManager());
    }

    public static boolean c(Context context) {
        if (b(context) && !PlatformVersion.b()) {
            return true;
        }
        if (e(context)) {
            return !PlatformVersion.c() || PlatformVersion.f();
        }
        return false;
    }

    public static boolean d(PackageManager packageManager) {
        if (a == null) {
            a = Boolean.valueOf(packageManager.hasSystemFeature("android.hardware.type.watch"));
        }
        return a.booleanValue();
    }

    public static boolean e(Context context) {
        if (b == null) {
            b = Boolean.valueOf(context.getPackageManager().hasSystemFeature("cn.google"));
        }
        return b.booleanValue();
    }

    public static boolean f(Context context) {
        if (c == null) {
            c = Boolean.valueOf(PlatformVersion.c() ? context.getPackageManager().hasSystemFeature("android.hardware.type.embedded") : context.getPackageManager().hasSystemFeature("android.hardware.type.iot"));
        }
        return c.booleanValue();
    }

    public static boolean g(PackageManager packageManager) {
        if (d == null) {
            boolean z = false;
            if (PlatformVersion.c() && packageManager.hasSystemFeature("android.hardware.type.automotive")) {
                z = true;
            }
            d = Boolean.valueOf(z);
        }
        return d.booleanValue();
    }
}
