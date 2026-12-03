package defpackage;

import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class kg0 {
    public static final int a(String str) {
        int iC0;
        char c = File.separatorChar;
        int iC02 = es2.c0(str, c, 0, false, 4, null);
        if (iC02 == 0) {
            if (str.length() <= 1 || str.charAt(1) != c || (iC0 = es2.c0(str, c, 2, false, 4, null)) < 0) {
                return 1;
            }
            int iC03 = es2.c0(str, c, iC0 + 1, false, 4, null);
            return iC03 >= 0 ? iC03 + 1 : str.length();
        }
        if (iC02 > 0 && str.charAt(iC02 - 1) == ':') {
            return iC02 + 1;
        }
        if (iC02 == -1 && es2.U(str, ':', false, 2, null)) {
            return str.length();
        }
        return 0;
    }

    public static final boolean b(File file) {
        file.getClass();
        String path = file.getPath();
        path.getClass();
        return a(path) > 0;
    }
}
