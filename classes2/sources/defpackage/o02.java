package defpackage;

import com.vungle.ads.internal.protos.Sdk;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public final class o02 extends p {
    public final h92 e;
    public int f;
    public final yi g;

    public o02(h92 h92Var, char[] cArr) {
        h92Var.getClass();
        cArr.getClass();
        this.e = h92Var;
        this.f = Sdk.SDKError.Reason.INVALID_TPAT_KEY_VALUE;
        this.g = new yi(cArr);
        S(0);
    }

    @Override // defpackage.p
    public int H(int i) {
        if (i < D().length()) {
            return i;
        }
        this.a = i;
        v();
        return (this.a != 0 || D().length() == 0) ? -1 : 0;
    }

    @Override // defpackage.p
    public String K(int i, int i2) {
        return D().e(i, i2);
    }

    @Override // defpackage.p
    public boolean M() {
        int iJ = J();
        if (iJ >= D().length() || iJ == -1 || D().charAt(iJ) != ',') {
            return false;
        }
        this.a++;
        return true;
    }

    @Override // defpackage.p
    /* renamed from: Q, reason: merged with bridge method [inline-methods] */
    public yi D() {
        return this.g;
    }

    public int R(char c, int i) {
        yi yiVarD = D();
        int length = yiVarD.length();
        while (i < length) {
            if (yiVarD.charAt(i) == c) {
                return i;
            }
            i++;
        }
        return -1;
    }

    public final void S(int i) {
        char[] cArrB = D().b();
        if (i != 0) {
            int i2 = this.a;
            mj.e(cArrB, cArrB, 0, i2, i2 + i);
        }
        int length = D().length();
        while (true) {
            if (i == length) {
                break;
            }
            int iA = this.e.a(cArrB, i, length - i);
            if (iA == -1) {
                D().f(i);
                this.f = -1;
                break;
            }
            i += iA;
        }
        this.a = 0;
    }

    @Override // defpackage.p
    public void e(int i, int i2) {
        C().append(D().b(), i, i2 - i);
    }

    @Override // defpackage.p
    public boolean f() {
        v();
        int i = this.a;
        while (true) {
            int iH = H(i);
            if (iH == -1) {
                this.a = iH;
                return false;
            }
            char cCharAt = D().charAt(iH);
            if (cCharAt != ' ' && cCharAt != '\n' && cCharAt != '\r' && cCharAt != '\t') {
                this.a = iH;
                return E(cCharAt);
            }
            i = iH + 1;
        }
    }

    @Override // defpackage.p
    public String k() {
        o('\"');
        int i = this.a;
        int iR = R('\"', i);
        if (iR == -1) {
            int iH = H(i);
            if (iH != -1) {
                return r(D(), this.a, iH);
            }
            z((byte) 1);
            jb4.a();
            return null;
        }
        for (int i2 = i; i2 < iR; i2++) {
            if (D().charAt(i2) == '\\') {
                return r(D(), this.a, i2);
            }
        }
        this.a = iR + 1;
        return K(i, iR);
    }

    @Override // defpackage.p
    public String l(String str, boolean z) {
        str.getClass();
        return null;
    }

    @Override // defpackage.p
    public byte m() {
        v();
        yi yiVarD = D();
        int i = this.a;
        while (true) {
            int iH = H(i);
            if (iH == -1) {
                this.a = iH;
                return (byte) 10;
            }
            int i2 = iH + 1;
            byte bA = q.a(yiVarD.charAt(iH));
            if (bA != 3) {
                this.a = i2;
                return bA;
            }
            i = i2;
        }
    }

    @Override // defpackage.p
    public void v() {
        int length = D().length() - this.a;
        if (length > this.f) {
            return;
        }
        S(length);
    }

    public /* synthetic */ o02(h92 h92Var, char[] cArr, int i, d50 d50Var) {
        this(h92Var, (i & 2) != 0 ? new char[16384] : cArr);
    }
}
