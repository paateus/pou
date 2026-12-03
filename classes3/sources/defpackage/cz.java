package defpackage;

import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.UnknownServiceException;
import java.security.cert.CertificateException;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLException;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class cz {
    public final List a;
    public int b;
    public boolean c;
    public boolean d;

    public cz(List list) {
        list.getClass();
        this.a = list;
    }

    public final bz a(SSLSocket sSLSocket) throws UnknownServiceException {
        bz bzVar;
        sSLSocket.getClass();
        int i = this.b;
        int size = this.a.size();
        while (true) {
            if (i >= size) {
                bzVar = null;
                break;
            }
            int i2 = i + 1;
            bzVar = (bz) this.a.get(i);
            if (bzVar.e(sSLSocket)) {
                this.b = i2;
                break;
            }
            i = i2;
        }
        if (bzVar != null) {
            this.c = c(sSLSocket);
            bzVar.c(sSLSocket, this.d);
            return bzVar;
        }
        StringBuilder sb = new StringBuilder("Unable to find acceptable protocols. isFallback=");
        sb.append(this.d);
        sb.append(", modes=");
        sb.append(this.a);
        String[] enabledProtocols = sSLSocket.getEnabledProtocols();
        enabledProtocols.getClass();
        String string = Arrays.toString(enabledProtocols);
        string.getClass();
        sb.append(", supported protocols=");
        sb.append(string);
        throw new UnknownServiceException(sb.toString());
    }

    public final boolean b(IOException iOException) {
        iOException.getClass();
        this.d = true;
        if (!this.c || (iOException instanceof ProtocolException) || (iOException instanceof InterruptedIOException)) {
            return false;
        }
        return (((iOException instanceof SSLHandshakeException) && (iOException.getCause() instanceof CertificateException)) || (iOException instanceof SSLPeerUnverifiedException) || !(iOException instanceof SSLException)) ? false : true;
    }

    public final boolean c(SSLSocket sSLSocket) {
        int i = this.b;
        int size = this.a.size();
        while (i < size) {
            int i2 = i + 1;
            if (((bz) this.a.get(i)).e(sSLSocket)) {
                return true;
            }
            i = i2;
        }
        return false;
    }
}
