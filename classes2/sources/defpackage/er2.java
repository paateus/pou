package defpackage;

import com.unity3d.services.UnityAdsConstants;
import defpackage.f92;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class er2 extends j implements e31 {
    public final v21 a;
    public final ab3 b;
    public final p c;
    public final u92 d;
    public int e;
    public a f;
    public final a31 g;
    public final l31 h;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public static final class a {
        public String a;

        public a(String str) {
            this.a = str;
        }
    }

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ab3.values().length];
            try {
                iArr[ab3.LIST.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[ab3.MAP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[ab3.POLY_OBJ.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[ab3.OBJ.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public er2(v21 v21Var, ab3 ab3Var, p pVar, y82 y82Var, a aVar) {
        v21Var.getClass();
        ab3Var.getClass();
        pVar.getClass();
        y82Var.getClass();
        this.a = v21Var;
        this.b = ab3Var;
        this.c = pVar;
        this.d = v21Var.a();
        this.e = -1;
        this.f = aVar;
        a31 a31VarE = v21Var.e();
        this.g = a31VarE;
        this.h = a31VarE.f() ? null : new l31(y82Var);
    }

    @Override // defpackage.j, defpackage.w40
    public byte A() {
        long jP = this.c.p();
        byte b2 = (byte) jP;
        if (jP == b2) {
            return b2;
        }
        p.y(this.c, "Failed to parse byte for input '" + jP + '\'', 0, null, 6, null);
        jb4.a();
        return (byte) 0;
    }

    @Override // defpackage.j, defpackage.w40
    public short E() {
        long jP = this.c.p();
        short s = (short) jP;
        if (jP == s) {
            return s;
        }
        p.y(this.c, "Failed to parse short for input '" + jP + '\'', 0, null, 6, null);
        jb4.a();
        return (short) 0;
    }

    @Override // defpackage.j, defpackage.w40
    public float F() throws NumberFormatException {
        p pVar = this.c;
        String strS = pVar.s();
        try {
            float f = Float.parseFloat(strS);
            if (this.a.e().a()) {
                return f;
            }
            if (!Float.isInfinite(f) && !Float.isNaN(f)) {
                return f;
            }
            r31.j(this.c, Float.valueOf(f));
            jb4.a();
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        } catch (IllegalArgumentException unused) {
            p.y(pVar, "Failed to parse type 'float' for input '" + strS + '\'', 0, null, 6, null);
            jb4.a();
            return UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
        }
    }

    @Override // defpackage.j, defpackage.w40
    public double H() throws NumberFormatException {
        p pVar = this.c;
        String strS = pVar.s();
        try {
            double d = Double.parseDouble(strS);
            if (this.a.e().a()) {
                return d;
            }
            if (!Double.isInfinite(d) && !Double.isNaN(d)) {
                return d;
            }
            r31.j(this.c, Double.valueOf(d));
            jb4.a();
            return 0.0d;
        } catch (IllegalArgumentException unused) {
            p.y(pVar, "Failed to parse type 'double' for input '" + strS + '\'', 0, null, 6, null);
            jb4.a();
            return 0.0d;
        }
    }

    public final void K() {
        if (this.c.F() != 4) {
            return;
        }
        p.y(this.c, "Unexpected leading comma", 0, null, 6, null);
        jb4.a();
    }

    public final boolean L(y82 y82Var, int i) {
        String strG;
        v21 v21Var = this.a;
        y82 y82VarH = y82Var.h(i);
        if (!y82VarH.c() && !this.c.N()) {
            return true;
        }
        if (!vz0.a(y82VarH.getKind(), f92.b.a) || (strG = this.c.G(this.g.l())) == null || y31.d(y82VarH, v21Var, strG) != -3) {
            return false;
        }
        this.c.q();
        return true;
    }

    public final int M() {
        boolean zM = this.c.M();
        if (!this.c.f()) {
            if (!zM) {
                return -1;
            }
            p.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
            jb4.a();
            return 0;
        }
        int i = this.e;
        if (i == -1 || zM) {
            int i2 = i + 1;
            this.e = i2;
            return i2;
        }
        p.y(this.c, "Expected end of the array or comma", 0, null, 6, null);
        jb4.a();
        return 0;
    }

    public final int N() {
        int i = this.e;
        boolean zM = false;
        boolean z = i % 2 != 0;
        if (!z) {
            this.c.o(':');
        } else if (i != -1) {
            zM = this.c.M();
        }
        if (!this.c.f()) {
            if (!zM) {
                return -1;
            }
            p.y(this.c, "Expected '}', but had ',' instead", 0, null, 6, null);
            jb4.a();
            return 0;
        }
        if (z) {
            int i2 = this.e;
            p pVar = this.c;
            if (i2 == -1) {
                int i3 = pVar.a;
                if (zM) {
                    p.y(pVar, "Unexpected trailing comma", i3, null, 4, null);
                    jb4.a();
                    return 0;
                }
            } else {
                int i4 = pVar.a;
                if (!zM) {
                    p.y(pVar, "Expected comma after the key-value pair", i4, null, 4, null);
                    jb4.a();
                    return 0;
                }
            }
        }
        int i5 = this.e + 1;
        this.e = i5;
        return i5;
    }

    public final int O(y82 y82Var) {
        int iD;
        boolean zM;
        boolean zM2 = this.c.M();
        while (true) {
            boolean z = false;
            if (!this.c.f()) {
                if (zM2) {
                    p.y(this.c, "Unexpected trailing comma", 0, null, 6, null);
                    jb4.a();
                    return 0;
                }
                l31 l31Var = this.h;
                if (l31Var != null) {
                    return l31Var.d();
                }
                return -1;
            }
            String strP = P();
            this.c.o(':');
            iD = y31.d(y82Var, this.a, strP);
            if (iD == -3) {
                z = true;
                zM = false;
            } else {
                if (!this.g.d() || !L(y82Var, iD)) {
                    break;
                }
                zM = this.c.M();
            }
            zM2 = z ? Q(strP) : zM;
        }
        l31 l31Var2 = this.h;
        if (l31Var2 != null) {
            l31Var2.c(iD);
        }
        return iD;
    }

    public final String P() {
        boolean zL = this.g.l();
        p pVar = this.c;
        return zL ? pVar.t() : pVar.k();
    }

    public final boolean Q(String str) {
        if (this.g.g() || S(this.f, str)) {
            this.c.I(this.g.l());
        } else {
            this.c.A(str);
        }
        return this.c.M();
    }

    public final void R(y82 y82Var) {
        while (i(y82Var) != -1) {
        }
    }

    public final boolean S(a aVar, String str) {
        if (aVar == null || !vz0.a(aVar.a, str)) {
            return false;
        }
        aVar.a = null;
        return true;
    }

    @Override // defpackage.w40, defpackage.xx
    public u92 a() {
        return this.d;
    }

    @Override // defpackage.j, defpackage.xx
    public void b(y82 y82Var) {
        y82Var.getClass();
        if (this.a.e().g() && y82Var.e() == 0) {
            R(y82Var);
        }
        this.c.o(this.b.b);
        this.c.b.b();
    }

    @Override // defpackage.j, defpackage.w40
    public xx c(y82 y82Var) {
        y82Var.getClass();
        ab3 ab3VarB = bb3.b(this.a, y82Var);
        this.c.b.c(y82Var);
        this.c.o(ab3VarB.a);
        K();
        int i = b.a[ab3VarB.ordinal()];
        return (i == 1 || i == 2 || i == 3) ? new er2(this.a, ab3VarB, this.c, y82Var, this.f) : (this.b == ab3VarB && this.a.e().f()) ? this : new er2(this.a, ab3VarB, this.c, y82Var, this.f);
    }

    @Override // defpackage.e31
    public final v21 d() {
        return this.a;
    }

    @Override // defpackage.j, defpackage.w40
    public boolean f() {
        boolean zL = this.g.l();
        p pVar = this.c;
        return zL ? pVar.i() : pVar.g();
    }

    @Override // defpackage.j, defpackage.w40
    public char g() {
        String strS = this.c.s();
        if (strS.length() == 1) {
            return strS.charAt(0);
        }
        p.y(this.c, "Expected single char, but got '" + strS + '\'', 0, null, 6, null);
        jb4.a();
        return (char) 0;
    }

    @Override // defpackage.xx
    public int i(y82 y82Var) {
        y82Var.getClass();
        int i = b.a[this.b.ordinal()];
        int iM = i != 2 ? i != 4 ? M() : O(y82Var) : N();
        if (this.b != ab3.MAP) {
            this.c.b.g(iM);
        }
        return iM;
    }

    @Override // defpackage.e31
    public i31 j() {
        return new t41(this.a.e(), this.c).e();
    }

    @Override // defpackage.j, defpackage.w40
    public int m() {
        long jP = this.c.p();
        int i = (int) jP;
        if (jP == i) {
            return i;
        }
        p.y(this.c, "Failed to parse int for input '" + jP + '\'', 0, null, 6, null);
        jb4.a();
        return 0;
    }

    @Override // defpackage.j, defpackage.xx
    public Object o(y82 y82Var, int i, b60 b60Var, Object obj) {
        y82Var.getClass();
        b60Var.getClass();
        boolean z = this.b == ab3.MAP && (i & 1) == 0;
        if (z) {
            this.c.b.d();
        }
        Object objO = super.o(y82Var, i, b60Var, obj);
        if (z) {
            this.c.b.f(objO);
        }
        return objO;
    }

    @Override // defpackage.j, defpackage.w40
    public Void p() {
        return null;
    }

    @Override // defpackage.j, defpackage.w40
    public w40 q(y82 y82Var) {
        y82Var.getClass();
        return gr2.a(y82Var) ? new f31(this.c, this.a) : super.q(y82Var);
    }

    @Override // defpackage.j, defpackage.w40
    public Object r(b60 b60Var) {
        b60Var.getClass();
        try {
            if ((b60Var instanceof f0) && !this.a.e().k()) {
                String strC = xs1.c(b60Var.getDescriptor(), this.a);
                String strL = this.c.l(strC, this.g.l());
                b60 b60VarC = strL != null ? ((f0) b60Var).c(this, strL) : null;
                if (b60VarC == null) {
                    return xs1.d(this, b60Var);
                }
                this.f = new a(strC);
                return b60VarC.deserialize(this);
            }
            return b60Var.deserialize(this);
        } catch (ke1 e) {
            throw new ke1(e.a(), e.getMessage() + " at path: " + this.c.b.a(), e);
        }
    }

    @Override // defpackage.j, defpackage.w40
    public String t() {
        boolean zL = this.g.l();
        p pVar = this.c;
        return zL ? pVar.t() : pVar.q();
    }

    @Override // defpackage.j, defpackage.w40
    public int v(y82 y82Var) {
        y82Var.getClass();
        return y31.e(y82Var, this.a, t(), " at path " + this.c.b.a());
    }

    @Override // defpackage.j, defpackage.w40
    public long w() {
        return this.c.p();
    }

    @Override // defpackage.j, defpackage.w40
    public boolean x() {
        l31 l31Var = this.h;
        return !(l31Var != null ? l31Var.b() : false) && this.c.N();
    }
}
