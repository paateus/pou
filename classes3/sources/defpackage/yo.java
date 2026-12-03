package defpackage;

import java.util.concurrent.TimeUnit;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public final class yo {
    public static final b n = new b(null);
    public static final yo o = new a().d().a();
    public static final yo p = new a().e().c(Integer.MAX_VALUE, TimeUnit.SECONDS).a();
    public final boolean a;
    public final boolean b;
    public final int c;
    public final int d;
    public final boolean e;
    public final boolean f;
    public final boolean g;
    public final int h;
    public final int i;
    public final boolean j;
    public final boolean k;
    public final boolean l;
    public String m;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public boolean a;
        public boolean b;
        public int c = -1;
        public int d = -1;
        public int e = -1;
        public boolean f;
        public boolean g;
        public boolean h;

        public final yo a() {
            return new yo(this.a, this.b, this.c, -1, false, false, false, this.d, this.e, this.f, this.g, this.h, null, null);
        }

        public final int b(long j) {
            if (j > 2147483647L) {
                return Integer.MAX_VALUE;
            }
            return (int) j;
        }

        public final a c(int i, TimeUnit timeUnit) {
            timeUnit.getClass();
            if (i >= 0) {
                this.d = b(timeUnit.toSeconds(i));
                return this;
            }
            i23.a(vz0.h("maxStale < 0: ", Integer.valueOf(i)));
            return null;
        }

        public final a d() {
            this.a = true;
            return this;
        }

        public final a e() {
            this.f = true;
            return this;
        }
    }

    public yo(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str) {
        this.a = z;
        this.b = z2;
        this.c = i;
        this.d = i2;
        this.e = z3;
        this.f = z4;
        this.g = z5;
        this.h = i3;
        this.i = i4;
        this.j = z6;
        this.k = z7;
        this.l = z8;
        this.m = str;
    }

    public final boolean a() {
        return this.l;
    }

    public final boolean b() {
        return this.e;
    }

    public final boolean c() {
        return this.f;
    }

    public final int d() {
        return this.c;
    }

    public final int e() {
        return this.h;
    }

    public final int f() {
        return this.i;
    }

    public final boolean g() {
        return this.g;
    }

    public final boolean h() {
        return this.a;
    }

    public final boolean i() {
        return this.b;
    }

    public final boolean j() {
        return this.k;
    }

    public final boolean k() {
        return this.j;
    }

    public final int l() {
        return this.d;
    }

    public String toString() {
        String str = this.m;
        if (str != null) {
            return str;
        }
        StringBuilder sb = new StringBuilder();
        if (h()) {
            sb.append("no-cache, ");
        }
        if (i()) {
            sb.append("no-store, ");
        }
        if (d() != -1) {
            sb.append("max-age=");
            sb.append(d());
            sb.append(", ");
        }
        if (l() != -1) {
            sb.append("s-maxage=");
            sb.append(l());
            sb.append(", ");
        }
        if (b()) {
            sb.append("private, ");
        }
        if (c()) {
            sb.append("public, ");
        }
        if (g()) {
            sb.append("must-revalidate, ");
        }
        if (e() != -1) {
            sb.append("max-stale=");
            sb.append(e());
            sb.append(", ");
        }
        if (f() != -1) {
            sb.append("min-fresh=");
            sb.append(f());
            sb.append(", ");
        }
        if (k()) {
            sb.append("only-if-cached, ");
        }
        if (j()) {
            sb.append("no-transform, ");
        }
        if (a()) {
            sb.append("immutable, ");
        }
        if (sb.length() == 0) {
            return "";
        }
        sb.delete(sb.length() - 2, sb.length());
        String string = sb.toString();
        this.m = string;
        return string;
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class b {
        public /* synthetic */ b(d50 d50Var) {
            this();
        }

        public final int a(String str, String str2, int i) {
            int length = str.length();
            while (i < length) {
                int i2 = i + 1;
                if (es2.Q(str2, str.charAt(i), false, 2, (Object) null)) {
                    return i;
                }
                i = i2;
            }
            return str.length();
        }

        /* JADX WARN: Removed duplicated region for block: B:15:0x004b  */
        /* JADX WARN: Removed duplicated region for block: B:76:0x00d7 A[SYNTHETIC] */
        /* JADX WARN: Removed duplicated region for block: B:78:0x00cf A[SYNTHETIC] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final yo b(pu0 pu0Var) {
            int i;
            boolean z;
            String str;
            int iA;
            String string;
            boolean z2;
            b bVar = this;
            pu0Var.getClass();
            int size = pu0Var.size();
            boolean z3 = true;
            boolean z4 = true;
            int i2 = 0;
            String str2 = null;
            boolean z5 = false;
            boolean z6 = false;
            int iW = -1;
            int iW2 = -1;
            boolean z7 = false;
            boolean z8 = false;
            boolean z9 = false;
            int iW3 = -1;
            int iW4 = -1;
            boolean z10 = false;
            boolean z11 = false;
            boolean z12 = false;
            while (i2 < size) {
                int i3 = i2 + 1;
                String strD = pu0Var.d(i2);
                String strG = pu0Var.g(i2);
                if (as2.z(strD, "Cache-Control", z3)) {
                    if (str2 == null) {
                        str2 = strG;
                    }
                    i = 0;
                    while (i < strG.length()) {
                        int iA2 = bVar.a(strG, "=,;", i);
                        String string2 = es2.a1(strG.substring(i, iA2)).toString();
                        if (iA2 != strG.length()) {
                            z = z3;
                            if (strG.charAt(iA2) != ',' && strG.charAt(iA2) != ';') {
                                int iD = l23.D(strG, iA2 + 1);
                                if (iD >= strG.length() || strG.charAt(iD) != '\"') {
                                    str = strG;
                                    iA = bVar.a(str, ",;", iD);
                                    string = es2.a1(str.substring(iD, iA)).toString();
                                } else {
                                    int i4 = iD + 1;
                                    String str3 = strG;
                                    int iC0 = es2.c0(str3, '\"', i4, false, 4, (Object) null);
                                    str = str3;
                                    iA = iC0 + 1;
                                    string = str.substring(i4, iC0);
                                }
                            }
                            z2 = z;
                            if (!as2.z("no-cache", string2, z2)) {
                                z5 = z2;
                                strG = str;
                                i = iA;
                                bVar = this;
                                z3 = z5;
                            } else if (as2.z("no-store", string2, z2)) {
                                z6 = z2;
                                strG = str;
                                i = iA;
                                bVar = this;
                                z3 = z6;
                            } else {
                                if (as2.z("max-age", string2, z2)) {
                                    iW = l23.W(string, -1);
                                } else if (as2.z("s-maxage", string2, z2)) {
                                    iW2 = l23.W(string, -1);
                                } else if (as2.z("private", string2, z2)) {
                                    z7 = z2;
                                    strG = str;
                                    i = iA;
                                    bVar = this;
                                    z3 = z7;
                                } else if (as2.z("public", string2, z2)) {
                                    z8 = z2;
                                    strG = str;
                                    i = iA;
                                    bVar = this;
                                    z3 = z8;
                                } else if (as2.z("must-revalidate", string2, z2)) {
                                    z9 = z2;
                                    strG = str;
                                    i = iA;
                                    bVar = this;
                                    z3 = z9;
                                } else if (as2.z("max-stale", string2, z2)) {
                                    iW3 = l23.W(string, Integer.MAX_VALUE);
                                } else if (as2.z("min-fresh", string2, z2)) {
                                    iW4 = l23.W(string, -1);
                                } else if (as2.z("only-if-cached", string2, z2)) {
                                    z10 = z2;
                                    strG = str;
                                    i = iA;
                                    bVar = this;
                                    z3 = z10;
                                } else if (as2.z("no-transform", string2, z2)) {
                                    z11 = z2;
                                    strG = str;
                                    i = iA;
                                    bVar = this;
                                    z3 = z11;
                                } else if (as2.z("immutable", string2, z2)) {
                                    z12 = z2;
                                    strG = str;
                                    i = iA;
                                    bVar = this;
                                    z3 = z12;
                                }
                                strG = str;
                                i = iA;
                                z3 = z2;
                                bVar = this;
                            }
                        } else {
                            z = z3;
                        }
                        str = strG;
                        iA = iA2 + 1;
                        string = null;
                        z2 = z;
                        if (!as2.z("no-cache", string2, z2)) {
                        }
                    }
                    bVar = this;
                    i2 = i3;
                } else if (!as2.z(strD, "Pragma", z3)) {
                    bVar = this;
                    i2 = i3;
                }
                z4 = false;
                i = 0;
                while (i < strG.length()) {
                }
                bVar = this;
                i2 = i3;
            }
            return new yo(z5, z6, iW, iW2, z7, z8, z9, iW3, iW4, z10, z11, z12, !z4 ? null : str2, null);
        }

        public b() {
        }
    }

    public /* synthetic */ yo(boolean z, boolean z2, int i, int i2, boolean z3, boolean z4, boolean z5, int i3, int i4, boolean z6, boolean z7, boolean z8, String str, d50 d50Var) {
        this(z, z2, i, i2, z3, z4, z5, i3, i4, z6, z7, z8, str);
    }
}
