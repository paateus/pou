package defpackage;

import android.net.ssl.SSLSockets;
import android.os.Build;
import java.io.IOException;
import java.util.List;
import javax.net.ssl.SSLParameters;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class s6 implements po2 {
    public static final a a = new a(null);

    @Override // defpackage.po2
    public boolean a(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return SSLSockets.isSupportedSocket(sSLSocket);
    }

    @Override // defpackage.po2
    public String b(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        String applicationProtocol = sSLSocket.getApplicationProtocol();
        if (applicationProtocol == null ? true : vz0.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.po2
    public void c(SSLSocket sSLSocket, String str, List list) throws IOException {
        sSLSocket.getClass();
        list.getClass();
        try {
            SSLSockets.setUseSessionTickets(sSLSocket, true);
            SSLParameters sSLParameters = sSLSocket.getSSLParameters();
            Object[] array = ds1.a.b(list).toArray(new String[0]);
            if (array == null) {
                throw new NullPointerException("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
            sSLParameters.setApplicationProtocols((String[]) array);
            sSLSocket.setSSLParameters(sSLParameters);
        } catch (IllegalArgumentException e) {
            throw new IOException("Android internal error", e);
        }
    }

    @Override // defpackage.po2
    public boolean isSupported() {
        return a.b();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final po2 a() {
            if (b()) {
                return new s6();
            }
            return null;
        }

        public final boolean b() {
            return ds1.a.h() && Build.VERSION.SDK_INT >= 29;
        }

        public a() {
        }
    }
}
