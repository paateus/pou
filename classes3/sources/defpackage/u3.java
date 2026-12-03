package defpackage;

import defpackage.ex0;
import java.net.Proxy;
import java.net.ProxySelector;
import java.util.List;
import java.util.Objects;
import javax.net.SocketFactory;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSocketFactory;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class u3 {
    public final q70 a;
    public final SocketFactory b;
    public final SSLSocketFactory c;
    public final HostnameVerifier d;
    public final pr e;
    public final uj f;
    public final Proxy g;
    public final ProxySelector h;
    public final ex0 i;
    public final List j;
    public final List k;

    public u3(String str, int i, q70 q70Var, SocketFactory socketFactory, SSLSocketFactory sSLSocketFactory, HostnameVerifier hostnameVerifier, pr prVar, uj ujVar, Proxy proxy, List list, List list2, ProxySelector proxySelector) {
        str.getClass();
        q70Var.getClass();
        socketFactory.getClass();
        ujVar.getClass();
        list.getClass();
        list2.getClass();
        proxySelector.getClass();
        this.a = q70Var;
        this.b = socketFactory;
        this.c = sSLSocketFactory;
        this.d = hostnameVerifier;
        this.e = prVar;
        this.f = ujVar;
        this.g = proxy;
        this.h = proxySelector;
        this.i = new ex0.a().v(sSLSocketFactory != null ? "https" : "http").l(str).r(i).a();
        this.j = l23.T(list);
        this.k = l23.T(list2);
    }

    public final pr a() {
        return this.e;
    }

    public final List b() {
        return this.k;
    }

    public final q70 c() {
        return this.a;
    }

    public final boolean d(u3 u3Var) {
        u3Var.getClass();
        return vz0.a(this.a, u3Var.a) && vz0.a(this.f, u3Var.f) && vz0.a(this.j, u3Var.j) && vz0.a(this.k, u3Var.k) && vz0.a(this.h, u3Var.h) && vz0.a(this.g, u3Var.g) && vz0.a(this.c, u3Var.c) && vz0.a(this.d, u3Var.d) && vz0.a(this.e, u3Var.e) && this.i.l() == u3Var.i.l();
    }

    public final HostnameVerifier e() {
        return this.d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof u3)) {
            return false;
        }
        u3 u3Var = (u3) obj;
        return vz0.a(this.i, u3Var.i) && d(u3Var);
    }

    public final List f() {
        return this.j;
    }

    public final Proxy g() {
        return this.g;
    }

    public final uj h() {
        return this.f;
    }

    public int hashCode() {
        return ((((((((((((((((((527 + this.i.hashCode()) * 31) + this.a.hashCode()) * 31) + this.f.hashCode()) * 31) + this.j.hashCode()) * 31) + this.k.hashCode()) * 31) + this.h.hashCode()) * 31) + Objects.hashCode(this.g)) * 31) + Objects.hashCode(this.c)) * 31) + Objects.hashCode(this.d)) * 31) + Objects.hashCode(this.e);
    }

    public final ProxySelector i() {
        return this.h;
    }

    public final SocketFactory j() {
        return this.b;
    }

    public final SSLSocketFactory k() {
        return this.c;
    }

    public final ex0 l() {
        return this.i;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Address{");
        sb.append(this.i.h());
        sb.append(':');
        sb.append(this.i.l());
        sb.append(", ");
        Proxy proxy = this.g;
        sb.append(proxy != null ? vz0.h("proxy=", proxy) : vz0.h("proxySelector=", this.h));
        sb.append('}');
        return sb.toString();
    }
}
