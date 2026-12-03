package defpackage;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes2.dex */
public class w1 extends wx0 {
    public int l;

    public w1(fn1 fn1Var, int i) {
        super(fn1Var, n23.t("achievements/" + i + ".png"), fn1Var.a.b2(t1.g(i)));
        this.l = i;
    }

    public void c(float f, float f2) {
        ((l60) this).b.m.d(ap2.B);
        int i = this.l;
        if (i == 1000 || i == 5000) {
            g33 g33Var = ((l60) this).d;
            g33Var.I(new z1(((l60) this).b, ((l60) this).c, g33Var, ((l60) this).a, i));
        } else {
            g33 g33Var2 = ((l60) this).d;
            g33Var2.I(new v1(((l60) this).b, ((l60) this).c, g33Var2, ((l60) this).a, i));
        }
    }
}
