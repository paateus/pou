package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class sc1 implements Serializable {
    private static final long serialVersionUID = 2;
    public final q23 a;
    public final q23 b;

    public sc1() {
        this.a = new q23();
        this.b = new q23();
    }

    public static final void c(sc1 sc1Var, q23 q23Var, q23 q23Var2) {
        q23 q23Var3 = sc1Var.a;
        float f = q23Var3.a * q23Var.a;
        q23 q23Var4 = sc1Var.b;
        float f2 = q23Var4.a;
        float f3 = q23Var.b;
        q23Var2.a = f + (f2 * f3);
        q23Var2.b = (q23Var3.b * q23Var.a) + (q23Var4.b * f3);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final sc1 clone() {
        return new sc1(this.a, this.b);
    }

    public final void b(sc1 sc1Var) {
        q23 q23Var = this.a;
        float f = q23Var.a;
        q23 q23Var2 = this.b;
        float f2 = q23Var2.a;
        float f3 = q23Var.b;
        float f4 = q23Var2.b;
        float f5 = 1.0f / ((f * f4) - (f2 * f3));
        q23 q23Var3 = sc1Var.a;
        q23Var3.a = f4 * f5;
        q23 q23Var4 = sc1Var.b;
        float f6 = -f5;
        q23Var4.a = f2 * f6;
        q23Var3.b = f6 * f3;
        q23Var4.b = f5 * f;
    }

    public final void d() {
        q23 q23Var = this.a;
        q23Var.a = 0.0f;
        q23 q23Var2 = this.b;
        q23Var2.a = 0.0f;
        q23Var.b = 0.0f;
        q23Var2.b = 0.0f;
    }

    public final void e(q23 q23Var, q23 q23Var2) {
        q23 q23Var3 = this.a;
        float f = q23Var3.a;
        q23 q23Var4 = this.b;
        float f2 = q23Var4.a;
        float f3 = q23Var3.b;
        float f4 = q23Var4.b;
        float f5 = (f * f4) - (f2 * f3);
        if (f5 != 0.0f) {
            f5 = 1.0f / f5;
        }
        float f6 = q23Var.b;
        float f7 = q23Var.a;
        q23Var2.a = f5 * ((f4 * f7) - (f2 * f6));
        q23Var2.b = ((f * f6) - (f3 * f7)) * f5;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        sc1 sc1Var = (sc1) obj;
        q23 q23Var = this.a;
        q23 q23Var2 = sc1Var.a;
        if (q23Var == null) {
            if (q23Var2 != null) {
                return false;
            }
        } else if (!q23Var.equals(q23Var2)) {
            return false;
        }
        q23 q23Var3 = this.b;
        q23 q23Var4 = sc1Var.b;
        if (q23Var3 == null) {
            if (q23Var4 != null) {
                return false;
            }
        } else if (!q23Var3.equals(q23Var4)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        q23 q23Var = this.a;
        int iHashCode = ((q23Var == null ? 0 : q23Var.hashCode()) + 31) * 31;
        q23 q23Var2 = this.b;
        return iHashCode + (q23Var2 != null ? q23Var2.hashCode() : 0);
    }

    public String toString() {
        return ("[" + this.a.a + "," + this.b.a + "]\n") + "[" + this.a.b + "," + this.b.b + "]";
    }

    public sc1(q23 q23Var, q23 q23Var2) {
        this.a = q23Var.clone();
        this.b = q23Var2.clone();
    }
}
