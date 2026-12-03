package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class wa0 extends ck2 {
    public final q23 c;
    public final q23 d;
    public final q23 e;
    public final q23 f;
    public boolean g;
    public boolean h;
    public final q23 i;

    public wa0() {
        super(dk2.EDGE);
        this.c = new q23();
        this.d = new q23();
        this.e = new q23();
        this.f = new q23();
        this.g = false;
        this.h = false;
        this.i = new q23();
        this.b = 0.01f;
    }

    @Override // defpackage.ck2
    /* renamed from: a */
    public ck2 clone() {
        wa0 wa0Var = new wa0();
        wa0Var.b = this.b;
        wa0Var.g = this.g;
        wa0Var.h = this.h;
        wa0Var.e.n(this.e);
        wa0Var.c.n(this.c);
        wa0Var.d.n(this.d);
        wa0Var.f.n(this.f);
        return wa0Var;
    }

    @Override // defpackage.ck2
    public void b(a aVar, dx2 dx2Var, int i) {
        q23 q23Var = aVar.a;
        q23 q23Var2 = aVar.b;
        p42 p42Var = dx2Var.b;
        float f = p42Var.b;
        q23 q23Var3 = this.c;
        float f2 = q23Var3.a;
        float f3 = p42Var.a;
        float f4 = q23Var3.b;
        q23 q23Var4 = dx2Var.a;
        float f5 = q23Var4.a;
        float f6 = ((f * f2) - (f3 * f4)) + f5;
        float f7 = q23Var4.b;
        float f8 = (f2 * f3) + (f4 * f) + f7;
        q23 q23Var5 = this.d;
        float f9 = q23Var5.a;
        float f10 = q23Var5.b;
        float f11 = ((f * f9) - (f3 * f10)) + f5;
        float f12 = (f3 * f9) + (f * f10) + f7;
        q23Var.a = f6 < f11 ? f6 : f11;
        q23Var.b = f8 < f12 ? f8 : f12;
        if (f6 <= f11) {
            f6 = f11;
        }
        q23Var2.a = f6;
        if (f8 <= f12) {
            f8 = f12;
        }
        q23Var2.b = f8;
        float f13 = q23Var.a;
        float f14 = this.b;
        q23Var.a = f13 - f14;
        q23Var.b -= f14;
        q23Var2.a += f14;
        q23Var2.b += f14;
    }

    @Override // defpackage.ck2
    public void c(rc1 rc1Var, float f) {
        rc1Var.a = 0.0f;
        rc1Var.b.n(this.c).b(this.d).j(0.5f);
        rc1Var.c = 0.0f;
    }

    @Override // defpackage.ck2
    public int d() {
        return 1;
    }

    public void h(q23 q23Var, q23 q23Var2) {
        this.c.n(q23Var);
        this.d.n(q23Var2);
        this.h = false;
        this.g = false;
    }
}
