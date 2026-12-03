package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class lr2 extends p {
    public final String e;

    public lr2(String str) {
        str.getClass();
        this.e = str;
    }

    @Override // defpackage.p
    public int H(int i) {
        if (i < D().length()) {
            return i;
        }
        return -1;
    }

    @Override // defpackage.p
    public int J() {
        char cCharAt;
        int i = this.a;
        if (i == -1) {
            return i;
        }
        while (i < D().length() && ((cCharAt = D().charAt(i)) == ' ' || cCharAt == '\n' || cCharAt == '\r' || cCharAt == '\t')) {
            i++;
        }
        this.a = i;
        return i;
    }

    @Override // defpackage.p
    public boolean M() {
        int iJ = J();
        if (iJ == D().length() || iJ == -1 || D().charAt(iJ) != ',') {
            return false;
        }
        this.a++;
        return true;
    }

    @Override // defpackage.p
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public String D() {
        return this.e;
    }

    @Override // defpackage.p
    public boolean f() {
        int i = this.a;
        if (i == -1) {
            return false;
        }
        while (i < D().length()) {
            char cCharAt = D().charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = i;
                return E(cCharAt);
            }
            i++;
        }
        this.a = i;
        return false;
    }

    @Override // defpackage.p
    public String k() {
        o('\"');
        int i = this.a;
        int iC0 = es2.c0(D(), '\"', i, false, 4, null);
        if (iC0 == -1) {
            z((byte) 1);
            jb4.a();
            return null;
        }
        for (int i2 = i; i2 < iC0; i2++) {
            if (D().charAt(i2) == '\\') {
                return r(D(), this.a, i2);
            }
        }
        this.a = iC0 + 1;
        return D().substring(i, iC0);
    }

    @Override // defpackage.p
    public String l(String str, boolean z) {
        str.getClass();
        int i = this.a;
        try {
            if (m() != 6) {
                this.a = i;
                return null;
            }
            if (!vz0.a(z ? k() : t(), str)) {
                this.a = i;
                return null;
            }
            if (m() != 5) {
                this.a = i;
                return null;
            }
            String strQ = z ? q() : t();
            this.a = i;
            return strQ;
        } catch (Throwable th) {
            this.a = i;
            throw th;
        }
    }

    @Override // defpackage.p
    public byte m() {
        byte bA;
        String strD = D();
        do {
            int i = this.a;
            if (i == -1 || i >= strD.length()) {
                return (byte) 10;
            }
            int i2 = this.a;
            this.a = i2 + 1;
            bA = q.a(strD.charAt(i2));
        } while (bA == 3);
        return bA;
    }

    @Override // defpackage.p
    public void o(char c) {
        if (this.a == -1) {
            O(c);
        }
        String strD = D();
        while (this.a < strD.length()) {
            int i = this.a;
            this.a = i + 1;
            char cCharAt = strD.charAt(i);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                if (cCharAt == c) {
                    return;
                } else {
                    O(c);
                }
            }
        }
        O(c);
    }
}
