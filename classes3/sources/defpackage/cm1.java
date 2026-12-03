package defpackage;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.logging.Logger;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public abstract /* synthetic */ class cm1 {
    public static final Logger a = Logger.getLogger("okio.Okio");

    public static final jm2 b(File file) {
        file.getClass();
        return bm1.g(new FileOutputStream(file, true));
    }

    public static final boolean c(AssertionError assertionError) {
        assertionError.getClass();
        if (assertionError.getCause() != null) {
            String message = assertionError.getMessage();
            if (message != null ? es2.R(message, "getsockname failed", false, 2, (Object) null) : false) {
                return true;
            }
        }
        return false;
    }

    public static final jm2 d(File file, boolean z) {
        file.getClass();
        return bm1.g(new FileOutputStream(file, z));
    }

    public static final jm2 e(OutputStream outputStream) {
        outputStream.getClass();
        return new xn1(outputStream, new cw2());
    }

    public static final jm2 f(Socket socket) throws IOException {
        socket.getClass();
        qo2 qo2Var = new qo2(socket);
        OutputStream outputStream = socket.getOutputStream();
        outputStream.getClass();
        return qo2Var.x(new xn1(outputStream, qo2Var));
    }

    public static /* synthetic */ jm2 g(File file, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return bm1.f(file, z);
    }

    public static final cp2 h(File file) {
        file.getClass();
        return new gz0(new FileInputStream(file), cw2.e);
    }

    public static final cp2 i(InputStream inputStream) {
        inputStream.getClass();
        return new gz0(inputStream, new cw2());
    }

    public static final cp2 j(Socket socket) throws IOException {
        socket.getClass();
        qo2 qo2Var = new qo2(socket);
        InputStream inputStream = socket.getInputStream();
        inputStream.getClass();
        return qo2Var.y(new gz0(inputStream, qo2Var));
    }
}
