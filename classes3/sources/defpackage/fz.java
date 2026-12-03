package defpackage;

import defpackage.q50;
import java.util.List;
import javax.net.ssl.SSLSocket;
import org.conscrypt.Conscrypt;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class fz implements po2 {
    public static final b a = new b(null);
    public static final q50.a b = new a();

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements q50.a {
        @Override // q50.a
        public boolean a(SSLSocket sSLSocket) {
            sSLSocket.getClass();
            return ez.e.c() && Conscrypt.isConscrypt(sSLSocket);
        }

        @Override // q50.a
        public po2 b(SSLSocket sSLSocket) {
            sSLSocket.getClass();
            return new fz();
        }
    }

    @Override // defpackage.po2
    public boolean a(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return Conscrypt.isConscrypt(sSLSocket);
    }

    @Override // defpackage.po2
    public String b(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        if (a(sSLSocket)) {
            return Conscrypt.getApplicationProtocol(sSLSocket);
        }
        return null;
    }

    @Override // defpackage.po2
    public void c(SSLSocket sSLSocket, String str, List list) {
        sSLSocket.getClass();
        list.getClass();
        if (a(sSLSocket)) {
            Conscrypt.setUseSessionTickets(sSLSocket, true);
            Object[] array = ds1.a.b(list).toArray(new String[0]);
            if (array != null) {
                Conscrypt.setApplicationProtocols(sSLSocket, (String[]) array);
            } else {
                vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            }
        }
    }

    @Override // defpackage.po2
    public boolean isSupported() {
        return ez.e.c();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final q50.a a() {
            return fz.b;
        }

        public b() {
        }
    }
}
