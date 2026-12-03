package defpackage;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class ew0 {
    public static final ew0 a;
    public static final ou0[] b;
    public static final Map c;

    static {
        ew0 ew0Var = new ew0();
        a = ew0Var;
        ou0 ou0Var = new ou0(ou0.j, "");
        uo uoVar = ou0.g;
        ou0 ou0Var2 = new ou0(uoVar, "GET");
        ou0 ou0Var3 = new ou0(uoVar, "POST");
        uo uoVar2 = ou0.h;
        ou0 ou0Var4 = new ou0(uoVar2, "/");
        ou0 ou0Var5 = new ou0(uoVar2, "/index.html");
        uo uoVar3 = ou0.i;
        ou0 ou0Var6 = new ou0(uoVar3, "http");
        ou0 ou0Var7 = new ou0(uoVar3, "https");
        uo uoVar4 = ou0.f;
        b = new ou0[]{ou0Var, ou0Var2, ou0Var3, ou0Var4, ou0Var5, ou0Var6, ou0Var7, new ou0(uoVar4, "200"), new ou0(uoVar4, "204"), new ou0(uoVar4, "206"), new ou0(uoVar4, "304"), new ou0(uoVar4, "400"), new ou0(uoVar4, "404"), new ou0(uoVar4, "500"), new ou0("accept-charset", ""), new ou0("accept-encoding", "gzip, deflate"), new ou0("accept-language", ""), new ou0("accept-ranges", ""), new ou0("accept", ""), new ou0("access-control-allow-origin", ""), new ou0("age", ""), new ou0("allow", ""), new ou0("authorization", ""), new ou0("cache-control", ""), new ou0("content-disposition", ""), new ou0("content-encoding", ""), new ou0("content-language", ""), new ou0("content-length", ""), new ou0("content-location", ""), new ou0("content-range", ""), new ou0("content-type", ""), new ou0("cookie", ""), new ou0("date", ""), new ou0("etag", ""), new ou0("expect", ""), new ou0("expires", ""), new ou0("from", ""), new ou0("host", ""), new ou0("if-match", ""), new ou0("if-modified-since", ""), new ou0("if-none-match", ""), new ou0("if-range", ""), new ou0("if-unmodified-since", ""), new ou0("last-modified", ""), new ou0("link", ""), new ou0("location", ""), new ou0("max-forwards", ""), new ou0("proxy-authenticate", ""), new ou0("proxy-authorization", ""), new ou0("range", ""), new ou0("referer", ""), new ou0("refresh", ""), new ou0("retry-after", ""), new ou0("server", ""), new ou0("set-cookie", ""), new ou0("strict-transport-security", ""), new ou0("transfer-encoding", ""), new ou0("user-agent", ""), new ou0("vary", ""), new ou0("via", ""), new ou0("www-authenticate", "")};
        c = ew0Var.d();
    }

    public final uo a(uo uoVar) throws IOException {
        uoVar.getClass();
        int iB = uoVar.B();
        int i = 0;
        while (i < iB) {
            int i2 = i + 1;
            byte bJ = uoVar.j(i);
            if (65 <= bJ && bJ <= 90) {
                uq0.a(vz0.h("PROTOCOL_ERROR response malformed: mixed case name: ", uoVar.E()));
                return null;
            }
            i = i2;
        }
        return uoVar;
    }

    public final Map b() {
        return c;
    }

    public final ou0[] c() {
        return b;
    }

    public final Map d() {
        ou0[] ou0VarArr = b;
        LinkedHashMap linkedHashMap = new LinkedHashMap(ou0VarArr.length);
        int length = ou0VarArr.length;
        int i = 0;
        while (i < length) {
            int i2 = i + 1;
            ou0[] ou0VarArr2 = b;
            if (!linkedHashMap.containsKey(ou0VarArr2[i].a)) {
                linkedHashMap.put(ou0VarArr2[i].a, Integer.valueOf(i));
            }
            i = i2;
        }
        Map mapUnmodifiableMap = Collections.unmodifiableMap(linkedHashMap);
        mapUnmodifiableMap.getClass();
        return mapUnmodifiableMap;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public int a;
        public final boolean b;
        public final pn c;
        public int d;
        public boolean e;
        public int f;
        public ou0[] g;
        public int h;
        public int i;
        public int j;

        public b(int i, boolean z, pn pnVar) {
            pnVar.getClass();
            this.a = i;
            this.b = z;
            this.c = pnVar;
            this.d = Integer.MAX_VALUE;
            this.f = i;
            this.g = new ou0[8];
            this.h = r1.length - 1;
        }

        public final void a() {
            int i = this.f;
            int i2 = this.j;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    c(i2 - i);
                }
            }
        }

        public final void b() {
            mj.o(this.g, (Object) null, 0, 0, 6, (Object) null);
            this.h = this.g.length - 1;
            this.i = 0;
            this.j = 0;
        }

        public final int c(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.g.length;
                while (true) {
                    length--;
                    i2 = this.h;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    ou0 ou0Var = this.g[length];
                    ou0Var.getClass();
                    i -= ou0Var.c;
                    int i4 = this.j;
                    ou0 ou0Var2 = this.g[length];
                    ou0Var2.getClass();
                    this.j = i4 - ou0Var2.c;
                    this.i--;
                    i3++;
                }
                ou0[] ou0VarArr = this.g;
                System.arraycopy(ou0VarArr, i2 + 1, ou0VarArr, i2 + 1 + i3, this.i);
                ou0[] ou0VarArr2 = this.g;
                int i5 = this.h;
                Arrays.fill(ou0VarArr2, i5 + 1, i5 + 1 + i3, (Object) null);
                this.h += i3;
            }
            return i3;
        }

        public final void d(ou0 ou0Var) {
            int i = ou0Var.c;
            int i2 = this.f;
            if (i > i2) {
                b();
                return;
            }
            c((this.j + i) - i2);
            int i3 = this.i + 1;
            ou0[] ou0VarArr = this.g;
            if (i3 > ou0VarArr.length) {
                ou0[] ou0VarArr2 = new ou0[ou0VarArr.length * 2];
                System.arraycopy(ou0VarArr, 0, ou0VarArr2, ou0VarArr.length, ou0VarArr.length);
                this.h = this.g.length - 1;
                this.g = ou0VarArr2;
            }
            int i4 = this.h;
            this.h = i4 - 1;
            this.g[i4] = ou0Var;
            this.i++;
            this.j += i;
        }

        public final void e(int i) {
            this.a = i;
            int iMin = Math.min(i, 16384);
            int i2 = this.f;
            if (i2 == iMin) {
                return;
            }
            if (iMin < i2) {
                this.d = Math.min(this.d, iMin);
            }
            this.e = true;
            this.f = iMin;
            a();
        }

        public final void f(uo uoVar) {
            uoVar.getClass();
            if (this.b) {
                fx0 fx0Var = fx0.a;
                if (fx0Var.d(uoVar) < uoVar.B()) {
                    pn pnVar = new pn();
                    fx0Var.c(uoVar, pnVar);
                    uo uoVarO0 = pnVar.o0();
                    h(uoVarO0.B(), 127, 128);
                    this.c.i0(uoVarO0);
                    return;
                }
            }
            h(uoVar.B(), 127, 0);
            this.c.i0(uoVar);
        }

        /* JADX WARN: Removed duplicated region for block: B:22:0x0077  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void g(List list) {
            int length;
            int length2;
            list.getClass();
            if (this.e) {
                int i = this.d;
                if (i < this.f) {
                    h(i, 31, 32);
                }
                this.e = false;
                this.d = Integer.MAX_VALUE;
                h(this.f, 31, 32);
            }
            int size = list.size();
            int i2 = 0;
            while (i2 < size) {
                int i3 = i2 + 1;
                ou0 ou0Var = (ou0) list.get(i2);
                uo uoVarD = ou0Var.a.D();
                uo uoVar = ou0Var.b;
                ew0 ew0Var = ew0.a;
                Integer num = (Integer) ew0Var.b().get(uoVarD);
                if (num != null) {
                    int iIntValue = num.intValue();
                    length2 = iIntValue + 1;
                    if (2 > length2 || length2 >= 8) {
                        length = length2;
                        length2 = -1;
                    } else if (vz0.a(ew0Var.c()[iIntValue].b, uoVar)) {
                        length = length2;
                    } else if (vz0.a(ew0Var.c()[length2].b, uoVar)) {
                        length = length2;
                        length2 = iIntValue + 2;
                    }
                } else {
                    length = -1;
                    length2 = -1;
                }
                if (length2 == -1) {
                    int i4 = this.h + 1;
                    int length3 = this.g.length;
                    while (true) {
                        if (i4 >= length3) {
                            break;
                        }
                        int i5 = i4 + 1;
                        ou0 ou0Var2 = this.g[i4];
                        ou0Var2.getClass();
                        if (vz0.a(ou0Var2.a, uoVarD)) {
                            ou0 ou0Var3 = this.g[i4];
                            ou0Var3.getClass();
                            if (vz0.a(ou0Var3.b, uoVar)) {
                                length2 = ew0.a.c().length + (i4 - this.h);
                                break;
                            } else if (length == -1) {
                                length = ew0.a.c().length + (i4 - this.h);
                            }
                        }
                        i4 = i5;
                    }
                }
                if (length2 != -1) {
                    h(length2, 127, 128);
                } else if (length == -1) {
                    this.c.writeByte(64);
                    f(uoVarD);
                    f(uoVar);
                    d(ou0Var);
                } else if (!uoVarD.C(ou0.e) || vz0.a(ou0.j, uoVarD)) {
                    h(length, 63, 64);
                    f(uoVar);
                    d(ou0Var);
                } else {
                    h(length, 15, 0);
                    f(uoVar);
                }
                i2 = i3;
            }
        }

        public final void h(int i, int i2, int i3) {
            pn pnVar = this.c;
            if (i < i2) {
                pnVar.writeByte(i3 | i);
                return;
            }
            pnVar.writeByte(i3 | i2);
            int i4 = i - i2;
            while (true) {
                pn pnVar2 = this.c;
                if (i4 < 128) {
                    pnVar2.writeByte(i4);
                    return;
                } else {
                    pnVar2.writeByte(128 | (i4 & 127));
                    i4 >>>= 7;
                }
            }
        }

        public /* synthetic */ b(int i, boolean z, pn pnVar, int i2, d50 d50Var) {
            this((i2 & 1) != 0 ? 4096 : i, (i2 & 2) != 0 ? true : z, pnVar);
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public final int a;
        public int b;
        public final List c;
        public final xn d;
        public ou0[] e;
        public int f;
        public int g;
        public int h;

        public a(cp2 cp2Var, int i, int i2) {
            cp2Var.getClass();
            this.a = i;
            this.b = i2;
            this.c = new ArrayList();
            this.d = bm1.d(cp2Var);
            this.e = new ou0[8];
            this.f = r1.length - 1;
        }

        public final void a() {
            int i = this.b;
            int i2 = this.h;
            if (i < i2) {
                if (i == 0) {
                    b();
                } else {
                    d(i2 - i);
                }
            }
        }

        public final void b() {
            mj.o(this.e, (Object) null, 0, 0, 6, (Object) null);
            this.f = this.e.length - 1;
            this.g = 0;
            this.h = 0;
        }

        public final int c(int i) {
            return this.f + 1 + i;
        }

        public final int d(int i) {
            int i2;
            int i3 = 0;
            if (i > 0) {
                int length = this.e.length;
                while (true) {
                    length--;
                    i2 = this.f;
                    if (length < i2 || i <= 0) {
                        break;
                    }
                    ou0 ou0Var = this.e[length];
                    ou0Var.getClass();
                    int i4 = ou0Var.c;
                    i -= i4;
                    this.h -= i4;
                    this.g--;
                    i3++;
                }
                ou0[] ou0VarArr = this.e;
                System.arraycopy(ou0VarArr, i2 + 1, ou0VarArr, i2 + 1 + i3, this.g);
                this.f += i3;
            }
            return i3;
        }

        public final List e() {
            List listV0 = bw.v0(this.c);
            this.c.clear();
            return listV0;
        }

        public final uo f(int i) throws IOException {
            if (h(i)) {
                return ew0.a.c()[i].a;
            }
            int iC = c(i - ew0.a.c().length);
            if (iC >= 0) {
                ou0[] ou0VarArr = this.e;
                if (iC < ou0VarArr.length) {
                    ou0 ou0Var = ou0VarArr[iC];
                    ou0Var.getClass();
                    return ou0Var.a;
                }
            }
            uq0.a(vz0.h("Header index too large ", Integer.valueOf(i + 1)));
            return null;
        }

        public final void g(int i, ou0 ou0Var) {
            this.c.add(ou0Var);
            int i2 = ou0Var.c;
            if (i != -1) {
                ou0 ou0Var2 = this.e[c(i)];
                ou0Var2.getClass();
                i2 -= ou0Var2.c;
            }
            int i3 = this.b;
            if (i2 > i3) {
                b();
                return;
            }
            int iD = d((this.h + i2) - i3);
            if (i == -1) {
                int i4 = this.g + 1;
                ou0[] ou0VarArr = this.e;
                if (i4 > ou0VarArr.length) {
                    ou0[] ou0VarArr2 = new ou0[ou0VarArr.length * 2];
                    System.arraycopy(ou0VarArr, 0, ou0VarArr2, ou0VarArr.length, ou0VarArr.length);
                    this.f = this.e.length - 1;
                    this.e = ou0VarArr2;
                }
                int i5 = this.f;
                this.f = i5 - 1;
                this.e[i5] = ou0Var;
                this.g++;
            } else {
                this.e[i + c(i) + iD] = ou0Var;
            }
            this.h += i2;
        }

        public final boolean h(int i) {
            return i >= 0 && i <= ew0.a.c().length - 1;
        }

        public final int i() {
            return l23.d(this.d.readByte(), 255);
        }

        public final uo j() {
            int i = i();
            boolean z = (i & 128) == 128;
            long jM = m(i, 127);
            if (!z) {
                return this.d.x(jM);
            }
            pn pnVar = new pn();
            fx0.a.b(this.d, jM, pnVar);
            return pnVar.o0();
        }

        public final void k() throws IOException {
            while (!this.d.K()) {
                int iD = l23.d(this.d.readByte(), 255);
                if (iD == 128) {
                    uq0.a("index == 0");
                    return;
                }
                if ((iD & 128) == 128) {
                    l(m(iD, 127) - 1);
                } else if (iD == 64) {
                    o();
                } else if ((iD & 64) == 64) {
                    n(m(iD, 63) - 1);
                } else if ((iD & 32) == 32) {
                    int iM = m(iD, 31);
                    this.b = iM;
                    if (iM < 0 || iM > this.a) {
                        uq0.a(vz0.h("Invalid dynamic table size update ", Integer.valueOf(iM)));
                        return;
                    }
                    a();
                } else if (iD == 16 || iD == 0) {
                    q();
                } else {
                    p(m(iD, 15) - 1);
                }
            }
        }

        public final void l(int i) throws IOException {
            if (h(i)) {
                this.c.add(ew0.a.c()[i]);
                return;
            }
            int iC = c(i - ew0.a.c().length);
            if (iC >= 0) {
                ou0[] ou0VarArr = this.e;
                if (iC < ou0VarArr.length) {
                    List list = this.c;
                    ou0 ou0Var = ou0VarArr[iC];
                    ou0Var.getClass();
                    list.add(ou0Var);
                    return;
                }
            }
            uq0.a(vz0.h("Header index too large ", Integer.valueOf(i + 1)));
        }

        public final int m(int i, int i2) {
            int i3 = i & i2;
            if (i3 < i2) {
                return i3;
            }
            int i4 = 0;
            while (true) {
                int i5 = i();
                if ((i5 & 128) == 0) {
                    return i2 + (i5 << i4);
                }
                i2 += (i5 & 127) << i4;
                i4 += 7;
            }
        }

        public final void n(int i) {
            g(-1, new ou0(f(i), j()));
        }

        public final void o() {
            g(-1, new ou0(ew0.a.a(j()), j()));
        }

        public final void p(int i) throws IOException {
            this.c.add(new ou0(f(i), j()));
        }

        public final void q() throws IOException {
            this.c.add(new ou0(ew0.a.a(j()), j()));
        }

        public /* synthetic */ a(cp2 cp2Var, int i, int i2, int i3, d50 d50Var) {
            this(cp2Var, i, (i3 & 4) != 0 ? i : i2);
        }
    }
}
