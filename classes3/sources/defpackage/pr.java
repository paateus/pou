package defpackage;

import defpackage.uo;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.net.ssl.SSLPeerUnverifiedException;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class pr {
    public static final b c = new b(null);
    public static final pr d = new a().a();
    public final Set a;
    public final or b;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public final List a = new ArrayList();

        public final pr a() {
            or orVar = null;
            return new pr(bw.z0(this.a), orVar, 2, orVar);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class c extends t71 implements lm0 {
        public final /* synthetic */ List j;
        public final /* synthetic */ String k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, String str) {
            super(0);
            this.j = list;
            this.k = str;
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            or orVarD = pr.this.d();
            List listA = orVarD == null ? null : orVarD.a(this.j, this.k);
            if (listA == null) {
                listA = this.j;
            }
            List list = listA;
            ArrayList arrayList = new ArrayList(uv.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add((X509Certificate) ((Certificate) it.next()));
            }
            return arrayList;
        }
    }

    public pr(Set set, or orVar) {
        set.getClass();
        this.a = set;
        this.b = orVar;
    }

    public final void a(String str, List list) throws SSLPeerUnverifiedException {
        str.getClass();
        list.getClass();
        b(str, new c(list, str));
    }

    public final void b(String str, lm0 lm0Var) throws SSLPeerUnverifiedException {
        str.getClass();
        lm0Var.getClass();
        List listC = c(str);
        if (listC.isEmpty()) {
            return;
        }
        List<X509Certificate> list = (List) lm0Var.invoke();
        for (X509Certificate x509Certificate : list) {
            Iterator it = listC.iterator();
            if (it.hasNext()) {
                ae3.a(it.next());
                throw null;
            }
        }
        StringBuilder sb = new StringBuilder("Certificate pinning failure!\n  Peer certificate chain:");
        for (X509Certificate x509Certificate2 : list) {
            sb.append("\n    ");
            sb.append(c.a(x509Certificate2));
            sb.append(": ");
            sb.append(x509Certificate2.getSubjectDN().getName());
        }
        sb.append("\n  Pinned certificates for ");
        sb.append(str);
        sb.append(":");
        Iterator it2 = listC.iterator();
        while (it2.hasNext()) {
            ae3.a(it2.next());
            sb.append("\n    null");
        }
        throw new SSLPeerUnverifiedException(sb.toString());
    }

    public final List c(String str) {
        str.getClass();
        Set set = this.a;
        List listL = tv.l();
        Iterator it = set.iterator();
        if (!it.hasNext()) {
            return listL;
        }
        ae3.a(it.next());
        throw null;
    }

    public final or d() {
        return this.b;
    }

    public final pr e(or orVar) {
        orVar.getClass();
        return vz0.a(this.b, orVar) ? this : new pr(this.a, orVar);
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof pr)) {
            return false;
        }
        pr prVar = (pr) obj;
        return vz0.a(prVar.a, this.a) && vz0.a(prVar.b, this.b);
    }

    public int hashCode() {
        int iHashCode = (1517 + this.a.hashCode()) * 41;
        or orVar = this.b;
        return iHashCode + (orVar != null ? orVar.hashCode() : 0);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final String a(Certificate certificate) {
            certificate.getClass();
            if (certificate instanceof X509Certificate) {
                return vz0.h("sha256/", b((X509Certificate) certificate).d());
            }
            kn.a("Certificate pinning requires X509 certificates");
            return null;
        }

        public final uo b(X509Certificate x509Certificate) {
            x509Certificate.getClass();
            uo.a aVar = uo.d;
            byte[] encoded = x509Certificate.getPublicKey().getEncoded();
            encoded.getClass();
            return uo.a.g(aVar, encoded, 0, 0, 3, null).A();
        }

        public b() {
        }
    }

    public /* synthetic */ pr(Set set, or orVar, int i, d50 d50Var) {
        this(set, (i & 2) != 0 ? null : orVar);
    }
}
