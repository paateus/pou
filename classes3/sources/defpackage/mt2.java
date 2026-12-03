package defpackage;

import java.io.Serializable;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class mt2 implements Serializable {
    private static final long serialVersionUID = 1;
    public final q23 a = new q23();
    public final q23 b = new q23();
    public final q23 c = new q23();
    public float d;
    public float e;
    public float f;

    public final void a(float f) {
        q23 q23Var = this.b;
        float f2 = 1.0f - f;
        float f3 = q23Var.a * f2;
        q23 q23Var2 = this.c;
        q23Var.a = f3 + (q23Var2.a * f);
        q23Var.b = (q23Var.b * f2) + (q23Var2.b * f);
        this.d = (f2 * this.d) + (f * this.e);
    }

    public final void b(dx2 dx2Var, float f) {
        q23 q23Var = dx2Var.a;
        float f2 = 1.0f - f;
        q23 q23Var2 = this.b;
        float f3 = q23Var2.a * f2;
        q23 q23Var3 = this.c;
        q23Var.a = f3 + (q23Var3.a * f);
        q23Var.b = (q23Var2.b * f2) + (q23Var3.b * f);
        dx2Var.b.h((f2 * this.d) + (f * this.e));
        p42 p42Var = dx2Var.b;
        q23 q23Var4 = dx2Var.a;
        float f4 = q23Var4.a;
        float f5 = p42Var.b;
        q23 q23Var5 = this.a;
        float f6 = q23Var5.a * f5;
        float f7 = p42Var.a;
        float f8 = q23Var5.b;
        q23Var4.a = f4 - (f6 - (f7 * f8));
        q23Var4.b -= (f7 * q23Var5.a) + (f5 * f8);
    }

    public final void c() {
        float fH = fd1.h(this.d / 6.2831855f) * 6.2831855f;
        this.d -= fH;
        this.e -= fH;
    }

    public final mt2 d(mt2 mt2Var) {
        this.a.n(mt2Var.a);
        this.b.n(mt2Var.b);
        this.c.n(mt2Var.c);
        this.d = mt2Var.d;
        this.e = mt2Var.e;
        return this;
    }

    public String toString() {
        return (("Sweep:\nlocalCenter: " + this.a + "\n") + "c0: " + this.b + ", c: " + this.c + "\n") + "a0: " + this.d + ", a: " + this.e + "\n";
    }
}
