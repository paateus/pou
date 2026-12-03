package defpackage;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class eg0$a$a implements eg0 {
    public cp2 a(File file) {
        file.getClass();
        return bm1.j(file);
    }

    public jm2 b(File file) {
        file.getClass();
        try {
            return bm1.i(file, false, 1, (Object) null);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            return bm1.i(file, false, 1, (Object) null);
        }
    }

    public void c(File file) {
        file.getClass();
        File[] fileArrListFiles = file.listFiles();
        if (fileArrListFiles == null) {
            uq0.a(vz0.h("not a readable directory: ", file));
            return;
        }
        int length = fileArrListFiles.length;
        int i = 0;
        while (i < length) {
            File file2 = fileArrListFiles[i];
            i++;
            if (file2.isDirectory()) {
                c(file2);
            }
            if (!file2.delete()) {
                uq0.a(vz0.h("failed to delete ", file2));
                return;
            }
        }
    }

    public boolean d(File file) {
        file.getClass();
        return file.exists();
    }

    public void e(File file, File file2) throws IOException {
        file.getClass();
        file2.getClass();
        f(file2);
        if (file.renameTo(file2)) {
            return;
        }
        throw new IOException("failed to rename " + file + " to " + file2);
    }

    public void f(File file) {
        file.getClass();
        if (file.delete() || !file.exists()) {
            return;
        }
        uq0.a(vz0.h("failed to delete ", file));
    }

    public jm2 g(File file) {
        file.getClass();
        try {
            return bm1.a(file);
        } catch (FileNotFoundException unused) {
            file.getParentFile().mkdirs();
            return bm1.a(file);
        }
    }

    public long h(File file) {
        file.getClass();
        return file.length();
    }

    public String toString() {
        return "FileSystem.SYSTEM";
    }
}
