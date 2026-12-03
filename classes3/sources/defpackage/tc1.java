package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class tc1 implements Serializable {
    public static final tc1 d = new tc1(new s23(1.0f, 0.0f, 0.0f), new s23(0.0f, 1.0f, 0.0f), new s23(0.0f, 0.0f, 1.0f));
    private static final long serialVersionUID = 2;
    public final s23 a;
    public final s23 b;
    public final s23 c;

    public tc1() {
        this.a = new s23();
        this.b = new s23();
        this.c = new s23();
    }

    public static final void c(tc1 tc1Var, q23 q23Var, q23 q23Var2) {
        s23 s23Var = tc1Var.a;
        float f = s23Var.b;
        float f2 = q23Var.a;
        s23 s23Var2 = tc1Var.b;
        q23Var2.b = (f * f2) + (s23Var2.b * q23Var.b);
        q23Var2.a = (s23Var.a * f2) + (s23Var2.a * q23Var.b);
    }

    public static final void d(tc1 tc1Var, s23 s23Var, s23 s23Var2) {
        float f = s23Var.a;
        s23 s23Var3 = tc1Var.a;
        float f2 = f * s23Var3.a;
        float f3 = s23Var.b;
        s23 s23Var4 = tc1Var.b;
        float f4 = f2 + (s23Var4.a * f3);
        float f5 = s23Var.c;
        s23 s23Var5 = tc1Var.c;
        s23Var2.a = f4 + (s23Var5.a * f5);
        float f6 = s23Var.a;
        s23Var2.b = (s23Var3.b * f6) + (f3 * s23Var4.b) + (s23Var5.b * f5);
        s23Var2.c = (f6 * s23Var3.c) + (s23Var.b * s23Var4.c) + (f5 * s23Var5.c);
    }

    public void a(tc1 tc1Var) {
        s23 s23Var = this.a;
        float f = s23Var.a;
        s23 s23Var2 = this.b;
        float f2 = s23Var2.a;
        float f3 = s23Var.b;
        float f4 = s23Var2.b;
        float f5 = (f * f4) - (f2 * f3);
        if (f5 != 0.0f) {
            f5 = 1.0f / f5;
        }
        s23 s23Var3 = tc1Var.a;
        s23Var3.a = f4 * f5;
        s23 s23Var4 = tc1Var.b;
        float f6 = -f5;
        s23Var4.a = f2 * f6;
        s23Var3.c = 0.0f;
        s23Var3.b = f6 * f3;
        s23Var4.b = f5 * f;
        s23Var4.c = 0.0f;
        s23 s23Var5 = tc1Var.c;
        s23Var5.a = 0.0f;
        s23Var5.b = 0.0f;
        s23Var5.c = 0.0f;
    }

    public void b(tc1 tc1Var) {
        s23 s23Var = this.b;
        float f = s23Var.b;
        s23 s23Var2 = this.c;
        float f2 = s23Var2.c;
        float f3 = s23Var.c;
        float f4 = s23Var2.b;
        float f5 = s23Var2.a;
        float f6 = s23Var.a;
        s23 s23Var3 = this.a;
        float f7 = s23Var3.a;
        float f8 = (((f * f2) - (f3 * f4)) * f7) + (s23Var3.b * ((f3 * f5) - (f6 * f2))) + (s23Var3.c * ((f6 * f4) - (f * f5)));
        if (f8 != 0.0f) {
            f8 = 1.0f / f8;
        }
        s23 s23Var4 = tc1Var.a;
        s23Var4.a = ((f * f2) - (f4 * f4)) * f8;
        float f9 = ((f5 * f4) - (f6 * f2)) * f8;
        s23Var4.b = f9;
        s23Var4.c = ((f6 * f4) - (f5 * f)) * f8;
        s23 s23Var5 = tc1Var.b;
        s23Var5.a = f9;
        s23Var5.b = ((f2 * f7) - (f5 * f5)) * f8;
        float f10 = ((f5 * f6) - (f4 * f7)) * f8;
        s23Var5.c = f10;
        s23 s23Var6 = tc1Var.c;
        s23Var6.a = s23Var4.c;
        s23Var6.b = f10;
        s23Var6.c = f8 * ((f7 * f) - (f6 * f6));
    }

    public final void e(q23 q23Var, q23 q23Var2) {
        s23 s23Var = this.a;
        float f = s23Var.a;
        s23 s23Var2 = this.b;
        float f2 = s23Var2.a;
        float f3 = s23Var.b;
        float f4 = s23Var2.b;
        float f5 = (f * f4) - (f2 * f3);
        if (f5 != 0.0f) {
            f5 = 1.0f / f5;
        }
        float f6 = f4 * q23Var.a;
        float f7 = q23Var.b;
        q23Var2.a = (f6 - (f2 * f7)) * f5;
        q23Var2.b = f5 * ((f * f7) - (f3 * q23Var.a));
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        tc1 tc1Var = (tc1) obj;
        s23 s23Var = this.a;
        s23 s23Var2 = tc1Var.a;
        if (s23Var == null) {
            if (s23Var2 != null) {
                return false;
            }
        } else if (!s23Var.equals(s23Var2)) {
            return false;
        }
        s23 s23Var3 = this.b;
        s23 s23Var4 = tc1Var.b;
        if (s23Var3 == null) {
            if (s23Var4 != null) {
                return false;
            }
        } else if (!s23Var3.equals(s23Var4)) {
            return false;
        }
        s23 s23Var5 = this.c;
        s23 s23Var6 = tc1Var.c;
        if (s23Var5 == null) {
            if (s23Var6 != null) {
                return false;
            }
        } else if (!s23Var5.equals(s23Var6)) {
            return false;
        }
        return true;
    }

    public final void f(s23 s23Var, s23 s23Var2) {
        s23.c(this.b, this.c, s23Var2);
        float fD = s23.d(this.a, s23Var2);
        if (fD != 0.0f) {
            fD = 1.0f / fD;
        }
        s23.c(this.b, this.c, s23Var2);
        float fD2 = s23.d(s23Var, s23Var2) * fD;
        s23.c(s23Var, this.c, s23Var2);
        float fD3 = s23.d(this.a, s23Var2) * fD;
        s23.c(this.b, s23Var, s23Var2);
        float fD4 = fD * s23.d(this.a, s23Var2);
        s23Var2.a = fD2;
        s23Var2.b = fD3;
        s23Var2.c = fD4;
    }

    public int hashCode() {
        s23 s23Var = this.a;
        int iHashCode = ((s23Var == null ? 0 : s23Var.hashCode()) + 31) * 31;
        s23 s23Var2 = this.b;
        int iHashCode2 = (iHashCode + (s23Var2 == null ? 0 : s23Var2.hashCode())) * 31;
        s23 s23Var3 = this.c;
        return iHashCode2 + (s23Var3 != null ? s23Var3.hashCode() : 0);
    }

    public tc1(s23 s23Var, s23 s23Var2, s23 s23Var3) {
        this.a = s23Var.clone();
        this.b = s23Var2.clone();
        this.c = s23Var3.clone();
    }
}
