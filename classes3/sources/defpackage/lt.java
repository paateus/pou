package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class lt extends ck2 {
    public final q23 c;

    public lt() {
        super(dk2.CIRCLE);
        this.c = new q23();
        this.b = 0.0f;
    }

    @Override // defpackage.ck2
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public final ck2 clone() {
        lt ltVar = new lt();
        q23 q23Var = ltVar.c;
        q23 q23Var2 = this.c;
        q23Var.a = q23Var2.a;
        q23Var.b = q23Var2.b;
        ltVar.b = this.b;
        return ltVar;
    }

    @Override // defpackage.ck2
    public final void b(a aVar, dx2 dx2Var, int i) {
        p42 p42Var = dx2Var.b;
        q23 q23Var = dx2Var.a;
        float f = p42Var.b;
        q23 q23Var2 = this.c;
        float f2 = q23Var2.a;
        float f3 = p42Var.a;
        float f4 = q23Var2.b;
        float f5 = ((f * f2) - (f3 * f4)) + q23Var.a;
        float f6 = (f3 * f2) + (f * f4) + q23Var.b;
        q23 q23Var3 = aVar.a;
        float f7 = this.b;
        q23Var3.a = f5 - f7;
        q23Var3.b = f6 - f7;
        q23 q23Var4 = aVar.b;
        q23Var4.a = f5 + f7;
        q23Var4.b = f6 + f7;
    }

    @Override // defpackage.ck2
    public final void c(rc1 rc1Var, float f) {
        float f2 = this.b;
        float f3 = f * 3.1415927f * f2 * f2;
        rc1Var.a = f3;
        q23 q23Var = rc1Var.b;
        q23 q23Var2 = this.c;
        q23Var.a = q23Var2.a;
        q23Var.b = q23Var2.b;
        float f4 = 0.5f * f2 * f2;
        float f5 = q23Var2.a;
        float f6 = q23Var2.b;
        rc1Var.c = f3 * (f4 + (f5 * f5) + (f6 * f6));
    }

    @Override // defpackage.ck2
    public final int d() {
        return 1;
    }
}
