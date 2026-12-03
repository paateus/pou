package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class s23 implements Serializable {
    private static final long serialVersionUID = 1;
    public float a;
    public float b;
    public float c;

    public s23(s23 s23Var) {
        this.a = s23Var.a;
        this.b = s23Var.b;
        this.c = s23Var.c;
    }

    public static final void c(s23 s23Var, s23 s23Var2, s23 s23Var3) {
        float f = s23Var.b;
        float f2 = s23Var2.c;
        float f3 = s23Var.c;
        s23Var3.a = (f * f2) - (s23Var2.b * f3);
        float f4 = s23Var2.a;
        float f5 = s23Var.a;
        s23Var3.b = (f3 * f4) - (f2 * f5);
        s23Var3.c = (f5 * s23Var2.b) - (s23Var.b * f4);
    }

    public static final float d(s23 s23Var, s23 s23Var2) {
        return (s23Var.a * s23Var2.a) + (s23Var.b * s23Var2.b) + (s23Var.c * s23Var2.c);
    }

    public s23 a(s23 s23Var) {
        this.a += s23Var.a;
        this.b += s23Var.b;
        this.c += s23Var.c;
        return this;
    }

    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public s23 clone() {
        return new s23(this);
    }

    public s23 e(float f) {
        this.a *= f;
        this.b *= f;
        this.c *= f;
        return this;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        s23 s23Var = (s23) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(s23Var.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(s23Var.b) && Float.floatToIntBits(this.c) == Float.floatToIntBits(s23Var.c);
    }

    public s23 f() {
        this.a = -this.a;
        this.b = -this.b;
        this.c = -this.c;
        return this;
    }

    public s23 g(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
        return this;
    }

    public s23 h(s23 s23Var) {
        this.a = s23Var.a;
        this.b = s23Var.b;
        this.c = s23Var.c;
        return this;
    }

    public int hashCode() {
        return ((((Float.floatToIntBits(this.a) + 31) * 31) + Float.floatToIntBits(this.b)) * 31) + Float.floatToIntBits(this.c);
    }

    public void i() {
        this.a = 0.0f;
        this.b = 0.0f;
        this.c = 0.0f;
    }

    public s23 j(s23 s23Var) {
        this.a -= s23Var.a;
        this.b -= s23Var.b;
        this.c -= s23Var.c;
        return this;
    }

    public String toString() {
        return "(" + this.a + "," + this.b + "," + this.c + ")";
    }

    public s23(float f, float f2, float f3) {
        this.a = f;
        this.b = f2;
        this.c = f3;
    }

    public s23() {
        this.c = 0.0f;
        this.b = 0.0f;
        this.a = 0.0f;
    }
}
