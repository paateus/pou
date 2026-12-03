package defpackage;

import android.os.Build;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes.dex */
public abstract class tn3 {
    public static String b() {
        String str = Build.MANUFACTURER;
        String str2 = Build.MODEL;
        str2.getClass();
        str.getClass();
        if (as2.L(str2, str, false, 2, (Object) null)) {
            return str2;
        }
        return str + " " + str2;
    }
}
