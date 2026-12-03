package defpackage;

import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.GeneralSecurityException;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.Security;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ds1 {
    public static final a a;
    public static volatile ds1 b;
    public static final Logger c;

    static {
        a aVar = new a(null);
        a = aVar;
        b = aVar.f();
        c = Logger.getLogger(am1.class.getName());
    }

    public static /* synthetic */ void l(ds1 ds1Var, String str, int i, Throwable th, int i2, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: log");
            return;
        }
        if ((i2 & 2) != 0) {
            i = 4;
        }
        if ((i2 & 4) != 0) {
            th = null;
        }
        ds1Var.k(str, i, th);
    }

    public void b(SSLSocket sSLSocket) {
        sSLSocket.getClass();
    }

    public or c(X509TrustManager x509TrustManager) {
        x509TrustManager.getClass();
        return new sk(d(x509TrustManager));
    }

    public nx2 d(X509TrustManager x509TrustManager) {
        x509TrustManager.getClass();
        X509Certificate[] acceptedIssuers = x509TrustManager.getAcceptedIssuers();
        acceptedIssuers.getClass();
        return new tk((X509Certificate[]) Arrays.copyOf(acceptedIssuers, acceptedIssuers.length));
    }

    public void e(SSLSocket sSLSocket, String str, List list) {
        sSLSocket.getClass();
        list.getClass();
    }

    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.getClass();
        inetSocketAddress.getClass();
        socket.connect(inetSocketAddress, i);
    }

    public final String g() {
        return "OkHttp";
    }

    public String h(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return null;
    }

    public Object i(String str) {
        str.getClass();
        if (c.isLoggable(Level.FINE)) {
            return new Throwable(str);
        }
        return null;
    }

    public boolean j(String str) {
        str.getClass();
        return true;
    }

    public void k(String str, int i, Throwable th) {
        str.getClass();
        c.log(i == 5 ? Level.WARNING : Level.INFO, str, th);
    }

    public void m(String str, Object obj) {
        str.getClass();
        if (obj == null) {
            str = vz0.h(str, " To see where this was allocated, set the OkHttpClient logger level to FINE: Logger.getLogger(OkHttpClient.class.getName()).setLevel(Level.FINE);");
        }
        k(str, 5, (Throwable) obj);
    }

    public SSLContext n() throws NoSuchAlgorithmException {
        SSLContext sSLContext = SSLContext.getInstance("TLS");
        sSLContext.getClass();
        return sSLContext;
    }

    public SSLSocketFactory o(X509TrustManager x509TrustManager) throws KeyManagementException {
        x509TrustManager.getClass();
        try {
            SSLContext sSLContextN = n();
            sSLContextN.init(null, new TrustManager[]{x509TrustManager}, null);
            SSLSocketFactory socketFactory = sSLContextN.getSocketFactory();
            socketFactory.getClass();
            return socketFactory;
        } catch (GeneralSecurityException e) {
            ll3.a(vz0.h("No System TLS: ", e), e);
            return null;
        }
    }

    public X509TrustManager p() throws NoSuchAlgorithmException, KeyStoreException {
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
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

    public String toString() {
        return getClass().getSimpleName();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final List b(List list) {
            list.getClass();
            ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (((ny1) obj) != ny1.HTTP_1_0) {
                    arrayList.add(obj);
                }
            }
            ArrayList arrayList2 = new ArrayList(uv.w(arrayList, 10));
            int size = arrayList.size();
            int i = 0;
            while (i < size) {
                Object obj2 = arrayList.get(i);
                i++;
                arrayList2.add(((ny1) obj2).toString());
            }
            return arrayList2;
        }

        public final byte[] c(List list) {
            list.getClass();
            pn pnVar = new pn();
            for (String str : b(list)) {
                pnVar.writeByte(str.length());
                pnVar.d0(str);
            }
            return pnVar.I();
        }

        public final ds1 d() {
            gb.a.b();
            ds1 ds1VarA = p6.e.a();
            if (ds1VarA != null) {
                return ds1VarA;
            }
            ds1 ds1VarA2 = pb.f.a();
            ds1VarA2.getClass();
            return ds1VarA2;
        }

        public final ds1 e() {
            ym1 ym1VarA;
            bn bnVarA;
            ez ezVarB;
            if (j() && (ezVarB = ez.e.b()) != null) {
                return ezVarB;
            }
            if (i() && (bnVarA = bn.e.a()) != null) {
                return bnVarA;
            }
            if (k() && (ym1VarA = ym1.e.a()) != null) {
                return ym1VarA;
            }
            x11 x11VarA = x11.d.a();
            if (x11VarA != null) {
                return x11VarA;
            }
            ds1 ds1VarA = u11.i.a();
            return ds1VarA != null ? ds1VarA : new ds1();
        }

        public final ds1 f() {
            return h() ? d() : e();
        }

        public final ds1 g() {
            return ds1.b;
        }

        public final boolean h() {
            return vz0.a("Dalvik", System.getProperty("java.vm.name"));
        }

        public final boolean i() {
            return vz0.a("BC", Security.getProviders()[0].getName());
        }

        public final boolean j() {
            return vz0.a("Conscrypt", Security.getProviders()[0].getName());
        }

        public final boolean k() {
            return vz0.a("OpenJSSE", Security.getProviders()[0].getName());
        }

        public a() {
        }
    }
}
