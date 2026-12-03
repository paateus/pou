package defpackage;

import android.os.Build;
import android.security.NetworkSecurityPolicy;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import javax.net.ssl.X509TrustManager;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class p6 extends ds1 {
    public static final a e = new a(null);
    public static final boolean f;
    public final List d;

    static {
        f = ds1.a.h() && Build.VERSION.SDK_INT >= 29;
    }

    public p6() {
        List listQ = tv.q(new po2[]{s6.a.a(), new q50(tb.f.d()), new q50(fz.a.a()), new q50(cn.a.a())});
        ArrayList arrayList = new ArrayList();
        for (Object obj : listQ) {
            if (((po2) obj).isSupported()) {
                arrayList.add(obj);
            }
        }
        this.d = arrayList;
    }

    @Override // defpackage.ds1
    public or c(X509TrustManager x509TrustManager) {
        x509TrustManager.getClass();
        t7 t7VarA = t7.d.a(x509TrustManager);
        return t7VarA == null ? super.c(x509TrustManager) : t7VarA;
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
    public boolean j(String str) {
        str.getClass();
        return NetworkSecurityPolicy.getInstance().isCleartextTrafficPermitted(str);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final ds1 a() {
            if (b()) {
                return new p6();
            }
            return null;
        }

        public final boolean b() {
            return p6.f;
        }

        public a() {
        }
    }
}
