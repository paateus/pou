package defpackage;

import defpackage.q50;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.bouncycastle.jsse.BCSSLParameters;
import org.bouncycastle.jsse.BCSSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class cn implements po2 {
    public static final b a = new b(null);
    public static final q50.a b = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements q50.a {
        @Override // q50.a
        public boolean a(SSLSocket sSLSocket) {
            sSLSocket.getClass();
            bn.e.b();
            return false;
        }

        @Override // q50.a
        public po2 b(SSLSocket sSLSocket) {
            sSLSocket.getClass();
            return new cn();
        }
    }

    @Override // defpackage.po2
    public boolean a(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return false;
    }

    @Override // defpackage.po2
    public String b(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        String applicationProtocol = ((BCSSLSocket) sSLSocket).getApplicationProtocol();
        if (applicationProtocol == null ? true : vz0.a(applicationProtocol, "")) {
            return null;
        }
        return applicationProtocol;
    }

    @Override // defpackage.po2
    public void c(SSLSocket sSLSocket, String str, List list) {
        sSLSocket.getClass();
        list.getClass();
        if (a(sSLSocket)) {
            BCSSLSocket bCSSLSocket = (BCSSLSocket) sSLSocket;
            BCSSLParameters parameters = bCSSLSocket.getParameters();
            Object[] array = ds1.a.b(list).toArray(new String[0]);
            if (array == null) {
                vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            } else {
                parameters.setApplicationProtocols((String[]) array);
                bCSSLSocket.setParameters(parameters);
            }
        }
    }

    @Override // defpackage.po2
    public boolean isSupported() {
        return bn.e.b();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final q50.a a() {
            return cn.b;
        }

        public b() {
        }
    }
}
