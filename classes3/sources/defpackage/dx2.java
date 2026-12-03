package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class dx2 implements Serializable {
    public static q23 c = new q23();
    private static final long serialVersionUID = 1;
    public final q23 a = new q23();
    public final p42 b = new p42();

    public static final void a(dx2 dx2Var, q23 q23Var, q23 q23Var2) {
        p42 p42Var = dx2Var.b;
        float f = p42Var.a;
        float f2 = q23Var.a;
        float f3 = p42Var.b;
        float f4 = q23Var.b;
        q23 q23Var3 = dx2Var.a;
        float f5 = (f * f2) + (f3 * f4) + q23Var3.b;
        q23Var2.a = ((f3 * f2) - (f * f4)) + q23Var3.a;
        q23Var2.b = f5;
    }

    public static final void b(dx2 dx2Var, q23 q23Var, q23 q23Var2) {
        p42 p42Var = dx2Var.b;
        float f = p42Var.b;
        float f2 = q23Var.a * f;
        float f3 = p42Var.a;
        float f4 = q23Var.b;
        q23 q23Var3 = dx2Var.a;
        q23Var2.a = (f2 - (f3 * f4)) + q23Var3.a;
        q23Var2.b = (f3 * q23Var.a) + (f * f4) + q23Var3.b;
    }

    public static final void c(dx2 dx2Var, q23 q23Var, q23 q23Var2) {
        float f = q23Var.a;
        q23 q23Var3 = dx2Var.a;
        float f2 = f - q23Var3.a;
        float f3 = q23Var.b - q23Var3.b;
        p42 p42Var = dx2Var.b;
        float f4 = p42Var.a;
        float f5 = p42Var.b;
        q23Var2.a = (f5 * f2) + (f4 * f3);
        q23Var2.b = ((-f4) * f2) + (f5 * f3);
    }

    public static final void d(dx2 dx2Var, dx2 dx2Var2, dx2 dx2Var3) {
        p42.f(dx2Var.b, dx2Var2.b, dx2Var3.b);
        c.n(dx2Var2.a).p(dx2Var.a);
        p42.g(dx2Var.b, c, dx2Var3.a);
    }

    public static final void e(dx2 dx2Var, q23 q23Var, q23 q23Var2) {
        float f = q23Var.a;
        q23 q23Var3 = dx2Var.a;
        float f2 = f - q23Var3.a;
        float f3 = q23Var.b - q23Var3.b;
        p42 p42Var = dx2Var.b;
        float f4 = p42Var.b;
        float f5 = p42Var.a;
        q23Var2.a = (f4 * f2) + (f5 * f3);
        q23Var2.b = ((-f5) * f2) + (f4 * f3);
    }

    public final dx2 f(dx2 dx2Var) {
        this.a.n(dx2Var.a);
        this.b.i(dx2Var.b);
        return this;
    }

    public final String toString() {
        return ("XForm:\nPosition: " + this.a + "\n") + "R: \n" + this.b + "\n";
    }
}
