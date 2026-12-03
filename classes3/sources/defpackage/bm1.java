package defpackage;

import java.io.File;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;

/* loaded from: /content/classes3.dex */
public abstract class bm1 {
    public static final jm2 a(File file) {
        return cm1.b(file);
    }

    public static final jm2 b() {
        return dm1.a();
    }

    public static final wn c(jm2 jm2Var) {
        return dm1.b(jm2Var);
    }

    public static final xn d(cp2 cp2Var) {
        return dm1.c(cp2Var);
    }

    public static final boolean e(AssertionError assertionError) {
        return cm1.c(assertionError);
    }

    public static final jm2 f(File file, boolean z) {
        return cm1.d(file, z);
    }

    public static final jm2 g(OutputStream outputStream) {
        return cm1.e(outputStream);
    }

    public static final jm2 h(Socket socket) {
        return cm1.f(socket);
    }

    public static final cp2 j(File file) {
        return cm1.h(file);
    }

    public static final cp2 k(InputStream inputStream) {
        return cm1.i(inputStream);
    }

    public static final cp2 l(Socket socket) {
        return cm1.j(socket);
    }
}
