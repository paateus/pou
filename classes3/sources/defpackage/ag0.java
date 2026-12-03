package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class ag0 extends p71 {
    public y13 o;
    public a23 p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements b23 {
        public a() {
        }

        @Override // defpackage.b23
        public void a(ArrayList arrayList, int i) {
            ag0.this.d.I(new xl0(ag0.this.b, ag0.this.c, ag0.this.d, ag0.this.a, 1, ag0.this.o, arrayList, i, ag0.this.p));
        }
    }

    public ag0(fn1 fn1Var, y13 y13Var, a23 a23Var) {
        super(fn1Var, ((j60) fn1Var).a.getString(xz1.s1), y13Var.c);
        this.o = y13Var;
        this.p = a23Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.h.N(this.o, 0, new a());
    }
}
