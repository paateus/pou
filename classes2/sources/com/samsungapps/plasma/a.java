package com.samsungapps.plasma;

import android.util.Log;

/* loaded from: /content/classes2.dex */
final class a {
    static final int a = 2048;
    private static final String b = "Plasma";

    public static void a(String str, int i) {
        if (d.a) {
            int length = str.length();
            int i2 = 0;
            while (i2 < length) {
                int i3 = i2 + i;
                Log.d(b, i3 < length ? str.substring(i2, i3) : str.substring(i2, length));
                i2 = i3;
            }
        }
    }

    public static void b(String str) {
        Log.v(b, str);
    }

    public static void a(String str) {
        if (d.a) {
            Log.d(b, str);
        }
    }

    public static void a(Exception exc) {
        if (d.a) {
            Log.e(b, exc.getMessage(), exc);
        }
    }
}
