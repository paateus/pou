package defpackage;

import java.io.IOException;
import java.net.Socket;
import java.net.SocketTimeoutException;
import java.util.logging.Level;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class qo2 extends rj {
    public final Socket m;

    public qo2(Socket socket) {
        socket.getClass();
        this.m = socket;
    }

    @Override // defpackage.rj
    public IOException v(IOException iOException) {
        SocketTimeoutException socketTimeoutException = new SocketTimeoutException("timeout");
        if (iOException != null) {
            socketTimeoutException.initCause(iOException);
        }
        return socketTimeoutException;
    }

    @Override // defpackage.rj
    public void z() throws IOException {
        try {
            this.m.close();
        } catch (AssertionError e) {
            if (!bm1.e(e)) {
                throw e;
            }
            cm1.a.log(Level.WARNING, "Failed to close timed out socket " + this.m, (Throwable) e);
        } catch (Exception e2) {
            cm1.a.log(Level.WARNING, "Failed to close timed out socket " + this.m, (Throwable) e2);
        }
    }
}
