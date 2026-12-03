package ads_mobile_sdk;

import android.content.Context;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class sd2 {
    public static Context a;
    public static volatile int b;

    public static int a() {
        if (b == 0 && a != null) {
            synchronized (sd2.class) {
                if (a != null && b == 0) {
                    try {
                        int i = a.getResources().getConfiguration().uiMode & 15;
                        int i2 = 1;
                        if (i == 1) {
                            i2 = 2;
                        } else if (i != 4) {
                            i2 = 3;
                        }
                        b = i2;
                    } catch (RuntimeException unused) {
                    }
                }
            }
        }
        if (b == 0) {
            return 3;
        }
        return b;
    }
}
