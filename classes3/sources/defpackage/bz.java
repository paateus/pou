package defpackage;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import javax.net.ssl.SSLSocket;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class bz {
    public static final b e = new b(null);
    public static final jt[] f;
    public static final jt[] g;
    public static final bz h;
    public static final bz i;
    public static final bz j;
    public static final bz k;
    public final boolean a;
    public final boolean b;
    public final String[] c;
    public final String[] d;

    static {
        jt jtVar = jt.o1;
        jt jtVar2 = jt.p1;
        jt jtVar3 = jt.q1;
        jt jtVar4 = jt.a1;
        jt jtVar5 = jt.e1;
        jt jtVar6 = jt.b1;
        jt jtVar7 = jt.f1;
        jt jtVar8 = jt.l1;
        jt jtVar9 = jt.k1;
        jt[] jtVarArr = {jtVar, jtVar2, jtVar3, jtVar4, jtVar5, jtVar6, jtVar7, jtVar8, jtVar9};
        f = jtVarArr;
        jt[] jtVarArr2 = {jtVar, jtVar2, jtVar3, jtVar4, jtVar5, jtVar6, jtVar7, jtVar8, jtVar9, jt.L0, jt.M0, jt.j0, jt.k0, jt.H, jt.L, jt.l};
        g = jtVarArr2;
        a aVarB = new a(true).b((jt[]) Arrays.copyOf(jtVarArr, jtVarArr.length));
        kw2 kw2Var = kw2.TLS_1_3;
        kw2 kw2Var2 = kw2.TLS_1_2;
        h = aVarB.i(kw2Var, kw2Var2).h(true).a();
        i = new a(true).b((jt[]) Arrays.copyOf(jtVarArr2, jtVarArr2.length)).i(kw2Var, kw2Var2).h(true).a();
        j = new a(true).b((jt[]) Arrays.copyOf(jtVarArr2, jtVarArr2.length)).i(kw2Var, kw2Var2, kw2.TLS_1_1, kw2.TLS_1_0).h(true).a();
        k = new a(false).a();
    }

    public bz(boolean z, boolean z2, String[] strArr, String[] strArr2) {
        this.a = z;
        this.b = z2;
        this.c = strArr;
        this.d = strArr2;
    }

    public final void c(SSLSocket sSLSocket, boolean z) {
        sSLSocket.getClass();
        bz bzVarG = g(sSLSocket, z);
        if (bzVarG.i() != null) {
            sSLSocket.setEnabledProtocols(bzVarG.d);
        }
        if (bzVarG.d() != null) {
            sSLSocket.setEnabledCipherSuites(bzVarG.c);
        }
    }

    public final List d() {
        String[] strArr = this.c;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(jt.b.b(str));
        }
        return bw.v0(arrayList);
    }

    public final boolean e(SSLSocket sSLSocket) {
        sSLSocket.getClass();
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !l23.u(strArr, sSLSocket.getEnabledProtocols(), yw.b())) {
            return false;
        }
        String[] strArr2 = this.c;
        return strArr2 == null || l23.u(strArr2, sSLSocket.getEnabledCipherSuites(), jt.b.c());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof bz)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        boolean z = this.a;
        bz bzVar = (bz) obj;
        if (z != bzVar.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, bzVar.c) && Arrays.equals(this.d, bzVar.d) && this.b == bzVar.b);
    }

    public final boolean f() {
        return this.a;
    }

    public final bz g(SSLSocket sSLSocket, boolean z) {
        String[] enabledCipherSuites;
        String[] enabledProtocols;
        if (this.c != null) {
            String[] enabledCipherSuites2 = sSLSocket.getEnabledCipherSuites();
            enabledCipherSuites2.getClass();
            enabledCipherSuites = l23.E(enabledCipherSuites2, this.c, jt.b.c());
        } else {
            enabledCipherSuites = sSLSocket.getEnabledCipherSuites();
        }
        if (this.d != null) {
            String[] enabledProtocols2 = sSLSocket.getEnabledProtocols();
            enabledProtocols2.getClass();
            enabledProtocols = l23.E(enabledProtocols2, this.d, yw.b());
        } else {
            enabledProtocols = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        supportedCipherSuites.getClass();
        int iX = l23.x(supportedCipherSuites, "TLS_FALLBACK_SCSV", jt.b.c());
        if (z && iX != -1) {
            enabledCipherSuites.getClass();
            String str = supportedCipherSuites[iX];
            str.getClass();
            enabledCipherSuites = l23.o(enabledCipherSuites, str);
        }
        a aVar = new a(this);
        enabledCipherSuites.getClass();
        a aVarC = aVar.c((String[]) Arrays.copyOf(enabledCipherSuites, enabledCipherSuites.length));
        enabledProtocols.getClass();
        return aVarC.j((String[]) Arrays.copyOf(enabledProtocols, enabledProtocols.length)).a();
    }

    public final boolean h() {
        return this.b;
    }

    public int hashCode() {
        if (!this.a) {
            return 17;
        }
        String[] strArr = this.c;
        int iHashCode = (527 + (strArr == null ? 0 : Arrays.hashCode(strArr))) * 31;
        String[] strArr2 = this.d;
        return ((iHashCode + (strArr2 != null ? Arrays.hashCode(strArr2) : 0)) * 31) + (!this.b ? 1 : 0);
    }

    public final List i() {
        String[] strArr = this.d;
        if (strArr == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(strArr.length);
        for (String str : strArr) {
            arrayList.add(kw2.b.a(str));
        }
        return bw.v0(arrayList);
    }

    public String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        return "ConnectionSpec(cipherSuites=" + ((Object) Objects.toString(d(), "[all enabled]")) + ", tlsVersions=" + ((Object) Objects.toString(i(), "[all enabled]")) + ", supportsTlsExtensions=" + this.b + ')';
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public b() {
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public boolean a;
        public String[] b;
        public String[] c;
        public boolean d;

        public a(bz bzVar) {
            bzVar.getClass();
            this.a = bzVar.f();
            this.b = bzVar.c;
            this.c = bzVar.d;
            this.d = bzVar.h();
        }

        public final bz a() {
            return new bz(this.a, this.d, this.b, this.c);
        }

        public final a b(jt... jtVarArr) {
            jtVarArr.getClass();
            if (!d()) {
                kn.a("no cipher suites for cleartext connections");
                return null;
            }
            ArrayList arrayList = new ArrayList(jtVarArr.length);
            for (jt jtVar : jtVarArr) {
                arrayList.add(jtVar.c());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                String[] strArr = (String[]) array;
                return c((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return null;
        }

        public final a c(String... strArr) {
            strArr.getClass();
            if (!d()) {
                kn.a("no cipher suites for cleartext connections");
                return null;
            }
            if (strArr.length == 0) {
                kn.a("At least one cipher suite is required");
                return null;
            }
            e((String[]) strArr.clone());
            return this;
        }

        public final boolean d() {
            return this.a;
        }

        public final void e(String[] strArr) {
            this.b = strArr;
        }

        public final void f(boolean z) {
            this.d = z;
        }

        public final void g(String[] strArr) {
            this.c = strArr;
        }

        public final a h(boolean z) {
            if (d()) {
                f(z);
                return this;
            }
            kn.a("no TLS extensions for cleartext connections");
            return null;
        }

        public final a i(kw2... kw2VarArr) {
            kw2VarArr.getClass();
            if (!d()) {
                kn.a("no TLS versions for cleartext connections");
                return null;
            }
            ArrayList arrayList = new ArrayList(kw2VarArr.length);
            for (kw2 kw2Var : kw2VarArr) {
                arrayList.add(kw2Var.e());
            }
            Object[] array = arrayList.toArray(new String[0]);
            if (array != null) {
                String[] strArr = (String[]) array;
                return j((String[]) Arrays.copyOf(strArr, strArr.length));
            }
            vo.a("null cannot be cast to non-null type kotlin.Array<T of kotlin.collections.ArraysKt__ArraysJVMKt.toTypedArray>");
            return null;
        }

        public final a j(String... strArr) {
            strArr.getClass();
            if (!d()) {
                kn.a("no TLS versions for cleartext connections");
                return null;
            }
            if (strArr.length == 0) {
                kn.a("At least one TLS version is required");
                return null;
            }
            g((String[]) strArr.clone());
            return this;
        }

        public a(boolean z) {
            this.a = z;
        }
    }
}
