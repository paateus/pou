package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class q23 implements Serializable {
    private static final long serialVersionUID = 1;
    public float a;
    public float b;

    public q23(float f, float f2) {
        this.a = f;
        this.b = f2;
    }

    public static final float d(q23 q23Var, q23 q23Var2) {
        return (q23Var.a * q23Var2.b) - (q23Var.b * q23Var2.a);
    }

    public static final void e(float f, q23 q23Var, q23 q23Var2) {
        q23Var2.a = (-f) * q23Var.b;
        q23Var2.b = f * q23Var.a;
    }

    public static final void f(q23 q23Var, float f, q23 q23Var2) {
        q23Var2.a = q23Var.b * f;
        q23Var2.b = (-f) * q23Var.a;
    }

    public static final float g(q23 q23Var, q23 q23Var2) {
        return (q23Var.a * q23Var2.a) + (q23Var.b * q23Var2.b);
    }

    public final q23 a(float f, float f2) {
        this.a += f;
        this.b += f2;
        return this;
    }

    public final q23 b(q23 q23Var) {
        this.a += q23Var.a;
        this.b += q23Var.b;
        return this;
    }

    /* renamed from: c, reason: merged with bridge method [inline-methods] */
    public final q23 clone() {
        return new q23(this.a, this.b);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        q23 q23Var = (q23) obj;
        return Float.floatToIntBits(this.a) == Float.floatToIntBits(q23Var.a) && Float.floatToIntBits(this.b) == Float.floatToIntBits(q23Var.b);
    }

    public final float h() {
        float f = this.a;
        float f2 = this.b;
        return fd1.p((f * f) + (f2 * f2));
    }

    public int hashCode() {
        return ((Float.floatToIntBits(this.a) + 31) * 31) + Float.floatToIntBits(this.b);
    }

    public final float i() {
        float f = this.a;
        float f2 = this.b;
        return (f * f) + (f2 * f2);
    }

    public final q23 j(float f) {
        this.a *= f;
        this.b *= f;
        return this;
    }

    public final q23 k() {
        this.a = -this.a;
        this.b = -this.b;
        return this;
    }

    public final float l() {
        float fH = h();
        if (fH < 1.1920929E-7f) {
            return 0.0f;
        }
        float f = 1.0f / fH;
        this.a *= f;
        this.b *= f;
        return fH;
    }

    public final q23 m(float f, float f2) {
        this.a = f;
        this.b = f2;
        return this;
    }

    public final q23 n(q23 q23Var) {
        this.a = q23Var.a;
        this.b = q23Var.b;
        return this;
    }

    public final void o() {
        this.a = 0.0f;
        this.b = 0.0f;
    }

    public final q23 p(q23 q23Var) {
        this.a -= q23Var.a;
        this.b -= q23Var.b;
        return this;
    }

    public final String toString() {
        return "(" + this.a + "," + this.b + ")";
    }

    public q23() {
        this(0.0f, 0.0f);
    }
}
