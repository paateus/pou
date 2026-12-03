package defpackage;

import java.net.InetSocketAddress;
import java.net.Proxy;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class q42 {
    public final u3 a;
    public final Proxy b;
    public final InetSocketAddress c;

    public q42(u3 u3Var, Proxy proxy, InetSocketAddress inetSocketAddress) {
        u3Var.getClass();
        proxy.getClass();
        inetSocketAddress.getClass();
        this.a = u3Var;
        this.b = proxy;
        this.c = inetSocketAddress;
    }

    public final u3 a() {
        return this.a;
    }

    public final Proxy b() {
        return this.b;
    }

    public final boolean c() {
        return this.a.k() != null && this.b.type() == Proxy.Type.HTTP;
    }

    public final InetSocketAddress d() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof q42)) {
            return false;
        }
        q42 q42Var = (q42) obj;
        return vz0.a(q42Var.a, this.a) && vz0.a(q42Var.b, this.b) && vz0.a(q42Var.c, this.c);
    }

    public int hashCode() {
        return ((((527 + this.a.hashCode()) * 31) + this.b.hashCode()) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "Route{" + this.c + '}';
    }
}
