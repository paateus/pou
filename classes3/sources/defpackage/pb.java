package defpackage;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import defpackage.rp2;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.cert.TrustAnchor;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class pb extends ds1 {
    public static final a f = new a(null);
    public static final boolean g;
    public final List d;
    public final eu e;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b implements nx2 {
        public final X509TrustManager a;
        public final Method b;

        public b(X509TrustManager x509TrustManager, Method method) {
            x509TrustManager.getClass();
            method.getClass();
            this.a = x509TrustManager;
            this.b = method;
        }

        @Override // defpackage.nx2
        public X509Certificate a(X509Certificate x509Certificate) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            x509Certificate.getClass();
            try {
                Object objInvoke = this.b.invoke(this.a, x509Certificate);
                if (objInvoke != null) {
                    return ((TrustAnchor) objInvoke).getTrustedCert();
                }
                throw new NullPointerException("null cannot be cast to non-null type java.security.cert.TrustAnchor");
            } catch (IllegalAccessException e) {
                ll3.a("unable to get issues and signature", e);
                return null;
            } catch (InvocationTargetException unused) {
                return null;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof b)) {
                return false;
            }
            b bVar = (b) obj;
            return vz0.a(this.a, bVar.a) && vz0.a(this.b, bVar.b);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.b.hashCode();
        }

        public String toString() {
            return "CustomTrustRootIndex(trustManager=" + this.a + ", findByIssuerAndSignatureMethod=" + this.b + ')';
        }
    }

    static {
        boolean z = false;
        if (ds1.a.h() && Build.VERSION.SDK_INT < 30) {
            z = true;
        }
        g = z;
    }

    public pb() {
        List listQ = tv.q(new po2[]{rp2.a.b(rp2.j, null, 1, null), new q50(tb.f.d()), new q50(fz.a.a()), new q50(cn.a.a())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((po2) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
        this.e = eu.d.a();
    }

    @Override // defpackage.ds1
    public or c(X509TrustManager x509TrustManager) {
        x509TrustManager.getClass();
        t7 t7VarA = t7.d.a(x509TrustManager);
        return t7VarA == null ? super.c(x509TrustManager) : t7VarA;
    }

    @Override // defpackage.ds1
    public nx2 d(X509TrustManager x509TrustManager) throws NoSuchMethodException, SecurityException {
        x509TrustManager.getClass();
        try {
            Method declaredMethod = x509TrustManager.getClass().getDeclaredMethod("findTrustAnchorByIssuerAndSignature", X509Certificate.class);
            declaredMethod.setAccessible(true);
            return new b(x509TrustManager, declaredMethod);
        } catch (NoSuchMethodException unused) {
            return super.d(x509TrustManager);
        }
    }

    @Override // defpackage.ds1
    public void e(SSLSocket sSLSocket, String str, List list) {
        Object next;
        sSLSocket.getClass();
        list.getClass();
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((po2) next).a(sSLSocket)) {
                    break;
                }
            }
        }
        po2 po2Var = (po2) next;
        if (po2Var == null) {
            return;
        }
        po2Var.c(sSLSocket, str, list);
    }

    @Override // defpackage.ds1
    public void f(Socket socket, InetSocketAddress inetSocketAddress, int i) throws IOException {
        socket.getClass();
        inetSocketAddress.getClass();
        try {
            socket.connect(inetSocketAddress, i);
        } catch (ClassCastException e) {
            if (Build.VERSION.SDK_INT != 26) {
                throw e;
            }
            throw new IOException("Exception in connect", e);
        }
    }

    @Override // defpackage.ds1
    public String h(SSLSocket sSLSocket) {
        Object next;
        sSLSocket.getClass();
        Iterator it = this.d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((po2) next).a(sSLSocket)) {
                break;
            }
        }
        po2 po2Var = (po2) next;
        if (po2Var == null) {
            return null;
        }
        return po2Var.b(sSLSocket);
    }

    @Override // defpackage.ds1
    public Object i(String str) {
        str.getClass();
        return this.e.a(str);
    }

    @Override // defpackage.ds1
    public boolean j(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    @Override // defpackage.ds1
    public void m(String str, Object obj) {
        str.getClass();
        if (this.e.b(obj)) {
            return;
        }
        ds1.l(this, str, 5, null, 4, null);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final ds1 a() {
            if (b()) {
                return new pb();
            }
            return null;
        }

        public final boolean b() {
            return pb.g;
        }

        public a() {
        }
    }
}
