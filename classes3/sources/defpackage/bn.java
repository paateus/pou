package defpackage;

import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Provider;
import java.util.Arrays;
import java.util.List;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.bouncycastle.jsse.provider.BouncyCastleJsseProvider;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class bn extends ds1 {
    public static final a e;
    public static final boolean f;
    public final Provider d;

    static {
        a aVar = new a(null);
        e = aVar;
        boolean z = false;
        try {
            Class.forName("org.bouncycastle.jsse.provider.BouncyCastleJsseProvider", false, aVar.getClass().getClassLoader());
            z = true;
        } catch (ClassNotFoundException unused) {
        }
        f = z;
    }

    public bn() {
        this.d = new BouncyCastleJsseProvider();
    }

    @Override // defpackage.ds1
    public void e(SSLSocket sSLSocket, String str, List list) {
        sSLSocket.getClass();
        list.getClass();
        super.e(sSLSocket, str, list);
    }

    @Override // defpackage.ds1
    public String h(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return super.h(sSLSocket);
    }

    @Override // defpackage.ds1
    public SSLContext n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS", this.d);
        sSLContext.getClass();
        return sSLContext;
    }

    @Override // defpackage.ds1
    public X509TrustManager p() throws NoSuchAlgorithmException, KeyStoreException, NoSuchProviderException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance("PKIX", "BCJSSE");
        trustManagerFactory.init((KeyStore) null);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        trustManagers.getClass();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                if (trustManager != null) {
                    return (X509TrustManager) trustManager;
                }
                vo.a("null cannot be cast to non-null type javax.net.ssl.X509TrustManager");
                return null;
            }
        }
        String string = Arrays.toString(trustManagers);
        string.getClass();
        zl1.a(vz0.h("Unexpected default trust managers: ", string));
        return null;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final bn a() {
            d50 d50Var = null;
            if (b()) {
                return new bn(d50Var);
            }
            return null;
        }

        public final boolean b() {
            return bn.f;
        }

        public a() {
        }
    }

    public /* synthetic */ bn(d50 d50Var) {
        this();
    }
}
