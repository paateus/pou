package defpackage;

import java.util.ArrayList;

/* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
/* loaded from: /content/classes3.dex */
public class h91 extends p71 {
    public y13 o;
    public a23 p;

    /* compiled from: r8-map-id-e06013c3c2c5f053f79723289f2be90183b2118ce10452d0c1ddd61f44af8ed4 */
    public class a implements b23 {
        public a() {
        }

        @Override // defpackage.b23
        public void a(ArrayList arrayList, int i) {
            h91.this.d.I(new xl0(h91.this.b, h91.this.c, h91.this.d, h91.this.a, 3, h91.this.o, arrayList, i, h91.this.p));
        }
    }

    public h91(fn1 fn1Var, y13 y13Var, a23 a23Var) {
        super(fn1Var, ((j60) fn1Var).a.getString(xz1.u1), y13Var.d);
        this.o = y13Var;
        this.p = a23Var;
    }

    @Override // defpackage.l60
    public void c(float f, float f2) {
        this.b.m.d(ap2.B);
        this.b.h.O(this.o, 0, new a());
    }
}
