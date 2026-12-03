package defpackage;

import java.io.IOException;
import java.security.cert.Certificate;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSession;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class ht0 {
    public static final a e = new a(null);
    public final kw2 a;
    public final jt b;
    public final List c;
    public final g81 d;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b extends t71 implements lm0 {
        public final /* synthetic */ lm0 i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(lm0 lm0Var) {
            super(0);
            this.i = lm0Var;
        }

        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final List invoke() {
            try {
                return (List) this.i.invoke();
            } catch (SSLPeerUnverifiedException unused) {
                return tv.l();
            }
        }
    }

    public ht0(kw2 kw2Var, jt jtVar, List list, lm0 lm0Var) {
        kw2Var.getClass();
        jtVar.getClass();
        list.getClass();
        lm0Var.getClass();
        this.a = kw2Var;
        this.b = jtVar;
        this.c = list;
        this.d = i81.a(new b(lm0Var));
    }

    public final jt a() {
        return this.b;
    }

    public final String b(Certificate certificate) {
        if (certificate instanceof X509Certificate) {
            return ((X509Certificate) certificate).getSubjectDN().toString();
        }
        String type = certificate.getType();
        type.getClass();
        return type;
    }

    public final List c() {
        return this.c;
    }

    public final List d() {
        return (List) this.d.getValue();
    }

    public final kw2 e() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ht0)) {
            return false;
        }
        ht0 ht0Var = (ht0) obj;
        return ht0Var.a == this.a && vz0.a(ht0Var.b, this.b) && vz0.a(ht0Var.d(), d()) && vz0.a(ht0Var.c, this.c);
    }

    public int hashCode() {
        return ((((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + d().hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        List listD = d();
        ArrayList arrayList = new ArrayList(uv.w(listD, 10));
        Iterator it = listD.iterator();
        while (it.hasNext()) {
            arrayList.add(b((Certificate) it.next()));
        }
        String string = arrayList.toString();
        StringBuilder sb = new StringBuilder("Handshake{tlsVersion=");
        sb.append(this.a);
        sb.append(" cipherSuite=");
        sb.append(this.b);
        sb.append(" peerCertificates=");
        sb.append(string);
        sb.append(" localCertificates=");
        List list = this.c;
        ArrayList arrayList2 = new ArrayList(uv.w(list, 10));
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList2.add(b((Certificate) it2.next()));
        }
        sb.append(arrayList2);
        sb.append('}');
        return sb.toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: ht0$a$a, reason: collision with other inner class name */
        public static final class C0008a extends t71 implements lm0 {
            public final /* synthetic */ List i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C0008a(List list) {
                super(0);
                this.i = list;
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return this.i;
            }
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        public static final class b extends t71 implements lm0 {
            public final /* synthetic */ List i;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public b(List list) {
                super(0);
                this.i = list;
            }

            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public final List invoke() {
                return this.i;
            }
        }

        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final ht0 a(kw2 kw2Var, jt jtVar, List list, List list2) {
            kw2Var.getClass();
            jtVar.getClass();
            list.getClass();
            list2.getClass();
            return new ht0(kw2Var, jtVar, l23.T(list2), new C0008a(l23.T(list)));
        }

        public final ht0 b(SSLSession sSLSession) throws IOException {
            List listL;
            sSLSession.getClass();
            String cipherSuite = sSLSession.getCipherSuite();
            if (cipherSuite == null) {
                t72.a("cipherSuite == null");
                return null;
            }
            if (vz0.a(cipherSuite, "TLS_NULL_WITH_NULL_NULL") ? true : vz0.a(cipherSuite, "SSL_NULL_WITH_NULL_NULL")) {
                uq0.a(vz0.h("cipherSuite == ", cipherSuite));
                return null;
            }
            jt jtVarB = jt.b.b(cipherSuite);
            String protocol = sSLSession.getProtocol();
            if (protocol == null) {
                t72.a("tlsVersion == null");
                return null;
            }
            if (vz0.a("NONE", protocol)) {
                uq0.a("tlsVersion == NONE");
                return null;
            }
            kw2 kw2VarA = kw2.b.a(protocol);
            try {
                listL = c(sSLSession.getPeerCertificates());
            } catch (SSLPeerUnverifiedException unused) {
                listL = tv.l();
            }
            return new ht0(kw2VarA, jtVarB, c(sSLSession.getLocalCertificates()), new b(listL));
        }

        public final List c(Certificate[] certificateArr) {
            return certificateArr != null ? l23.w(Arrays.copyOf(certificateArr, certificateArr.length)) : tv.l();
        }

        public a() {
        }
    }
}
