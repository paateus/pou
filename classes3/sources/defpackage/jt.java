package defpackage;

import java.util.Comparator;
import java.util.LinkedHashMap;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class jt {
    public static final jt A;
    public static final jt A0;
    public static final jt B;
    public static final jt B0;
    public static final jt C;
    public static final jt C0;
    public static final jt D;
    public static final jt D0;
    public static final jt E;
    public static final jt E0;
    public static final jt F;
    public static final jt F0;
    public static final jt G;
    public static final jt G0;
    public static final jt H;
    public static final jt H0;
    public static final jt I;
    public static final jt I0;
    public static final jt J;
    public static final jt J0;
    public static final jt K;
    public static final jt K0;
    public static final jt L;
    public static final jt L0;
    public static final jt M;
    public static final jt M0;
    public static final jt N;
    public static final jt N0;
    public static final jt O;
    public static final jt O0;
    public static final jt P;
    public static final jt P0;
    public static final jt Q;
    public static final jt Q0;
    public static final jt R;
    public static final jt R0;
    public static final jt S;
    public static final jt S0;
    public static final jt T;
    public static final jt T0;
    public static final jt U;
    public static final jt U0;
    public static final jt V;
    public static final jt V0;
    public static final jt W;
    public static final jt W0;
    public static final jt X;
    public static final jt X0;
    public static final jt Y;
    public static final jt Y0;
    public static final jt Z;
    public static final jt Z0;
    public static final jt a0;
    public static final jt a1;
    public static final b b;
    public static final jt b0;
    public static final jt b1;
    public static final Comparator c;
    public static final jt c0;
    public static final jt c1;
    public static final Map d;
    public static final jt d0;
    public static final jt d1;
    public static final jt e;
    public static final jt e0;
    public static final jt e1;
    public static final jt f;
    public static final jt f0;
    public static final jt f1;
    public static final jt g;
    public static final jt g0;
    public static final jt g1;
    public static final jt h;
    public static final jt h0;
    public static final jt h1;
    public static final jt i;
    public static final jt i0;
    public static final jt i1;
    public static final jt j;
    public static final jt j0;
    public static final jt j1;
    public static final jt k;
    public static final jt k0;
    public static final jt k1;
    public static final jt l;
    public static final jt l0;
    public static final jt l1;
    public static final jt m;
    public static final jt m0;
    public static final jt m1;
    public static final jt n;
    public static final jt n0;
    public static final jt n1;
    public static final jt o;
    public static final jt o0;
    public static final jt o1;
    public static final jt p;
    public static final jt p0;
    public static final jt p1;
    public static final jt q;
    public static final jt q0;
    public static final jt q1;
    public static final jt r;
    public static final jt r0;
    public static final jt r1;
    public static final jt s;
    public static final jt s0;
    public static final jt s1;
    public static final jt t;
    public static final jt t0;
    public static final jt u;
    public static final jt u0;
    public static final jt v;
    public static final jt v0;
    public static final jt w;
    public static final jt w0;
    public static final jt x;
    public static final jt x0;
    public static final jt y;
    public static final jt y0;
    public static final jt z;
    public static final jt z0;
    public final String a;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(String str, String str2) {
            str.getClass();
            str2.getClass();
            int iMin = Math.min(str.length(), str2.length());
            for (int i = 4; i < iMin; i++) {
                char cCharAt = str.charAt(i);
                char cCharAt2 = str2.charAt(i);
                if (cCharAt != cCharAt2) {
                    return vz0.b(cCharAt, cCharAt2) < 0 ? -1 : 1;
                }
            }
            int length = str.length();
            int length2 = str2.length();
            if (length != length2) {
                return length < length2 ? -1 : 1;
            }
            return 0;
        }
    }

    static {
        b bVar = new b(null);
        b = bVar;
        c = new a();
        d = new LinkedHashMap();
        e = bVar.d("SSL_RSA_WITH_NULL_MD5", 1);
        f = bVar.d("SSL_RSA_WITH_NULL_SHA", 2);
        g = bVar.d("SSL_RSA_EXPORT_WITH_RC4_40_MD5", 3);
        h = bVar.d("SSL_RSA_WITH_RC4_128_MD5", 4);
        i = bVar.d("SSL_RSA_WITH_RC4_128_SHA", 5);
        j = bVar.d("SSL_RSA_EXPORT_WITH_DES40_CBC_SHA", 8);
        k = bVar.d("SSL_RSA_WITH_DES_CBC_SHA", 9);
        l = bVar.d("SSL_RSA_WITH_3DES_EDE_CBC_SHA", 10);
        m = bVar.d("SSL_DHE_DSS_EXPORT_WITH_DES40_CBC_SHA", 17);
        n = bVar.d("SSL_DHE_DSS_WITH_DES_CBC_SHA", 18);
        o = bVar.d("SSL_DHE_DSS_WITH_3DES_EDE_CBC_SHA", 19);
        p = bVar.d("SSL_DHE_RSA_EXPORT_WITH_DES40_CBC_SHA", 20);
        q = bVar.d("SSL_DHE_RSA_WITH_DES_CBC_SHA", 21);
        r = bVar.d("SSL_DHE_RSA_WITH_3DES_EDE_CBC_SHA", 22);
        s = bVar.d("SSL_DH_anon_EXPORT_WITH_RC4_40_MD5", 23);
        t = bVar.d("SSL_DH_anon_WITH_RC4_128_MD5", 24);
        u = bVar.d("SSL_DH_anon_EXPORT_WITH_DES40_CBC_SHA", 25);
        v = bVar.d("SSL_DH_anon_WITH_DES_CBC_SHA", 26);
        w = bVar.d("SSL_DH_anon_WITH_3DES_EDE_CBC_SHA", 27);
        x = bVar.d("TLS_KRB5_WITH_DES_CBC_SHA", 30);
        y = bVar.d("TLS_KRB5_WITH_3DES_EDE_CBC_SHA", 31);
        z = bVar.d("TLS_KRB5_WITH_RC4_128_SHA", 32);
        A = bVar.d("TLS_KRB5_WITH_DES_CBC_MD5", 34);
        B = bVar.d("TLS_KRB5_WITH_3DES_EDE_CBC_MD5", 35);
        C = bVar.d("TLS_KRB5_WITH_RC4_128_MD5", 36);
        D = bVar.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_SHA", 38);
        E = bVar.d("TLS_KRB5_EXPORT_WITH_RC4_40_SHA", 40);
        F = bVar.d("TLS_KRB5_EXPORT_WITH_DES_CBC_40_MD5", 41);
        G = bVar.d("TLS_KRB5_EXPORT_WITH_RC4_40_MD5", 43);
        H = bVar.d("TLS_RSA_WITH_AES_128_CBC_SHA", 47);
        I = bVar.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA", 50);
        J = bVar.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA", 51);
        K = bVar.d("TLS_DH_anon_WITH_AES_128_CBC_SHA", 52);
        L = bVar.d("TLS_RSA_WITH_AES_256_CBC_SHA", 53);
        M = bVar.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA", 56);
        N = bVar.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA", 57);
        O = bVar.d("TLS_DH_anon_WITH_AES_256_CBC_SHA", 58);
        P = bVar.d("TLS_RSA_WITH_NULL_SHA256", 59);
        Q = bVar.d("TLS_RSA_WITH_AES_128_CBC_SHA256", 60);
        R = bVar.d("TLS_RSA_WITH_AES_256_CBC_SHA256", 61);
        S = bVar.d("TLS_DHE_DSS_WITH_AES_128_CBC_SHA256", 64);
        T = bVar.d("TLS_RSA_WITH_CAMELLIA_128_CBC_SHA", 65);
        U = bVar.d("TLS_DHE_DSS_WITH_CAMELLIA_128_CBC_SHA", 68);
        V = bVar.d("TLS_DHE_RSA_WITH_CAMELLIA_128_CBC_SHA", 69);
        W = bVar.d("TLS_DHE_RSA_WITH_AES_128_CBC_SHA256", 103);
        X = bVar.d("TLS_DHE_DSS_WITH_AES_256_CBC_SHA256", 106);
        Y = bVar.d("TLS_DHE_RSA_WITH_AES_256_CBC_SHA256", 107);
        Z = bVar.d("TLS_DH_anon_WITH_AES_128_CBC_SHA256", 108);
        a0 = bVar.d("TLS_DH_anon_WITH_AES_256_CBC_SHA256", 109);
        b0 = bVar.d("TLS_RSA_WITH_CAMELLIA_256_CBC_SHA", 132);
        c0 = bVar.d("TLS_DHE_DSS_WITH_CAMELLIA_256_CBC_SHA", 135);
        d0 = bVar.d("TLS_DHE_RSA_WITH_CAMELLIA_256_CBC_SHA", 136);
        e0 = bVar.d("TLS_PSK_WITH_RC4_128_SHA", 138);
        f0 = bVar.d("TLS_PSK_WITH_3DES_EDE_CBC_SHA", 139);
        g0 = bVar.d("TLS_PSK_WITH_AES_128_CBC_SHA", 140);
        h0 = bVar.d("TLS_PSK_WITH_AES_256_CBC_SHA", 141);
        i0 = bVar.d("TLS_RSA_WITH_SEED_CBC_SHA", 150);
        j0 = bVar.d("TLS_RSA_WITH_AES_128_GCM_SHA256", 156);
        k0 = bVar.d("TLS_RSA_WITH_AES_256_GCM_SHA384", 157);
        l0 = bVar.d("TLS_DHE_RSA_WITH_AES_128_GCM_SHA256", 158);
        m0 = bVar.d("TLS_DHE_RSA_WITH_AES_256_GCM_SHA384", 159);
        n0 = bVar.d("TLS_DHE_DSS_WITH_AES_128_GCM_SHA256", 162);
        o0 = bVar.d("TLS_DHE_DSS_WITH_AES_256_GCM_SHA384", 163);
        p0 = bVar.d("TLS_DH_anon_WITH_AES_128_GCM_SHA256", 166);
        q0 = bVar.d("TLS_DH_anon_WITH_AES_256_GCM_SHA384", 167);
        r0 = bVar.d("TLS_EMPTY_RENEGOTIATION_INFO_SCSV", 255);
        s0 = bVar.d("TLS_FALLBACK_SCSV", 22016);
        t0 = bVar.d("TLS_ECDH_ECDSA_WITH_NULL_SHA", 49153);
        u0 = bVar.d("TLS_ECDH_ECDSA_WITH_RC4_128_SHA", 49154);
        v0 = bVar.d("TLS_ECDH_ECDSA_WITH_3DES_EDE_CBC_SHA", 49155);
        w0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA", 49156);
        x0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA", 49157);
        y0 = bVar.d("TLS_ECDHE_ECDSA_WITH_NULL_SHA", 49158);
        z0 = bVar.d("TLS_ECDHE_ECDSA_WITH_RC4_128_SHA", 49159);
        A0 = bVar.d("TLS_ECDHE_ECDSA_WITH_3DES_EDE_CBC_SHA", 49160);
        B0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA", 49161);
        C0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA", 49162);
        D0 = bVar.d("TLS_ECDH_RSA_WITH_NULL_SHA", 49163);
        E0 = bVar.d("TLS_ECDH_RSA_WITH_RC4_128_SHA", 49164);
        F0 = bVar.d("TLS_ECDH_RSA_WITH_3DES_EDE_CBC_SHA", 49165);
        G0 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA", 49166);
        H0 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA", 49167);
        I0 = bVar.d("TLS_ECDHE_RSA_WITH_NULL_SHA", 49168);
        J0 = bVar.d("TLS_ECDHE_RSA_WITH_RC4_128_SHA", 49169);
        K0 = bVar.d("TLS_ECDHE_RSA_WITH_3DES_EDE_CBC_SHA", 49170);
        L0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA", 49171);
        M0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA", 49172);
        N0 = bVar.d("TLS_ECDH_anon_WITH_NULL_SHA", 49173);
        O0 = bVar.d("TLS_ECDH_anon_WITH_RC4_128_SHA", 49174);
        P0 = bVar.d("TLS_ECDH_anon_WITH_3DES_EDE_CBC_SHA", 49175);
        Q0 = bVar.d("TLS_ECDH_anon_WITH_AES_128_CBC_SHA", 49176);
        R0 = bVar.d("TLS_ECDH_anon_WITH_AES_256_CBC_SHA", 49177);
        S0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_CBC_SHA256", 49187);
        T0 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_CBC_SHA384", 49188);
        U0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_CBC_SHA256", 49189);
        V0 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_CBC_SHA384", 49190);
        W0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_CBC_SHA256", 49191);
        X0 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_CBC_SHA384", 49192);
        Y0 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_CBC_SHA256", 49193);
        Z0 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_CBC_SHA384", 49194);
        a1 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_128_GCM_SHA256", 49195);
        b1 = bVar.d("TLS_ECDHE_ECDSA_WITH_AES_256_GCM_SHA384", 49196);
        c1 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_128_GCM_SHA256", 49197);
        d1 = bVar.d("TLS_ECDH_ECDSA_WITH_AES_256_GCM_SHA384", 49198);
        e1 = bVar.d("TLS_ECDHE_RSA_WITH_AES_128_GCM_SHA256", 49199);
        f1 = bVar.d("TLS_ECDHE_RSA_WITH_AES_256_GCM_SHA384", 49200);
        g1 = bVar.d("TLS_ECDH_RSA_WITH_AES_128_GCM_SHA256", 49201);
        h1 = bVar.d("TLS_ECDH_RSA_WITH_AES_256_GCM_SHA384", 49202);
        i1 = bVar.d("TLS_ECDHE_PSK_WITH_AES_128_CBC_SHA", 49205);
        j1 = bVar.d("TLS_ECDHE_PSK_WITH_AES_256_CBC_SHA", 49206);
        k1 = bVar.d("TLS_ECDHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52392);
        l1 = bVar.d("TLS_ECDHE_ECDSA_WITH_CHACHA20_POLY1305_SHA256", 52393);
        m1 = bVar.d("TLS_DHE_RSA_WITH_CHACHA20_POLY1305_SHA256", 52394);
        n1 = bVar.d("TLS_ECDHE_PSK_WITH_CHACHA20_POLY1305_SHA256", 52396);
        o1 = bVar.d("TLS_AES_128_GCM_SHA256", 4865);
        p1 = bVar.d("TLS_AES_256_GCM_SHA384", 4866);
        q1 = bVar.d("TLS_CHACHA20_POLY1305_SHA256", 4867);
        r1 = bVar.d("TLS_AES_128_CCM_SHA256", 4868);
        s1 = bVar.d("TLS_AES_128_CCM_8_SHA256", 4869);
    }

    public jt(String str) {
        this.a = str;
    }

    public final String c() {
        return this.a;
    }

    public String toString() {
        return this.a;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final synchronized jt b(String str) {
            jt jtVar;
            try {
                str.getClass();
                jtVar = (jt) jt.d.get(str);
                if (jtVar == null) {
                    jtVar = (jt) jt.d.get(e(str));
                    if (jtVar == null) {
                        jtVar = new jt(str, null);
                    }
                    jt.d.put(str, jtVar);
                }
            } catch (Throwable th) {
                throw th;
            }
            return jtVar;
        }

        public final Comparator c() {
            return jt.c;
        }

        public final jt d(String str, int i) {
            jt jtVar = new jt(str, null);
            jt.d.put(str, jtVar);
            return jtVar;
        }

        public final String e(String str) {
            return as2.L(str, "TLS_", false, 2, (Object) null) ? vz0.h("SSL_", str.substring(4)) : as2.L(str, "SSL_", false, 2, (Object) null) ? vz0.h("TLS_", str.substring(4)) : str;
        }

        public b() {
        }
    }

    public /* synthetic */ jt(String str, d50 d50Var) {
        this(str);
    }
}
