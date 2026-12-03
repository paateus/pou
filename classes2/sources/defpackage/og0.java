package defpackage;

import java.io.File;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class og0 extends ng0 {
    public static final File r(File file, File file2) {
        file.getClass();
        file2.getClass();
        if (kg0.b(file2)) {
            return file2;
        }
        String string = file.toString();
        string.getClass();
        if (string.length() != 0) {
            char c = File.separatorChar;
            if (!es2.U(string, c, false, 2, null)) {
                return new File(string + c + file2);
            }
        }
        return new File(string + file2);
    }

    public static File s(File file, String str) {
        file.getClass();
        str.getClass();
        return r(file, new File(str));
    }
}
