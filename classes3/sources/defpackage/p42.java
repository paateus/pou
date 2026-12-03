package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class p42 implements Serializable {
    private static final long serialVersionUID = 1;
    public float a;
    public float b;

    public p42() {
        j();
    }

    public static final void c(p42 p42Var, q23 q23Var, q23 q23Var2) {
        float f = p42Var.a;
        float f2 = q23Var.a;
        float f3 = p42Var.b;
        float f4 = q23Var.b;
        q23Var2.a = (f3 * f2) - (f * f4);
        q23Var2.b = (f * f2) + (f3 * f4);
    }

    public static final void d(p42 p42Var, q23 q23Var, q23 q23Var2) {
        float f = p42Var.b;
        float f2 = q23Var.a * f;
        float f3 = p42Var.a;
        float f4 = q23Var.b;
        q23Var2.a = f2 - (f3 * f4);
        q23Var2.b = (f3 * q23Var.a) + (f * f4);
    }

    public static final void e(p42 p42Var, q23 q23Var, q23 q23Var2) {
        float f = p42Var.a;
        float f2 = q23Var.a;
        float f3 = p42Var.b;
        float f4 = q23Var.b;
        q23Var2.a = (f3 * f2) + (f * f4);
        q23Var2.b = ((-f) * f2) + (f3 * f4);
    }

    public static final void f(p42 p42Var, p42 p42Var2, p42 p42Var3) {
        float f = p42Var.b;
        float f2 = p42Var2.a * f;
        float f3 = p42Var.a;
        float f4 = p42Var2.b;
        p42Var3.a = f2 - (f3 * f4);
        p42Var3.b = (f * f4) + (p42Var.a * p42Var2.a);
    }

    public static final void g(p42 p42Var, q23 q23Var, q23 q23Var2) {
        float f = p42Var.b;
        float f2 = q23Var.a * f;
        float f3 = p42Var.a;
        float f4 = q23Var.b;
        q23Var2.a = f2 + (f3 * f4);
        q23Var2.b = ((-f3) * q23Var.a) + (f * f4);
    }

    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public p42 clone() {
        p42 p42Var = new p42();
        p42Var.a = this.a;
        p42Var.b = this.b;
        return p42Var;
    }

    public float b() {
        return fd1.b(this.a, this.b);
    }

    public p42 h(float f) {
        this.a = fd1.n(f);
        this.b = fd1.d(f);
        return this;
    }

    public p42 i(p42 p42Var) {
        this.a = p42Var.a;
        this.b = p42Var.b;
        return this;
    }

    public p42 j() {
        this.a = 0.0f;
        this.b = 1.0f;
        return this;
    }

    public String toString() {
        return "Rot(s:" + this.a + ", c:" + this.b + ")";
    }
}
