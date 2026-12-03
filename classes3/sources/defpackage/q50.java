package defpackage;

import java.util.List;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class q50 implements po2 {
    public final a a;
    public po2 b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public interface a {
        boolean a(SSLSocket sSLSocket);

        po2 b(SSLSocket sSLSocket);
    }

    public q50(a aVar) {
        aVar.getClass();
        this.a = aVar;
    }

    @Override // defpackage.po2
    public boolean a(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        return this.a.a(sSLSocket);
    }

    @Override // defpackage.po2
    public String b(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        po2 po2VarD = d(sSLSocket);
        if (po2VarD == null) {
            return null;
        }
        return po2VarD.b(sSLSocket);
    }

    @Override // defpackage.po2
    public void c(SSLSocket sSLSocket, String str, List list) {
        sSLSocket.getClass();
        list.getClass();
        po2 po2VarD = d(sSLSocket);
        if (po2VarD == null) {
            return;
        }
        po2VarD.c(sSLSocket, str, list);
    }

    public final synchronized po2 d(SSLSocket sSLSocket) {
        try {
            if (this.b == null && this.a.a(sSLSocket)) {
                this.b = this.a.b(sSLSocket);
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.b;
    }

    @Override // defpackage.po2
    public boolean isSupported() {
        return true;
    }
}
