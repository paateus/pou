package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public abstract class p {
    public int a;
    public String c;
    public final e41 b = new e41();
    public StringBuilder d = new StringBuilder();

    public static /* synthetic */ Void y(p pVar, String str, int i, String str2, int i2, Object obj) {
        if (obj != null) {
            nk.a("Super calls with default arguments not supported in this target, function: fail");
            return null;
        }
        if ((i2 & 2) != 0) {
            i = pVar.a;
        }
        if ((i2 & 4) != 0) {
            str2 = "";
        }
        return pVar.x(str, i, str2);
    }

    public final void A(String str) {
        str.getClass();
        x("Encountered an unknown key '" + str + '\'', es2.j0(K(0, this.a), str, 0, false, 6, null), "Use 'ignoreUnknownKeys = true' in 'Json {}' builder to ignore unknown keys.");
        throw new l71();
    }

    public final int B(CharSequence charSequence, int i) {
        char cCharAt = charSequence.charAt(i);
        if ('0' <= cCharAt && cCharAt < ':') {
            return cCharAt - '0';
        }
        if ('a' <= cCharAt && cCharAt < 'g') {
            return cCharAt - 'W';
        }
        if ('A' <= cCharAt && cCharAt < 'G') {
            return cCharAt - '7';
        }
        y(this, "Invalid toHexChar char '" + cCharAt + "' in unicode escape", 0, null, 6, null);
        jb4.a();
        return 0;
    }

    public final StringBuilder C() {
        return this.d;
    }

    public abstract CharSequence D();

    public final boolean E(char c) {
        return !(c == '}' || c == ']' || c == ':' || c == ',');
    }

    public final byte F() {
        CharSequence charSequenceD = D();
        int i = this.a;
        while (true) {
            int iH = H(i);
            if (iH == -1) {
                this.a = iH;
                return (byte) 10;
            }
            char cCharAt = charSequenceD.charAt(iH);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = iH;
                return q.a(cCharAt);
            }
            i = iH + 1;
        }
    }

    public final String G(boolean z) {
        String strQ;
        byte bF = F();
        if (z) {
            if (bF != 1 && bF != 0) {
                return null;
            }
            strQ = s();
        } else {
            if (bF != 1) {
                return null;
            }
            strQ = q();
        }
        this.c = strQ;
        return strQ;
    }

    public abstract int H(int i);

    public final void I(boolean z) {
        ArrayList arrayList = new ArrayList();
        byte bF = F();
        if (bF != 8 && bF != 6) {
            s();
            return;
        }
        while (true) {
            byte bF2 = F();
            if (bF2 != 1) {
                if (bF2 == 8 || bF2 == 6) {
                    arrayList.add(Byte.valueOf(bF2));
                } else if (bF2 == 9) {
                    if (((Number) bw.e0(arrayList)).byteValue() != 8) {
                        throw r31.f(this.a, "found ] instead of } at path: " + this.b, D());
                    }
                    yv.K(arrayList);
                } else if (bF2 == 7) {
                    if (((Number) bw.e0(arrayList)).byteValue() != 6) {
                        throw r31.f(this.a, "found } instead of ] at path: " + this.b, D());
                    }
                    yv.K(arrayList);
                } else if (bF2 == 10) {
                    y(this, "Unexpected end of input due to malformed JSON during ignoring unknown keys", 0, null, 6, null);
                    jb4.a();
                    return;
                }
                m();
                if (arrayList.size() == 0) {
                    return;
                }
            } else if (z) {
                s();
            } else {
                k();
            }
        }
    }

    public int J() {
        int iH;
        char cCharAt;
        int i = this.a;
        while (true) {
            iH = H(i);
            if (iH == -1 || !((cCharAt = D().charAt(iH)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
                break;
            }
            i = iH + 1;
        }
        this.a = iH;
        return iH;
    }

    public String K(int i, int i2) {
        return D().subSequence(i, i2).toString();
    }

    public final String L() {
        String str = this.c;
        str.getClass();
        this.c = null;
        return str;
    }

    public abstract boolean M();

    public final boolean N() {
        int iH = H(J());
        int length = D().length() - iH;
        if (length < 4 || iH == -1) {
            return true;
        }
        for (int i = 0; i < 4; i++) {
            if ("null".charAt(i) != D().charAt(iH + i)) {
                return true;
            }
        }
        if (length > 4 && q.a(D().charAt(iH + 4)) == 0) {
            return true;
        }
        this.a = iH + 4;
        return false;
    }

    public final void O(char c) {
        int i = this.a - 1;
        this.a = i;
        if (i >= 0 && c == '\"' && vz0.a(s(), "null")) {
            x("Expected string literal but 'null' literal was found", this.a - 4, "Use 'coerceInputValues = true' in 'Json {}` builder to coerce nulls to default values.");
            throw new l71();
        }
        z(q.a(c));
        throw new l71();
    }

    public final boolean P() {
        return D().charAt(this.a - 1) != '\"';
    }

    public final int b(int i) {
        int iH = H(i);
        if (iH == -1) {
            y(this, "Expected escape sequence to continue, got EOF", 0, null, 6, null);
            jb4.a();
            return 0;
        }
        int i2 = iH + 1;
        char cCharAt = D().charAt(iH);
        if (cCharAt == 'u') {
            return d(D(), i2);
        }
        char cB = q.b(cCharAt);
        if (cB != 0) {
            this.d.append(cB);
            return i2;
        }
        y(this, "Invalid escaped char '" + cCharAt + '\'', 0, null, 6, null);
        jb4.a();
        return 0;
    }

    public final int c(int i, int i2) {
        e(i, i2);
        return b(i2 + 1);
    }

    public final int d(CharSequence charSequence, int i) {
        int i2 = i + 4;
        if (i2 < charSequence.length()) {
            this.d.append((char) ((B(charSequence, i) << 12) + (B(charSequence, i + 1) << 8) + (B(charSequence, i + 2) << 4) + B(charSequence, i + 3)));
            return i2;
        }
        this.a = i;
        v();
        if (this.a + 4 < charSequence.length()) {
            return d(charSequence, this.a);
        }
        y(this, "Unexpected EOF during unicode escape", 0, null, 6, null);
        jb4.a();
        return 0;
    }

    public void e(int i, int i2) {
        this.d.append(D(), i, i2);
    }

    public abstract boolean f();

    public final boolean g() {
        return h(J());
    }

    public final boolean h(int i) {
        int iH = H(i);
        if (iH >= D().length() || iH == -1) {
            y(this, "EOF", 0, null, 6, null);
            jb4.a();
            return false;
        }
        int i2 = iH + 1;
        int iCharAt = D().charAt(iH) | ' ';
        if (iCharAt == 102) {
            j("alse", i2);
            return false;
        }
        if (iCharAt == 116) {
            j("rue", i2);
            return true;
        }
        y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
        jb4.a();
        return false;
    }

    public final boolean i() {
        boolean z;
        int iJ = J();
        if (iJ == D().length()) {
            y(this, "EOF", 0, null, 6, null);
            jb4.a();
            return false;
        }
        if (D().charAt(iJ) == '\"') {
            iJ++;
            z = true;
        } else {
            z = false;
        }
        boolean zH = h(iJ);
        if (!z) {
            return zH;
        }
        if (this.a == D().length()) {
            y(this, "EOF", 0, null, 6, null);
            jb4.a();
            return false;
        }
        if (D().charAt(this.a) == '\"') {
            this.a++;
            return zH;
        }
        y(this, "Expected closing quotation mark", 0, null, 6, null);
        jb4.a();
        return false;
    }

    public final void j(String str, int i) {
        if (D().length() - i < str.length()) {
            y(this, "Unexpected end of boolean literal", 0, null, 6, null);
            jb4.a();
            return;
        }
        int length = str.length();
        for (int i2 = 0; i2 < length; i2++) {
            if (str.charAt(i2) != (D().charAt(i + i2) | ' ')) {
                y(this, "Expected valid boolean literal prefix, but had '" + s() + '\'', 0, null, 6, null);
                jb4.a();
                return;
            }
        }
        this.a = i + str.length();
    }

    public abstract String k();

    public abstract String l(String str, boolean z);

    public abstract byte m();

    public final byte n(byte b) {
        byte bM = m();
        if (bM == b) {
            return bM;
        }
        z(b);
        jb4.a();
        return (byte) 0;
    }

    public void o(char c) {
        v();
        CharSequence charSequenceD = D();
        int i = this.a;
        while (true) {
            int iH = H(i);
            if (iH == -1) {
                this.a = iH;
                O(c);
                return;
            }
            int i2 = iH + 1;
            char cCharAt = charSequenceD.charAt(iH);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = i2;
                if (cCharAt == c) {
                    return;
                } else {
                    O(c);
                }
            }
            i = i2;
        }
    }

    public final long p() {
        boolean z;
        int iH = H(J());
        if (iH >= D().length() || iH == -1) {
            y(this, "EOF", 0, null, 6, null);
            jb4.a();
            return 0L;
        }
        if (D().charAt(iH) == '\"') {
            iH++;
            if (iH == D().length()) {
                y(this, "EOF", 0, null, 6, null);
                jb4.a();
                return 0L;
            }
            z = true;
        } else {
            z = false;
        }
        int i = iH;
        boolean z2 = false;
        boolean z3 = true;
        long j = 0;
        while (z3) {
            char cCharAt = D().charAt(i);
            if (cCharAt != '-') {
                if (q.a(cCharAt) != 0) {
                    break;
                }
                i++;
                z3 = i != D().length();
                int i2 = cCharAt - '0';
                if (i2 < 0 || i2 >= 10) {
                    y(this, "Unexpected symbol '" + cCharAt + "' in numeric literal", 0, null, 6, null);
                    jb4.a();
                    return 0L;
                }
                j = (j * 10) - i2;
                if (j > 0) {
                    y(this, "Numeric value overflow", 0, null, 6, null);
                    jb4.a();
                    return 0L;
                }
            } else {
                if (i != iH) {
                    y(this, "Unexpected symbol '-' in numeric literal", 0, null, 6, null);
                    jb4.a();
                    return 0L;
                }
                i++;
                z2 = true;
            }
        }
        if (iH == i || (z2 && iH == i - 1)) {
            y(this, "Expected numeric literal", 0, null, 6, null);
            jb4.a();
            return 0L;
        }
        if (z) {
            if (!z3) {
                y(this, "EOF", 0, null, 6, null);
                jb4.a();
                return 0L;
            }
            if (D().charAt(i) != '\"') {
                y(this, "Expected closing quotation mark", 0, null, 6, null);
                jb4.a();
                return 0L;
            }
            i++;
        }
        this.a = i;
        if (z2) {
            return j;
        }
        if (j != Long.MIN_VALUE) {
            return -j;
        }
        y(this, "Numeric value overflow", 0, null, 6, null);
        jb4.a();
        return 0L;
    }

    public final String q() {
        return this.c != null ? L() : k();
    }

    public final String r(CharSequence charSequence, int i, int i2) {
        charSequence.getClass();
        int iH = i;
        boolean z = false;
        char cCharAt = charSequence.charAt(i2);
        int i3 = i2;
        while (cCharAt != '\"') {
            if (cCharAt == '\\') {
                iH = H(c(iH, i3));
                if (iH == -1) {
                    y(this, "EOF", iH, null, 4, null);
                    jb4.a();
                    return null;
                }
            } else {
                i3++;
                if (i3 >= charSequence.length()) {
                    e(iH, i3);
                    iH = H(i3);
                    if (iH == -1) {
                        y(this, "EOF", iH, null, 4, null);
                        jb4.a();
                        return null;
                    }
                } else {
                    continue;
                    cCharAt = charSequence.charAt(i3);
                }
            }
            i3 = iH;
            z = true;
            cCharAt = charSequence.charAt(i3);
        }
        String strK = !z ? K(iH, i3) : u(iH, i3);
        this.a = i3 + 1;
        return strK;
    }

    public final String s() {
        if (this.c != null) {
            return L();
        }
        int iJ = J();
        if (iJ >= D().length() || iJ == -1) {
            y(this, "EOF", iJ, null, 4, null);
            jb4.a();
            return null;
        }
        byte bA = q.a(D().charAt(iJ));
        if (bA == 1) {
            return q();
        }
        if (bA != 0) {
            y(this, "Expected beginning of the string, but got " + D().charAt(iJ), 0, null, 6, null);
            jb4.a();
            return null;
        }
        boolean z = false;
        while (q.a(D().charAt(iJ)) == 0) {
            iJ++;
            if (iJ >= D().length()) {
                e(this.a, iJ);
                int iH = H(iJ);
                if (iH == -1) {
                    this.a = iJ;
                    return u(0, 0);
                }
                iJ = iH;
                z = true;
            }
        }
        int i = this.a;
        String strK = !z ? K(i, iJ) : u(i, iJ);
        this.a = iJ;
        return strK;
    }

    public final String t() {
        String strS = s();
        if (!vz0.a(strS, "null") || !P()) {
            return strS;
        }
        y(this, "Unexpected 'null' value instead of string literal", 0, null, 6, null);
        jb4.a();
        return null;
    }

    public String toString() {
        return "JsonReader(source='" + ((Object) D()) + "', currentPosition=" + this.a + ')';
    }

    public final String u(int i, int i2) {
        e(i, i2);
        String string = this.d.toString();
        this.d.setLength(0);
        return string;
    }

    public final void w() {
        if (m() == 10) {
            return;
        }
        y(this, "Expected EOF after parsing, but had " + D().charAt(this.a - 1) + " instead", 0, null, 6, null);
        jb4.a();
    }

    public final Void x(String str, int i, String str2) {
        String str3;
        str.getClass();
        str2.getClass();
        if (str2.length() == 0) {
            str3 = "";
        } else {
            str3 = "\n" + str2;
        }
        throw r31.f(i, str + " at path: " + this.b.a() + str3, D());
    }

    public final Void z(byte b) {
        y(this, "Expected " + (b == 1 ? "quotation mark '\"'" : b == 4 ? "comma ','" : b == 5 ? "colon ':'" : b == 6 ? "start of the object '{'" : b == 7 ? "end of the object '}'" : b == 8 ? "start of the array '['" : b == 9 ? "end of the array ']'" : "valid token") + ", but had '" + ((this.a == D().length() || this.a <= 0) ? "EOF" : String.valueOf(D().charAt(this.a - 1))) + "' instead", this.a - 1, null, 4, null);
        throw new l71();
    }

    public void v() {
    }
}
