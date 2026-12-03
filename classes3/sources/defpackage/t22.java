package defpackage;

import defpackage.ex0;
import defpackage.pu0;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class t22 {
    public final ex0 a;
    public final String b;
    public final pu0 c;
    public final u22 d;
    public final Map e;
    public yo f;

    public t22(ex0 ex0Var, String str, pu0 pu0Var, u22 u22Var, Map map) {
        ex0Var.getClass();
        str.getClass();
        pu0Var.getClass();
        map.getClass();
        this.a = ex0Var;
        this.b = str;
        this.c = pu0Var;
        this.d = u22Var;
        this.e = map;
    }

    public final u22 a() {
        return this.d;
    }

    public final yo b() {
        yo yoVar = this.f;
        if (yoVar != null) {
            return yoVar;
        }
        yo yoVarB = yo.n.b(this.c);
        this.f = yoVarB;
        return yoVarB;
    }

    public final Map c() {
        return this.e;
    }

    public final String d(String str) {
        str.getClass();
        return this.c.a(str);
    }

    public final pu0 e() {
        return this.c;
    }

    public final List f(String str) {
        str.getClass();
        return this.c.h(str);
    }

    public final boolean g() {
        return this.a.i();
    }

    public final String h() {
        return this.b;
    }

    public final a i() {
        return new a(this);
    }

    public final ex0 j() {
        return this.a;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Request{method=");
        sb.append(h());
        sb.append(", url=");
        sb.append(j());
        if (e().size() != 0) {
            sb.append(", headers=[");
            int i = 0;
            for (Object obj : e()) {
                int i2 = i + 1;
                if (i < 0) {
                    tv.v();
                }
                lo1 lo1Var = (lo1) obj;
                String str = (String) lo1Var.a();
                String str2 = (String) lo1Var.b();
                if (i > 0) {
                    sb.append(", ");
                }
                sb.append(str);
                sb.append(':');
                sb.append(str2);
                i = i2;
            }
            sb.append(']');
        }
        if (!c().isEmpty()) {
            sb.append(", tags=");
            sb.append(c());
        }
        sb.append('}');
        return sb.toString();
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static class a {
        public ex0 a;
        public String b;
        public pu0.a c;
        public u22 d;
        public Map e;

        public a(t22 t22Var) {
            t22Var.getClass();
            this.e = new LinkedHashMap();
            this.a = t22Var.j();
            this.b = t22Var.h();
            this.d = t22Var.a();
            this.e = t22Var.c().isEmpty() ? new LinkedHashMap() : dc1.x(t22Var.c());
            this.c = t22Var.e().e();
        }

        public a a(String str, String str2) {
            str.getClass();
            str2.getClass();
            d().a(str, str2);
            return this;
        }

        public t22 b() {
            ex0 ex0Var = this.a;
            if (ex0Var != null) {
                return new t22(ex0Var, this.b, this.c.d(), this.d, l23.U(this.e));
            }
            t72.a("url == null");
            return null;
        }

        public a c() {
            return h("GET", null);
        }

        public final pu0.a d() {
            return this.c;
        }

        public a e() {
            return h("HEAD", null);
        }

        public a f(String str, String str2) {
            str.getClass();
            str2.getClass();
            d().h(str, str2);
            return this;
        }

        public a g(pu0 pu0Var) {
            pu0Var.getClass();
            l(pu0Var.e());
            return this;
        }

        public a h(String str, u22 u22Var) {
            str.getClass();
            if (str.length() <= 0) {
                kn.a("method.isEmpty() == true");
                return null;
            }
            if (u22Var == null) {
                if (bx0.e(str)) {
                    om3.a("method ", str, " must have a request body.");
                    return null;
                }
            } else if (!bx0.b(str)) {
                om3.a("method ", str, " must not have a request body.");
                return null;
            }
            m(str);
            k(u22Var);
            return this;
        }

        public a i(u22 u22Var) {
            u22Var.getClass();
            return h("POST", u22Var);
        }

        public a j(String str) {
            str.getClass();
            d().g(str);
            return this;
        }

        public final void k(u22 u22Var) {
            this.d = u22Var;
        }

        public final void l(pu0.a aVar) {
            aVar.getClass();
            this.c = aVar;
        }

        public final void m(String str) {
            str.getClass();
            this.b = str;
        }

        public final void n(ex0 ex0Var) {
            this.a = ex0Var;
        }

        public a o(ex0 ex0Var) {
            ex0Var.getClass();
            n(ex0Var);
            return this;
        }

        public a p(String str) {
            str.getClass();
            if (as2.J(str, "ws:", true)) {
                str = vz0.h("http:", str.substring(3));
            } else if (as2.J(str, "wss:", true)) {
                str = vz0.h("https:", str.substring(4));
            }
            return o(ex0.k.d(str));
        }

        public a q(URL url) {
            url.getClass();
            ex0.b bVar = ex0.k;
            String string = url.toString();
            string.getClass();
            return o(bVar.d(string));
        }

        public a() {
            this.e = new LinkedHashMap();
            this.b = "GET";
            this.c = new pu0.a();
        }
    }
}
