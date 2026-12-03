package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class w71 extends am {
    public int o;

    public w71(fn1 fn1Var, int i) {
        super(fn1Var, 440, 110, n23.t("lamps/c" + i + ".png"), false);
        this.o = i;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        g33 g33Var = this.d;
        g33Var.I(new v71(this.b, this.c, g33Var, this.a, this.o));
    }

    @Override // defpackage.am, defpackage.l60
    public void e(double d) {
    }
}
