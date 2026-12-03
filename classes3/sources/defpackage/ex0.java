package defpackage;

import java.io.EOFException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.net.URL;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class ex0 {
    public static final b k = new b(null);
    public static final char[] l = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final int e;
    public final List f;
    public final List g;
    public final String h;
    public final String i;
    public final boolean j;

    public ex0(String str, String str2, String str3, String str4, int i, List list, List list2, String str5, String str6) {
        str.getClass();
        str2.getClass();
        str3.getClass();
        str4.getClass();
        list.getClass();
        str6.getClass();
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = i;
        this.f = list;
        this.g = list2;
        this.h = str5;
        this.i = str6;
        this.j = vz0.a(str, "https");
    }

    public final String b() {
        if (this.h == null) {
            return null;
        }
        return this.i.substring(es2.c0(this.i, '#', 0, false, 6, (Object) null) + 1);
    }

    public final String c() {
        if (this.c.length() == 0) {
            return "";
        }
        return this.i.substring(es2.c0(this.i, ':', this.a.length() + 3, false, 4, (Object) null) + 1, es2.c0(this.i, '@', 0, false, 6, (Object) null));
    }

    public final String d() {
        int iC0 = es2.c0(this.i, '/', this.a.length() + 3, false, 4, (Object) null);
        String str = this.i;
        return this.i.substring(iC0, l23.q(str, "?#", iC0, str.length()));
    }

    public final List e() {
        int iC0 = es2.c0(this.i, '/', this.a.length() + 3, false, 4, (Object) null);
        String str = this.i;
        int iQ = l23.q(str, "?#", iC0, str.length());
        ArrayList arrayList = new ArrayList();
        while (iC0 < iQ) {
            int i = iC0 + 1;
            int iP = l23.p(this.i, '/', i, iQ);
            arrayList.add(this.i.substring(i, iP));
            iC0 = iP;
        }
        return arrayList;
    }

    public boolean equals(Object obj) {
        return (obj instanceof ex0) && vz0.a(((ex0) obj).i, this.i);
    }

    public final String f() {
        if (this.g == null) {
            return null;
        }
        int iC0 = es2.c0(this.i, '?', 0, false, 6, (Object) null) + 1;
        String str = this.i;
        return this.i.substring(iC0, l23.p(str, '#', iC0, str.length()));
    }

    public final String g() {
        if (this.b.length() == 0) {
            return "";
        }
        int length = this.a.length() + 3;
        String str = this.i;
        return this.i.substring(length, l23.q(str, ":@", length, str.length()));
    }

    public final String h() {
        return this.d;
    }

    public int hashCode() {
        return this.i.hashCode();
    }

    public final boolean i() {
        return this.j;
    }

    public final a j() {
        a aVar = new a();
        aVar.C(this.a);
        aVar.z(g());
        aVar.x(c());
        aVar.A(this.d);
        aVar.B(this.e != k.c(this.a) ? this.e : -1);
        aVar.f().clear();
        aVar.f().addAll(e());
        aVar.c(f());
        aVar.w(b());
        return aVar;
    }

    public final a k(String str) {
        str.getClass();
        try {
            return new a().o(this, str);
        } catch (IllegalArgumentException unused) {
            return null;
        }
    }

    public final int l() {
        return this.e;
    }

    public final String m() {
        if (this.g == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        k.k(this.g, sb);
        return sb.toString();
    }

    public final String n() {
        a aVarK = k("/...");
        aVarK.getClass();
        return aVarK.D("").p("").a().toString();
    }

    public final ex0 o(String str) {
        str.getClass();
        a aVarK = k(str);
        if (aVarK == null) {
            return null;
        }
        return aVarK.a();
    }

    public final String p() {
        return this.a;
    }

    public final URI q() {
        String string = j().t().toString();
        try {
            return new URI(string);
        } catch (URISyntaxException e) {
            try {
                URI uriCreate = URI.create(new i12("[\\u0000-\\u001F\\u007F-\\u009F\\p{javaWhitespace}]").g(string, ""));
                uriCreate.getClass();
                return uriCreate;
            } catch (Exception unused) {
                cx0.a(e);
                return null;
            }
        }
    }

    public final URL r() {
        try {
            return new URL(this.i);
        } catch (MalformedURLException e) {
            cx0.a(e);
            return null;
        }
    }

    public String toString() {
        return this.i;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public static final C0006a i = new C0006a(null);
        public String a;
        public String d;
        public final List f;
        public List g;
        public String h;
        public String b = "";
        public String c = "";
        public int e = -1;

        public a() {
            ArrayList arrayList = new ArrayList();
            this.f = arrayList;
            arrayList.add("");
        }

        public final void A(String str) {
            this.d = str;
        }

        public final void B(int i2) {
            this.e = i2;
        }

        public final void C(String str) {
            this.a = str;
        }

        public final a D(String str) {
            str.getClass();
            z(b.b(ex0.k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        public final ex0 a() {
            ArrayList arrayList;
            String str = this.a;
            if (str == null) {
                t72.a("scheme == null");
                return null;
            }
            b bVar = ex0.k;
            String strH = b.h(bVar, this.b, 0, 0, false, 7, null);
            String strH2 = b.h(bVar, this.c, 0, 0, false, 7, null);
            String str2 = this.d;
            if (str2 == null) {
                t72.a("host == null");
                return null;
            }
            int iB = b();
            List list = this.f;
            ArrayList arrayList2 = new ArrayList(uv.w(list, 10));
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList2.add(b.h(ex0.k, (String) it.next(), 0, 0, false, 7, null));
            }
            List list2 = this.g;
            if (list2 == null) {
                arrayList = null;
            } else {
                List<String> list3 = list2;
                arrayList = new ArrayList(uv.w(list3, 10));
                for (String str3 : list3) {
                    arrayList.add(str3 == null ? null : b.h(ex0.k, str3, 0, 0, true, 3, null));
                }
            }
            String str4 = this.h;
            return new ex0(str, strH, strH2, str2, iB, arrayList2, arrayList, str4 != null ? b.h(ex0.k, str4, 0, 0, false, 7, null) : null, toString());
        }

        public final int b() {
            int i2 = this.e;
            if (i2 != -1) {
                return i2;
            }
            b bVar = ex0.k;
            String str = this.a;
            str.getClass();
            return bVar.c(str);
        }

        public final a c(String str) {
            b bVar;
            String strB;
            List listJ = null;
            if (str != null && (strB = b.b((bVar = ex0.k), str, 0, 0, " \"'<>#", true, false, true, false, null, 211, null)) != null) {
                listJ = bVar.j(strB);
            }
            y(listJ);
            return this;
        }

        public final String d() {
            return this.h;
        }

        public final String e() {
            return this.c;
        }

        public final List f() {
            return this.f;
        }

        public final List g() {
            return this.g;
        }

        public final String h() {
            return this.b;
        }

        public final String i() {
            return this.d;
        }

        public final int j() {
            return this.e;
        }

        public final String k() {
            return this.a;
        }

        public final a l(String str) {
            str.getClass();
            String strE = aw0.e(b.h(ex0.k, str, 0, 0, false, 7, null));
            if (strE != null) {
                A(strE);
                return this;
            }
            kn.a(vz0.h("unexpected host: ", str));
            return null;
        }

        public final boolean m(String str) {
            return vz0.a(str, ".") || as2.z(str, "%2e", true);
        }

        public final boolean n(String str) {
            return vz0.a(str, "..") || as2.z(str, "%2e.", true) || as2.z(str, ".%2e", true) || as2.z(str, "%2e%2e", true);
        }

        public final a o(ex0 ex0Var, String str) throws NumberFormatException {
            int iQ;
            int i2;
            a aVar;
            int i3;
            boolean z;
            char c;
            int i4;
            int i5;
            char c2;
            int i6;
            String str2 = str;
            str2.getClass();
            a aVar2 = null;
            int iA = l23.A(str2, 0, 0, 3, null);
            int iC = l23.C(str2, iA, 0, 2, null);
            C0006a c0006a = i;
            int iG = c0006a.g(str2, iA, iC);
            boolean z2 = true;
            char c3 = '\uffff';
            if (iG != -1) {
                if (as2.I(str2, "https:", iA, true)) {
                    this.a = "https";
                    iA += 6;
                } else {
                    if (!as2.I(str2, "http:", iA, true)) {
                        throw new IllegalArgumentException("Expected URL scheme 'http' or 'https' but was '" + str2.substring(0, iG) + '\'');
                    }
                    this.a = "http";
                    iA += 5;
                }
            } else {
                if (ex0Var == null) {
                    kn.a(vz0.h("Expected URL scheme 'http' or 'https' but no scheme was found for ", str2.length() > 6 ? vz0.h(hs2.f1(str2, 6), "...") : str2));
                    return null;
                }
                this.a = ex0Var.p();
            }
            int iH = c0006a.h(str2, iA, iC);
            char c4 = '?';
            char c5 = '#';
            if (iH >= 2 || ex0Var == null || !vz0.a(ex0Var.p(), this.a)) {
                int i7 = iA + iH;
                boolean z3 = false;
                boolean z4 = false;
                while (true) {
                    iQ = l23.q(str2, "@/\\?#", i7, iC);
                    char cCharAt = iQ != iC ? str2.charAt(iQ) : c3;
                    if (cCharAt == c3 || cCharAt == c5 || cCharAt == '/' || cCharAt == '\\' || cCharAt == c4) {
                        break;
                    }
                    if (cCharAt == '@') {
                        if (z3) {
                            aVar = aVar2;
                            i3 = iC;
                            z = z2;
                            c = c3;
                            StringBuilder sb = new StringBuilder();
                            sb.append(this.c);
                            sb.append("%40");
                            str2 = str;
                            i4 = iQ;
                            sb.append(b.b(ex0.k, str2, i7, iQ, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null));
                            this.c = sb.toString();
                        } else {
                            int iP = l23.p(str2, ':', i7, iQ);
                            b bVar = ex0.k;
                            i3 = iC;
                            c = c3;
                            aVar = aVar2;
                            z = z2;
                            String strB = b.b(bVar, str2, i7, iP, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                            if (z4) {
                                strB = this.b + "%40" + strB;
                            }
                            this.b = strB;
                            if (iP != iQ) {
                                i5 = iQ;
                                this.c = b.b(bVar, str, iP + 1, i5, " \"':;<=>@[]^`{}|/\\?#", true, false, false, false, null, 240, null);
                                z3 = z;
                            } else {
                                i5 = iQ;
                            }
                            str2 = str;
                            i4 = i5;
                            z4 = z;
                        }
                        i7 = i4 + 1;
                        c3 = c;
                        z2 = z;
                        iC = i3;
                        aVar2 = aVar;
                        c4 = '?';
                        c5 = '#';
                    }
                }
                a aVar3 = aVar2;
                i2 = iC;
                char c6 = c3;
                C0006a c0006a2 = i;
                int iF = c0006a2.f(str2, i7, iQ);
                int i8 = iF + 1;
                if (i8 < iQ) {
                    this.d = aw0.e(b.h(ex0.k, str2, i7, iF, false, 4, null));
                    int iE = c0006a2.e(str2, i8, iQ);
                    this.e = iE;
                    if (iE == c6) {
                        dx0.a("Invalid URL port: \"", str2.substring(i8, iQ));
                        return aVar3;
                    }
                } else {
                    b bVar2 = ex0.k;
                    this.d = aw0.e(b.h(bVar2, str2, i7, iF, false, 4, null));
                    String str3 = this.a;
                    str3.getClass();
                    this.e = bVar2.c(str3);
                }
                if (this.d == null) {
                    dx0.a("Invalid URL host: \"", str2.substring(i7, iF));
                    return aVar3;
                }
                iA = iQ;
            } else {
                this.b = ex0Var.g();
                this.c = ex0Var.c();
                this.d = ex0Var.h();
                this.e = ex0Var.l();
                this.f.clear();
                this.f.addAll(ex0Var.e());
                if (iA == iC || str2.charAt(iA) == '#') {
                    c(ex0Var.f());
                }
                i2 = iC;
            }
            int i9 = i2;
            int iQ2 = l23.q(str2, "?#", iA, i9);
            u(str2, iA, iQ2);
            if (iQ2 >= i9 || str2.charAt(iQ2) != '?') {
                c2 = '#';
                i6 = iQ2;
            } else {
                c2 = '#';
                int iP2 = l23.p(str2, '#', iQ2, i9);
                b bVar3 = ex0.k;
                this.g = bVar3.j(b.b(bVar3, str2, iQ2 + 1, iP2, " \"'<>#", true, false, true, false, null, 208, null));
                i6 = iP2;
            }
            if (i6 < i9 && str2.charAt(i6) == c2) {
                this.h = b.b(ex0.k, str2, i6 + 1, i9, "", true, false, false, true, null, 176, null);
            }
            return this;
        }

        public final a p(String str) {
            str.getClass();
            x(b.b(ex0.k, str, 0, 0, " \"':;<=>@[]^`{}|/\\?#", false, false, false, false, null, 251, null));
            return this;
        }

        public final void q() {
            if (((String) this.f.remove(r0.size() - 1)).length() != 0 || this.f.isEmpty()) {
                this.f.add("");
            } else {
                this.f.set(r2.size() - 1, "");
            }
        }

        public final a r(int i2) {
            if (1 > i2 || i2 >= 65536) {
                i23.a(vz0.h("unexpected port: ", Integer.valueOf(i2)));
                return null;
            }
            B(i2);
            return this;
        }

        public final void s(String str, int i2, int i3, boolean z, boolean z2) {
            String strB = b.b(ex0.k, str, i2, i3, " \"<>^`{}|/\\?#", z2, false, false, false, null, 240, null);
            if (m(strB)) {
                return;
            }
            if (n(strB)) {
                q();
                return;
            }
            int length = ((CharSequence) this.f.get(r14.size() - 1)).length();
            List list = this.f;
            if (length == 0) {
                list.set(list.size() - 1, strB);
            } else {
                list.add(strB);
            }
            if (z) {
                this.f.add("");
            }
        }

        public final a t() {
            String strI = i();
            A(strI == null ? null : new i12("[\"<>^`{|}]").g(strI, ""));
            int size = f().size();
            int i2 = 0;
            for (int i3 = 0; i3 < size; i3++) {
                f().set(i3, b.b(ex0.k, (String) f().get(i3), 0, 0, "[]", true, true, false, false, null, 227, null));
            }
            List listG = g();
            if (listG != null) {
                int size2 = listG.size();
                while (i2 < size2) {
                    int i4 = i2 + 1;
                    String str = (String) listG.get(i2);
                    listG.set(i2, str == null ? null : b.b(ex0.k, str, 0, 0, "\\^`{|}", true, true, true, false, null, 195, null));
                    i2 = i4;
                }
            }
            String strD = d();
            w(strD != null ? b.b(ex0.k, strD, 0, 0, " \"#<>\\^`{|}", true, true, false, true, null, 163, null) : null);
            return this;
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00a9  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public String toString() {
            StringBuilder sb = new StringBuilder();
            if (k() != null) {
                sb.append(k());
                sb.append("://");
            } else {
                sb.append("//");
            }
            if (h().length() > 0 || e().length() > 0) {
                sb.append(h());
                if (e().length() > 0) {
                    sb.append(':');
                    sb.append(e());
                }
                sb.append('@');
            }
            if (i() != null) {
                String strI = i();
                strI.getClass();
                if (es2.Q(strI, ':', false, 2, (Object) null)) {
                    sb.append('[');
                    sb.append(i());
                    sb.append(']');
                } else {
                    sb.append(i());
                }
            }
            if (j() != -1 || k() != null) {
                int iB = b();
                if (k() != null) {
                    b bVar = ex0.k;
                    String strK = k();
                    strK.getClass();
                    if (iB != bVar.c(strK)) {
                        sb.append(':');
                        sb.append(iB);
                    }
                }
            }
            b bVar2 = ex0.k;
            bVar2.i(f(), sb);
            if (g() != null) {
                sb.append('?');
                List listG = g();
                listG.getClass();
                bVar2.k(listG, sb);
            }
            if (d() != null) {
                sb.append('#');
                sb.append(d());
            }
            return sb.toString();
        }

        public final void u(String str, int i2, int i3) {
            if (i2 == i3) {
                return;
            }
            char cCharAt = str.charAt(i2);
            if (cCharAt == '/' || cCharAt == '\\') {
                this.f.clear();
                this.f.add("");
                i2++;
            } else {
                List list = this.f;
                list.set(list.size() - 1, "");
            }
            int i4 = i2;
            while (i4 < i3) {
                int iQ = l23.q(str, "/\\", i4, i3);
                boolean z = iQ < i3;
                a aVar = this;
                String str2 = str;
                aVar.s(str2, i4, iQ, z, true);
                if (z) {
                    i4 = iQ + 1;
                    this = aVar;
                    str = str2;
                } else {
                    this = aVar;
                    str = str2;
                    i4 = iQ;
                }
            }
        }

        public final a v(String str) {
            str.getClass();
            if (as2.z(str, "http", true)) {
                C("http");
                return this;
            }
            if (as2.z(str, "https", true)) {
                C("https");
                return this;
            }
            kn.a(vz0.h("unexpected scheme: ", str));
            return null;
        }

        public final void w(String str) {
            this.h = str;
        }

        public final void x(String str) {
            str.getClass();
            this.c = str;
        }

        public final void y(List list) {
            this.g = list;
        }

        public final void z(String str) {
            str.getClass();
            this.b = str;
        }

        /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
        /* renamed from: ex0$a$a, reason: collision with other inner class name */
        public static final class C0006a {
            public /* synthetic */ C0006a(d50 d50Var) {
                this();
            }

            public final int e(String str, int i, int i2) throws NumberFormatException {
                int i3;
                try {
                    i3 = Integer.parseInt(b.b(ex0.k, str, i, i2, "", false, false, false, false, null, 248, null));
                } catch (NumberFormatException unused) {
                }
                if (1 > i3 || i3 >= 65536) {
                    return -1;
                }
                return i3;
            }

            public final int f(String str, int i, int i2) {
                while (i < i2) {
                    char cCharAt = str.charAt(i);
                    if (cCharAt == '[') {
                        do {
                            i++;
                            if (i < i2) {
                            }
                        } while (str.charAt(i) != ']');
                    } else if (cCharAt == ':') {
                        return i;
                    }
                    i++;
                }
                return i2;
            }

            public final int g(String str, int i, int i2) {
                if (i2 - i < 2) {
                    return -1;
                }
                char cCharAt = str.charAt(i);
                if ((vz0.b(cCharAt, 97) >= 0 && vz0.b(cCharAt, 122) <= 0) || (vz0.b(cCharAt, 65) >= 0 && vz0.b(cCharAt, 90) <= 0)) {
                    int i3 = i + 1;
                    while (true) {
                        if (i3 >= i2) {
                            break;
                        }
                        int i4 = i3 + 1;
                        char cCharAt2 = str.charAt(i3);
                        if (('a' <= cCharAt2 && cCharAt2 < '{') || (('A' <= cCharAt2 && cCharAt2 < '[') || (('0' <= cCharAt2 && cCharAt2 < ':') || cCharAt2 == '+' || cCharAt2 == '-' || cCharAt2 == '.'))) {
                            i3 = i4;
                        } else if (cCharAt2 == ':') {
                            return i3;
                        }
                    }
                }
                return -1;
            }

            public final int h(String str, int i, int i2) {
                int i3 = 0;
                while (i < i2) {
                    int i4 = i + 1;
                    char cCharAt = str.charAt(i);
                    if (cCharAt != '\\' && cCharAt != '/') {
                        break;
                    }
                    i3++;
                    i = i4;
                }
                return i3;
            }

            public C0006a() {
            }
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public static /* synthetic */ String b(b bVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 8) != 0) {
                z = false;
            }
            if ((i3 & 16) != 0) {
                z2 = false;
            }
            if ((i3 & 32) != 0) {
                z3 = false;
            }
            if ((i3 & 64) != 0) {
                z4 = false;
            }
            if ((i3 & 128) != 0) {
                charset = null;
            }
            return bVar.a(str, i, i2, str2, z, z2, z3, z4, charset);
        }

        public static /* synthetic */ String h(b bVar, String str, int i, int i2, boolean z, int i3, Object obj) {
            if ((i3 & 1) != 0) {
                i = 0;
            }
            if ((i3 & 2) != 0) {
                i2 = str.length();
            }
            if ((i3 & 4) != 0) {
                z = false;
            }
            return bVar.g(str, i, i2, z);
        }

        public final String a(String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
            str.getClass();
            str2.getClass();
            int iCharCount = i;
            while (iCharCount < i2) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (iCodePointAt < 32 || iCodePointAt == 127 || ((iCodePointAt >= 128 && !z4) || es2.Q(str2, (char) iCodePointAt, false, 2, (Object) null) || ((iCodePointAt == 37 && (!z || (z2 && !e(str, iCharCount, i2)))) || (iCodePointAt == 43 && z3)))) {
                    pn pnVar = new pn();
                    pnVar.O0(str, i, iCharCount);
                    l(pnVar, str, iCharCount, i2, str2, z, z2, z3, z4, charset);
                    return pnVar.O();
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
            return str.substring(i, i2);
        }

        public final int c(String str) {
            str.getClass();
            if (vz0.a(str, "http")) {
                return 80;
            }
            return vz0.a(str, "https") ? 443 : -1;
        }

        public final ex0 d(String str) {
            str.getClass();
            return new a().o(null, str).a();
        }

        public final boolean e(String str, int i, int i2) {
            int i3 = i + 2;
            return i3 < i2 && str.charAt(i) == '%' && l23.I(str.charAt(i + 1)) != -1 && l23.I(str.charAt(i3)) != -1;
        }

        public final ex0 f(String str) {
            str.getClass();
            try {
                return d(str);
            } catch (IllegalArgumentException unused) {
                return null;
            }
        }

        public final String g(String str, int i, int i2, boolean z) {
            str.getClass();
            int i3 = i;
            while (i3 < i2) {
                int i4 = i3 + 1;
                char cCharAt = str.charAt(i3);
                if (cCharAt == '%' || (cCharAt == '+' && z)) {
                    pn pnVar = new pn();
                    pnVar.O0(str, i, i3);
                    m(pnVar, str, i3, i2, z);
                    return pnVar.O();
                }
                i3 = i4;
            }
            return str.substring(i, i2);
        }

        public final void i(List list, StringBuilder sb) {
            list.getClass();
            sb.getClass();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                sb.append('/');
                sb.append((String) list.get(i));
            }
        }

        public final List j(String str) {
            str.getClass();
            ArrayList arrayList = new ArrayList();
            int i = 0;
            while (i <= str.length()) {
                String str2 = str;
                int iC0 = es2.c0(str2, '&', i, false, 4, (Object) null);
                if (iC0 == -1) {
                    iC0 = str2.length();
                }
                int iC02 = es2.c0(str2, '=', i, false, 4, (Object) null);
                if (iC02 == -1 || iC02 > iC0) {
                    arrayList.add(str2.substring(i, iC0));
                    arrayList.add(null);
                } else {
                    arrayList.add(str2.substring(i, iC02));
                    arrayList.add(str2.substring(iC02 + 1, iC0));
                }
                i = iC0 + 1;
                str = str2;
            }
            return arrayList;
        }

        public final void k(List list, StringBuilder sb) {
            list.getClass();
            sb.getClass();
            oz0 oz0VarM = h02.m(h02.n(0, list.size()), 2);
            int iF = oz0VarM.f();
            int iG = oz0VarM.g();
            int iH = oz0VarM.h();
            if ((iH <= 0 || iF > iG) && (iH >= 0 || iG > iF)) {
                return;
            }
            while (true) {
                int i = iF + iH;
                String str = (String) list.get(iF);
                String str2 = (String) list.get(iF + 1);
                if (iF > 0) {
                    sb.append('&');
                }
                sb.append(str);
                if (str2 != null) {
                    sb.append('=');
                    sb.append(str2);
                }
                if (iF == iG) {
                    return;
                } else {
                    iF = i;
                }
            }
        }

        public final void l(pn pnVar, String str, int i, int i2, String str2, boolean z, boolean z2, boolean z3, boolean z4, Charset charset) throws EOFException {
            int iCharCount = i;
            pn pnVar2 = null;
            while (iCharCount < i2) {
                int iCodePointAt = str.codePointAt(iCharCount);
                if (!z || (iCodePointAt != 9 && iCodePointAt != 10 && iCodePointAt != 12 && iCodePointAt != 13)) {
                    if (iCodePointAt == 43 && z3) {
                        pnVar.d0(z ? "+" : "%2B");
                    } else {
                        if (iCodePointAt >= 32 && iCodePointAt != 127 && (iCodePointAt < 128 || z4)) {
                            if (!es2.Q(str2, (char) iCodePointAt, false, 2, (Object) null) && (iCodePointAt != 37 || (z && (!z2 || e(str, iCharCount, i2))))) {
                                pnVar.P0(iCodePointAt);
                            }
                        }
                        if (pnVar2 == null) {
                            pnVar2 = new pn();
                        }
                        if (charset == null || vz0.a(charset, StandardCharsets.UTF_8)) {
                            pnVar2.P0(iCodePointAt);
                        } else {
                            pnVar2.F0(str, iCharCount, Character.charCount(iCodePointAt) + iCharCount, charset);
                        }
                        while (!pnVar2.K()) {
                            byte b = pnVar2.readByte();
                            pnVar.writeByte(37);
                            pnVar.writeByte(ex0.l[((b & 255) >> 4) & 15]);
                            pnVar.writeByte(ex0.l[b & 15]);
                        }
                    }
                }
                iCharCount += Character.charCount(iCodePointAt);
            }
        }

        public final void m(pn pnVar, String str, int i, int i2, boolean z) {
            int i3;
            while (i < i2) {
                int iCodePointAt = str.codePointAt(i);
                if (iCodePointAt == 37 && (i3 = i + 2) < i2) {
                    int I = l23.I(str.charAt(i + 1));
                    int I2 = l23.I(str.charAt(i3));
                    if (I == -1 || I2 == -1) {
                        pnVar.P0(iCodePointAt);
                        i += Character.charCount(iCodePointAt);
                    } else {
                        pnVar.writeByte((I << 4) + I2);
                        i = i3 + Character.charCount(iCodePointAt);
                    }
                } else if (iCodePointAt == 43 && z) {
                    pnVar.writeByte(32);
                    i++;
                } else {
                    pnVar.P0(iCodePointAt);
                    i += Character.charCount(iCodePointAt);
                }
            }
        }

        public b() {
        }
    }
}
