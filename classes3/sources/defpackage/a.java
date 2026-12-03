package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class a {
    public final q23 a = new q23();
    public final q23 b = new q23();

    public static final boolean c(a aVar, a aVar2) {
        q23 q23Var = aVar2.a;
        float f = q23Var.a;
        q23 q23Var2 = aVar.b;
        if (f - q23Var2.a <= 0.0f && q23Var.b - q23Var2.b <= 0.0f) {
            q23 q23Var3 = aVar.a;
            float f2 = q23Var3.a;
            q23 q23Var4 = aVar2.b;
            if (f2 - q23Var4.a <= 0.0f && q23Var3.b - q23Var4.b <= 0.0f) {
                return true;
            }
        }
        return false;
    }

    public final void a(a aVar, a aVar2) {
        q23 q23Var = this.a;
        q23 q23Var2 = aVar.a;
        float f = q23Var2.a;
        q23 q23Var3 = aVar2.a;
        float f2 = q23Var3.a;
        if (f >= f2) {
            f = f2;
        }
        q23Var.a = f;
        float f3 = q23Var2.b;
        float f4 = q23Var3.b;
        if (f3 >= f4) {
            f3 = f4;
        }
        q23Var.b = f3;
        q23 q23Var4 = this.b;
        q23 q23Var5 = aVar.b;
        float f5 = q23Var5.a;
        q23 q23Var6 = aVar2.b;
        float f6 = q23Var6.a;
        if (f5 <= f6) {
            f5 = f6;
        }
        q23Var4.a = f5;
        float f7 = q23Var5.b;
        float f8 = q23Var6.b;
        if (f7 <= f8) {
            f7 = f8;
        }
        q23Var4.b = f7;
    }

    public final float b() {
        q23 q23Var = this.b;
        float f = q23Var.a;
        q23 q23Var2 = this.a;
        return (((f - q23Var2.a) + q23Var.b) - q23Var2.b) * 2.0f;
    }

    public final String toString() {
        return "AABB[" + this.a + " . " + this.b + "]";
    }
}
