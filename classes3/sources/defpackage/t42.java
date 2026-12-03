package defpackage;

import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.URI;
import java.net.UnknownHostException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class t42 {
    public static final a i = new a(null);
    public final u3 a;
    public final r42 b;
    public final gp c;
    public final pc0 d;
    public List e;
    public int f;
    public List g;
    public final List h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public final List a;
        public int b;

        public b(List list) {
            list.getClass();
            this.a = list;
        }

        public final List a() {
            return this.a;
        }

        public final boolean b() {
            return this.b < this.a.size();
        }

        public final q42 c() {
            if (!b()) {
                nl3.a();
                return null;
            }
            List list = this.a;
            int i = this.b;
            this.b = i + 1;
            return (q42) list.get(i);
        }
    }

    public t42(u3 u3Var, r42 r42Var, gp gpVar, pc0 pc0Var) {
        u3Var.getClass();
        r42Var.getClass();
        gpVar.getClass();
        pc0Var.getClass();
        this.a = u3Var;
        this.b = r42Var;
        this.c = gpVar;
        this.d = pc0Var;
        this.e = tv.l();
        this.g = tv.l();
        this.h = new ArrayList();
        f(u3Var.l(), u3Var.g());
    }

    public static final List g(Proxy proxy, ex0 ex0Var, t42 t42Var) {
        if (proxy != null) {
            return sv.e(proxy);
        }
        URI uriQ = ex0Var.q();
        if (uriQ.getHost() == null) {
            return l23.w(Proxy.NO_PROXY);
        }
        List<Proxy> listSelect = t42Var.a.i().select(uriQ);
        List<Proxy> list = listSelect;
        if (list == null || list.isEmpty()) {
            return l23.w(Proxy.NO_PROXY);
        }
        listSelect.getClass();
        return l23.T(listSelect);
    }

    public final boolean a() {
        return b() || !this.h.isEmpty();
    }

    public final boolean b() {
        return this.f < this.e.size();
    }

    public final b c() throws SocketException, UnknownHostException {
        if (!a()) {
            nl3.a();
            return null;
        }
        ArrayList arrayList = new ArrayList();
        while (b()) {
            Proxy proxyD = d();
            Iterator it = this.g.iterator();
            while (it.hasNext()) {
                q42 q42Var = new q42(this.a, proxyD, (InetSocketAddress) it.next());
                if (this.b.c(q42Var)) {
                    this.h.add(q42Var);
                } else {
                    arrayList.add(q42Var);
                }
            }
            if (!arrayList.isEmpty()) {
                break;
            }
        }
        if (arrayList.isEmpty()) {
            yv.B(arrayList, this.h);
            this.h.clear();
        }
        return new b(arrayList);
    }

    public final Proxy d() throws SocketException, UnknownHostException {
        if (b()) {
            List list = this.e;
            int i2 = this.f;
            this.f = i2 + 1;
            Proxy proxy = (Proxy) list.get(i2);
            e(proxy);
            return proxy;
        }
        throw new SocketException("No route to " + this.a.l().h() + "; exhausted proxy configurations: " + this.e);
    }

    public final void e(Proxy proxy) throws SocketException, UnknownHostException {
        String strH;
        int iL;
        List listE;
        ArrayList arrayList = new ArrayList();
        this.g = arrayList;
        if (proxy.type() == Proxy.Type.DIRECT || proxy.type() == Proxy.Type.SOCKS) {
            strH = this.a.l().h();
            iL = this.a.l().l();
        } else {
            SocketAddress socketAddressAddress = proxy.address();
            if (!(socketAddressAddress instanceof InetSocketAddress)) {
                i23.a(vz0.h("Proxy.address() is not an InetSocketAddress: ", socketAddressAddress.getClass()));
                return;
            } else {
                InetSocketAddress inetSocketAddress = (InetSocketAddress) socketAddressAddress;
                strH = i.a(inetSocketAddress);
                iL = inetSocketAddress.getPort();
            }
        }
        if (1 > iL || iL >= 65536) {
            throw new SocketException("No route to " + strH + ':' + iL + "; port is out of range");
        }
        if (proxy.type() == Proxy.Type.SOCKS) {
            arrayList.add(InetSocketAddress.createUnresolved(strH, iL));
            return;
        }
        if (l23.i(strH)) {
            listE = sv.e(InetAddress.getByName(strH));
        } else {
            this.d.n(this.c, strH);
            List listA = this.a.c().a(strH);
            if (listA.isEmpty()) {
                throw new UnknownHostException(this.a.c() + " returned no addresses for " + strH);
            }
            this.d.m(this.c, strH, listA);
            listE = listA;
        }
        Iterator it = listE.iterator();
        while (it.hasNext()) {
            arrayList.add(new InetSocketAddress((InetAddress) it.next(), iL));
        }
    }

    public final void f(ex0 ex0Var, Proxy proxy) {
        this.d.p(this.c, ex0Var);
        List listG = g(proxy, ex0Var, this);
        this.e = listG;
        this.f = 0;
        this.d.o(this.c, ex0Var, listG);
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public /* synthetic */ a(d50 d50Var) {
            this();
        }

        public final String a(InetSocketAddress inetSocketAddress) {
            inetSocketAddress.getClass();
            InetAddress address = inetSocketAddress.getAddress();
            if (address == null) {
                String hostName = inetSocketAddress.getHostName();
                hostName.getClass();
                return hostName;
            }
            String hostAddress = address.getHostAddress();
            hostAddress.getClass();
            return hostAddress;
        }

        public a() {
        }
    }
}
